package com.kempf.uva10562;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		List<String> tree = new ArrayList<>();
		for ( int t = 0; t < T; ++t ) {
			tree.clear();

			String line = null;
			while ( !( line = reader.readln() ).startsWith( "#" ) ) {
				if ( !line.trim().isEmpty() ) {
					tree.add( line );
				}
			}

			discoverTree( toGrid( tree ) );
		}

		System.out.print( buffer );
	}

	private char[][] toGrid( List<String> tree ) {
		char[][] grid = new char[ tree.size() ][];
		int idx = 0;

		for ( String s : tree ) {
			grid[idx++] = s.toCharArray();

			for ( int i = 0; i < grid[idx - 1].length; ++i ) {
				if ( grid[idx - 1][i] == '#' ) {
					grid[idx - 1][i] = ' ';
				}
			}
		}

		return grid;
	}

	private void discoverTree( char[][] tree ) {
		if ( tree.length == 0 ) {
			buffer.append( "()\n" );
			return;
		}

		buffer.append( '(' );
		int i = 0;
		for ( ; i < tree[0].length; ++i ) {
			if ( tree[0][i] != ' ' ) {
				break;
			}
		}

		Stack<LeafRange> stack = new Stack<>();
		LeafRange r = getLeaf( tree, 0, i );

		if ( r != null ) {
			stack.add( r );
		}

		while ( !stack.isEmpty() ) {
			LeafRange cur = stack.pop();

			if ( !cur.printed ) {
				buffer.append( cur.name ).append( '(' );
				cur.printed = true;
			}

			boolean pushedCur = false;
			while ( cur.start != -1 && cur.start <= cur.end ) {
				if ( tree[cur.depth][cur.start] != ' ' ) {
					LeafRange next = getLeaf( tree, cur.depth, cur.start );
					++cur.start;
					stack.push( cur );
					stack.push( next );
					pushedCur = true;
					break;
				}

				++cur.start;
			}

			if ( !pushedCur && !cur.closed && ( cur.start == -1 || cur.start > cur.end ) ) {
				buffer.append( ')' );
				cur.closed = true;
			}
		}

		buffer.append( ')' ).append( '\n' );
	}

	private LeafRange getLeaf( char[][] tree, int depth, int idx ) {
		char name = tree[depth][idx];

		if ( depth + 1 < tree.length && idx < tree[depth + 1].length && tree[depth + 1][idx] == '|' ) {
			int start = idx;
			int end = idx;
			depth += 2;

			if ( depth >= tree.length ) {
				return new LeafRange( name );
			}
			while ( start >= 0 && tree[depth][start] == '-' ) {
				--start;
			}
			if ( start < 0 || tree[depth][start] != '-' ) {
				++start;
			}

			while ( end < tree[depth].length && tree[depth][end] == '-' ) {
				++end;
			}

			if ( end == tree[depth].length || tree[depth][end] != '-' ) {
				--end;
			}

			if ( depth + 1 < tree.length ) {
				return new LeafRange( name, depth + 1, Math.max( start, 0 ), Math.min( end, tree[depth + 1].length - 1 ) );
			}
		}

		return new LeafRange( name );
	}

	private static class LeafRange {
		private char name;
		private int depth;
		private int start = -1;
		private int end = -1;
		private boolean printed;
		private boolean closed;

		public LeafRange( char name ) {
			this.name = name;
		}

		public LeafRange( char name, int depth, int start, int end ) {
			this.name = name;
			this.depth = depth;
			this.start = start;
			this.end = end;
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
