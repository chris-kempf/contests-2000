package com.kempf.uva10806;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
  * @since Jan 26, 2020
  * @author anacharsis
  */
public class TestGen {
	private static final char[] ALPHABET = "abcdefghijklmnopqrstuvwxyz".toCharArray();
	private static Random r = new Random( System.currentTimeMillis() );
	private static StringBuilder buffer = new StringBuilder( 128 );
	private static Set<String> usedStrings = new HashSet<>();

	private static final int CASES = 100;

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int V = nextInt( 5, 10 );
			int E = nextInt( 7, Math.max( 10, V * ( V - 1 ) / 2 ) );

			System.out.println( V );
			System.out.println( E );

			Set<Edge> es = new HashSet<>();
			for ( int e = 0; e < E; ++e ) {
				int v = nextInt( 1, V + 1 );
				int w = nextInt( 1, V + 1 );
				int cost = nextInt( 1, 1000 );

				Edge next = new Edge( v, w );
				if ( v == w || es.contains( next ) ) {
					--e;
					continue;
				}
				
				es.add( next );
				System.out.println( String.format( "%d %d %d", v, w, cost ) );
			}
		}

		System.out.println( 0 );
	}

	private static class Edge {
		private int v;
		private int w;

		public Edge( int v, int w ) {
			this.v = v;
			this.w = w;
			
			if ( v > w ) {
				this.v = w;
				this.w = v;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + v;
			result = prime * result + w;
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
			Edge other = (Edge) obj;
			if ( v != other.v )
				return false;
			if ( w != other.w )
				return false;
			return true;
		}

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

}
