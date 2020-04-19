package com.kempf.uva13293;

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
		int P;

		int serial = 1;
		while ( ( P = reader.nextInt() ) != -1 ) {
			Player[] ps = new Player[ P ];

			for ( int p = 0; p < P; ++p ) {
				ps[p] = new Player( reader.readln() );
			}

			Arrays.sort( ps );

			buffer.append( "Case " ).append( serial++ ).append( ":\n" );
			for ( int p = 0; p < P; ++p ) {
				buffer.append( ps[p].name ).append( ' ' ).append( ps[p].score ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class Player implements Comparable<Player> {
		private String name;
		private int score;

		public Player( String player ) {
			String[] shots = player.split( ";" );
			name = shots[0];

			for ( int i = 1; i < 6; ++i ) {
				String[] makes = shots[i].split( "\\s+" );

				for ( int j = 0; j < 5; ++j ) {
					score += Integer.parseInt( makes[j] );

					if ( j == 4 && "1".equals( makes[j] ) ) {
						++score;
					}
				}
			}
		}

		@Override
		public int compareTo( Player other ) {
			int scoreDif = other.score - score;

			if ( scoreDif != 0 ) {
				return scoreDif;
			}

			return name.compareToIgnoreCase( other.name );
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
