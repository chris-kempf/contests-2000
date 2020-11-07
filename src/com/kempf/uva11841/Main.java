package com.kempf.uva11841;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int V;
		int E;
		while ( ( V = reader.nextInt() ) != 0 && ( E = reader.nextInt() ) != 0 ) {

		}
		System.out.print( buffer );
	}

	private static class Coord {
		private Owner owner;
		private int x;
		private int y;
		private int z;

		public Coord( int x, int y, int z ) {
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public boolean isLeft() {
			return x == 0;
		}

		public boolean isRight() {
			return y == 0;
		}

		public boolean isBottom() {
			return z == 0;
		}

	}

	private static enum Owner {
		Benny, Willy;
	}

	private int dfs( Graph G, int v, int[] seen, int id ) {
		int vs = 0;

		if ( seen[v] == 0 ) {
			++vs;
			seen[v] = id;

			for ( int w : G.adjs( v ) ) {
				if ( seen[w] == 0 ) {
					vs += dfs( G, w, seen, id );
				}
			}
		}

		return vs;
	}

	private static class Graph {
		private Set<Integer>[] adjs;

		@SuppressWarnings( "unchecked" )
		public Graph( int V ) {
			adjs = new Set[ V ];

			for ( int v = 0; v < V; ++v ) {
				adjs[v] = new HashSet<>();
			}
		}

		public void addEdge( int v, int w ) {
			adjs( v ).add( w );
			adjs( w ).add( v );
		}

		public Set<Integer> adjs( int v ) {
			return adjs[v];
		}
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			int xDelta = x - other.x;
			int yDelta = y - other.y;

			return Math.sqrt( xDelta * xDelta + yDelta * yDelta );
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
