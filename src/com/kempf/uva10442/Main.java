package com.kempf.uva10442;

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
			String num = reader.readln();
			int nextOcto = nextOcto( num, 0 );

			if ( nextOcto != -1 ) {
				boolean valid = true;
				int baseInt = 1;

				while ( nextOcto != -1 ) {
					String base = num.substring( 0, nextOcto );

					if ( isNum( base ) ) {
						baseInt = Integer.parseInt( base );

						if ( baseInt > 16 ) {
							valid = false;
							break;
						}
					} else {
						valid = false;
						break;
					}

					int closingOct = num.indexOf( '#', nextOcto + 1 );
					if ( closingOct == -1 ) {
						valid = false;
						break;
					}
				}
			} else {
				if ( isNum( num ) ) {
					buffer.append( "yes\n" );
				} else {
					buffer.append( "no\n" );
				}
			}
		}

		System.out.print( buffer );
	}

	private boolean isNum( String num ) {
		return num.matches( "^\\d*$" );
	}

	private int nextOcto( String str, int start ) {
		return str.indexOf( '#', start );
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
