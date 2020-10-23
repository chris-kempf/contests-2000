package com.kempf.uva12097;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int pies = reader.nextInt();
			int friends = reader.nextInt() + 1;
			double[] vols = new double[ pies ];

			double smallestPie = Double.MAX_VALUE;
			double largestPie = 0.0;
			for ( int p = 0; p < pies; ++p ) {
				double r = reader.nextDouble();
				vols[p] = r * r * Math.PI;
				smallestPie = Math.min( smallestPie, vols[p] );
				largestPie = Math.max( largestPie, vols[p] );
			}

			bsta( vols, smallestPie, largestPie, friends );
		}

		System.out.print( buffer );
	}

	private void bsta( double[] vols, double smallestPie, double largestPie, int friends ) {
		double left = 0.0;
		double right = largestPie;

		while ( Math.abs( left - right ) > 1e-7 ) {
			double mid = ( left + right ) / 2.0;

			int s = servings( vols, mid );

			if ( s < friends ) {
				right = mid;
			} else {
				left = mid;
			}
		}

		buffer.append( String.format( "%.4f", Math.round( left * 10000.0 ) / 10000.0 ) ).append( '\n' );
	}

	private int servings( double[] vols, double servingSize ) {
		int s = 0;

		for ( double d : vols ) {
			s += (int) ( d / servingSize );
		}

		return s;
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

	class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}
			}

			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

}
