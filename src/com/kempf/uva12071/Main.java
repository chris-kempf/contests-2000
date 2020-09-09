package com.kempf.uva12071;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private long invs;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
        int serial = 1;
        
		while ( ( N = reader.nextInt() ) != 0 ) {
			int[] forward = new int[ N ];
			int[] backward = new int[ N ];
			int idx = N - 1;

			for ( int n = 0; n < N; ++n ) {
				forward[n] = reader.nextInt();
				backward[idx--] = forward[n];
			}

			buffer.append( "Case " ).append( serial++ ).append( ": " );
			buffer.append( countInversions( forward ) + countInversions( backward )).append( '\n' );
		}

		System.out.print( buffer );
	}

	public long countInversions( int[] nums ) {
		invs = 0;
		sort( nums );
		return invs;
	}

	private int[] sort( int[] nums ) {
		if ( nums.length < 2 ) {
			return nums;
		}

		int half = nums.length / 2;
		int[] left = new int[ half ];
		int[] right = new int[ half + nums.length % 2 ];

		for ( int i = 0; i < nums.length; ++i ) {
			if ( i < half ) {
				left[i] = nums[i];
			} else {
				right[i - half] = nums[i];
			}
		}

		return merge( sort( left ), sort( right ) );
	}

	private int[] merge( int[] left, int[] right ) {
		int[] merged = new int[ left.length + right.length ];
		int leftIdx = 0;
		int rightIdx = 0;
		int limit = left.length + right.length;
		int idx = 0;

		while ( idx < limit ) {
			if ( leftIdx == left.length ) {
				merged[idx] = right[rightIdx++];
			} else if ( rightIdx == right.length ) {
				merged[idx] = left[leftIdx++];
			} else if ( left[leftIdx] <= right[rightIdx] ) {
				merged[idx] = left[leftIdx++];
			} else {
				merged[idx] = right[rightIdx++];
				invs += left.length - leftIdx;
			}

			++idx;
		}

		return merged;
	}

	static class InputReader {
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
