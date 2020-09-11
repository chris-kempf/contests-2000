package com.kempf.uva13135;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Map<Integer, Integer> triIdx = triToIdx();
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			Integer ans = triIdx.get( reader.nextInt() );
			if ( ans == null ) {
				buffer.append( "No solution\n" );
			} else {
				buffer.append( ans ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private Map<Integer, Integer> triToIdx() {
		Map<Integer, Integer> itri = new HashMap<>();
		int tri = 3;
		int addend = 3;
		int idx = 1;
		itri.put( tri, idx );

		while ( tri <= 50_000_000 ) {
			tri += addend;
			itri.put( tri, ++idx );

			++addend;
		}

		return itri;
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
