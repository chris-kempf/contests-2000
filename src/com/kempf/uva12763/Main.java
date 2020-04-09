package com.kempf.uva12763;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private static final GameResults FIRST_WINS = new GameResults( 2, 0, 0 );
	private static final GameResults SECOND_WINS = new GameResults( 1, 0, 1 ); //if all are like this

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			String first = reader.next();
			Die a = loadDie( reader );
			Die b = loadDie( reader );
			Die c = loadDie( reader );

			buffer.append( results( a, b, c, first ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private String results( Die a, Die b, Die c, String first ) {
		GameResults pickA = new GameResults();
		pickA.play( a.roll( b ) );
		pickA.play( a.roll( c ) );

		GameResults pickB = new GameResults();
		pickB.play( b.roll( a ) );
		pickB.play( b.roll( c ) );

		GameResults pickC = new GameResults();
		pickC.play( c.roll( a ) );
		pickC.play( c.roll( b ) );

		if ( pickA.equals( FIRST_WINS ) || pickB.equals( FIRST_WINS ) || pickC.equals( FIRST_WINS ) ) {
			return first;
		}

		if ( pickA.equals( SECOND_WINS ) && pickB.equals( SECOND_WINS ) && pickC.equals( SECOND_WINS ) ) {
			return first.equals( "A" ) ? "B" : "A";
		}

		return "fair";
	}

	private Die loadDie( InputReader reader ) {
		Die die = new Die();

		for ( int i = 0; i < 6; ++i ) {
			die.faces[i] = reader.nextInt();
		}

		return die;
	}

	private static class GameResults {
		private int wins;
		private int ties;
		private int losses;

		public GameResults() {

		}

		public GameResults( int wins, int ties, int losses ) {
			super();
			this.wins = wins;
			this.ties = ties;
			this.losses = losses;
		}

		public void play( GameRolls rolls ) {
			if ( rolls.wins > rolls.losses ) {
				++wins;
			} else if ( rolls.losses > rolls.wins ) {
				++losses;
			} else {
				++ties;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + losses;
			result = prime * result + ties;
			result = prime * result + wins;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			GameResults other = (GameResults) obj;
			if ( losses != other.losses )
				return false;
			if ( ties != other.ties )
				return false;
			if ( wins != other.wins )
				return false;
			return true;
		}

	}

	private static class GameRolls {
		private int wins;
		private int ties;
		private int losses;

		public GameRolls( int wins, int ties, int losses ) {
			this.wins = wins;
			this.ties = ties;
			this.losses = losses;
		}

	}

	private static class Die {
		private int[] faces = new int[ 6 ];

		public GameRolls roll( Die other ) {
			int wins = 0;
			int ties = 0;
			int losses = 0;

			for ( int i = 0; i < 6; ++i ) {
				for ( int j = 0; j < 6; ++j ) {
					if ( faces[i] > other.faces[j] ) {
						++wins;
					} else if ( faces[i] == other.faces[j] ) {
						++ties;
					} else {
						++losses;
					}
				}
			}

			return new GameRolls( wins, ties, losses );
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
