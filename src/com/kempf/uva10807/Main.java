package com.kempf.uva10807;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

class Main {
	private static int[] masks;

	static {
		masks = new int[ 10 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] * 2;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V;
		List<Edge> es = new ArrayList<>();

		while ( ( V = reader.nextInt() ) != 0 ) {
			int E = reader.nextInt();
			es.clear();

			for ( int e = 0; e < E; ++e ) {
				es.add( new Edge( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			MST best = mst( es, V );
			int cost = Integer.MAX_VALUE;
			Set<Edge> excluded = new HashSet<>();
			if ( best != null ) {
				int states = masks[best.es.length];

				for ( int state = 0; state < states; ++state ) {
					excluded.clear();

					for ( int j = 0; j < best.es.length; ++j ) {
						if ( ( state & masks[j] ) == masks[j] ) {
							excluded.add( best.es[j] );
						}
					}

					es.removeAll( excluded );

					MST cur = mst( es, V );
					if ( cur != null ) {
						int curCost = cur.cost;

						es.removeAll( Arrays.stream( cur.es ).collect( Collectors.toSet() ) );
						es.addAll( excluded );

						MST curCost2 = mst( es, V );
						if ( curCost2 != null ) {
							cost = Math.min( cost, curCost + curCost2.cost );
						}

						es.addAll( Arrays.stream( cur.es ).collect( Collectors.toSet() ) );
					} else {
						es.addAll( excluded );
					}
				}
			}

			buffer.append( cost != Integer.MAX_VALUE ? cost : "No way!" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private MST mst( List<Edge> es, int V ) {
		Collections.sort( es );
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
		private Edge[] es;
		private int cost;

		public MST( List<Edge> edgeSet, int cost ) {
			this.es = new Edge[ edgeSet.size() ];
			for ( int i = 0; i < es.length; ++i ) {
				es[i] = edgeSet.get( i );
			}

			this.cost = cost;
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
