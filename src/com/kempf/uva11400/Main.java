package com.kempf.uva11400;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			Lamp[] ls = new Lamp[ N ];
			long lampsLeft = 0;

			for ( int n = 0; n < N; ++n ) {
				ls[n] = new Lamp( reader.nextLong(), reader.nextLong(), reader.nextLong(), reader.nextLong() );
				lampsLeft += ls[n].lampsNeeded;
			}

			Arrays.sort( ls, ( a, b ) -> (int) ( a.volts - b.volts ) );
			long best = Long.MAX_VALUE; 
			long runningTotal = 0;

			for ( int i = N - 1; i >= 0; --i ) {
				long cur = ls[i].voltCost + lampsLeft * ls[i].lampCost + runningTotal;
				best = Math.min( best, cur );
				runningTotal += ls[i].voltCost + ls[i].lampCost * ls[i].lampsNeeded;
				lampsLeft -= ls[i].lampsNeeded;
			}

			buffer.append( best ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Lamp {
		private long volts;
		private long voltCost;
		private long lampCost;
		private long lampsNeeded;

		public Lamp( long volts, long voltCost, long lampCost, long lampsNeeded ) {
			this.volts = volts;
			this.voltCost = voltCost;
			this.lampCost = lampCost;
			this.lampsNeeded = lampsNeeded;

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
