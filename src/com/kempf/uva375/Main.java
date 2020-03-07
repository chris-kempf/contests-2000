package com.kempf.uva375;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-6;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			double B = reader.nextDouble();
			double H = reader.nextDouble();

			double c = 0.0;
			double hyp = Math.sqrt( ( B / 2 ) * ( B / 2 ) + H * H );
			double theta = Math.asin( H / hyp );
			double r = H;

			while ( r > 1e-6 ) {
				double a = Math.sqrt( ( B / 2 ) * ( B / 2 ) + H * H );
				r = ( B / 2 ) * Math.sqrt( ( 2 * a - B ) / ( 2 * a + B ) );

				if ( Math.abs( r - EPS ) < EPS ) {
					break;
				}
				c += 2 * Math.PI * r;

				H -= 2 * r;
				B = Math.tan( theta ) * H;
			}

			buffer.append( String.format( "%######.6f", c ) ).append( '\n' );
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
