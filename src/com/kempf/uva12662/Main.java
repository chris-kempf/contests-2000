package com.kempf.uva12662;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int N = reader.nextInt();
		String students = reader.readln().trim();
		String[] chart = buildChart( N, students );

		int Q = reader.nextInt();
		for ( int q = 0; q < Q; ++q ) {
			buffer.append( chart[reader.nextInt() - 1] ).append( '\n' );
		}
		System.out.print( buffer );
	}

	private String[] buildChart( int N, String students ) {
		Map<String, Integer> nameToIndex = new HashMap<>();
		String[] chart = new String[ N ];
		String[] ps = students.split( "\\s+" );
		for ( int i = 0; i < N; ++i ) {
			if ( !ps[i].equals( "?" ) ) {

			}
		}
		return chart;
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
