package com.kempf.uva375;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.DecimalFormat;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-6;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		DecimalFormat f = new DecimalFormat( "0.000000" );
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			if ( t > 0 ) {
				buffer.append( '\n' );
			}
			double B = reader.nextDouble();
			double H = reader.nextDouble();

			double L = Math.sqrt( H * H + B * B / 4 );
			double R = B * H / ( 2 * L + B );
			double h = H;
			double r = R;

			while ( r >= EPS ) {
				h -= 2 * r;
				r = h / H * R;
			}

			String ans = f.format( round6( ( H - h ) * Math.PI ) );
			buffer.append( String.format( "%13s", ans ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private double round6( double n ) {
		return Math.round( n * 1e6 ) / 1e6;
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
