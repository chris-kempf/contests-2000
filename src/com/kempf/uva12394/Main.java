package com.kempf.uva12394;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int N = reader.nextInt();
			int K = reader.nextInt();

			if ( N == 0 && K == 0 ) {
				break;
			}

			Paper[] ps = new Paper[ K ];
			for ( int k = 0; k < K; ++k ) {
				String org = reader.next();
				int[] rs = new int[ N ];

				for ( int n = 0; n < N; ++n ) {
					rs[n] = reader.nextInt();
				}

				ps[k] = new Paper( org, rs );
			}

			Set<Integer> reviewed = new HashSet<>();
			for ( int p = 0; p < ps.length; ++p ) {
				Paper reviewer = ps[p];
				reviewed.clear();

				for ( int pid = 0; pid < N; ++pid ) {
					Paper underReview = ps[reviewer.papers[pid] - 1];

					if ( underReview.org.equals( reviewer.org ) ) {
						underReview.invalid = true;
						continue;
					}

					if ( reviewed.contains( reviewer.papers[pid] ) ) {
						underReview.invalid = true;
						continue;
					}

					++underReview.reviews;
					reviewed.add( reviewer.papers[pid] );
				}
			}

			long val = Arrays.stream( ps ).filter( p -> p.failed( N ) ).count();
			if ( val == 0 ) {
				buffer.append( "NO PROBLEMS FOUND\n" );
			} else if ( val == 1 ) {
				buffer.append( "1 PROBLEM FOUND\n" );
			} else {
				buffer.append( val ).append( " PROBLEMS FOUND\n" );
			}
		}

		System.out.print( buffer );
	}

	private static class Paper {
		private String org;
		private int[] papers;
		private int reviews;
		private boolean invalid;

		public Paper( String org, int[] papers ) {
			this.org = org;
			this.papers = papers;
		}

		public boolean failed( int req ) {
			if ( invalid ) {
				return true;
			}

			return reviews != req;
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
