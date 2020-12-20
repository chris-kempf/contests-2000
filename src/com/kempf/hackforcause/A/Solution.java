package com.kempf.hackforcause.A;

import static java.util.stream.Collectors.toList;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

class Result {

	/*
	 * Complete the 'numberOfWays' function below.
	 *
	 * The function is expected to return a LONG_INTEGER.
	 * The function accepts following parameters:
	 *  1. INTEGER_ARRAY donationsA
	 *  2. INTEGER_ARRAY donationsB
	 *  3. INTEGER_ARRAY donationsC
	 *  4. INTEGER_ARRAY donationsD
	 *  5. INTEGER k
	 */

	public static long numberOfWays( List<Integer> a, List<Integer> b, List<Integer> c, List<Integer> d, int k ) {
		long pos = 0;
		Collections.sort( a );
		Collections.sort( b );
		Collections.sort( c );
		Collections.sort( d );
		long bsz = b.size();
		long csz = c.size();
		long dsz = d.size();

		for ( int i = 0, lim = a.size(); i < lim; ++i ) {
			long adon = a.get( i );

			if ( adon >= k ) {
				pos += bsz * csz * dsz;
				continue;
			}

			for ( int j = 0, jlim = b.size(); j < jlim; ++j ) {
				long bdon = adon + b.get( j );

				if ( bdon >= k ) {
					pos += csz * dsz;
					continue;
				}

				for ( int m = 0, mlim = c.size(); m < mlim; ++m ) {
					long cdon  = bdon + c.get( m );

					if ( cdon >= k ) {
						pos += dsz;
						continue;
					}

					int loc = Collections.binarySearch( d, (int) ( k - cdon ) );
					if ( loc < 0 ) {
						loc = -( loc + 1 );
					}

					pos += dsz - loc;
				}
			}
		}

		return pos;
	}

}

public class Solution {
	public static void main( String[] args ) throws IOException {
		BufferedReader bufferedReader = new BufferedReader( new InputStreamReader( System.in ) );
		 
		int donationsACount = Integer.parseInt( bufferedReader.readLine().trim() );

		List<Integer> donationsA = IntStream.range( 0, donationsACount ).mapToObj( i -> {
			try {
				return bufferedReader.readLine().replaceAll( "\\s+$", "" );
			} catch ( IOException ex ) {
				throw new RuntimeException( ex );
			}
		} )
				.map( String::trim )
				.map( Integer::parseInt )
				.collect( toList() );

		int donationsBCount = Integer.parseInt( bufferedReader.readLine().trim() );

		List<Integer> donationsB = IntStream.range( 0, donationsBCount ).mapToObj( i -> {
			try {
				return bufferedReader.readLine().replaceAll( "\\s+$", "" );
			} catch ( IOException ex ) {
				throw new RuntimeException( ex );
			}
		} )
				.map( String::trim )
				.map( Integer::parseInt )
				.collect( toList() );

		int donationsCCount = Integer.parseInt( bufferedReader.readLine().trim() );

		List<Integer> donationsC = IntStream.range( 0, donationsCCount ).mapToObj( i -> {
			try {
				return bufferedReader.readLine().replaceAll( "\\s+$", "" );
			} catch ( IOException ex ) {
				throw new RuntimeException( ex );
			}
		} )
				.map( String::trim )
				.map( Integer::parseInt )
				.collect( toList() );

		int donationsDCount = Integer.parseInt( bufferedReader.readLine().trim() );

		List<Integer> donationsD = IntStream.range( 0, donationsDCount ).mapToObj( i -> {
			try {
				return bufferedReader.readLine().replaceAll( "\\s+$", "" );
			} catch ( IOException ex ) {
				throw new RuntimeException( ex );
			}
		} )
				.map( String::trim )
				.map( Integer::parseInt )
				.collect( toList() );

		int k = Integer.parseInt( bufferedReader.readLine().trim() );

		long result = Result.numberOfWays( donationsA, donationsB, donationsC, donationsD, k );

		System.out.print( result );
	}
}
