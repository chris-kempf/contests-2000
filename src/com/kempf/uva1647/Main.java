package com.kempf.uva1647;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private static final BigInteger TWO = BigInteger.valueOf( 2 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		BigInteger[] jns = new BigInteger[ 1001 ];
		jns[0] = BigInteger.ZERO;
		jns[1] = BigInteger.ONE;
		jns[2] = BigInteger.ONE;

		for ( int i = 3; i < jns.length; ++i ) {
			jns[i] = jns[i - 1].add( jns[i - 2].multiply( TWO ) );
		}

		int N;
		while ( ( N = reader.nextInt() ) != -1 ) {
			buffer.append( jns[N - 1] ).append( '\n' );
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
