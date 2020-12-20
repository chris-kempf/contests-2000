package com.kempf.hackforcause.C;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

	/*
	 * Complete the 'frequencyQueries' function below.
	 *
	 * The function is expected to return an INTEGER_ARRAY.
	 * The function accepts following parameters:
	 *  1. INTEGER_ARRAY arr
	 *  2. INTEGER k
	 *  3. 2D_INTEGER_ARRAY queries
	 */

	public static List<Integer> frequencyQueries( List<Integer> arr, int k, List<List<Integer>> qs ) {
		List<Integer> ans = new ArrayList<>();

		int sz = arr.size();
		int[][] occs = new int[ 1001 ][ arr.size() + 1 ];
		for ( int i = 0; i < sz + 1; ++i ) {
			int n = -1;

			if ( i < sz ) {
				n = arr.get( i );
			}

			if ( i == 0 ) {
				occs[n][0] = 1;
			} else {
				for ( int j = 0; j < 1001; ++j ) {
					occs[j][i] = occs[j][i - 1];

					if ( j == n && j < sz ) {
						++occs[j][i];
					}
				}
			}
		}

		for ( int q = 0, lim = qs.size(); q < lim; ++q ) {
			List<Integer> ql = qs.get( q );
			int left = ql.get( 0 );
			int right = ql.get( 1 );
			int v = ql.get( 2 );

			int lidx = left % sz;
			int ridx = right % sz;
			int cur = occs[v][sz] - occs[v][lidx] + occs[v][ridx];

			ans.add( cur );

			if ( right - left > 2 * sz ) {

			}
		}

		return ans;
	}

}

public class Solution {
	public static void main( String[] args ) throws IOException {
		BufferedReader bufferedReader = new BufferedReader( new InputStreamReader( System.in ) );
		BufferedWriter bufferedWriter = new BufferedWriter( new FileWriter( System.getenv( "OUTPUT_PATH" ) ) );

		int arrCount = Integer.parseInt( bufferedReader.readLine().trim() );

		List<Integer> arr = IntStream.range( 0, arrCount ).mapToObj( i -> {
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

		int queriesRows = Integer.parseInt( bufferedReader.readLine().trim() );
		int queriesColumns = Integer.parseInt( bufferedReader.readLine().trim() );

		List<List<Integer>> queries = new ArrayList<>();

		IntStream.range( 0, queriesRows ).forEach( i -> {
			try {
				queries.add(
						Stream.of( bufferedReader.readLine().replaceAll( "\\s+$", "" ).split( " " ) )
								.map( Integer::parseInt )
								.collect( toList() ) );
			} catch ( IOException ex ) {
				throw new RuntimeException( ex );
			}
		} );

		List<Integer> result = Result.frequencyQueries( arr, k, queries );

		bufferedWriter.write(
				result.stream()
						.map( Object::toString )
						.collect( joining( "\n" ) )
						+ "\n" );

		bufferedReader.close();
		bufferedWriter.close();
	}
}
