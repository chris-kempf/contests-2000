package com.kempf.codejam2020.rd1A.A;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			String[] rx = new String[ reader.nextInt() ];

			for ( int j = 0; j < rx.length; ++j ) {
				rx[j] = reader.next().replaceAll( "*", "" );
			}

			Arrays.sort( rx );
			Set<String> rest = new HashSet<>();

			for ( int i = rx.length - 1; i >= 0; --i ) {
				boolean redundant = false;

				for ( int j = 0; j < i - 1; ++j ) {
					if ( rx[j].contains( rx[i] ) ) {
						redundant = true;
						break;
					}
				}

				if ( !redundant ) {
					rest.add( rx[i] );
				}
			}
		}
		System.out.print( buffer );
	}

	private static class Regex {
		private String[] text;

		public Regex( String r ) {
			text = r.split( "\\*+" );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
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
