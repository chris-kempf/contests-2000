package com.kempf.uva675b;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private ConvexHull huller = new StackBasedConvexHull();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String point = null;
		List<Point> points = new ArrayList<>();
		boolean didOne = false;
		boolean done = false;
		while ( !done ) {
			point = reader.readln();
			if ( point == null || "done".equals( point ) ) {
				point = "";
				done = true;
			}
			point = point.trim();
			if ( point.isEmpty() ) {
				if ( didOne ) {
					buffer.append( '\n' );
				}
				findHull( points );
				didOne = true;
				points.clear();
			} else {
				String[] xy = point.split( "," );
				points.add( PointFactory.point( Integer.parseInt( xy[0].trim() ), Integer.parseInt( xy[1].trim() ) ) );
			}
		}
		System.out.print( buffer );
	}

	private void findHull( List<Point> ps ) {
		ConvexPolygon hull = huller.getHull( ps );
		List<Point> hullPs = hull.getPoints();
		int i = findStartingIndex( ps, hullPs );
		int pts = hullPs.size();
		int printed = 0;
		while ( printed <= pts ) {
			Point next = hullPs.get( i );
			++i;
			i %= pts;
			++printed;
			buffer.append( next.getXi() ).append( ", " ).append( next.getYi() ).append( '\n' );
		}
	}

	private int findStartingIndex( List<Point> allPs, List<Point> hullPs ) {
		Set<Point> hullSet = new HashSet<>( hullPs );
		for ( int i = 0, lim = allPs.size(); i < lim; ++i ) {
			if ( hullSet.contains( allPs.get( i ) ) ) {
				Point start = allPs.get( i );
				for ( int j = 0, hlim = hullPs.size(); j < hlim; ++j ) {
					if ( start.equals( hullPs.get( j ) ) ) {
						return j;
					}
				}
			}
		}
		return 0;
	}

	/**
	  * @since Apr 12, 2017
	  * @author anacharis
	  */
	private static class ConvexPolygon extends Polygon {
		private Orientation orientation;

		public ConvexPolygon( List<Point> points ) {
			this( points, Orientation.CounterClockwise );
		}

		public ConvexPolygon( List<Point> points, Orientation orientation ) {
			super( points );
			this.orientation = orientation;
		}

		public void addBoundaryPoints( Collection<Point> possibleBoundaryPoints ) {
			Set<Point> hull = PointCollection.fromCollection( points ).toSet();
			for ( Point point : possibleBoundaryPoints ) {
				if ( !hull.contains( point ) ) {
					if ( onBoundary( point ) ) {
						this.points.add( point );
					}
				}
			}
		}

		public void reorient() {
			points = PointCollection.fromCollection( points ).getPoints( orientation );
		}

		public List<Point> reorient( Orientation orientation ) {
			return PointCollection.fromCollection( points ).getPoints( orientation );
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
	 * @since Jul 4, 2016 11:18:03 AM
	 * @author anacharis
	 */
	private static class PointCollection {
		public static PointCollection fromCollection( Collection<Point> pts ) {
			return new PointCollection( new ArrayList<Point>( pts ) );
		}

		public static PointCollection fromPoints( Point... pts ) {
			return new PointCollection( new ArrayList<Point>( Arrays.asList( pts ) ) );
		}

		private List<Point> points;

		private PointCollection( List<Point> points ) {
			this.points = points;
		}

		public List<Point> getPoints() {
			return points;
		}

		public Set<Point> toSet() {
			return new HashSet<Point>( points );
		}

		public List<Point> translateDegrees( double degrees ) {
			return translateRadians( degrees * AngleMeasure.RADS_PER_DEGREE );
		}

		public List<Point> translateRadians( double rads ) {
			return points.stream()
					.map( pt -> PointFactory.translateRadians( pt, rads ) )
					.collect( Collectors.toList() );
		}

		public List<Point> getPoints( Orientation orientation ) {
			List<Point> counterClockwise = sortCounterClockwise();
			if ( orientation == Orientation.Clockwise ) {
				Collections.reverse( counterClockwise );
			}
			return counterClockwise;
		}

		private List<Point> sortCounterClockwise() {
			List<Point> copy = new ArrayList<Point>( points );
			if ( points.size() < 2 ) {
				return copy;
			}
			Point pivot = getLowestRightPoint();
			copy.remove( pivot );
			Collections.sort( copy, PointComparatorFactory.polarFromVirtualOrigin( pivot ) );
			copy.add( 0, pivot );
			return copy;
		}

		public Point getLowestRightPoint() {
			if ( points.isEmpty() ) {
				return null;
			}
			Point lowestRight = points.get( 0 );
			for ( int i = 1, lim = points.size(); i < lim; ++i ) {
				Point pt = points.get( i );
				if ( pt.getYd() < lowestRight.getYd() ) {
					lowestRight = pt;
				} else if ( GeoUtil.effectivelyZero( Math.abs( pt.getYd() - lowestRight.getYd() ) ) && pt.getXd() > lowestRight.getXd() ) {
					lowestRight = pt;
				}
			}
			return lowestRight;
		}

		public Point getLowestLeftPoint() {
			if ( points.isEmpty() ) {
				return null;
			}
			Point lowestLeft = points.get( 0 );
			for ( int i = 1, lim = points.size(); i < lim; ++i ) {
				Point pt = points.get( i );
				if ( pt.getXd() < lowestLeft.getXd() ) {
					lowestLeft = pt;
				} else if ( GeoUtil.effectivelyZero( Math.abs( pt.getXd() - lowestLeft.getXd() ) ) && pt.getYd() < lowestLeft.getYd() ) {
					lowestLeft = pt;
				}
			}
			return lowestLeft;
		}

		public void counterClockwiseInPlace() {
			Point lowestRight = getLowestRightPoint();
			if ( lowestRight != null ) {
				points.remove( lowestRight );
				Collections.sort( points, PointComparatorFactory.polarFromVirtualOrigin( lowestRight ) );
				points.add( 0, lowestRight );
			}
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

		public double area() {
			return ( lr.getXd() - ul.getXd() ) * ( ul.getYd() - lr.getYd() );
		}

		public SimplePolygon toPolygon() {
			return SimplePolygon.fromPoints(
					Arrays.asList( ul, PointFactory.point( ul.getXd(), lr.getYd() ), lr, PointFactory.point( lr.getXd(), ul.getYd() ) ) );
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

		public IntersectionType getType() {
			return type;
		}

		public Point getPoint() {
			return (Point) intersection;
		}

		public Segment getSegment() {
			return (Segment) intersection;
		}

		public Line getLine() {
			return (Line) intersection;
		}
	}

	/**
	 * @since Sep 25, 2016 8:54:52 PM
	 * @author anacharis
	 */
	private static class StackBasedConvexHull implements ConvexHull {
		public ConvexPolygon getHull( Collection<Point> points ) {
			PointCollection ptCollection = PointCollection.fromCollection( points );
			List<Point> pointList = ptCollection.getPoints( Orientation.CounterClockwise );
			if ( points.size() < 3 ) {
				return new ConvexPolygon( new ArrayList<Point>( pointList ), Orientation.CounterClockwise );
			}
			Stack<Point> convexHull = new Stack<Point>();
			convexHull.push( pointList.get( 0 ) );
			convexHull.push( pointList.get( 1 ) );
			for ( int idx = 2, lim = pointList.size(); idx <= lim; ++idx ) {
				Point top = convexHull.pop();
				while ( convexHull.size() > 0 && counterClockwiseTurn( convexHull.peek(), top, pointList.get( idx % lim ) ) <= 0 ) {
					top = convexHull.pop();
				}
				convexHull.push( top );
				convexHull.push( pointList.get( idx % lim ) );
			}
			return buildPolygon( convexHull );
		}

		private ConvexPolygon buildPolygon( Collection<Point> hull ) {
			PointCollection ptCollection = PointCollection.fromCollection( new HashSet<Point>( hull ) );
			return new ConvexPolygon( ptCollection.getPoints( Orientation.CounterClockwise ), Orientation.CounterClockwise );
		}

		private int counterClockwiseTurn( Point a, Point b, Point c ) {
			double area = ( b.getXd() - a.getXd() ) * ( c.getYd() - a.getYd() ) - ( b.getYd() - a.getYd() ) * ( c.getXd() - a.getXd() );
			if ( GeoUtil.effectivelyZero( area ) ) {
				return 0;
			} else if ( area > 0 ) {
				return 1;
			} else {
				return -1;
			}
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
	  * @since May 31, 2017
	  * @author anacharis
	  */
	public interface ConvexHull {
		public ConvexPolygon getHull( Collection<Point> points );
	}

	/**
	  * @since Apr 23, 2017
	  * @author anacharis
	  */
	private static enum IntersectionType {
		Point, Segment, Line, None
	}

	/**
	 * @since Nov 6, 2016 12:59:51 AM
	 * @author anacharis
	 */
	private static class Line {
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

		public static Line fromPoints( Point p1, Point p2 ) {
			return fromSegment( new Segment( p1, p2 ) );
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

		public boolean onLine( Point point ) {
			return GeoUtil.equals( fx( point.getXd() ), point.getYd() );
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

		/**
		 * TODO - I don't think this one works properly - look into what I am trying to do here
		 *
		 */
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
	  * @since Apr 19, 2017
	  * @author anacharis
	  */
	private static class SimplePolygon extends Polygon {
		/**
		 * Segments must form simple ( non-self-intersecting ) polygon 
		 * @param segs
		 * @return
		 */
		public static SimplePolygon fromSegments( List<Segment> segs ) {
			Map<Point, List<Segment>> pointToSeg = segs
					.stream()
					.map( s -> new PointToSegment[] { new PointToSegment( s.getPoint1(), s ), new PointToSegment( s.getPoint2(), s ) } )
					.flatMap( Arrays::stream )
					.collect( Collectors.groupingBy( PointToSegment::getPoint,
							Collectors.mapping( PointToSegment::getSegment, Collectors.toList() ) ) );
			List<Point> points = new ArrayList<Point>();
			Segment seg = segs.get( 0 );
			Point pt = seg.getPoint1();
			do {
				points.add( pt );
				Point next = seg.otherPoint( pt );
				pointToSeg.get( pt ).remove( seg );
				pointToSeg.get( next ).remove( seg );
				pt = next;
				seg = pointToSeg.get( pt ).stream().findFirst().orElse( null );
			} while ( seg != null );
			return new SimplePolygon( points );
		}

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
	  * @since Apr 26, 2017
	  * @author anacharis
	  */
	private static enum Orientation {
		Clockwise, CounterClockwise
	}

	/**
	 * @since Jul 27, 2016 8:41:33 PM
	 * @author anacharis
	 */
	private static class Segment {
		public static Segment translateVertical( Segment seg ) {
			return Segment.translateRadians( seg, getVerticalRotationAngleRadians( seg ) );
		}

		public static double getVerticalRotationAngleRadians( Segment seg ) {
			double angleToX = seg.angleWithXAxisInRadians();
			if ( angleToX < 0 ) {
				return AngleMeasure.RADS_PER_90 + angleToX + AngleMeasure.RADS_PER_180;
			} else {
				return -( ( Math.PI / 2 ) - angleToX );
			}
		}

		public static Segment translateHorizontal( Segment seg ) {
			return Segment.translateRadians( seg, getHorizontalRotationAngleRadians( seg ) );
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

		public boolean parallel( Segment other ) {
			if ( this.vertical() && other.vertical() ) {
				return true;
			} else if ( this.vertical() && !other.vertical() || !this.vertical() && other.vertical() ) {
				return false;
			} else {
				double m1 = this.asLine().getSlope();
				double m2 = other.asLine().getSlope();
				return GeoUtil.effectivelyZero( m1 - m2 );
			}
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

		public boolean intersects( Segment other ) {
			if ( bothHorizonalOrVertical( other ) ) {
				return segmentsOverlap( other );
			} else {
				return edgesTouch( other ) || boundingBoxesOverlap( other ) && straddles( other );
			}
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

		private Intersection pointIntersection( Line a, Line b ) {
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
		public static Point origin() {
			return new IntPoint( 0, 0 );
		}

		public static Point point( int x, int y ) {
			return new IntPoint( x, y );
		}

		public static Point point( double x, double y ) {
			return new DoublePoint( x, y );
		}

		public static Point translateRadians( Point pt, double radians ) {
			return point( Math.cos( radians ) * pt.getXd() + Math.sin( radians ) * pt.getYd(),
					-Math.sin( radians ) * pt.getXd() + Math.cos( radians ) * pt.getYd() );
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
	  * @since Apr 26, 2017
	  * @author anacharis
	  */
	private static abstract class Polygon {
		protected List<Point> points = new ArrayList<Point>();

		protected Polygon( List<Point> points ) {
			this.points = new ArrayList<Point>( points );
		}

		public List<Point> getPoints() {
			return points;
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
