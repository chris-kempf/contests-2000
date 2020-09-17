package com.kempf.uva12108;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int S;
		int serial = 1;

		while ( ( S = reader.nextInt() ) != 0 ) {
			Student[] ss = new Student[ S ];

			for ( int s = 0; s < S; ++s ) {
				ss[s] = new Student( reader.nextInt(), reader.nextInt(), reader.nextInt() );
			}

			int time = 1;
			int sleepThreshold = S / 2 + 1;
			boolean done = false;
			Set<Integer> sleepers = new HashSet<>();
			while ( time < 10_000 && !done ) {
				int awake = (int) Arrays.stream( ss ).filter( s -> s.state == State.Awake ).count();
				if ( awake == S ) {
					done = true;
					break;
				}

				int sleeping = 0;
				sleepers.clear();
				for ( int s = 0; s < S; ++s ) {
					Student st = ss[s];

					++st.timeInState;
					if ( st.state == State.Sleep ) {
						if ( st.timeInState > st.sleepCycle ) {
							st.state = State.Awake;
							st.timeInState = 1;
						} else {
							++sleeping;
						}
					} else {
						if ( st.timeInState > st.awakeCycle ) {
							st.timeInState = 1;
							sleepers.add( s );
						}
					}
				}

				//				if ( !sleepers.isEmpty() && sleeping + sleepers.size() >= sleepThreshold ) {
				//					for ( int s : sleepers ) {
				//						ss[s].state = State.Sleep;
				//					}
				//				}

				if ( !sleepers.isEmpty() && sleeping >= sleepThreshold ) {
					for ( int s : sleepers ) {
						ss[s].state = State.Sleep;
					}
				}
				++time;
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
