package com.kempf.uva11584;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private int[][] L;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			char[] str = reader.readln().trim().toCharArray();

			palify( str );
			int groups = 0;
			int j = 0;
			int len = 0;
			for ( int i = 0; i < str.length; ++i ) {
				if ( L[j][i] != len + 1 ) {
					++groups;
					j += len;
				}

				if ( i == str.length - 1 && L[j][i] == len + 1 ) {
					++groups;
				}
				
				len = L[j][i];
			}

			buffer.append( groups ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void palify( char[] str ) {
		int n = str.length;
		L = new int[ n ][ n ];

		for ( int i = 0; i < n; i++ ) {
			L[i][i] = 1;
		}

		for ( int palLength = 2; palLength <= n; palLength++ ) {
			for ( int i = 0; i < n - palLength + 1; i++ ) {
				int j = i + palLength - 1;
				if ( str[i] == str[j] && palLength == 2 )
					L[i][j] = 2;
				else if ( str[i] == str[j] )
					L[i][j] = L[i + 1][j - 1] + 2;
				else
					L[i][j] = Math.max( L[i][j - 1], L[i + 1][j] );
			}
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
