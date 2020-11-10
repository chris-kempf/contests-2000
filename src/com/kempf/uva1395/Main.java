package com.kempf.uva1395;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V;
		int E;
		List<Edge> es = new ArrayList<>();

		while ( true ) {
			V = reader.nextInt();
			E = reader.nextInt();

			if ( V == 0 && E == 0 ) {
				break;
			}
			es.clear();

			for ( int e = 0; e < E; ++e ) {
				es.add( new Edge( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}
			Collections.sort( es );

			int cost = Integer.MAX_VALUE;
			int minMstEdges = V - 1;
			while ( es.size() >= minMstEdges ) {
				MST mst = mst( es, V );

				if ( mst != null ) {
					cost = Math.min( mst.slimness(), cost );
				}

				es.remove( 0 );
			}

			buffer.append( cost != Integer.MAX_VALUE ? cost : -1 ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private MST mst( List<Edge> es, int V ) {
		int cost = 0;
		int needed = V - 1;
		int idx = 0;
		List<Edge> mst = new ArrayList<>();
		UnionFind uf = new UnionFind( V + 1 );

		while ( needed > 0 && idx < es.size() ) {
			Edge e = es.get( idx++ );

			if ( !uf.find( e.v, e.w ) ) {
				mst.add( e );
				uf.union( e.v, e.w );
				cost += e.cost;
				--needed;
			}
		}

		return needed == 0 ? new MST( mst, cost ) : null;
	}

	private static class MST {
		private int max;
		private int min = Integer.MAX_VALUE;

		public MST( List<Edge> es, int cost ) {
			for ( Edge e : es ) {
				max = Math.max( e.cost, max );
				min = Math.min( e.cost, min );
			}
		}

		public int slimness() {
			return max - min;
		}

	}

	private static class Edge implements Comparable<Edge> {
		private int v;
		private int w;
		private int cost;

		public Edge( int v, int w, int cost ) {
			this.v = v;
			this.w = w;
			this.cost = cost;
		}

		@Override
		public int compareTo( Edge o ) {
			return cost - o.cost;
		}

	}

	public class UnionFind {
		private int[] id;
		private int[] sz;

		public UnionFind( int N ) {
			init( N );
		}

		public UnionFind( int[] id, int[] sz ) {
			this.id = id;
			this.sz = sz;
		}

		private int root( int i ) {
			while ( i != id[i] ) {
				id[i] = id[id[i]];
				i = id[i];
			}

			return i;
		}

		public int size( int p ) {
			return sz[root( p )];
		}

		public boolean find( int p, int q ) {
			return root( p ) == root( q );
		}

		public void union( int p, int q ) {
			int i = root( p );
			int j = root( q );

			if ( i == j ) {
				return;
			}

			if ( sz[i] < sz[j] ) {
				id[i] = j;
				sz[j] += sz[i];
			} else {
				id[j] = i;
				sz[i] += sz[j];
			}
		}

		private void init( int N ) {
			id = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				id[i] = i;
			}

			sz = new int[ N ];
			Arrays.fill( sz, 1 );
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
