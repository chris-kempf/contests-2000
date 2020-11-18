package com.kempf.uva519;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
  * @since Jan 26, 2020
  * @author anacharsis
  */
public class TestGen {
	private static final char[] ALPHABET = "abcdefghijklmnopqrstuvwxyz".toCharArray();
	private static final char[] PS = "FFFFFFIIIIOOOO".toCharArray();

	private static Random r = new Random( System.currentTimeMillis() );
	private static StringBuilder buffer = new StringBuilder( 128 );
	private static Set<String> usedStrings = new HashSet<>();

	public static void main( String[] args ) {
		for ( int i = 0; i < 100; ++i ) {
			int r = nextInt( 1, 6 );
			int c = nextInt( 1, 6 );
			System.out.println( r + " " + c );

			for ( int j = 0; j < r * c - 4; ++j ) {
				System.out.println( nextPiece() );
			}
		}
	}

	private static String nextPiece() {
		String p = "";

		for ( int i = 0; i < 4; ++i ) {
			p += PS[r.nextInt( PS.length )];
		}

		return p;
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
