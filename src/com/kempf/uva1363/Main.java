package com.kempf.uva1363;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			long n = reader.nextLong();
			long k = reader.nextLong();

			if ( n == -1 && k == -1 ) {
				break;
			}

			long a = (long) Math.sqrt( k );
			long ans = 0;
			long b = k / a;
			if ( n > k ) {
				ans += ( n - k ) * k;
			}

			for ( long i = a; i > 1; i-- ) {
				long s = k / i;
				long e = k / ( i - 1 );

				if ( s > n ) {
					break;
				}

				if ( e > n ) {
					e = n;
				}

				ans += ( k % ( s + 1 ) + k % e ) * ( e - s ) / 2;
			}

			for ( long i = 1; i <= b && i <= n; i++ ) {
				ans += ( k % i );
			}

			buffer.append( ans ).append( '\n' );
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
