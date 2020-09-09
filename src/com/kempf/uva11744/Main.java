package com.kempf.uva11744;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final Long OVERFLOW = (long) ( Integer.MAX_VALUE ) + 1;
	private static final String TIRTY1_ZS = "0000000000000000000000000000000";
	private static final long MASK = 0x00000000FFFFFFFF;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			if ( t > 0 ) {
				buffer.append( '\n' );
			}

			long a = Long.parseLong( reader.next(), 2 );
			long b = Long.parseLong( reader.next(), 2 );

			String aStr = Long.toBinaryString( a );
			String bStr = Long.toBinaryString( b );
			buffer.append(
					String.format( "%s %s", ( TIRTY1_ZS + aStr ).substring( aStr.length() ), ( TIRTY1_ZS + bStr ).substring( bStr.length() ) ) )
					.append( '\n' );

			boolean overflowed = false;
			do {
				long c = a ^ b;
				long d = ( a & b ) * 2;

				a = c & MASK;
				b = d & MASK;
				aStr = Long.toBinaryString( a );
				bStr = Long.toBinaryString( b );
				if ( b >= OVERFLOW ) {
					buffer.append( String.format( "%s %s", ( TIRTY1_ZS + aStr ).substring( aStr.length() ), "overflow" ) ).append( '\n' );
					overflowed = true;
				} else {
					buffer.append(
							String.format( "%s %s", ( TIRTY1_ZS + aStr ).substring( aStr.length() ),
									( TIRTY1_ZS + bStr ).substring( bStr.length() ) ) )
							.append( '\n' );
				}
			} while ( b != 0 && !overflowed );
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
