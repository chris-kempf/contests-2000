package com.kempf.uva13095;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			int[][] cts = new int[ 10 ][ N + 2 ];

			for ( int n = 1; n <= N + 1; ++n ) {
				int next = -1;

				if ( n != N + 1 ) {
					next = reader.nextInt();
				}

				for ( int k = 0; k < 10; ++k ) {
					if ( k == next ) {
						cts[k][n] = n > 0 ? cts[k][n - 1] + 1 : 1;
					} else {
						cts[k][n] = n > 0 ? cts[k][n - 1] : 0;
					}
				}
			}

			int Q = reader.nextInt();
			for ( int q = 0; q < Q; ++q ) {
				int left = reader.nextInt() - 1;
				int right = reader.nextInt();
				int uns = 0;

				for ( int k = 0; k < 10; ++k ) {
					if ( cts[k][right] - cts[k][left] > 0 ) {
						++uns;
					}
				}

				buffer.append( uns ).append( '\n' );
			}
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
