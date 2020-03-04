package com.kempf.uva10668;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-7;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			double chord = reader.nextDouble();
			double tempChange = reader.nextDouble();
			double C = reader.nextDouble();

			if ( chord < 0 && tempChange < 0 && C < 0 ) {
				break;
			}

			double arcLength = ( 1 + tempChange * C ) * chord;

			if ( Math.abs( arcLength - chord ) < EPS ) {
				buffer.append( "0.000\n" );
			} else {
				double r = getProperRadius( arcLength, chord );
				buffer.append( String.format( "%.3f", getSagitta( r, chord ) ) ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private double getProperRadius( double arcLength, double chord ) {
		double left = 0;
		double right = 100000000.0;

		while ( Math.abs( left - right ) > EPS ) {
			double r = ( left + right ) / 2.0;

			if ( r < chord / 2.0 ) {
				left = r;
				continue;
			}

			double theta = getThetaRads( r, chord );
			double candidateArc = r * theta;

			if ( candidateArc < arcLength ) {
				right = r;
			} else {
				left = r;
			}
		}

		return left;
	}

	private double getThetaRads( double r, double chord ) {
		double opp = chord / 2.0;
		double sin = opp / r;
		return Math.asin( sin ) * 2.0;
	}

	/**
	 *  The sagitta is the length of the segment between the chord and the perimeter of the circle
	 *  
	 * @param r
	 * @param chordLength
	 * @return
	 */
	private double getSagitta( double r, double chordLength ) {
		double left = 0;
		double right = r;
		double c2 = chordLength * chordLength;
		double twiceR = r * 2;

		while ( Math.abs( left - right ) > EPS ) {
			double h = ( left + right ) / 2.0;

			double candidate2R = c2 / ( 4 * h ) + h;
			if ( candidate2R > twiceR ) {
				left = h;
			} else {
				right = h;
			}
		}

		return left;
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
