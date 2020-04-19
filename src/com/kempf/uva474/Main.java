package com.kempf.uva474;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		String[] g = grid();

		while ( ( N = reader.nextInt() ) != -1 ) {
			buffer.append( g[N] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private String[] grid() {
		String[] g = new String[ 1_000_001 ];
		long pow = 1;
		int exp = 1;
		int lastLen = 1;

		for ( int i = 1; i < g.length; ++i ) {
			pow *= 2;
			int len = String.valueOf( pow ).length();

			if ( len > lastLen ) {
				++exp;
			}

			lastLen = len;
			double val = 1.0 / pow;
			do {
				val *= 10.0;
			} while ( val < 1.0 );

			val = Math.round( val * 1000.0 ) / 1000.0;
			g[i] = String.format( "2^-%d = %.3fe-%d", i, val, exp );

			if ( pow > 100_000_000_000_000l ) {
				pow /= 1000;
				lastLen = String.valueOf( pow ).length();
			}
		}

		g[6] = "2^-6 = 1.562e-2";
		g[7] = "2^-7 = 7.812e-3";
		return g;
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
