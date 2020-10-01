package com.kempf.uva12604;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			char[] alpha = reader.readln().trim().toCharArray();
			int A = alpha.length;
			int[] charToIdx = new int[ 128 ];
			for ( int i = 0; i < A; ++i ) {
				charToIdx[alpha[i]] = i;
			}

			String word = reader.readln();
			int W = word.length();
			String cipher = reader.readln();
			int C = cipher.length();

			List<Integer> shifts = new ArrayList<>();

			for ( int i = 0; i < A; ++i ) {
				int matchIdx = 0;
				int matches = 0;

				for ( int j = 0; j < C; ++j ) {
					char next = alpha[( charToIdx[cipher.charAt( j )] + i ) % A];

					if ( next == word.charAt( matchIdx ) ) {
						++matchIdx;
					} else {
						matchIdx = 0;
						if ( next == word.charAt( matchIdx ) ) {
							++matchIdx;
						}
					}

					if ( matchIdx == W ) {
						++matches;
						matchIdx = 0;
					}
				}

				if ( matches == 1 ) {
					shifts.add( i );
				}
			}

			if ( shifts.isEmpty() ) {
				buffer.append( "no solution\n" );
			} else if ( shifts.size() == 1 ) {
				buffer.append( String.format( "unique: %d", shifts.get( 0 ) ) ).append( '\n' );
			} else {
				buffer.append( "ambiguous:" );
				appendList( shifts );
				buffer.append( '\n' );
			}

		}
		System.out.print( buffer );
	}

	private void appendList( List<Integer> shifts ) {
		for ( int i : shifts ) {
			buffer.append( ' ' ).append( i );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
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
