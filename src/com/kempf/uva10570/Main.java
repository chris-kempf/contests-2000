package com.kempf.uva10570;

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

		while ( ( N = reader.nextInt() ) != 0 ) {
			int[] seating = new int[ N ];
			int[] locs = new int[ N ];

			for ( int n = 0; n < N; ++n ) {
				int next = reader.nextInt() - 1;
				seating[n] = next;
				locs[next] = n;
			}

			int min = N;
			for ( int i = 0; i < N; ++i ) {
				min = Math.min( order( i, seating, locs, true ), min );
				min = Math.min( order( i, seating, locs, false ), min );
			}

			buffer.append( min ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int order( int one, int[] seatingOrig, int[] locsOrig, boolean left ) {
		int N = locsOrig.length;
		int[] seating = new int[ N ];
		System.arraycopy( seatingOrig, 0, seating, 0, N );
		int[] locs = new int[ N ];
		System.arraycopy( locsOrig, 0, locs, 0, N );
		int flips = 0;
		int nextToPlace = 0;
		int idx = one;

		while ( nextToPlace < seatingOrig.length ) {
			if ( seating[idx] != nextToPlace ) {
				++flips;
				int swapLoc = locs[nextToPlace];
				int toBeSwapped = seating[idx];
				seating[idx] = nextToPlace;
				seating[swapLoc] = toBeSwapped;
				
				locs[toBeSwapped] = swapLoc;
				locs[nextToPlace] = idx;
			}

			if ( left ) {
				--idx;

				if ( idx < 0 ) {
					idx = N - 1;
				}
			} else {
				++idx;
				idx %= N;
			}

			++nextToPlace;
		}

		return flips;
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
