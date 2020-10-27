package com.kempf.uva10816;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 100;
	private StringBuilder buffer = new StringBuilder( 16384 );

	private Graph G;
	private int[][] temps;
	private int[][] dists;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V;
		int E;

		while ( ( V = reader.nextInt() ) != -1 && ( E = reader.nextInt() ) != -1 ) {
			int S = reader.nextInt();
			int T = reader.nextInt();

			Edge[] es = new Edge[ E ];
			int minTemp = 10000;
			int maxTemp = -10000;

			for ( int e = 0; e < E; ++e ) {
				es[e] = new Edge( reader.nextInt(), reader.nextInt(), (int) ( reader.nextDouble() * 10 ), (int) ( reader.nextDouble() * 10 ) );

				minTemp = Math.min( minTemp, es[e].temp );
				maxTemp = Math.max( maxTemp, es[e].temp );
			}

			temps = new int[ V ][ V ];
			dists = new int[ V ][ V ];
			bsta( V, es, minTemp, maxTemp );
		}

		System.out.print( buffer );
	}

	private void bsta( int V, Edge[] es, int minTemp, int maxTemp ) {
		double left = minTemp;
		double right = maxTemp;

		while ( Math.abs( left - right ) > 1e-2 ) {
			double mid = ( left + right ) / 2.0;
			buildGraph( V, es, mid );
		}
	}

	//TODO - this is harder than i thought - if we allow a max temp of 42, then we want the shortest paths that are 42 or lower 
	// eg. if there is a 40 deg path that is length 10, and a 20 degree path of length 25, we want the former.
	private void buildGraph( int V, Edge[] es, double maxTemp ) {
		G = new Graph( V );
		INF( temps );
		INF( dists );

		for ( Edge e : es ) {
			if ( e.temp < maxTemp || Math.abs( e.temp - maxTemp ) < 1e-2 ) { // edge temps <= maxTemp
				if ( e.temp < temps[e.v][e.w] ) {
					temps[e.v][e.w] = e.temp;
					temps[e.w][e.v] = e.temp;

					dists[e.v][e.w] = e.dist;
					dists[e.w][e.v] = e.dist;

					G.add( e.v, e.w );
				} else if ( temps[e.v][e.w] == e.temp && e.dist < dists[e.v][e.w] ) {
					dists[e.v][e.w] = e.dist;
					dists[e.w][e.v] = e.dist;
				}
			}
		}
	}

	private void INF( int[][] ar ) {
		for ( int v = 0; v < ar.length; ++v ) {
			Arrays.fill( ar[v], INF );
		}
	}

	private static class Edge {
		private int v;
		private int w;
		private int temp;
		private int dist;

		public Edge( int v, int w, int temp, int dist ) {
			this.v = v;
			this.w = w;
			this.temp = temp;
			this.dist = dist;
		}

	}

	private static class Graph {
		private Set<Integer>[] adj;

		@SuppressWarnings( "unchecked" )
		public Graph( int V ) {
			adj = new Set[ V ];
			for ( int v = 0; v < V; ++v ) {
				adj[v] = new HashSet<Integer>();
			}
		}

		public void add( int v, int w ) {
			adj[v].add( w );
			adj[w].add( v );
		}

		public Set<Integer> adj( int v ) {
			return adj[v];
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
