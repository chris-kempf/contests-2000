package com.kempf.uva12706;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			int P = reader.nextInt();

			int[] ns = new int[ N ];
			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
			}

			int[] ps = new int[ P ];
			for ( int p = 0; p < P; ++p ) {
				ps[p] = reader.nextInt();
			}

			PatternMatcher matcher = new PatternMatcher( ps );
			long sumSquares = 0;
			for ( long n = 0; n < N; ++n ) {
				if ( n >= P ) {
					long idx = n - P + 1;

					if ( matcher.matched() ) {
						sumSquares += idx * idx;
					}

					matcher.unmark( ns[(int) ( idx - 1 )] );
				}

				matcher.mark( ns[(int) n] );
			}

			if ( matcher.matched() ) {
				long idx = N - P + 1;
				sumSquares += idx * idx;
			}

			buffer.append( sumSquares ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class PatternMatcher {
		private int L;
		private int matches;
		private Map<Integer, Integer> numToIdx = new HashMap<>();
		private int[] counts;

		public PatternMatcher( int[] ps ) {
			init( ps );
		}

		public void mark( int p ) {
			Integer idx = numToIdx.get( p );
			if ( idx == null ) {
				idx = L - 1;
			}

			boolean stateChange = counts[idx] == 0;

			--counts[idx];
			updateMatches( stateChange, idx );
		}

		public void unmark( int p ) {
			Integer idx = numToIdx.get( p );
			if ( idx == null ) {
				idx = L - 1;
			}

			boolean stateChange = counts[idx] == 0;

			++counts[idx];
			updateMatches( stateChange, idx );
		}

		public boolean matched() {
			return L == matches;
		}

		private void updateMatches( boolean stateChange, int idx ) {
			if ( counts[idx] == 0 ) {
				++matches;
			}

			if ( stateChange ) {
				--matches;
			}
		}

		private void init( int[] ps ) {
			Set<Integer> uniques = new HashSet<>();
			for ( int p : ps ) {
				uniques.add( p );
			}

			L = uniques.size() + 1;
			matches = 1;
			int idx = 0;
			counts = new int[ L ];

			for ( int p : ps ) {
				Integer loc = numToIdx.get( p );

				if ( loc == null ) {
					loc = idx++;
					numToIdx.put( p, loc );
				}

				++counts[loc];
			}
		}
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
