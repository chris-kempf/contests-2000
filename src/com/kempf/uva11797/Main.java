package com.kempf.uva11797;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int ssTime = reader.nextInt();
			int travelTime = reader.nextInt();
			String singleSeatOccupant = reader.next();

			SeatManager sm = new SeatManager();
			for ( int i = 0; i < 5; ++i ) {
				int J = reader.nextInt();

				for ( int j = 0; j < J; ++j ) {
					sm.add( i, reader.next() );
				}
			}

			int time = 0;
			while ( time <= travelTime ) {
				int timeToAllocate = Math.min( ssTime, travelTime - time );
				sm.addTime( singleSeatOccupant, timeToAllocate );

				time += timeToAllocate + 2;
				singleSeatOccupant = sm.exchange( singleSeatOccupant );
			}

			output( t + 1, sm );
		}

		System.out.print( buffer );
	}

	private void output( int serial, SeatManager sm ) {
		buffer.append( "Case " ).append( serial ).append( ":\n" );
		for ( int i = 0; i < 5; ++i ) {
			buffer.append( sm.getName( i ) ).append( ' ' ).append( sm.getTime( sm.getName( i ) ) ).append( '\n' );
		}
	}

	private static class SeatManager {
		private static final String[] names = new String[] { "Ja", "Sam", "Sha", "Sid", "Tan" };
		@SuppressWarnings( "rawtypes" )
		private List[] qs = new List[ 5 ];
		private int[] singleSeatTimes = new int[ 5 ];

		public SeatManager() {
			for ( int i = 0; i < qs.length; ++i ) {
				qs[i] = new LinkedList<String>();
			}
		}

		public String exchange( String name ) {
			String next = getSeatQueue( name ).remove();
			getSeatQueue( name ).add( next );
			return next;
		}

		@SuppressWarnings( "unchecked" )
		public void add( int idx, String name ) {
			qs[idx].add( name );
		}

		public void addTime( String name, int time ) {
			singleSeatTimes[getSeatIdx( name )] += time;
		}

		public int getTime( String name ) {
			return singleSeatTimes[getSeatIdx( name )];
		}

		public String getName( int idx ) {
			return names[idx];
		}

		public int getSeatIdx( String name ) {
			switch ( name ) {
				case "Ja" :
					return 0;
				case "Sam" :
					return 1;
				case "Sha" :
					return 2;
				case "Sid" :
					return 3;
				case "Tan" :
					return 4;
			}

			return -1;
		}

		@SuppressWarnings( "unchecked" )
		private Queue<String> getSeatQueue( String name ) {
			return (Queue<String>) qs[getSeatIdx( name )];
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
