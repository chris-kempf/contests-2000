package com.kempf.uva10806;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 10000000;
	private StringBuilder buffer = new StringBuilder( 16384 );

	private Graph G;
	private int V;
	private int[] ss;
	private int[] preds;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( ( V = reader.nextInt() ) != 0 ) {
			int E = reader.nextInt();
			int S = 0;
			int T = V - 1;

			G = new Graph( V );
			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt() - 1;
				int w = reader.nextInt() - 1;
				int cost = reader.nextInt();

				G.addEdge( w, new Edge( v, cost ) );
				G.addEdge( v, new Edge( w, cost ) );
			}

			ss = new int[ V ];
			preds = new int[ V ];

			int escapePathLength = dijkstra( S, T );
			if ( escapePathLength != INF ) {
				List<Integer> path = edges( S, T );
				for ( int i = 1, lim = path.size(); i < lim; ++i ) {
					G.removeEdge( path.get( i - 1 ), path.get( i ) );
					G.flipEdge( path.get( i ), path.get( i - 1 ) );
				}

				int second = dijkstra( S, T );
				if ( second != INF ) {
					escapePathLength += second;
				} else {
					escapePathLength = INF;
				}
			}

			buffer.append( escapePathLength != INF ? escapePathLength : "Back to jail" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int dijkstra( int S, int T ) {
		Arrays.fill( ss, INF );
		Arrays.fill( preds, -1 );
		PathState[] vs = vs( V );
		vs[S].dist = 0;
		boolean[] seen = new boolean[ V ];

		PriorityQueue<PathState> q = new PriorityQueue<>();
		q.add( vs[S] );

		while ( !q.isEmpty() ) {
			PathState v = q.remove();

			if ( seen[v.id] ) {
				continue;
			}

			for ( Edge e : G.adj( v.id ) ) {
				int w = e.w;
				int delta = e.dist + v.dist;

				if ( delta < ss[w] ) {
					ss[w] = delta;
					preds[w] = v.id;

					vs[w].dist = delta;
					q.add( vs[w] );
				}
			}

			seen[v.id] = true;
		}

		return ss[T];
	}

	private List<Integer> edges( int S, int T ) {
		Stack<Integer> pathStack = new Stack<Integer>();

		do {
			pathStack.add( T );
			T = preds[T];
		} while ( T != S );

		List<Integer> es = new ArrayList<>();
		es.add( S );
		while ( !pathStack.isEmpty() ) {
			es.add( pathStack.pop() );
		}

		return es;
	}

	private PathState[] vs( int V ) {
		PathState[] vs = new PathState[ V ];

		for ( int v = 0; v < V; ++v ) {
			vs[v] = new PathState( v );
		}

		return vs;
	}

	private static class PathState implements Comparable<PathState> {
		private static final int INF = 100000000;
		private int id;
		private int dist;

		public PathState( int id ) {
			this( id, INF );
		}

		public PathState( int id, int dist ) {
			this.id = id;
			this.dist = dist;
		}

		@Override
		public int compareTo( PathState o ) {
			return Integer.compare( dist, o.dist );
		}

	}

	private static class Edge {
		private int w;
		private int dist;

		public Edge( int w, int dist ) {
			this.w = w;
			this.dist = dist;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + w;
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
			Edge other = (Edge) obj;
			if ( w != other.w )
				return false;
			return true;
		}

	}

	private static class Graph {
		private Set<Edge>[] adj;

		@SuppressWarnings( "unchecked" )
		public Graph( int V ) {
			adj = new Set[ V ];

			for ( int v = 0; v < V; ++v ) {
				adj[v] = new HashSet<Edge>();
			}
		}

		public void addEdge( int v, Edge e ) {
			adj[v].add( e );
		}

		public void flipEdge( int v, int w ) {
			for ( Edge e : adj( v ) ) {
				if ( e.w == w ) {
					e.dist = -e.dist;
				}
			}
		}

		public void removeEdge( int v, int w ) {
			adj[v].remove( new Edge( w, 0 ) );
		}

		public Set<Edge> adj( int v ) {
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
