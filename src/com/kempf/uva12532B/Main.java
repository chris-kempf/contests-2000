package com.kempf.uva12532B;

import java.util.StringTokenizer;
import java.util.function.BiFunction;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		while ( ( N = reader.nextInt() ) != -1 ) {
			int Q = reader.nextInt();
			int[] ns = new int[ N ];
			for ( int n = 0; n < N; ++n ) {
				ns[n] = signVal( reader.nextInt() );
			}
			SegmentTree segsey = new SegmentTree( ns, ( a, b ) -> a * b );
			while ( Q > 0 ) {
				String op = reader.next().toUpperCase();
				switch ( op ) {
					case "C" :
						segsey.update( reader.nextInt() - 1, signVal( reader.nextInt() ) );
						break;
					case "P" :
						buffer.append( sign( segsey.query( reader.nextInt() - 1, reader.nextInt(), 1 ) ) );
				}
				--Q;
			}
			buffer.append( '\n' );
		}
		System.out.print( buffer );
	}

	private char sign( int n ) {
		switch ( n ) {
			case 1 :
				return '+';
			case -1 :
				return '-';
			case 0 :
				return '0';
			default:
				return 0;
		}
	}

	private int signVal( int n ) {
		if ( n < 0 ) {
			return -1;
		} else if ( n > 0 ) {
			return 1;
		} else {
			return n;
		}
	}

	/**
	  * @since Apr 28, 2020
	  * @author anacharis
	  */
	private static class SegmentTree {
		private int[] tree;
		private int sz;
		private BiFunction<Integer, Integer, Integer> op;

		public SegmentTree( int[] values, BiFunction<Integer, Integer, Integer> op ) {
			sz = values.length;
			this.op = op;
			tree = new int[ sz * 2 ];
			System.arraycopy( values, 0, tree, sz, sz );
			buildTree();
		}

		public void update( int p, int value ) {
			tree[p + sz] = value;
			p = p + sz;
			// move upward and update parents 
			for ( int i = p; i > 1; i >>= 1 ) {
				tree[i >> 1] = op.apply( tree[i], tree[i ^ 1] );
			}
		}

		public int query( int l, int r ) {
			int res = 0;
			for ( l += sz, r += sz; l < r; l >>= 1, r >>= 1 ) {
				if ( ( l & 1 ) > 0 ) {
					res = op.apply( res, tree[l++] );
				}
				if ( ( r & 1 ) > 0 ) {
					res = op.apply( res, tree[--r] );
				}
			}
			return res;
		}

		public int query( int l, int r, int acc ) {
			int res = acc;
			for ( l += sz, r += sz; l < r; l >>= 1, r >>= 1 ) {
				if ( ( l & 1 ) > 0 ) {
					res = op.apply( res, tree[l++] );
				}
				if ( ( r & 1 ) > 0 ) {
					res = op.apply( res, tree[--r] );
				}
			}
			return res;
		}

		private void buildTree() {
			for ( int i = sz - 1; i > 0; --i ) {
				tree[i] = op.apply( tree[i << 1], tree[i << 1 | 1] );
			}
		}
	}

	/**
	  * @since May 14, 2017
	  * @author anacharis
	  */
	private static class InputReader {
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
				return Double.NEGATIVE_INFINITY;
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
