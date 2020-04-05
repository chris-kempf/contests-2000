package com.kempf.codejam2020.qual.E;

/**
  * @since Apr 4, 2020
  * @author anacharis
  */
public class InGen {

	public static void main( String[] args ) {
		System.out.println( 44 );

		for ( int n = 2; n <= 5; ++n ) {
			for ( int j = n; j <= n * n; ++j ) {
				System.out.println( String.format( "%d %d", n, j ) );
			}
		}
	}

}
