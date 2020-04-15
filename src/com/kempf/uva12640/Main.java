package com.kempf.uva12640;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String N = reader.readln();

			if ( N == null || "x".equals( N ) ) {
				break;
			}

			int[] ns = Arrays.stream( N.split( "\\s+" ) ).mapToInt( n -> Integer.parseInt( n ) ).toArray();
			int best = ns[0];
			int[] dp = new int[ ns.length ];
			dp[0] = ns[0];
			
			for ( int i = 1; i < dp.length; ++i ) {
				dp[i] = Math.max( dp[i - 1], 0 ) + ns[i];
				best = Math.max( best, dp[i] );
			}

			buffer.append( best < 0 ? 0 : best ).append( '\n' );
		}

		System.out.print( buffer );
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
