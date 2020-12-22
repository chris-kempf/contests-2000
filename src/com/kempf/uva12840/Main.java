package com.kempf.uva12840;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			buffer.append( "Case " ).append( t + 1 ).append( ": " );
			int N = reader.nextInt();
			int target = reader.nextInt();

			int[] d = new int[ N ];
			for ( int n = N - 1; n >= 0; --n ) {
				d[n] = reader.nextInt();
			}

			int[] C = new int[ target + 1 ];
			int[] S = new int[ target + 1 ];
			for ( int p = 1; p <= target; ++p ) {
				int min = 100_000;
				int coin = -1;

				for ( int i = 0; i < N; ++i ) {
					if ( d[i] <= p ) {
						int cur = C[p - d[i]] + 1;

						if ( cur < min ) {
							min = cur;
							coin = i;
						}
					}
				}

				C[p] = min;
				S[p] = coin;
			}

			List<Integer> arrows = getArrows( S, d, target );
			if ( arrows.isEmpty() ) {
				buffer.append( "impossible\n" );
			} else {
				Collections.sort( arrows );
				Collections.reverse( arrows );

				buffer.append( "[" ).append( arrows.size() ).append( "]" );
				for ( int ar : arrows ) {
					buffer.append( ' ' ).append( ar );
				}
				buffer.append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private List<Integer> getArrows( int[] S, int[] d, int target ) {
		List<Integer> ars = new ArrayList<>();

		while ( target > 0 ) {
			int cidx = S[target];

			if ( cidx == -1 ) {
				return Collections.emptyList();
			}

			ars.add( d[cidx] );
			target -= d[cidx];
		}

		return ars;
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
