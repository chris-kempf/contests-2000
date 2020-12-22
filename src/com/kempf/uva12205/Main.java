package com.kempf.uva12205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int calls = reader.nextInt();
			int intervals = reader.nextInt();

			if ( calls == 0 && intervals == 0 ) {
				break;
			}

			Call[] cs = new Call[ calls ];
			for ( int c = 0; c < cs.length; ++c ) {
				reader.nextInt();
				reader.nextInt();
				int start = reader.nextInt();
				cs[c] = new Call( start, start + reader.nextInt() );
			}

			Arrays.sort( cs );

			for ( int q = 0; q < intervals; ++q ) {
				int start = reader.nextInt();
				int end = start + reader.nextInt();
				int spies = 0;

				for ( Call c : cs ) {
					if ( c.start >= start && c.start < end || c.end > start && c.end <= end || start >= c.start && end <= c.end ) {
						++spies;
					}
				}

				buffer.append( spies ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class Call implements Comparable<Call> {
		private int start;
		private int end;

		public Call( int start, int end ) {
			this.start = start;
			this.end = end;
		}

		@Override
		public int compareTo( Call o ) {
			return start - o.start;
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
