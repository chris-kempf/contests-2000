package com.kempf.uva12108;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	//this needs to go to straight simulation
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int S;
		int serial = 1;

		while ( ( S = reader.nextInt() ) != 0 ) {
			int time = 1;
			Student[] ss = new Student[ S ];

			for ( int s = 0; s < S; ++s ) {
				ss[s] = new Student( reader.nextInt(), reader.nextInt(), reader.nextInt() );
			}

			int sleepThreshold = S / 2 + 1;
			boolean done = false;
			while ( time < 10_000 && !done ) {

			}

			buffer.append( "Case " ).append( serial++ ).append( ": " );
			if ( done ) {
				buffer.append( time ).append( '\n' );
			} else {
				buffer.append( -1 ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static enum State {
		Sleep, Awake;
	}

	private static class Student {
		private int awakeCycle;
		private int sleepCycle;
		private State state;
		private int timeInState;

		public Student( int awake, int sleep, int initial ) {
			this.awakeCycle = awake;
			this.sleepCycle = sleep;

			if ( initial <= awake ) {
				state = State.Awake;
				timeInState = initial;
			} else {
				state = State.Sleep;
				timeInState = initial - awakeCycle;
			}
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
