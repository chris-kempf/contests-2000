package com.kempf.uva12694;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static int[] masks;

	static {
		masks = new int[ 21 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		List<Meeting> ms = new ArrayList<>();

		for ( int t = 0; t < T; ++t ) {
			ms.clear();

			while ( true ) {
				int s = reader.nextInt();
				int e = reader.nextInt();

				if ( s == 0 && e == 0 ) {
					break;
				}

				ms.add( new Meeting( s, e ) );
			}

			buffer.append( stateSearch( ms.toArray( new Meeting[ 0 ] ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int stateSearch( Meeting[] ms ) {
		Arrays.sort( ms );
		int max = 0;
		int states = masks[ms.length];

		for ( int s = 1; s < states; ++s ) {
			int cur = 0;
			int e = 0;

			for ( int i = 0; i < ms.length; ++i ) {
				if ( ( masks[i] & s ) == masks[i] ) {
					if ( ms[i].start >= e ) {
						++cur;
						e = ms[i].end;
					}
				}
			}
			
			max = Math.max( cur, max );
		}

		return max;
	}

	private static class Meeting implements Comparable<Meeting> {
		private int start;
		private int end;

		public Meeting( int start, int end ) {
			this.start = start;
			this.end = end;
		}

		@Override
		public int compareTo( Meeting o ) {
			int sdif = start - o.start;

			if ( sdif != 0 ) {
				return sdif;
			}

			return end - o.end;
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
