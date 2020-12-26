package com.kempf.uva13103;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static long[] masks;

	static {
		masks = new long[ 64 ];
		masks[0] = 1;
		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		long N;

		while ( ( N = reader.nextLong() ) != -1 ) {
			int K = reader.nextInt();
			Set<Integer> ones = new HashSet<>();
			Set<Integer> zeros = new HashSet<>();
			Set<Integer> all = new HashSet<>();

			String bn = Long.toBinaryString( N );
			int len = bn.length();
			int[] ks = new int[ K ];

			for ( int k = 0; k < K; ++k ) {
				int idx = reader.nextInt();
				ks[k] = idx;
				int binaryStringIdx = len - idx - 1;

				if ( bn.charAt( binaryStringIdx ) == '1' ) {
					ones.add( idx );
				} else {
					zeros.add( idx );
				}
			}

			if ( ones.size() == K || zeros.size() == K ) {
				buffer.append( N ).append( '\n' );
				continue;
			}

			all.addAll( ones );
			all.addAll( zeros );
			long best = 0;
			boolean fillOnes = true;
			long start;
			int targ = ones.size();
			if ( ones.size() > zeros.size() ) {
				fillOnes = false;
				start = pack( N, all, true );
				targ = zeros.size();
			} else {
				start = pack( N, all, false );
			}

			CombinationGenerator combo = new CombinationGenerator( K, targ );
			int[] idxs = new int[ targ ];
			int[] flips = new int[ targ ];
			while ( combo.nextCombination( idxs ) ) {
				for ( int j = 0; j < targ; ++j ) {
					flips[j] = ks[idxs[j]];
				}

				long num = packArray( start, flips, fillOnes );
				if ( num % 7 == 0 ) {
					best = Math.max( best, num );
				}
			}

			buffer.append( best ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private long packArray( long N, int[] idx, boolean fillOne ) {
		for ( int i : idx ) {
			if ( fillOne ) {
				N |= masks[i];
			} else {
				if ( ( N & masks[i] ) == masks[i] ) {
					N ^= masks[i];
				}
			}
		}

		return N;
	}

	private long pack( long N, Set<Integer> idx, boolean fillOne ) {
		for ( int i : idx ) {
			if ( fillOne ) {
				N |= masks[i];
			} else {
				if ( ( N & masks[i] ) == masks[i] ) {
					N ^= masks[i];
				}
			}
		}

		//		System.out.println( Long.toBinaryString( N ) );
		return N;
	}

	private static class CombinationGenerator {
		private int n;
		private int m;
		private int[] a;
		private int i;

		public CombinationGenerator( int n, int m ) {
			this.n = n;
			this.m = m;

			init();
		}

		public boolean nextCombination( int[] ar ) {
			if ( a[0] < n - m + 1 ) {
				while ( i > 0 && a[i] == n - m + i ) {
					i--;
				}

				System.arraycopy( a, 0, ar, 0, m );
				a[i]++;
				while ( i < m - 1 ) {
					a[i + 1] = a[i] + 1;
					i++;
				}

				return true;
			} else {
				return false;
			}
		}

		private void init() {
			a = new int[ m ];
			for ( int i = 0; i < m; i++ ) {
				a[i] = i;
			}

			i = m - 1;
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
