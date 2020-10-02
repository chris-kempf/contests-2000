package com.kempf.uva11736;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private StringBuilder aux = new StringBuilder( 64 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int bits = reader.nextInt();

			if ( bits == -1 ) {
				break;
			}

			int R = reader.nextInt();
			Register[] rs = new Register[ R ];
			for ( int r = 0; r < R; ++r ) {
				rs[r] = new Register( reader.next(), reader.nextInt() );
			}

			for ( int r = 0; r < R; ++r ) {
				aux.setLength( 0 );

				for ( int b = 0; b < rs[r].bytes; ++b ) {
					aux.append( reader.next() );
				}

				rs[r].calc( aux.toString() );
			}

			Map<String, String> regToVal = Arrays.stream( rs ).collect( Collectors.toMap( Register::getName, Register::getContents ) );
			int Q = reader.nextInt();
			for ( int q = 0; q < Q; ++q ) {
				String name = reader.next();

				buffer.append( String.format( "%s=%s", name, regToVal.getOrDefault( name, "" ) ) ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class Register {
		private String name;
		private int bytes;
		private String contents;

		public Register( String name, int bytes ) {
			this.name = name;
			this.bytes = bytes;
		}

		public String getName() {
			return name;
		}

		public int getBytes() {
			return bytes;
		}

		public String getContents() {
			return contents;
		}

		public void calc( String val ) {
			contents = new BigInteger( val, 2 ).toString();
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
