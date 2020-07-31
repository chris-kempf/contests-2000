package com.kempf.uva1184;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

import com.kempf.graph.DiGraph;
import com.kempf.graph.GraphFactory;
import com.kempf.graph.algorithms.topological.DFSTopologicalSort;
import com.kempf.graph.algorithms.topological.TopologicalSort;
import com.kempf.graph.edge.Edge;
import com.kempf.graph.edge.SimpleEdge;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] seen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int V = reader.nextInt();
			int E = reader.nextInt();

			TopologicalSort<Edge> topper = new DFSTopologicalSort<>();
			DiGraph<Edge> dag = GraphFactory.diGraph( V );
			for ( int e = 0; e < E; ++e ) {
				dag.addEdge( new SimpleEdge( reader.nextInt() - 1, reader.nextInt() - 1 ) );
			}

			List<Integer> partialOrder = topper.computePartialOrdering( dag );
			Collections.reverse( partialOrder );
			seen = new int[ V ];
			Arrays.fill( seen, -1 );

			int troopers = 0;
			for ( int v : partialOrder ) {
				if ( seen[v] == -1 ) {
					++troopers;
					dfs( dag, v, troopers );
				}
			}

			buffer.append( troopers ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void dfs( DiGraph<Edge> G, int v, int trooper ) {
		seen[v] = trooper;

		for ( Edge e : G.adj( v ) ) {
			if ( seen[e.to()] == -1 ) {
				dfs( G, e.to(), trooper );
			}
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
