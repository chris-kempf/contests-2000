package com.kempf.uva13145;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int shift = 0;
		while ( ( shift = reader.nextInt() ) != 0 ) {
			shift = adjust( shift );
			String line = reader.readln();

			for ( char c : line.toCharArray() ) {
				int ord = (int) c;

				if ( ord >= 65 && ord <= 90 ) {
					ord -= 65;
					ord += shift;
					ord %= 26;
					buffer.append( (char) ( ord + 65 ) );
				} else if ( ord >= 97 && ord <= 122 ) {
					ord -= 97;
					ord += shift;
					ord %= 26;
					buffer.append( (char) ( ord + 97 ) );
				} else {
					buffer.append( c );
				}
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private int adjust( int shift ) {
		if ( shift < 0 ) {
			 int mult = -shift / 26 + 1;
			 return shift + mult * 26;
		}
		
		return shift;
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
