package com.kempf.uva620;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			String organism = reader.next();

			State state = State.classify( organism );
			if ( state == State.Simple || state == State.Mutant ) {
				buffer.append( state.desc ).append( '\n' );
			} else {
				buffer.append( reduceState( state, organism ).desc ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private State reduceState( State state, String organism ) {
		State originalState = state;

		do {
			if ( state == State.FullyGrown ) {
				organism = organism.substring( 0, organism.length() - 2 );
				state = State.classify( organism );
			} else if ( state == State.Mutagenic ) {
				organism = organism.substring( 1, organism.length() - 1 );
				state = State.classify( organism );
			}
		} while ( state != State.Simple && state != State.Mutant );

		return state == State.Simple ? originalState : State.Mutant;
	}

	private static enum State {
		Simple( "SIMPLE" ), FullyGrown( "FULLY-GROWN" ), Mutagenic( "MUTAGENIC" ), Mutant( "MUTANT" );

		public static State classify( String organism ) {
			if ( "A".equals( organism ) ) {
				return Simple;
			} else if ( organism.endsWith( "AB" ) ) {
				return FullyGrown;
			} else if ( organism.startsWith( "B" ) && organism.endsWith( "A" ) ) {
				return Mutagenic;
			} else {
				return Mutant;
			}
		}

		private String desc;

		private State( String desc ) {
			this.desc = desc;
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
