package com.kempf.uva11841;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int maxCoord;
	private Map<Coord, Integer> cToV;
	private Map<Integer, Coord> vToC;
	private Graph G;
	private int V;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int order;
		int E;
		while ( true ) {
			order = reader.nextInt();
			E = reader.nextInt();

			if ( order == 0 && E == 0 ) {
				break;
			}

			maxCoord = 0;

			cToV = new HashMap<>();
			vToC = new HashMap<>();
			Set<Coord> processed = new HashSet<>();
			Set<Coord> adj = new HashSet<>();

			V = vs( order + 1 );
			Queue<Coord> q = new LinkedList<>();
			q.add( new Coord( 0, 0, order ) );
			G = new Graph( V );

			while ( !q.isEmpty() ) {
				Coord cur = q.remove();

				if ( processed.contains( cur ) ) {
					continue;
				}

				processed.add( cur );
				int v = id( cur, cToV );
				vToC.put( v, cur );
				cur.collectAdjacent( adj, order );
				for ( Coord c : adj ) {
					if ( processed.contains( c ) ) {
						continue;
					}

					int w = id( c, cToV );
					vToC.put( w, c );
					G.addEdge( v, w );

					q.add( c );
				}
			}

			Set<Coord> benny = new HashSet<>();
			for ( int e = 0; e < E; ++e ) {
				benny.add( new Coord( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			buffer.append( bennyWins( benny ) ? "Benny" : "Willy" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private boolean bennyWins( Set<Coord> benny ) {
		boolean[] seen = new boolean[ V ];
		Queue<Integer> q = new LinkedList<>();
		Set<Coord> connected = new HashSet<>();

		for ( int v = 0; v < V; ++v ) {
			if ( !seen[v] && benny.contains( vToC.get( v ) ) ) {
				connected.clear();
				q.add( v );

				while ( !q.isEmpty() ) {
					int cur = q.remove();
					seen[cur] = true;
					connected.add( vToC.get( cur ) );

					for ( int w : G.adjs( cur ) ) {
						if ( !seen[w] && benny.contains( vToC.get( w ) ) ) {
							q.add( w );
						}
					}
				}
			}

			int[] cts = sideCounts( connected );
			int sides = Arrays.stream( cts ).sum();
			if ( sides == 3 ) {
				return true;
			}
		}

		return false;
	}

	private int[] sideCounts( Set<Coord> connected ) {
		int[] cts = new int[ 3 ];

		for ( Coord c : connected ) {
			if ( c.isRight() ) {
				cts[0] = 1;
			}

			if ( c.isLeft() ) {
				cts[1] = 1;
			}

			if ( c.isBottom() ) {
				cts[2] = 1;
			}
		}

		return cts;
	}

	private int id( Coord c, Map<Coord, Integer> cToV ) {
		Integer id = cToV.get( c );

		if ( id == null ) {
			cToV.put( c, maxCoord++ );
		}

		return cToV.get( c );
	}

	private int vs( int order ) {
		return order * ( order + 1 ) / 2;
	}

	private static class Coord {
		private static final int[][] deltas = new int[][] { new int[] { -1, 0, 1 },
				new int[] { 0, -1, 1 },
				new int[] { 1, -1, 0 },
				new int[] { 1, 0, -1 },
				new int[] { 0, 1, -1 },
				new int[] { -1, 1, 0 } };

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

		public void collectAdjacent( Set<Coord> adj, int order ) {
			adj.clear();

			for ( int i = 0; i < deltas.length; ++i ) {
				Coord next = new Coord( x + deltas[i][0], y + deltas[i][1], z + deltas[i][2] );

				if ( next.x < 0 || next.y < 0 || next.z < 0 || next.x > order || next.y > order || next.z > order ) {
					continue;
				}

				adj.add( next );
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + x;
			result = prime * result + y;
			result = prime * result + z;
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
			Coord other = (Coord) obj;
			if ( x != other.x )
				return false;
			if ( y != other.y )
				return false;
			if ( z != other.z )
				return false;
			return true;
		}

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
