package com.kempf.uva206;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
  * @since Jan 26, 2020
  * @author anacharis
  */
public class TestGen {
	private static final int CASES = 1000;
	private static final char[] ALPHABET = " abcdefghijk lmnopqrst uvwxyz".toCharArray();

	private static Random r = new Random( System.currentTimeMillis() );
	private static StringBuilder buffer = new StringBuilder( 128 );
	private static Set<String> usedStrings = new HashSet<>();
	private static Set<Point> usedPoints = new HashSet<>();

	public static void main( String[] args ) {
		StringBuilder inputs = new StringBuilder( 8192 );
		
		for ( int c = 0; c < CASES; ++c ) {
			inputs.append( nextUniqueString( 5, 15 ) ).append( c + 1 ).append( '\n' );

			int routes = nextInt( 1, 10 );
			int custs = routes * nextInt( 5, 10 ) + r.nextInt( 37 );

			inputs.append( routes ).append( ' ' ).append( custs ).append( '\n' );

			for ( int i = 0; i < custs; ++i ) {
				Point p = nextUniquePoint( -1000, 1000 );

				inputs.append( nextUniqueString( 10, 25 ) ).append( '\n' );
				inputs.append( p.x ).append( ' ' ).append( p.y ).append( '\n' );
			}
		}

		System.out.print( inputs );
	}

	private static Point nextUniquePoint( int min, int max ) {
		while ( true ) {
			Point next = nextPoint( min, max );

			if ( !usedPoints.contains( next ) ) {
				usedPoints.add( next );
				return next;
			}
		}
	}

	private static Point nextPoint( int min, int max ) {
		return new Point( nextInt( min, max ), nextInt( min, max ) );
	}

	private static String nextUniqueString( int minC, int maxC ) {
		while ( true ) {
			String candidate = nextString( minC, maxC );

			if ( !usedStrings.contains( candidate ) ) {
				usedStrings.add( candidate );
				return candidate;
			}
		}
	}

	private static String nextString( int minC, int maxC ) {
		buffer.setLength( 0 );
		int cs = nextInt( minC, maxC );

		for ( int c = 0; c < cs; ++c ) {
			buffer.append( ALPHABET[r.nextInt( ALPHABET.length )] );
		}

		return buffer.toString();
	}

	private static int nextInt( int min, int max ) {
		return r.nextInt( max - min ) + min;
	}

	private static class Point {
		private int x, y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + x;
			result = prime * result + y;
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
			Point other = (Point) obj;
			if ( x != other.x )
				return false;
			if ( y != other.y )
				return false;
			return true;
		}

	}

}
