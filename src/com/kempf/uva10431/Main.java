package com.kempf.uva10431;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int serial = 1;
		int N;
		while ( ( N = reader.nextInt() ) != -1 ) {
			if ( serial > 1 ) {
				buffer.append( '\n' );
			}

			double sum1 = 0.0;
			double sum2 = 0.0;
			for ( int n = 0; n < N; ++n ) {
				int sam = reader.nextInt();
				sum2 += sam;
				sum1 += sam * sam;
			}

			double mean = sum2 / N;
			double sampleVariance = 0.0;
			if ( N > 1 ) {
				sampleVariance = ( sum1 - N * mean * mean ) / ( N - 1 );
			}
			
			Distribution distro = new Distribution( N, mean, Math.sqrt( sampleVariance ) );
			buffer.append( "Data Set #" ).append( serial++ ).append( '\n' );
			buffer.append( String.format( "Mean = %.4f", distro.mean ) ).append( '\n' );
			buffer.append( String.format( "Standard Deviation = %.4f", distro.sigma ) ).append( '\n' );

			int Q = reader.nextInt();
			String[] qs = reader.readln().split( "\\s+" );
			for ( int q = 0; q < Q; ++q ) {
				distro.calcPQ( Integer.parseInt( qs[q] ), buffer );
			}
		}

		System.out.print( buffer );
	}

	private static class Distribution {
		private static final double[] bs = new double[] { 0.319381530, -0.356563782, 1.781477937, -1.821255978, 1.330274429 };
		private static final double COEFF = 1.0 / ( Math.sqrt( 2.0 * Math.PI ) );
		private static final double P = 0.2316419;

		private int N;
		private double mean;
		private double sigma;

		public Distribution( int N, double mean, double sigma ) {
			this.N = N;
			this.mean = mean;
			this.sigma = sigma;
		}

		public void calcPQ( double z, StringBuilder buffer ) {
			double Pz = 1.0;
			double Qz = 0.0;

			if ( Math.abs( z - mean ) < 1e-7 ) {
				Pz = 0.0;
				Qz = 1.0;
			} else {
				z = ( z - mean ) / sigma;

				double fz = calcUnitNormal( z );
				double t = 1.0 / ( 1 + P * Math.abs( z ) );
				double runningT = t;

				double bterm = 0.0;
				for ( int i = 0; i < bs.length; ++i ) {
					bterm += bs[i] * runningT;
					runningT *= t;
				}

				Qz = fz * bterm;
				Pz = 1 - Qz;
			}

			buffer.append( String.format( "P(z) = %.4f, Q(z) = %.4f, T = %.4f", Pz, Qz, N * Qz ) ).append( '\n' );
		}

		private double calcUnitNormal( double z ) {
			return COEFF * Math.pow( Math.E, -z * z / 2 );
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
