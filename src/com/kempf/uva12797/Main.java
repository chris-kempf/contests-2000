package com.kempf.uva12797;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static int[] masks;

	static {
		masks = new int[ 20 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private static final int INF = 1000000;
	private static final int[] dr = new int[] { 1, 0, -1, 0 };
	private static final int[] dc = new int[] { 0, 1, 0, -1 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private char[][] graph;
	private int N;
	private boolean[] offlimits;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			N = reader.nextInt();

			if ( N == -1 ) {
				break;
			}

			boolean[] present = new boolean[ 128 ];
			graph = new char[ N ][];
			for ( int r = 0; r < N; ++r ) {
				graph[r] = reader.readln().trim().toCharArray();
				for ( char c : graph[r] ) {
					present[c] = true;
				}
			}

			if ( N == 1 ) {
				buffer.append( "-1\n" );
				continue;
			}

			Set<Integer> both = new HashSet<>();
			for ( int i = 0; i < 10; ++i ) {
				if ( present[i + 'a'] && present[i + 'A'] ) {
					both.add( i );
				}
			}

			int shortest = INF;

			if ( both.isEmpty() ) {
				offlimits = new boolean[ 128 ];
				shortest = bfs();
			} else {
				int[] bothIdx = new int[ both.size() ];
				int i = 0;
				for ( int idx : both ) {
					bothIdx[i++] = idx;
				}

				int states = 1 << bothIdx.length;
				for ( int s = 0; s < states; ++s ) {
					offlimits = new boolean[ 128 ];

					for ( int m = 0; m < bothIdx.length; ++m ) {
						int idx = bothIdx[m];

						if ( ( s & masks[m] ) == masks[m] ) {
							offlimits[idx + 'A'] = true;
						} else {
							offlimits[idx + 'a'] = true;
						}
					}

					int cur = bfs();
					shortest = Math.min( cur, shortest );
				}
			}

			if ( shortest == INF ) {
				buffer.append( -1 ).append( '\n' );
			} else {
				buffer.append( shortest + 1 ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int bfs() {
		if ( offlimits[graph[0][0]] ) {
			return INF;
		}
		
		int[][] dists = new int[ N ][ N ];
		for ( int n = 0; n < N; ++n ) {
			Arrays.fill( dists[n], INF );
		}

		Queue<State> q = new LinkedList<State>();
		q.add( new State( 0, 0, 0 ) );

		while ( !q.isEmpty() ) {
			State s = q.remove();

			if ( s.moves < dists[s.r][s.c] ) {
				dists[s.r][s.c] = s.moves;
				enqMoves( s, q );
			}
		}

		return dists[N - 1][N - 1];
	}

	private boolean canMoveTo( int r, int c ) {
		return r >= 0 && r < N && c >= 0 && c < N && !offlimits[graph[r][c]];
	}

	private void enqMoves( State cord, Queue<State> q ) {
		int r = cord.r;
		int c = cord.c;

		for ( int i = 0; i < dr.length; ++i ) {
			int nr = r + dr[i];
			int nc = c + dc[i];

			if ( canMoveTo( nr, nc ) ) {
				q.add( new State( nr, nc, cord.moves + 1 ) );
			}
		}
	}

	private static class State {
		private int r;
		private int c;
		private int moves;

		public State( int r, int c, int moves ) {
			this.r = r;
			this.c = c;
			this.moves = moves;
		}

	}

	static class InputReader {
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
