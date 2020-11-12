package com.kempf.uva10128;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		BufferedReader reader = new BufferedReader( new FileReader( "D:/10128.txt" ) );
		String line = null;
		int buffered = 0;
		boolean[][][] printed = new boolean[ 14 ][ 14 ][ 14 ];

		while ( ( line = reader.readLine() ) != null ) {
			String[] cs = line.split( ":" );

			if ( cs.length == 2 ) {
				if ( cs[1].trim().equals( "0" ) ) {
					continue;
				}
				String[] args = cs[0].trim().split( " " );

				int i = Integer.parseInt( args[0] );
				int j = Integer.parseInt( args[1] );
				int k = Integer.parseInt( args[2] );
				if ( !printed[i][j][k] && !printed[i][k][j] ) {

					System.out.print( String.format( "a[%s][%s][%s] = %s;", args[0], args[1], args[2], cs[1] ) );
					printed[i][j][k] = true;
					++buffered;

					if ( buffered > 10 ) {
						buffered = 0;
						System.out.println();
					}
				}
			}
		}

		reader.close();
		System.out.print( buffer );
	}

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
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
