package com.kempf.uva11068;

import java.util.Random;

/**
  * @since Apr 1, 2020
  * @author anacharis
  */
public class InGen {

	public static void main( String[] args ) {
		Random r = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < 1000; ++i ) {
			System.out.println( ( r.nextInt( 200 ) - 100 ) + " " + ( r.nextInt( 200 ) - 100 ) + " " + ( r.nextInt( 200 ) - 100 ) );
		}
	}

}
