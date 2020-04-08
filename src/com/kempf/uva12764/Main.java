package com.kempf.uva12764;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			String bm = reader.next();

			for ( int i = 0; i < 3; ++i ) {
				for ( int j = 0, lim = bm.length(); j < lim; ++j ) {
					if ( j > 0 ) {
						buffer.append( ' ' );
					}

					buffer.append( Ex.parse( bm.charAt( j ) ).man[i] );
				}

				buffer.append( '\n' );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static enum Ex {
		_0( new String[] { "\\ / ", " |  ", "/o\\ " } ),
		_1( new String[] { " o  ", "/|\\ ", "/ \\ " } ),
		_2( new String[] { "    ", "    ", "__\\o" } ),
		_3( new String[] { "    ", "    ", "\\_\\o" } ),
		_4( new String[] { "_o_ ", " |  ", "/ \\ " } ),
		_5( new String[] { "\\o/ ", " |  ", "/ \\ " } ),
		_6( new String[] { "\\o_ ", "\\|  ", " |  " } ),
		_7( new String[] { "\\o/ ", "\\|/ ", "    " } ),
		_8( new String[] { "    ", " __o", "/  |" } ),
		_9( new String[] { " o  ", "( ) ", "/ \\ " } );

		public static Ex parse( char c ) {
			switch ( c ) {
				case '0' :
					return _0;
				case '1' :
					return _1;
				case '2' :
					return _2;
				case '3' :
					return _3;
				case '4' :
					return _4;
				case '5' :
					return _5;
				case '6' :
					return _6;
				case '7' :
					return _7;
				case '8' :
					return _8;
				case '9' :
					return _9;
			}
			return null;
		}

		private String[] man;

		public String[] getMan() {
			return man;
		}

		private Ex( String[] man ) {
			this.man = man;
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
