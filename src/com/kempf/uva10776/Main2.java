package com.kempf.uva10776;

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

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Set<String> combos = new HashSet<>();
		StringBuilder aux = new StringBuilder();

		while ( true ) {
			String s = reader.next();

			if ( s == null || "-1".equals( s ) ) {
				break;
			}

			int r = reader.nextInt();
			String clean = clean( s, r );
			CombinationGenerator combo = new CombinationGenerator( clean.length(), r );
			int[] idxs = new int[ r ];
			combos.clear();

			while ( combo.nextCombination( idxs ) ) {
				aux.setLength( 0 );

				for ( int i : idxs ) {
					aux.append( clean.charAt( i ) );
				}

				combos.add( aux.toString() );
			}

			List<String> sorted = new ArrayList<>( combos );
			Collections.sort( sorted );
			for ( String str : sorted ) {
				buffer.append( str ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private String clean( String s, int r ) {
		int[] cts = new int[ 1000 ];
		StringBuilder buf = new StringBuilder();

		for ( char c : s.toCharArray() ) {
			if ( cts[c] < r ) {
				++cts[c];
				buf.append( c );
			}
		}

		char[] cs = buf.toString().toCharArray();
		Arrays.sort( cs );
		return new String( cs );
	}

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

	public class CombinationGenerator {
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
