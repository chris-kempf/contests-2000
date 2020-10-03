package com.kempf.uva12571;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private static final int MASK = 0x000000FF;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			int Q = reader.nextInt();
			int[] ands = new int[ 256 ];

			for ( int n = 0; n < N; ++n ) {
				ands[reader.nextInt() & MASK] = 1;
			}

			int[] ans = new int[ 230 ];
			Arrays.fill( ans, -1 );
			ans[0] = 0;

			for ( int q = 0; q < Q; ++q ) {
				buffer.append( getAns( reader.nextInt(), ands, ans ) ).append( '\n' );
			}
		}
		System.out.print( buffer );
	}

	private int getAns( int num, int[] ands, int[] ans ) {
		if ( ans[num] != -1 ) {
			return ans[num];
		}

		int best = 0;
		for ( int i = 0; i < ands.length; ++i ) {
			if ( ands[i] == 1 ) {
				best = Math.max( best, num & i );
			}
		}

		return ans[num] = best;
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
