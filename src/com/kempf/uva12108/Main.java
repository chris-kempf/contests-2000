package com.kempf.uva12108;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int S;

		while ( ( S = reader.nextInt() ) != 0 ) {
			PriorityQueue<Student> q = new PriorityQueue<Student>();
			State[] states = new State[ S ];
			int sleeping = 0;
			for ( int s = 0; s < S; ++s ) {
				Student student = new Student( reader.nextInt(), reader.nextInt(), reader.nextInt() );
				states[s] = student.state;

				if ( student.state == State.Sleep ) {
					++sleeping;
				}
				q.add( student );
			}

			int sleepThreshold = S / 2 + 1;
		}

		System.out.print( buffer );
	}

	private static enum State {
		Sleep, Awake;

		public int nextStateStart( State cur, int awake, int sleep, int curTime ) {
			if ( cur == State.Awake ) {
				return curTime + sleep;
			} else {
				return curTime + awake;
			}
		}
	}

	private static class Student implements Comparable<Student> {
		private int awake;
		private int sleep;
		private int nextChangeTime;
		private State state;

		public Student( int awake, int sleep, int initial ) {
			this.awake = awake;
			this.sleep = sleep;

			if ( initial <= awake ) {
				state = State.Awake;
			} else {
				state = State.Sleep;
			}

			nextChangeTime = state == State.Awake ? awake + 1 : sleep + 1;
		}

		@Override
		public int compareTo( Student o ) {
			return nextChangeTime - o.nextChangeTime;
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
