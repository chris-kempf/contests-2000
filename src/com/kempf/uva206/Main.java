package com.kempf.uva206;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import com.kempf.contest.input.InputReader;
import com.kempf.geo.Point;
import com.kempf.geo.PointComparatorFactory;
import com.kempf.geo.PointFactory;

class Main {
	private static final String ASS = "***********************************";
	private static final String CUSTOMER = "Customer: ";
	private static final String ROUTE = "Route ==> ";
	private static final String ROUTE_LEN = "Route Length ==> ";
	private static final String TOT_ROUTE_LEN = "Total Route Length ==> ";

	private static final Point ORIGIN = PointFactory.origin();

	private StringBuilder buffer = new StringBuilder( 16384 );

	@SuppressWarnings( { "rawtypes", "unchecked" } )
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 0;

		while ( true ) {
			String routeName = reader.readln();

			if ( routeName == null || routeName.trim().isEmpty() ) {
				break;
			}

			if ( serial > 0 ) {
				buffer.append( ASS ).append( '\n' );
			}

			int numRts = reader.nextInt();
			int numCusts = reader.nextInt();
			Customer[] cs = new Customer[ numCusts ];

			for ( int c = 0; c < numCusts; ++c ) {
				cs[c] = new Customer( reader.readln(), PointFactory.point( reader.nextInt(), reader.nextInt() ) );
			}

			Arrays.sort( cs );
			List[] rts = routeLists( numRts );
			int[] csPer = csPerRt( numCusts, numRts );
			int idx = 0;

			for ( int rid = 0; rid < numRts; ++rid ) {
				for ( int i = 0; i < csPer[rid]; ++i ) {
					rts[rid].add( cs[idx++] );
				}
			}

			buffer.append( routeName ).append( '\n' );
			buffer.append( String.format( "Number of Customers: %-11s", String.valueOf( numCusts ) ) );
			buffer.append( String.format( "Number of Routes: %d", numRts ) ).append( "\n\n" );

			int totalLen = 0;
			for ( int rid = 1; rid <= numRts; ++rid ) {
				buffer.append( ROUTE ).append( rid ).append( '\n' );

				for ( int cid = 0, limit = rts[rid - 1].size(); cid < limit; ++cid ) {
					buffer.append( CUSTOMER ).append( ( (Customer) rts[rid - 1].get( cid ) ).name ).append( '\n' );
				}

				int curRoute = calcRouteLen( rts[rid - 1] );
				buffer.append( ROUTE_LEN ).append( curRoute ).append( "\n\n" );
				totalLen += curRoute;
			}

			buffer.append( TOT_ROUTE_LEN ).append( totalLen ).append( '\n' );
			++serial;
		}

		System.out.print( buffer );
	}

	private int calcRouteLen( List<Customer> rt ) {
		int d = (int) ORIGIN.getManhattanDistance( rt.get( 0 ).pt );

		for ( int i = 0, limit = rt.size() - 1; i < limit; ++i ) {
			d += (int) rt.get( i ).pt.getManhattanDistance( rt.get( i + 1 ).pt );
		}

		return d + (int) rt.get( rt.size() - 1 ).pt.getManhattanDistance( ORIGIN );
	}

	private int[] csPerRt( int cs, int rts ) {
		int[] csPer = new int[ rts ];

		int per = cs / rts;
		int perWithOverlap = per;

		int numsWithOverlap = cs % rts;
		if ( numsWithOverlap != 0 ) {
			++per;
		}

		for ( int r = 0; r < rts; ++r ) {
			if ( r < numsWithOverlap ) {
				csPer[r] = per;
			} else {
				csPer[r] = perWithOverlap;
			}
		}

		return csPer;
	}

	@SuppressWarnings( "rawtypes" )
	private List[] routeLists( int rtCt ) {
		List[] rts = new List[ rtCt ];

		for ( int r = 0; r < rtCt; ++r ) {
			rts[r] = new ArrayList<Customer>();
		}

		return rts;
	}

	private static class Customer implements Comparable<Customer> {
		private static final Comparator<Point> comp = PointComparatorFactory.polarBreakTiesByClosenessToOrigin();
		private String name;
		private Point pt;

		public Customer( String name, Point pt ) {
			this.name = name;
			this.pt = pt;
		}

		@Override
		public int compareTo( Customer other ) {
			return comp.compare( pt, other.pt );
		}

	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
