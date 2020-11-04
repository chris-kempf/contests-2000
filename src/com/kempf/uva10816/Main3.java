package com.kempf.uva10816;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

class Main3 {
	private static final int INF = 10000000;
	private StringBuilder buffer = new StringBuilder( 16384 );

	private Graph G;
	private int V;
	private int[] ss;
	private int[] preds;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int E;

		while ( ( V = reader.nextInt() ) != -1 && ( E = reader.nextInt() ) != -1 ) {
			int S = reader.nextInt() - 1;
			int T = reader.nextInt() - 1;

			Edge[] es = new Edge[ E ];
			int minTemp = 10000;
			int maxTemp = -10000;

			for ( int e = 0; e < E; ++e ) {
				es[e] = new Edge( reader.nextInt() - 1, reader.nextInt() - 1, (int) ( reader.nextDouble() * 10 ),
						(int) ( reader.nextDouble() * 10 ) );

				minTemp = Math.min( minTemp, es[e].temp );
				maxTemp = Math.max( maxTemp, es[e].temp );
			}

			ss = new int[ V ];
			preds = new int[ V ];
			bsta( S, T, V, es, minTemp, maxTemp );
		}

		System.out.print( buffer );
	}

	private void bsta( int S, int T, int V, Edge[] es, int minTemp, int maxTemp ) {
		double left = minTemp;
		double right = maxTemp;
		int best = INF;
		int[] bpreds = new int[ V ];
		buildGraph( V, es );

		while ( Math.abs( left - right ) > .49 ) {
			double mid = ( left + right ) / 2.0;
			int temp = (int) Math.round( mid );

			if ( dijkstra( S, T, temp ) != INF ) {
				right = mid;
				best = ss[T];
				System.arraycopy( preds, 0, bpreds, 0, V );
			} else {
				left = mid;
			}
		}

		Stack<Integer> p = path( S, T, bpreds );
		boolean first = true;
		while ( !p.isEmpty() ) {
			if ( !first ) {
				buffer.append( ' ' );
			}
			first = false;
			buffer.append( p.pop() + 1 );
		}
		buffer.append( '\n' );

		int temp = (int) Math.round( right );
		buffer.append( String.format( "%d.%d %d.%d", best / 10, best % 10, temp / 10, temp % 10 ) ).append( '\n' );
	}

	private Stack<Integer> path( int S, int T, int[] preds ) {
		Stack<Integer> pathStack = new Stack<Integer>();

		do {
			pathStack.add( T );
			T = preds[T];
		} while ( T != S );

		pathStack.add( S );
		return pathStack;
	}

	private void buildGraph( int V, Edge[] es ) {
		G = new Graph( V );

		for ( Edge e : es ) {
			G.add( e );
		}
	}

	private int dijkstra( int S, int T, int maxTemp ) {
		Arrays.fill( ss, INF );
		Arrays.fill( preds, -1 );
		PathState[] vs = vs( V );
		vs[S].dist = 0;
		boolean[] seen = new boolean[ V ];

		PriorityQueue<PathState> q = new PriorityQueue<>( Arrays.stream( vs ).collect( Collectors.toList() ) );
		while ( !q.isEmpty() ) {
			PathState v = q.remove();

			if ( seen[v.id] ) {
				continue;
			}

			for ( Edge e : G.adj( v.id ) ) {
				int w = e.other( v.id );

				if ( e.temp <= maxTemp ) { // edge temp <= maxTemp
					int delta = e.dist + v.dist;

					if ( delta < ss[w] ) {
						ss[w] = delta;

						preds[w] = v.id;

						q.remove( vs[w] );
						vs[w].dist = delta;
						q.add( vs[w] );
					}
				}
			}

			seen[v.id] = true;
		}

		return ss[T];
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

		public int other( int from ) {
			return from == v ? w : v;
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

		public void add( Edge e ) {
			adj[e.v].add( e );
			adj[e.w].add( e );
		}

		public Set<Edge> adj( int v ) {
			return adj[v];
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main3().solve();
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
