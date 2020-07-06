package com.kempf.uva1209;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Permuter<Character> perm = new KnuthLexicographicPermuter<Character>();

		String line = null;
		while ( ( line = reader.readln() ) != null ) {
			if ( "-1".equals( line ) ) {
				break;
			}

			line = line.trim();

			Character[] as = new Character[ line.length() ];
			for ( int i = 0; i < as.length; ++i ) {
				as[i] = line.charAt( i );
			}

			String pass = null;
			int maxMin = 0;

			for ( int i = 0; i < 10; ++i ) {
				perm.previousPermutation( as );
			}

			for ( int i = 0; i < 22; ++i ) {
				int min = minDif( as );
				String nextPass = s( as );

				if ( min > maxMin || ( min == maxMin && ( pass == null || nextPass.compareTo( pass ) < 0 ) ) ) {
					pass = nextPass;
					maxMin = min;
				}

				perm.nextPermutation( as );
			}

			buffer.append( pass ).append( maxMin ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private String s( Character[] as ) {
		String s = "";

		for ( char c : as ) {
			s += c;
		}

		return s;
	}

	private int minDif( Character[] cs ) {
		int min = Integer.MAX_VALUE;

		for ( int i = 0; i < cs.length - 1; ++i ) {
			min = Math.min( min, Math.abs( cs[i] - cs[i + 1] ) );
		}

		return min;
	}

	private static interface Permuter<T extends Comparable<T>> {

		public void nextPermutation( T[] items );

		public void previousPermutation( T[] items );

	}

	private static class KnuthLexicographicPermuter<T extends Comparable<T>> implements Permuter<T> {

		@Override
		public void nextPermutation( T[] as ) {
			if ( as.length == 1 ) {
				return;
			}

			//I.2 - find j
			int N = as.length - 1;
			int j = N - 1;
			while ( j >= 0 && as[j].compareTo( as[j + 1] ) >= 0 ) {
				--j;
			}

			if ( j < 0 ) {
				reverse( as );
				return;
			}

			//I.3 - increase aj
			T aj = as[j];
			int l = N;
			while ( l >= 0 && aj.compareTo( as[l] ) >= 0 ) {
				--l;
			}

			swap( j, l, as );

			//I.4 - reverse aj+1...an
			reverse( as, j + 1 );
		}

		@Override
		public void previousPermutation( T[] as ) {
			// Find index of the last element of the string 
			int n = as.length - 1;

			if ( n == 0 ) {
				return;
			}

			// Find largest index i such that str[i ? 1] > 
			// str[i] 
			int i = n;
			while ( i > 0 && as[i - 1].compareTo( as[i] ) <= 0 )
				i--;

			// if string is sorted in ascending order 
			// we're at the last permutation 
			if ( i <= 0 ) {
				reverse( as );
				return;
			}

			// Note - str[i..n] is sorted in ascending order 

			// Find rightmost element's index that is less 
			// than str[i - 1] 
			int j = i - 1;

			while ( j + 1 <= n && as[j + 1].compareTo( as[i - 1] ) <= 0 ) {
				j++;
			}

			swap( i - 1, j, as );

			// Reverse the substring [i..n] 
			reverse( as, i );
		}

		private void swap( int j, int l, T[] as ) {
			T temp = as[l];
			as[l] = as[j];
			as[j] = temp;
		}

		private void reverse( T[] as ) {
			reverse( as, 0 );
		}

		private void reverse( T[] as, int start ) {
			int n = as.length - 1;
			int k = start;

			while ( k < n ) {
				swap( k, n, as );
				++k;
				--n;
			}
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
