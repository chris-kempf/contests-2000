package com.kempf.uva11068b;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int A;
		int B;
		int C;
		int D;
		int E;
		int F;
		while ( true ) {
			A = reader.nextInt();
			B = reader.nextInt();
			C = reader.nextInt();
			D = reader.nextInt();
			E = reader.nextInt();
			F = reader.nextInt();
			if ( A == 0 && B == 0 && C == 0 && D == 0 && E == 0 && F == 0 ) {
				break;
			}
			Line first = Line.fromStandardForm( A, B, C );
			Line second = Line.fromStandardForm( D, E, F );
			if ( A == 0 && B == 0 || D == 0 && E == 0 || first.vertical() && second.vertical() || first.horizontal() && second.horizontal()
					|| Math.abs( first.getSlope() - second.getSlope() ) < 1e-7 ) {
				buffer.append( "No fixed point exists.\n" );
			} else {
				Intersection i = Line.pointIntersection( first, second );
				double x = Math.round( i.getPoint().getXd() * 100 ) / 100.0;
				double y = Math.round( i.getPoint().getYd() * 100 ) / 100.0;

				if ( Double.isNaN( x ) || Double.isNaN( y ) || Double.isInfinite( x ) || Double.isInfinite( y ) ) {
					buffer.append( "No fixed point exists.\n" );
				} else {
					buffer.append( String.format( "The fixed point is at %.2f %.2f.\n", x, y ) );
				}
			}
		}
		System.out.print( buffer );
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
	 * @since Nov 5, 2016 9:41:58 PM
	 * @author anacharis
	 */
	private static class Intersection {
		private IntersectionType type;
		private Object intersection;

		public Intersection( IntersectionType type, Object intersection ) {
			this.type = type;
			this.intersection = intersection;
		}

		public Point getPoint() {
			return (Point) intersection;
		}
	}

	/**
	 * @since Jul 28, 2016 9:23:45 PM
	 * @author anacharis
	 */
	private static class BoundingBox {
		public static BoundingBox getBoundingBox( Point... points ) {
			return getBoundingBox( Arrays.asList( points ) );
		}

		public static BoundingBox getBoundingBox( List<Point> points ) {
			double leftx = points.get( 0 ).getXd();
			double rightx = points.get( 0 ).getXd();
			double highy = points.get( 0 ).getYd();
			double lowy = points.get( 0 ).getYd();
			for ( int i = 1, lim = points.size(); i < lim; ++i ) {
				double x = points.get( i ).getXd();
				if ( x < leftx ) {
					leftx = x;
				}
				if ( x > rightx ) {
					rightx = x;
				}
				double y = points.get( i ).getYd();
				if ( y > highy ) {
					highy = y;
				}
				if ( y < lowy ) {
					lowy = y;
				}
			}
			return new BoundingBox( PointFactory.point( leftx, highy ), PointFactory.point( rightx, lowy ) );
		}

		private Point ul;
		private Point lr;

		public BoundingBox( Point ul, Point lr ) {
			this.ul = ul;
			this.lr = lr;
		}

		public boolean overlaps( BoundingBox other ) {
			// If one rectangle is on left side of other
			if ( ul.getXd() > other.lr.getXd() || other.ul.getXd() > lr.getXd() ) {
				return false;
			}
			//if the sides touch
			if ( GeoUtil.effectivelyZero( ul.getXd() - other.lr.getXd() ) || GeoUtil.effectivelyZero( other.ul.getXd() - lr.getXd() ) ) {
				return false;
			}
			// If one rectangle is above other
			if ( ul.getYd() < other.lr.getYd() || other.ul.getYd() < lr.getYd() ) {
				return false;
			}
			//if the top touches a bottom
			if ( GeoUtil.effectivelyZero( ul.getYd() - other.lr.getYd() ) || GeoUtil.effectivelyZero( other.ul.getYd() - lr.getYd() ) ) {
				return false;
			}
			return true;
		}
	}

	/**
	 * @since Jul 9, 2016 1:53:27 PM
	 * @author anacharis
	 */
	private static class GeoUtil {
		public static double DEFAULT_EPS = 1e-6;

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
	 * @since Nov 6, 2016 12:59:51 AM
	 * @author anacharis
	 */
	private static class Line {
		public static Intersection pointIntersection( Line a, Line b ) {
			if ( a.vertical() && b.horizontal() ) {
				return new Intersection( IntersectionType.Point, PointFactory.point( a.getXIntercept(), b.getYIntercept() ) );
			} else if ( a.horizontal() && b.vertical() ) {
				return new Intersection( IntersectionType.Point, PointFactory.point( a.getYIntercept(), b.getXIntercept() ) );
			} else if ( a.horizontal() ) {
				return new Intersection( IntersectionType.Point,
						PointFactory.point( ( a.getYIntercept() - b.getYIntercept() ) / b.getSlope(), a.getYIntercept() ) );
			} else if ( a.vertical() ) {
				return new Intersection( IntersectionType.Point, PointFactory.point( a.getXIntercept(), b.fx( a.getXIntercept() ) ) );
			} else if ( b.horizontal() ) {
				return new Intersection( IntersectionType.Point,
						PointFactory.point( ( b.getYIntercept() - a.getYIntercept() ) / a.getSlope(), b.getYIntercept() ) );
			} else if ( b.vertical() ) {
				return new Intersection( IntersectionType.Point, PointFactory.point( b.getXIntercept(), a.fx( b.getXIntercept() ) ) );
			}
			double x = ( a.getYIntercept() - b.getYIntercept() ) / ( b.getSlope() - a.getSlope() );
			double y = a.fx( x );
			return new Intersection( IntersectionType.Point, PointFactory.point( x, y ) );
		}

		public static Line fromSegment( Segment segment ) {
			if ( segment.horizontal() ) {
				return new Line( 0, segment.getPoint1().getYd(), Double.NaN );
			} else if ( segment.vertical() ) {
				return new Line( Double.NaN, Double.NaN, segment.getPoint1().getXd() );
			} else {
				double slope = ( segment.getPoint1().getYd() - segment.getPoint2().getYd() )
						/ ( segment.getPoint1().getXd() - segment.getPoint2().getXd() );
				return fromPointSlope( segment.getPoint1(), slope );
			}
		}

		public static Line fromStandardForm( double A, double B, double C ) {
			if ( GeoUtil.effectivelyZero( B ) ) {
				return new Line( Double.NaN, Double.NaN, C / A );
			} else if ( GeoUtil.effectivelyZero( A ) ) {
				return new Line( 0, C / B, Double.NaN );
			}

			double slope = -A / B;
			double yIntercept = C / B;
			double xIntercept = -yIntercept / slope;
			return new Line( slope, yIntercept, xIntercept );
		}

		public static Line fromPointSlope( Point point, double slope ) {
			double yIntercept = -slope * point.getXd() + point.getYd();
			double xIntercept = -yIntercept / slope;
			return new Line( slope, yIntercept, xIntercept );
		}

		private double slope;
		private double yIntercept;
		private double xIntercept;

		public Line( double slope, double yIntercept, double xIntercept ) {
			this.slope = slope;
			this.yIntercept = yIntercept;
			this.xIntercept = xIntercept;
		}

		public double getSlope() {
			return slope;
		}

		public double getYIntercept() {
			return yIntercept;
		}

		public double getXIntercept() {
			return xIntercept;
		}

		public double fx( double x ) {
			return slope * x + yIntercept;
		}

		public boolean vertical() {
			return Double.isNaN( slope );
		}

		public boolean horizontal() {
			return Double.isNaN( xIntercept );
		}
	}

	/**
	  * @since Apr 23, 2017
	  * @author anacharis
	  */
	private static enum IntersectionType {
		Point, Segment, Line, None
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

		public int nextInt() {
			String next = next();
			if ( next == null ) {
				return -1;
			}
			return Integer.parseInt( next );
		}
	}

	/**
	  * @since Apr 19, 2017
	  * @author anacharis
	  */
	private static class SimplePolygon extends Polygon {
		public static SimplePolygon fromPoints( List<Point> pts ) {
			return new SimplePolygon( pts );
		}

		protected SimplePolygon( List<Point> points ) {
			super( points );
		}

		private static class PointToSegment {
			private Point point;
			private Segment segment;

			public PointToSegment( Point point, Segment segment ) {
				this.point = point;
				this.segment = segment;
			}

			public Point getPoint() {
				return point;
			}

			public Segment getSegment() {
				return segment;
			}
		}
	}

	/**
	 * @since Jul 27, 2016 8:41:33 PM
	 * @author anacharis
	 */
	private static class Segment {
		public static double getVerticalRotationAngleRadians( Segment seg ) {
			double angleToX = seg.angleWithXAxisInRadians();
			if ( angleToX < 0 ) {
				return AngleMeasure.RADS_PER_90 + angleToX + AngleMeasure.RADS_PER_180;
			} else {
				return -( ( Math.PI / 2 ) - angleToX );
			}
		}

		public static double getHorizontalRotationAngleRadians( Segment seg ) {
			double angleToX = seg.angleWithXAxisInRadians();
			if ( angleToX < 0 ) {
				return AngleMeasure.RADS_PER_360 + angleToX;
			} else {
				return angleToX;
			}
		}

		public static Segment translateRadians( Segment seg, double rads ) {
			return new Segment( PointFactory.translateRadians( seg.getPoint1(), rads ), PointFactory.translateRadians( seg.getPoint2(), rads ) );
		}

		private Point p1;
		private Point p2;
		private Line containingLine;

		public Segment( Point p1, Point p2 ) {
			assign( p1, p2 );
			initSpecials();
		}

		public double angleWithXAxisInRadians() {
			if ( vertical() ) {
				return AngleMeasure.Degrees.convert( 90 );
			}
			if ( horizontal() ) {
				return 0;
			}
			double rise = p2.getYd() - p1.getYd();
			double run = p2.getXd() - p1.getXd();
			return Math.atan( rise / run );
		}

		public Point otherPoint( Point p ) {
			if ( p1.equals( p ) ) {
				return p2;
			} else {
				return p1;
			}
		}

		public Line asLine() {
			if ( containingLine == null ) {
				containingLine = Line.fromSegment( this );
			}
			return containingLine;
		}

		public Point vector() {
			return PointFactory.getVectorAB( p1, p2 );
		}

		public boolean horizontal() {
			return GeoUtil.effectivelyZero( p1.getYd() - p2.getYd() );
		}

		public boolean vertical() {
			return GeoUtil.effectivelyZero( p1.getXd() - p2.getXd() );
		}

		public boolean onSegment( Point point ) {
			Segment sp = new Segment( p1, point );
			Segment ps = new Segment( point, p2 );
			return GeoUtil.equals( this.length(), sp.length() + ps.length() );
		}

		public Point getPoint1() {
			return p1;
		}

		public Point getPoint2() {
			return p2;
		}

		public double length() {
			return Math.sqrt( ( p1.getXd() - p2.getXd() ) * ( p1.getXd() - p2.getXd() ) + ( p1.getYd() - p2.getYd() ) * ( p1.getYd() - p2.getYd() ) );
		}

		/**
		 * This assumes that you have already called intersects() to deterrmine that there is an intersection to begin with
		 * @param other
		 * @return
		 */
		private Intersection intersectLines( Segment other ) {
			Line line = this.asLine();
			Line otherLine = other.asLine();
			if ( line.vertical() && otherLine.horizontal() ) {
				return intersectVerticalWithHorizontal( line, otherLine );
			} else if ( line.horizontal() && otherLine.vertical() ) {
				return intersectVerticalWithHorizontal( otherLine, line );
			} else if ( line.vertical() ) {
				return intersectVertical( line, otherLine );
			} else if ( otherLine.vertical() ) {
				return intersectVertical( otherLine, line );
			} else if ( GeoUtil.equals( line.getSlope(), otherLine.getSlope() ) ) {
				return overlappingSegmentIntersection( this, other );
			} else {
				return pointIntersection( line, otherLine );
			}
		}

		private Intersection intersectVerticalWithHorizontal( Line vertical, Line horizontal ) {
			return new Intersection( IntersectionType.Point, PointFactory.point( vertical.getXIntercept(), horizontal.getYIntercept() ) );
		}

		private Intersection intersectVertical( Line vertical, Line other ) {
			double x = vertical.getXIntercept();
			double y = other.fx( x );
			return new Intersection( IntersectionType.Point, PointFactory.point( x, y ) );
		}

		private Intersection overlappingSegmentIntersection( Segment sa, Segment sb ) {
			if ( sa.onSegment( sb.getPoint1() ) && sa.onSegment( sb.getPoint2() ) ) {
				return new Intersection( IntersectionType.Segment, new Segment( sb.getPoint1(), sb.getPoint2() ) );
			} else if ( sb.onSegment( sa.getPoint1() ) && sb.onSegment( sa.getPoint2() ) ) {
				return new Intersection( IntersectionType.Segment, new Segment( sa.getPoint1(), sa.getPoint2() ) );
			} else if ( sa.onSegment( sb.getPoint1() ) && sb.onSegment( sa.getPoint2() ) ) {
				return new Intersection( IntersectionType.Segment, new Segment( sb.getPoint1(), sa.getPoint2() ) );
			} else {
				return new Intersection( IntersectionType.Segment, new Segment( sa.getPoint1(), sb.getPoint2() ) );
			}
		}

		public Intersection pointIntersection( Line a, Line b ) {
			double x = ( a.getYIntercept() - b.getYIntercept() ) / ( b.getSlope() - a.getSlope() );
			double y = a.fx( x );
			return new Intersection( IntersectionType.Point, PointFactory.point( x, y ) );
		}

		private Intersection intersectVerticals( Segment other ) {
			if ( p1.getYd() < other.p1.getYd() ) {
				return intersectVerticals( this, other );
			} else {
				return intersectVerticals( other, this );
			}
		}

		private Intersection intersectVerticals( Segment lower, Segment higher ) {
			Point pBottom = null;
			Point pTop = null;
			if ( lower.p1.getYd() < higher.p1.getYd() ) {
				pBottom = higher.p1;
			} else {
				pBottom = lower.p1;
			}
			if ( higher.p2.getYd() > lower.p2.getYd() ) {
				pTop = lower.p2;
			} else {
				pTop = higher.p2;
			}
			return new Intersection( IntersectionType.Segment, new Segment( pBottom, pTop ) );
		}

		private Intersection intersectHorizontals( Segment other ) {
			if ( p1.getXd() < other.p1.getXd() ) {
				return intersectHorizontals( this, other );
			} else {
				return intersectHorizontals( other, this );
			}
		}

		private Intersection intersectHorizontals( Segment left, Segment right ) {
			Point pLeft = null;
			Point pRight = null;
			if ( left.p1.getXd() < right.p1.getXd() ) {
				pLeft = right.p1;
			} else {
				pLeft = left.p1;
			}
			if ( right.p2.getXd() > left.p2.getXd() ) {
				pRight = left.p2;
			} else {
				pRight = right.p2;
			}
			return new Intersection( IntersectionType.Segment, new Segment( pLeft, pRight ) );
		}

		/**
		 * Assumes that this is only called on segment that are horizontal or vertical
		 * @param other
		 * @return
		 */
		private boolean segmentsOverlap( Segment other ) {
			double totalLength = this.length() + other.length();
			double[] coords = new double[] { p1.getXd(), p2.getXd(), other.p1.getXd(), other.p2.getXd() };
			if ( vertical() ) {
				coords = new double[] { p1.getYd(), p2.getYd(), other.p1.getYd(), other.p2.getYd() };
			}
			Arrays.sort( coords );
			double intersectLen = coords[3] - coords[0];
			return intersectLen < totalLength || GeoUtil.effectivelyZero( totalLength - intersectLen );
		}

		private boolean bothHorizonalOrVertical( Segment other ) {
			if ( vertical() && other.vertical() && GeoUtil.effectivelyZero( p1.getXd() - other.p1.getXd() ) ) {
				return true;
			}
			if ( horizontal() && other.horizontal() && GeoUtil.effectivelyZero( p1.getYd() - other.p1.getYd() ) ) {
				return true;
			}
			return false;
		}

		private Point edgeTouched( Segment other ) {
			if ( p1.equals( other.p1 ) || p1.equals( other.p2 ) ) {
				return p1;
			} else {
				return p2;
			}
		}

		private boolean edgesTouch( Segment other ) {
			return p1.equals( other.p1 ) || p1.equals( other.p2 ) || p2.equals( other.p1 ) || p2.equals( other.p2 );
		}

		private boolean straddles( Segment other ) {
			return straddles( this, other ) && straddles( other, this );
		}

		private boolean straddles( Segment a, Segment b ) {
			Point c = a.vector();
			double ac = GeoUtil.crossProduct( PointFactory.getVectorAB( a.p1, b.p1 ), c );
			double bc = GeoUtil.crossProduct( PointFactory.getVectorAB( a.p1, b.p2 ), c );
			if ( GeoUtil.effectivelyZero( ac, 1e-9 ) || GeoUtil.effectivelyZero( bc, 1e-9 ) ) {
				return true;
			}
			return ac * bc < 0.0;
		}

		private boolean boundingBoxesOverlap( Segment other ) {
			return ( BoundingBox.getBoundingBox( p1, p2 ).overlaps( BoundingBox.getBoundingBox( other.p1, other.p2 ) ) );
		}

		/**
		 * For vertical segments, we want the lower point to be stored in p1
		 * For horizontal segments, we want the left point to be stored in p1
		 */
		private void initSpecials() {
			if ( vertical() && p1.getYd() > p2.getYd() ) {
				assign( p2, p1 );
			} else if ( horizontal() && p1.getXd() > p2.getXd() ) {
				assign( p2, p1 );
			} else if ( p1.getXd() > p2.getXd() ) {
				assign( p2, p1 );
			}
		}

		private void assign( Point p1, Point p2 ) {
			this.p1 = p1;
			this.p2 = p2;
		}
	}

	/**
	 * @since Jul 3, 2016 5:29:02 PM
	 * @author anacharis
	 */
	private static class PointFactory {
		public static Point point( double x, double y ) {
			return new DoublePoint( x, y );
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
					theta = Math.atan( yd / xd );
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
	  * @since Apr 26, 2017
	  * @author anacharis
	  */
	private static abstract class Polygon {
		protected List<Point> points = new ArrayList<Point>();

		protected Polygon( List<Point> points ) {
			this.points = new ArrayList<Point>( points );
		}

		public double area() {
			return Math.abs( signedArea() );
		}

		public double signedArea() {
			double area = 0.0;
			int j = points.size() - 1;
			for ( int i = 0, lim = points.size(); i < lim; ++i ) {
				area += ( ( points.get( j ).getXd() + points.get( i ).getXd() ) * ( points.get( j ).getYd() - points.get( i ).getYd() ) );
				j = i;
			}
			return area / 2.0;
		}

		public boolean contains( Point pt, boolean includeBoundaries, double eps ) {
			if ( !includeBoundaries && onBoundary( pt ) ) {
				return false;
			}
			return windingNumber( pt ) != 0;
		}

		/**
		 *  see http://geomalgorithms.com/a03-_inclusion.html
		 */
		private int windingNumber( Point p ) {
			int wn = 0;
			for ( int i = 0, n = points.size(); i < n; i++ ) {
				Point vi = points.get( i );
				Point vi1 = points.get( ( i + 1 ) % n );
				if ( vi.getYd() <= p.getYd() ) {
					if ( vi1.getYd() > p.getYd() ) {
						if ( isLeft( vi, vi1, p ) > 0 ) {
							++wn;
						}
					}
				} else {
					if ( vi1.getYd() <= p.getYd() ) {
						if ( isLeft( vi, vi1, p ) < 0 ) {
							--wn;
						}
					}
				}
			}
			return wn;
		}

		private double isLeft( Point A, Point B, Point C ) {
			return ( ( B.getXd() - A.getXd() ) * ( C.getYd() - A.getYd() ) - ( C.getXd() - A.getXd() ) * ( B.getYd() - A.getYd() ) );
		}

		public boolean onBoundary( Point pt ) {
			for ( int i = 0, lim = points.size(); i < lim; ++i ) {
				int i_1 = ( i + 1 ) % lim;
				if ( GeoUtil.effectivelyZero( GeoUtil.triangleArea( points.get( i ), pt, points.get( i_1 ) ) ) ) {
					return true;
				}
			}
			return false;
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
