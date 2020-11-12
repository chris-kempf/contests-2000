package com.kempf.uva10128;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

import com.kempf.algorithms.perms.KnuthLexicographicPermuter;
import com.kempf.algorithms.perms.Permuter;

class Precalc {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Permuter<Integer> perm = new KnuthLexicographicPermuter<Integer>();

		long[][][] ans = new long[ 14 ][ 14 ][ 14 ];
		for ( int i = 1; i < 14; ++i ) {
			System.out.println( i );
			Integer[] ps = init( i );

			for ( long j = 0, lim = fact( i ); j < lim; ++j ) {
				try {
					perm.nextPermutation( ps );
					++ans[i][fromLeft( ps )][fromRight( ps )];
				} catch ( Throwable t ) {
					t.printStackTrace();
				}
			}
		}

		for ( int i = 0; i < ans.length; ++i ) {
			for ( int j = 0; j < ans.length; ++j ) {
				for ( int k = 0; k < ans.length; ++k ) {
					System.out.println( String.format( "%d %d %d : %d", i, j, k, ans[i][j][k] ) );
				}
			}
		}
		System.out.print( buffer );
	}

	private long fact( long n ) {
		long f = 1;

		for ( long i = 2; i <= n; ++i ) {
			f *= i;
		}

		return f;
	}

	private Integer[] init( int sz ) {
		Integer[] ps = new Integer[ sz ];

		for ( int i = 0; i < sz; ++i ) {
			ps[i] = i;
		}

		return ps;
	}

	private int fromLeft( Integer[] ps ) {
		int h = ps[ps.length - 1];
		int num = 1;

		for ( int i = ps.length - 2; i >= 0; --i ) {
			if ( ps[i] > h ) {
				++num;
				h = ps[i];
			}
		}

		return num;
	}

	private int fromRight( Integer[] ps ) {
		int h = ps[0];
		int num = 1;

		for ( int i = 1; i < ps.length; ++i ) {
			if ( ps[i] > h ) {
				++num;
				h = ps[i];
			}
		}

		return num;
	}

	public static void main( String args[] ) throws IOException {
		new Precalc().solve();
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
