package com.kempf.uva811;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.kempf.contest.input.InputReader;
import com.kempf.geo.Point;
import com.kempf.geo.PointFactory;
import com.kempf.geo.algorithms.ConvexHull;
import com.kempf.geo.algorithms.StackBasedConvexHull;
import com.kempf.geo.lines.shapes.ConvexPolygon;

class Main {
	private static int[] masks;

	static {
		masks = new int[ 17 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );
	private ConvexHull huller = new StackBasedConvexHull();
	private Point[] ps;
	private int[] vs;
	private int[] lens;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int P;
		int serial = 1;

		while ( ( P = reader.nextInt() ) != 0 ) {
			if ( serial > 1 ) {
				buffer.append( '\n' );
			}

			ps = new Point[ P ];
			vs = new int[ P ];
			lens = new int[ P ];

			for ( int p = 0; p < P; ++p ) {
				ps[p] = PointFactory.point( reader.nextInt(), reader.nextInt() );
				vs[p] = reader.nextInt();
				lens[p] = reader.nextInt();
			}

			getBestHull( serial++ );
		}

		System.out.print( buffer );
	}

	private void getBestHull( int serial ) {
		Set<Integer> indexes = new HashSet<>();
		List<Point> hullPoints = new ArrayList<>();

		int bestVal = Integer.MAX_VALUE;
		Set<Integer> bestIndexes = new HashSet<>();
		double extra = 0.0;

		for ( int i = 1, lim = masks[ps.length]; i < lim; ++i ) {
			indexes.clear();
			hullPoints.clear();

			for ( int j = 0; j < ps.length; ++j ) {
				if ( ( i & masks[j] ) == masks[j] ) {
					indexes.add( j );
					hullPoints.add( ps[j] );
				}
			}

			ConvexPolygon hull = huller.getHull( hullPoints );
			double perimeter = hull.perimeter();
			int v = sumUnused( indexes, vs );
			double len = sumUnused( indexes, lens );

			if ( len > perimeter || Math.abs( len - perimeter ) < 1e-8 ) {
				if ( v < bestVal || ( v == bestVal && hullPoints.size() > bestIndexes.size() ) ) {
					bestVal = v;
					bestIndexes = new HashSet<>( indexes );
					extra = len - perimeter;
				}
			}
		}

		output( serial, bestIndexes, extra );
	}

	private void output( int serial, Set<Integer> bestIndexes, double extra ) {
		buffer.append( "Forest " ).append( serial ).append( '\n' );
		buffer.append( "Cut these trees:" );

		for ( int p = 0; p < ps.length; ++p ) {
			if ( !bestIndexes.contains( p ) ) {
				buffer.append( ' ' ).append( p + 1 );
			}
		}

		buffer.append( '\n' );
		buffer.append( String.format( "Extra wood: %.2f\n", extra ) );
	}

	private int sumUnused( Set<Integer> used, int[] vs ) {
		int sum = 0;

		for ( int p = 0; p < ps.length; ++p ) {
			if ( !used.contains( p ) ) {
				sum += vs[p];
			}
		}

		return sum;
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
