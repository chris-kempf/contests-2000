package com.kempf.uva11326;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double DEGS_PER_RAD = 180.0 / Math.PI;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			double L = reader.nextInt();
			double W = reader.nextInt();

			int integralTheta = reader.nextInt();

			if ( integralTheta == 0 ) {
				buffer.append( "1.000\n" );
				continue;
			}

			double theta = integralTheta / DEGS_PER_RAD;

			double period = W / Math.tan( theta );
			double periods = L / period;
			int fullPeriods = (int) periods;

			double periodDist = W / Math.sin( theta );
			double remainingDist = L - period * fullPeriods;

			double percentOfLastPeriod = remainingDist / period;
			double heightOnWall = remainingDist * Math.tan( theta );

			if ( fullPeriods % 2 == 1 ) {
				heightOnWall = W - heightOnWall;
			}

			double totalTravel = periodDist * fullPeriods + periodDist * percentOfLastPeriod;
			double straightTravel = Math.sqrt( heightOnWall * heightOnWall + L * L );

			buffer.append( String.format( "%.3f\n", totalTravel / straightTravel ) );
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
