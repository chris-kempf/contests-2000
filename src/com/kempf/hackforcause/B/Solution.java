package com.kempf.hackforcause.B;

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
	 * Complete the 'maximumMinimum' function below.
	 *
	 * The function is expected to return an INTEGER_ARRAY.
	 * The function accepts following parameters:
	 *  1. INTEGER_ARRAY donations
	 *  2. INTEGER_ARRAY handouts
	 */

	public static List<Integer> maximumMinimum( List<Integer> d, List<Integer> h ) {
		Collections.sort( d );
		Collections.sort( h );

		return Arrays.asList( d.get( d.size() - 1 ) + h.get( h.size() - 1 ) , d.get( 0 ) + h.get( 0 ) );
	}

}

public class Solution {
	public static void main( String[] args ) throws IOException {
		BufferedReader bufferedReader = new BufferedReader( new InputStreamReader( System.in ) );
		BufferedWriter bufferedWriter = new BufferedWriter( new FileWriter( System.getenv( "OUTPUT_PATH" ) ) );

		int donationsCount = Integer.parseInt( bufferedReader.readLine().trim() );

		List<Integer> donations = IntStream.range( 0, donationsCount ).mapToObj( i -> {
			try {
				return bufferedReader.readLine().replaceAll( "\\s+$", "" );
			} catch ( IOException ex ) {
				throw new RuntimeException( ex );
			}
		} )
				.map( String::trim )
				.map( Integer::parseInt )
				.collect( toList() );

		int handoutsCount = Integer.parseInt( bufferedReader.readLine().trim() );

		List<Integer> handouts = IntStream.range( 0, handoutsCount ).mapToObj( i -> {
			try {
				return bufferedReader.readLine().replaceAll( "\\s+$", "" );
			} catch ( IOException ex ) {
				throw new RuntimeException( ex );
			}
		} )
				.map( String::trim )
				.map( Integer::parseInt )
				.collect( toList() );

		List<Integer> result = Result.maximumMinimum( donations, handouts );

		bufferedWriter.write(
				result.stream()
						.map( Object::toString )
						.collect( joining( "\n" ) )
						+ "\n" );

		bufferedReader.close();
		bufferedWriter.close();
	}
}
