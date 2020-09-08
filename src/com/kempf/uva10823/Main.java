package com.kempf.uva10823;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.kempf.contest.input.InputReader;
import com.kempf.geo.Point;
import com.kempf.geo.PointFactory;
import com.kempf.geo.lines.shapes.Circle;
import com.kempf.geo.lines.shapes.ConvexPolygon;
import com.kempf.geo.lines.shapes.Polygon;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			if ( t > 0 ) {
				buffer.append( '\n' );
			}

			buffer.append( "Case " ).append( t + 1 ).append( ":\n" );
			int shapes = reader.nextInt(); 
			int queries = reader.nextInt();
			List<ShapeAndColor> scs = new ArrayList<>();

			for ( int s = 0; s < shapes; ++s ) {

				String type = reader.next();

				if ( "SQUARE".equalsIgnoreCase( type ) ) {
					Point ul = PointFactory.point( reader.nextInt(), reader.nextInt() );
					int sideLen = reader.nextInt();

					List<Point> sps = new ArrayList<>();
					sps.add( ul );
					sps.add( PointFactory.point( ul.getXi() + sideLen, ul.getYi() ) );
					sps.add( PointFactory.point( ul.getXi() + sideLen, ul.getYi() + sideLen ) );
					sps.add( PointFactory.point( ul.getXi(), ul.getYi() + sideLen ) );

					scs.add( new ShapeAndColor( new SquareWrapper( new ConvexPolygon( sps ) ),
							new RGB( reader.nextInt(), reader.nextInt(), reader.nextInt() ) ) );
				} else {
					Point center = PointFactory.point( reader.nextInt(), reader.nextInt() );
					int radius = reader.nextInt();

					scs.add( new ShapeAndColor( new CircleWrapper( new Circle( center, radius ) ),
							new RGB( reader.nextInt(), reader.nextInt(), reader.nextInt() ) ) );
				}
			}

			for ( int q = 0; q < queries; ++q ) {
				boolean onBoundary = false;
				Point p = PointFactory.point( reader.nextInt(), reader.nextInt() );
				RGB rgb = new RGB();
				int rgbCount = 0;

				for ( ShapeAndColor sc : scs ) {
					if ( sc.shape.onBoundary( p ) ) {
						onBoundary = true;
						break;
					} else if ( sc.shape.isContained( p ) ) {
						rgb.combine( sc.rgb );
						++rgbCount;
					}
				}

				if ( onBoundary ) {
					rgb = new RGB( 0, 0, 0 );
				} else if ( rgbCount == 0 ) {
					rgb = new RGB( 255, 255, 255 );
				} else {
					rgb = new RGB( rgb.r / rgbCount, rgb.g / rgbCount, rgb.b / rgbCount );
				}

				output( rgb );
			}
		}

		System.out.print( buffer );
	}

	private void output( RGB avg ) {
		buffer.append( '(' );

		buffer.append( (int) Math.round( avg.r ) ).append( ", " );
		buffer.append( (int) Math.round( avg.g ) ).append( ", " );
		buffer.append( (int) Math.round( avg.b ) ).append( ")\n" );
	}

	private static class ShapeAndColor {
		private ShapeWrapper shape;
		private RGB rgb;

		public ShapeAndColor( ShapeWrapper shape, RGB rgb ) {
			this.shape = shape;
			this.rgb = rgb;
		}

	}

	private static class SquareWrapper implements ShapeWrapper {
		private Polygon poly;

		public SquareWrapper( Polygon poly ) {
			this.poly = poly;
		}

		@Override
		public boolean isContained( Point p ) {
			return poly.contains( p, false );
		}

		@Override
		public boolean onBoundary( Point p ) {
			return poly.onBoundary( p );
		}

	}

	private static class CircleWrapper implements ShapeWrapper {
		private Circle c;

		public CircleWrapper( Circle c ) {
			this.c = c;
		}

		@Override
		public boolean isContained( Point p ) {
			return c.contains( p ) && !c.onCircumference( p );
		}

		@Override
		public boolean onBoundary( Point p ) {
			return c.onCircumference( p );
		}
	}

	private static interface ShapeWrapper {

		public boolean isContained( Point p );

		public boolean onBoundary( Point p );

	}

	private static class RGB {
		private double r;
		private double g;
		private double b;

		public RGB() {
			this( 0, 0, 0 );
		}

		public RGB( double r, double g, double b ) {
			this.r = r;
			this.g = g;
			this.b = b;
		}

		private void combine( RGB other ) {
			this.r += other.r;
			this.g += other.g;
			this.b += other.b;
		}

	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
