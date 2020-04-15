package com.kempf.uva13190;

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
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int M = reader.nextInt();
			int doses = reader.nextInt();
			PriorityQueue<Medicine> q = getPQ( M, reader );

			while ( doses > 0 ) {
				Medicine m = q.remove();

				buffer.append( m.next ).append( ' ' ).append( m.name ).append( '\n' );
				m.next += m.interval;
				--doses;
				q.add( m );
			}
		}

		System.out.print( buffer );
	}

	private PriorityQueue<Medicine> getPQ( int M, InputReader reader ) {
		PriorityQueue<Medicine> q = new PriorityQueue<Medicine>();

		for ( int m = 0; m < M; ++m ) {
			String name = reader.next();
			int interval = reader.nextInt();
			q.add( new Medicine( name, m, interval, interval ) );
		}

		return q;
	}

	private static class Medicine implements Comparable<Medicine> {
		private String name;
		private int priority;
		private int interval;
		private int next;

		public Medicine( String name, int priority, int interval, int next ) {
			this.name = name;
			this.priority = priority;
			this.interval = interval;
			this.next = next;
		}

		@Override
		public int compareTo( Medicine o ) {
			int dif = next - o.next;

			if ( dif != 0 ) {
				return dif;
			}

			return priority - o.priority;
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
