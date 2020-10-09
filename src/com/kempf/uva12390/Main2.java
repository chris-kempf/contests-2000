package com.kempf.uva12390;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cities;
		int boxes;

		List<City> cs = new ArrayList<>();

		while ( ( cities = reader.nextInt() ) != -1 && ( boxes = reader.nextInt() ) != -1 ) {
			cs.clear();

			for ( int i = 0; i < cities; ++i ) {
				cs.add( new City( reader.nextInt(), 1 ) );
			}

			Collections.sort( cs );
			PriorityQueue<City> pq = new PriorityQueue<City>( cs );

			int boxesLeft = boxes - cities;
			while ( boxesLeft > 0 && pq.peek().max() > 1 ) {
				City cur = pq.remove();

				if ( pq.size() > 0 ) {
					while ( boxesLeft > 0 && cur.max() >= pq.peek().max() ) {
						cur.inc();
						--boxesLeft;
					}
				} else {
					cur.inc();
					--boxesLeft;
				}

				pq.add( cur );
			}

			buffer.append( pq.remove().max() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class City implements Comparable<City> {
		private int voters;
		private int boxes;
		private int max;

		public City( int voters, int boxes ) {
			this.voters = voters;
			this.boxes = boxes;

			max = voters;
		}

		public void inc() {
			++boxes;
			calcMax();
		}

		private void calcMax() {
			max = voters / boxes;

			if ( voters % boxes != 0 ) {
				++max;
			}
		}

		public int max() {
			return max;
		}

		@Override
		public int compareTo( City o ) {
			return o.max() - max();
		}

	}

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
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
