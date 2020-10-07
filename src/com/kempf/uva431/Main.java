package com.kempf.uva431;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<Evidence> e = new ArrayList<Evidence>();
	private InputReader reader;
	private List<Evidence> usedEvidence = new ArrayList<Evidence>();
	private int totalTime;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			totalTime = reader.nextInt();
			discoveryPhase();
			Collections.sort( e );

			int items = e.size() + 1;
			int[][] dp = new int[ items ][ totalTime + 1 ];

			for ( int item = 1; item < items; ++item ) {
				Evidence ev = e.get( item - 1 );

				for ( int time = 1; time <= totalTime; ++time ) {
					if ( time < ev.time ) {
						dp[item][time] = dp[item - 1][time];
					} else {
						dp[item][time] = Math.max( dp[item - 1][time], ev.score + dp[item - 1][time - ev.time] );
					}
				}
			}

			present( dp[e.size()][totalTime], collectEvidence( dp ) );
		}

		System.out.println( buffer );
	}

	private void present( int score, int totalHours ) {
		if ( score == 0 ) {
			buffer.append( "There is not enough time to present any evidence. Drop the charges.\n" );
			return;
		}

		buffer.append( "Score  Time  Description\n" );
		buffer.append( "-----  ----  -----------\n" );

		Collections.sort( usedEvidence );
		for ( Evidence e : usedEvidence ) {
			buffer.append( String.format( "%3d    %3d   %s%n", e.score, e.time, e.description ) );
		}

		buffer.append( '\n' );
		buffer.append( "Total score: " ).append( score ).append( " points\n" );
		buffer.append( " Total time: " ).append( totalHours ).append( " hours\n" );
	}

	private int collectEvidence( int[][] dp ) {
		usedEvidence.clear();
		int time = 0;

		int timeIdx = totalTime;
		int itemIdx = e.size();

		while ( dp[itemIdx][timeIdx] != 0 ) {
			if ( dp[itemIdx][timeIdx] != dp[itemIdx - 1][timeIdx] ) {
				usedEvidence.add( e.get( itemIdx - 1 ) );
				time += e.get( itemIdx - 1 ).time;
				timeIdx -= e.get( itemIdx - 1 ).time;
			}

			--itemIdx;
		}

		return time;
	}

	private void discoveryPhase() throws IOException {
		e.clear();

		String evidence = null;
		while ( ( evidence = reader.readln() ) != null ) {
			if ( evidence.trim().isEmpty() ) {
				return;
			}

			e.add( new Evidence( evidence ) );
		}
	}

	private static class Evidence implements Comparable<Evidence> {
		private int score;
		private int time;
		private String description;

		public Evidence( String str ) {
			int scoreSpace = str.indexOf( ' ' );
			score = Integer.parseInt( str.substring( 0, scoreSpace ) );
			int timeSpace = str.indexOf( ' ', scoreSpace + 1 );
			time = Integer.parseInt( str.substring( scoreSpace + 1, timeSpace ) );
			description = str.substring( timeSpace + 1 );
		}

		@Override
		public int compareTo( Evidence o ) {
			int timeDif = time - o.time;
			if ( timeDif != 0 ) {
				return timeDif;
			}
			
			int scoreDif = o.score - score;
			if ( scoreDif != 0 ) {
				return scoreDif;
			}

			return description.compareTo( o.description );
		}
	}

	static class InputReader {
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
