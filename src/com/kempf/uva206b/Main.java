package com.kempf.uva206b;

import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;
import java.io.IOException;
import java.io.BufferedReader;
import java.util.Comparator;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.io.InputStream;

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

	/**
	 * @since Jul 3, 2016 5:16:53 PM
	 * @author anacharis
	 */
	public interface Point {
		public int getXi();

		public int getYi();

		public double getXd();

		public double getYd();

		public double getDistance( Point other );

		public double getManhattanDistance( Point other );

		public double getR();

		public double getTheta();

		public Point midPoint( Point other );
	}

	/**
	 * @since Jul 3, 2016 5:29:02 PM
	 * @author anacharis
	 */
	private static class PointFactory {
		public static Point origin() {
			return new IntPoint( 0, 0 );
		}

		public static Point point( int x, int y ) {
			return new IntPoint( x, y );
		}

		public static Point point( double x, double y ) {
			return new DoublePoint( x, y );
		}

		public static Point getPolarPoint( double r, double theta ) {
			return new PolarPoint( r, theta );
		}

		public static Point translateDegrees( Point pt, double degrees ) {
			return translateRadians( pt, AngleMeasure.Degrees.convert( degrees ) );
		}

		public static Point translateRadians( Point pt, double radians ) {
			return point( Math.cos( radians ) * pt.getXd() + Math.sin( radians ) * pt.getYd(),
					-Math.sin( radians ) * pt.getXd() + Math.cos( radians ) * pt.getYd() );
		}

		public static Point copy( Point progenitor ) {
			if ( progenitor instanceof IntPoint ) {
				return new IntPoint( (IntPoint) progenitor );
			} else if ( progenitor instanceof DoublePoint ) {
				return new DoublePoint( (DoublePoint) progenitor );
			} else {
				return new PolarPoint( (PolarPoint) progenitor );
			}
		}

		public static Point getVectorAB( Point A, Point B ) {
			return new DoublePoint( B.getXd() - A.getXd(), B.getYd() - A.getYd() );
		}

		private static abstract class AbstractPoint implements Point {
			protected double xd;
			protected double yd;
			protected int xi;
			protected int yi;
			protected double r = Double.NaN;
			protected double theta = Double.NaN;

			public AbstractPoint() {}

			public AbstractPoint( int x, int y ) {
				this.xi = x;
				this.yi = y;
				this.xd = x;
				this.yd = y;
			}

			public AbstractPoint( double x, double y ) {
				this.xd = x;
				this.yd = y;
				initRoundedIntCoords();
			}

			@Override
			public int getXi() {
				return xi;
			}

			@Override
			public int getYi() {
				return yi;
			}

			@Override
			public double getXd() {
				return xd;
			}

			@Override
			public double getYd() {
				return yd;
			}

			@Override
			public double getDistance( Point other ) {
				return Math.sqrt( ( xd - other.getXd() ) * ( xd - other.getXd() ) + ( yd - other.getYd() ) * ( yd - other.getYd() ) );
			}

			@Override
			public double getManhattanDistance( Point other ) {
				return Math.abs( other.getXi() - this.getXi() ) + Math.abs( other.getYi() - this.getYi() );
			}

			@Override
			public double getR() {
				if ( Double.isNaN( r ) ) {
					initPolar();
				}
				return r;
			}

			@Override
			public double getTheta() {
				if ( Double.isNaN( theta ) ) {
					initPolar();
				}
				return theta;
			}

			@Override
			public Point midPoint( Point other ) {
				return new DoublePoint( ( this.getXd() + other.getXd() ) / 2.0, ( this.getYd() + other.getYd() ) / 2.0 );
			}

			protected void initRoundedIntCoords() {
				xi = (int) Math.round( xd );
				yi = (int) Math.round( yd );
			}

			protected void initCartesian() {
				xd = r * Math.cos( theta );
				yd = r * Math.sin( theta );
				initRoundedIntCoords();
			}

			@SuppressWarnings( "incomplete-switch" )
			protected void initPolar() {
				if ( GeoUtil.effectivelyZero( xd ) && GeoUtil.effectivelyZero( yd ) ) {
					return; // r and theta are 0.0
				}
				r = Math.sqrt( xd * xd + yd * yd );
				if ( GeoUtil.effectivelyZero( xd ) ) {
					theta = Math.PI / 2.0;
					if ( yd < 0.0 ) {
						theta += Math.PI;
					}
					return;
				} else if ( GeoUtil.effectivelyZero( xd ) ) {
					if ( xd < 0.0 ) {
						theta = Math.PI;
					}
					return;
				} else {
					theta = Math.atan( (double) yd / (double) xd );
				}
				Quadrant quaddy = Quadrant.fromCoords( xd, yd );
				switch ( quaddy ) {
					case II :
					case III :
						theta += Math.PI;
						break;
					case IV :
						theta += 2 * Math.PI;
				}
			}
		}

		private static class PolarPoint extends AbstractPoint {
			public PolarPoint( PolarPoint progenitor ) {
				this( progenitor.getR(), progenitor.getTheta() );
			}

			public PolarPoint( double r, double theta ) {
				this.r = r;
				this.theta = theta;
				initCartesian();
			}

			@Override
			public int hashCode() {
				final int prime = 31;
				int result = 1;
				long temp;
				temp = Double.doubleToLongBits( r );
				result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
				temp = Double.doubleToLongBits( theta );
				result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
				return result;
			}

			@Override
			public boolean equals( Object obj ) {
				if ( this == obj )
					return true;
				if ( obj == null )
					return false;
				if ( getClass() != obj.getClass() )
					return false;
				AbstractPoint other = (AbstractPoint) obj;
				if ( Double.doubleToLongBits( r ) != Double.doubleToLongBits( other.r ) )
					return false;
				if ( Double.doubleToLongBits( theta ) != Double.doubleToLongBits( other.theta ) )
					return false;
				return true;
			}
		}

		private static class DoublePoint extends AbstractPoint {
			public DoublePoint( DoublePoint progenitor ) {
				this( progenitor.getXd(), progenitor.getYd() );
			}

			public DoublePoint( double x, double y ) {
				super( x, y );
			}

			@Override
			public int hashCode() {
				final int prime = 31;
				int result = 1;
				long temp;
				temp = Double.doubleToLongBits( xd );
				result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
				temp = Double.doubleToLongBits( yd );
				result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
				return result;
			}

			@Override
			public boolean equals( Object obj ) {
				if ( this == obj )
					return true;
				if ( obj == null )
					return false;
				if ( getClass() != obj.getClass() )
					return false;
				AbstractPoint other = (AbstractPoint) obj;
				if ( Double.doubleToLongBits( xd ) != Double.doubleToLongBits( other.xd ) )
					return false;
				if ( Double.doubleToLongBits( yd ) != Double.doubleToLongBits( other.yd ) )
					return false;
				return true;
			}
		}

		private static class IntPoint extends AbstractPoint {
			public IntPoint( IntPoint progenitor ) {
				this( progenitor.getXi(), progenitor.getYi() );
			}

			public IntPoint( int x, int y ) {
				super( x, y );
			}

			@Override
			public int hashCode() {
				final int prime = 31;
				int result = 1;
				result = prime * result + xi;
				result = prime * result + yi;
				return result;
			}

			@Override
			public boolean equals( Object obj ) {
				if ( this == obj )
					return true;
				if ( obj == null )
					return false;
				if ( getClass() != obj.getClass() )
					return false;
				AbstractPoint other = (AbstractPoint) obj;
				if ( xi != other.xi )
					return false;
				if ( yi != other.yi )
					return false;
				return true;
			}
		}
	}

	/**
	 * @since Jul 9, 2016 1:22:21 PM
	 * @author anacharis
	 */
	private static enum Quadrant {
		I, II, III, IV;

		public static Quadrant fromCoords( double x, double y ) {
			return fromCoords( x, y, GeoUtil.DEFAULT_EPS );
		}

		public static Quadrant fromCoords( double x, double y, double eps ) {
			if ( GeoUtil.effectivelyZero( x, eps ) && GeoUtil.effectivelyZero( y, eps ) ) {
				return Quadrant.I;
			}
			if ( x > 0 || GeoUtil.effectivelyZero( x, eps ) ) {
				return y > 0 || GeoUtil.effectivelyZero( y, eps ) ? Quadrant.I : Quadrant.IV;
			} else {
				return y > 0 || GeoUtil.effectivelyZero( y, eps ) ? Quadrant.II : Quadrant.III;
			}
		}
	}

	/**
	 * @since Jul 9, 2016 1:53:27 PM
	 * @author anacharis
	 */
	private static class GeoUtil {
		public static double DEFAULT_EPS = 1e-9;

		public static boolean effectivelyZero( double x, double eps ) {
			return Math.abs( x ) < eps;
		}

		public static boolean effectivelyZero( double x ) {
			return effectivelyZero( x, DEFAULT_EPS );
		}

		public static boolean equals( double a, double b ) {
			return equals( a, b, DEFAULT_EPS );
		}

		public static boolean equals( double a, double b, double eps ) {
			return Math.abs( a - b ) < eps;
		}

		public static double crossProduct( Point p1, Point p2 ) {
			return p1.getXd() * p2.getYd() - p2.getXd() * p1.getYd();
		}

		public static double triangleArea( Point a, Point b, Point c ) {
			return Math.abs( ( b.getXd() - a.getXd() ) * ( c.getYd() - a.getYd() ) - ( b.getYd() - a.getYd() ) * ( c.getXd() - a.getXd() ) ) / 2.0;
		}
	}

	/**
	  * @since May 14, 2017
	  * @author anacharis
	  */
	private static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}
			}
			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();
			if ( next == null ) {
				return Double.NEGATIVE_INFINITY;
			}
			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();
			if ( next == null ) {
				return -1;
			}
			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();
			if ( next == null ) {
				return -1;
			}
			return Integer.parseInt( next );
		}
	}

	/**
	 * @since Jul 3, 2016 6:19:54 PM
	 * @author anacharis
	 */
	private static class PointComparatorFactory {
		private static Comparator<Point> xComparator = new XCoordPointComparator();
		private static Comparator<Point> yComparator = new YCoordPointComparator();
		private static Comparator<Point> polarFromOrigin = new PolarPointComparator();
		private static Comparator<Point> polarFromOriginBreakTies = new PolarPointComparatorBreakTiesByClosest();

		public static Comparator<Point> x() {
			return xComparator;
		}

		public static Comparator<Point> y() {
			return yComparator;
		}

		public static Comparator<Point> polar() {
			return polarFromOrigin;
		}

		public static Comparator<Point> polarBreakTiesByClosenessToOrigin() {
			return polarFromOriginBreakTies;
		}

		public static Comparator<Point> polarFromVirtualOrigin( Point origin ) {
			return new PolarCoordComparatorFromPivot( origin );
		}

		private static class PolarPointComparator implements Comparator<Point> {
			@Override
			public int compare( Point o1, Point o2 ) {
				return Double.compare( o1.getTheta(), o2.getTheta() );
			}
		}

		private static class PolarPointComparatorBreakTiesByClosest implements Comparator<Point> {
			@Override
			public int compare( Point o1, Point o2 ) {
				int comp = compareDoublesWithEps( o1.getTheta(), o2.getTheta(), 1e-8 );
				if ( comp != 0 ) {
					return comp;
				}
				long d1 = getDistFromOrigin( o1.getXi(), o1.getYi() );
				long d2 = getDistFromOrigin( o2.getXi(), o2.getYi() );
				if ( d1 < d2 ) {
					return -1;
				} else if ( d1 == d2 ) {
					return 0;
				} else {
					return 1;
				}
			}

			private long getDistFromOrigin( long x, long y ) {
				return x * x + y * y;
			}

			private int compareDoublesWithEps( double d1, double d2, double eps ) {
				double dif = Math.abs( d1 - d2 );
				if ( dif < eps ) {
					return 0;
				}
				return Double.compare( d1, d2 );
			}
		}

		private static class PolarCoordComparatorFromPivot implements Comparator<Point> {
			private Point origin;

			public PolarCoordComparatorFromPivot( Point origin ) {
				this.origin = origin;
			}

			@Override
			public int compare( Point o1, Point o2 ) {
				if ( o1.getYd() == origin.getYd() && o2.getYd() == origin.getYd() ) {
					return Double.compare( o1.getXd(), o2.getXd() );
				} else if ( o1.getYd() == origin.getYd() ) {
					return 1;
				} else if ( o2.getYd() == origin.getYd() ) {
					return -1;
				}
				int comp = compareDoublesWithEps( cotan( o1 ), cotan( o2 ), 1e-8 );
				if ( comp != 0 ) {
					return comp;
				}
				return Double.compare( dist( o1 ), dist( o2 ) );
			}

			private double dist( Point p ) {
				return Math.sqrt( Math.pow( p.getXd() - origin.getXd(), 2.0 ) + Math.pow( p.getYd() - origin.getYd(), 2.0 ) );
			}

			private int compareDoublesWithEps( double d1, double d2, double eps ) {
				double dif = Math.abs( d1 - d2 );
				if ( dif < eps ) {
					return 0;
				}
				return Double.compare( d1, d2 );
			}

			private double cotan( Point o1 ) {
				return -( o1.getXd() - origin.getXd() ) / ( o1.getYd() - origin.getYd() );
			}
		}

		private static class XCoordPointComparator implements Comparator<Point> {
			@Override
			public int compare( Point o1, Point o2 ) {
				return Double.compare( o1.getXd(), o2.getXd() );
			}
		}

		private static class YCoordPointComparator implements Comparator<Point> {
			@Override
			public int compare( Point o1, Point o2 ) {
				return Double.compare( o1.getYd(), o2.getYd() );
			}
		}
	}

	/**
	  * @since May 12, 2017
	  * @author anacharis
	  */
	private static enum AngleMeasure {
		Radians {
			@Override
			public double convert( double measure ) {
				return DEGREES_PER_RAD * measure;
			}
		},
		Degrees {
			@Override
			public double convert( double measure ) {
				return RADS_PER_DEGREE * measure;
			}
		};

		public abstract double convert( double measure );

		public static final double RADS_PER_DEGREE = Math.PI / 180.0;
		public static final double DEGREES_PER_RAD = 180.0 / Math.PI;
		public static final double RADS_PER_360 = 2 * Math.PI;
		public static final double RADS_PER_180 = Math.PI;
		public static final double RADS_PER_90 = Math.PI / 2;
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}
}
