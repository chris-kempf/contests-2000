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

			if ( num.trim().isEmpty() ) {
				buffer.append( "yes\n" );
				continue;
			}

			int nextOcto = nextOcto( num, 0 );
			if ( nextOcto != -1 ) {
				boolean valid = true;
				String base = num.substring( 0, nextOcto );

				if ( !isValidNum( base, 10 ) ) {
					buffer.append( "no\n" );
					continue;
				}

				int baseInt = Integer.parseInt( base );
				while ( num.length() > 0 ) {
					if ( baseInt < 2 || baseInt > 16 ) {
						valid = false;
						break;
					}

					int closingOcto = num.indexOf( '#', nextOcto + 1 );
					if ( closingOcto == -1 ) {
						valid = false;
						break;
					}

					String number = num.substring( nextOcto + 1, closingOcto );
					if ( !isValidNum( number, baseInt ) ) {
						valid = false;
						break;
					}

					try {
						baseInt = Integer.parseInt( number, baseInt );
					} catch ( Throwable ex ) {
						baseInt = 17;
					}
					num = num.substring( closingOcto + 1 );
					nextOcto = num.indexOf( '#' );
				}

				buffer.append( valid ? "yes" : "no" ).append( '\n' );
			} else {
				if ( isValidNum( num, 10 ) ) {
					buffer.append( "yes\n" );
				} else {
					buffer.append( "no\n" );
				}
			}
		}

		System.out.print( buffer );
	}

	private boolean isValidNum( String num, int base ) {
		if ( num.length() == 0 || base < 2 || base > 16 ) {
			return false;
		}

		return num.matches( getBaseRegex( base ) );
	}

	private String getBaseRegex( int base ) {
		switch ( base ) {
			case 2 :
				return "^[0-1]*$";
			case 3 :
				return "^[0-2]*$";
			case 4 :
				return "^[0-3]*$";
			case 5 :
				return "^[0-4]*$";
			case 6 :
				return "^[0-5]*$";
			case 7 :
				return "^[0-6]*$";
			case 8 :
				return "^[0-7]*$";
			case 9 :
				return "^[0-8]*$";
			case 10 :
				return "^[0-9]*$";
			case 11 :
				return "^[0-9a]*$";
			case 12 :
				return "^[0-9a-b]*$";
			case 13 :
				return "^[0-9a-c]*$";
			case 14 :
				return "^[0-9a-d]*$";
			case 15 :
				return "^[0-9a-e]*$";
			case 16 :
				return "^[0-9a-f]*$";
			default:
				return null;
		}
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
