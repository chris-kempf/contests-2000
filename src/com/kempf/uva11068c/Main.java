package com.kempf.uva11068c;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int A;
		int B;
		int C;

		int D;
		int E;
		int F;

		while ( true ) {
			A = reader.nextInt();
			B = reader.nextInt();
			C = reader.nextInt();

			D = reader.nextInt();
			E = reader.nextInt();
			F = reader.nextInt();

			if ( A == 0 && B == 0 && C == 0 && D == 0 && E == 0 && F == 0 ) {
				break;
			}

			int den = A * E - B * D;

			if ( den != 0 ) {
				int x1 = C * E - B * F;
				double x = x1;

				if ( x1 != 0 ) {
					x /= den;
				}

				int x2 = A * F - C * D;
				double y = x2;
				
				if ( x2 != 0 ) {
					y /= den;
				}
				
				buffer.append( String.format( "The fixed point is at %.2f %.2f.\n", x, y ) );
			} else {
				buffer.append( "No fixed point exists.\n" );
			}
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
