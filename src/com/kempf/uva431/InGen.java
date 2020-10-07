package com.kempf.uva431;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );
		System.out.println();

		for ( int n = 0; n < CASES; ++n ) {
			int time = intInRange( 50, 240 );
			System.out.println( time );

			int ev = intInRange( 3, 100 );
			for ( int e = 0; e < ev; ++e ) {
				int score = intInRange( 1, 10 );
				int t = intInRange( 1, time );

				String desc = "";
				for ( int u = 0, lim = intInRange( 3, 10 ); u < lim; ++u ) {
					desc += (char) ( intInRange( 97, 122 ) );
				}

				System.out.println( score + " " + t + " " + desc );
			}

			System.out.println();
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
