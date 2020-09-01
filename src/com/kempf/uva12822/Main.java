package com.kempf.uva12822;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		String line = null;
		int serial = 0;
		int home = 0;
		int away = 0;
		int time = 0;
		int cost = 0;

		while ( ( line = reader.readln() ) != null ) {
			line = line.trim().toUpperCase();

			if ( "DONE".equals( line ) ) {
				break;
			}

			if ( line.startsWith( "START" ) ) {
				++serial;
				home = 0;
				away = 0;
				cost = 0;
				time = time( line.split( "\\s+" )[1] );
			} else if ( line.startsWith( "END" ) ) {
				cost += cost( time, time( line.split( "\\s+" )[1] ), home, away );
				buffer.append( String.format( "Case %d: %d", serial, cost ) ).append( '\n' );
			} else if ( line.startsWith( "SCORE" ) ) {
				String[] chunks = line.split( "\\s+" );
				int curTime = time( chunks[1] );

				cost += cost( time, curTime, home, away );
				if ( chunks[2].equals( "HOME" ) ) {
					home += Integer.parseInt( chunks[3] );
				} else {
					away += Integer.parseInt( chunks[3] );
					;
				}
				time = curTime;
			}
		}

		System.out.print( buffer );
	}

	private int cost( int prevTime, int time, int home, int away ) {
		int clicks = time - prevTime;
		return clicks * costPerUnit( home ) + clicks * costPerUnit( away );
	}

	private int costPerUnit( int score ) {
		if ( score == 0 ) {
			return getCost( 0 );
		}

		int cost = 0;
		while ( score > 0 ) {
			cost += getCost( score % 10 );
			score /= 10;
		}

		return cost;
	}

	private int time( String time ) {
		String[] ts = time.split( ":" );
		return Integer.parseInt( ts[0] ) * 3600 + Integer.parseInt( ts[1] ) * 60 + Integer.parseInt( ts[2] );
	}

	private int getCost( int digit ) {
		switch ( digit ) {
			case 0 :
				return 6;
			case 1 :
				return 2;
			case 2 :
				return 5;
			case 3 :
				return 5;
			case 4 :
				return 4;
			case 5 :
				return 5;
			case 6 :
				return 6;
			case 7 :
				return 3;
			case 8 :
				return 7;
			case 9 :
				return 6;

			default:
				return 0;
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
