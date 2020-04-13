package com.kempf.uva10719;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int k = reader.nextInt();

			if ( k == -1 ) {
				break;
			}

			String[] cs = reader.readln().trim().split( "\\s+" );
			long[] cos = new long[ cs.length ];
			for ( int i = 0; i < cos.length; ++i ) {
				cos[i] = Long.parseLong( cs[i] );
			}

			new Polynomial( cos ).divide( k ).output( buffer );
		}

		System.out.print( buffer );
	}

	private static class Polynomial {
		private long[] cos;
		private long rem;

		public Polynomial( long[] cos ) {
			this( cos, 0 );
		}

		public Polynomial( long[] cos, long rem ) {
			this.cos = cos;
			this.rem = rem;
		}

		public Polynomial divide( long k ) {
			long[] div = new long[ cos.length - 1 ];

			for ( int i = 0; i < div.length; ++i ) {
				long mult = cos[i];
				div[i] = mult;

				cos[i + 1] += ( k * mult );
			}

			return new Polynomial( div, cos[cos.length - 1] );
		}

		public void output( StringBuilder buffer ) {
			buffer.append( "q(x):" );

			for ( int i = 0; i < cos.length; ++i ) {
				buffer.append( ' ' ).append( cos[i] );
			}

			buffer.append( '\n' );
			buffer.append( "r = " ).append( rem ).append( "\n\n" );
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
