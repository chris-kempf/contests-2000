package com.kempf.uva11786;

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
			int curHeight = 10000;
			int max = curHeight;
			double water = 0.0;

			String line = reader.readln().trim();
			for ( int i = 0, lim = line.length(); i < lim; ++i ) {
				switch ( line.charAt( i ) ) {
					case '/' :
						++curHeight;
						water += areaAbove( curHeight, max, true );
						break;
					case '_' :
						water += areaAbove( curHeight, max, false );
						break;
					case '\\' :
						--curHeight;
						water += areaAbove( curHeight, max, true );
						break;

				}
			}
		}
		System.out.print( buffer );
	}

	private double areaAbove( int curHeight, int max, boolean partial ) {
		double area = max - curHeight;

		if ( partial ) {
			area -= 0.5;
		}

		return Math.max( area, 0.0 );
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
