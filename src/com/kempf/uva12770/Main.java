package com.kempf.uva12770;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private StringBuilder aux = new StringBuilder( 512 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String line = null;

		while ( ( line = reader.readln() ) != null ) {
			line = line.trim();

			if ( "#".equals( line ) ) {
				break;
			}

			int[] cts = new int[ 26 ];
			for ( int i = 0, lim = line.length(); i < lim; ++i ) {
				++cts[line.charAt( i ) - 'a'];
			}

			aux.setLength( 0 );
			char nextOdd = 0;
			for ( int i = 0; i < cts.length; ++i ) {
				if ( cts[i] % 2 == 1 ) {
					if ( nextOdd == 0 ) {
						nextOdd = (char) ( i + 'a' );
					} else {
						aux.append( nextOdd );
						nextOdd = (char) ( i + 'a' );
					}
				}
			}

			char[] cs = aux.toString().toCharArray();
			Arrays.sort( cs );
			buffer.append( new String( cs ) ).append( '\n' );
		}

		System.out.print( buffer );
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
