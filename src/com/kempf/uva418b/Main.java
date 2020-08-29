package com.kempf.uva418b;

import java.util.Arrays;
import java.util.StringTokenizer;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String[] ms = new String[ 4 ];
		Permuter<String> perm = new KnuthLexicographicPermuter<String>();
		while ( true ) {
			ms[0] = reader.readln();
			if ( ms[0].charAt( 0 ) == 'Q' ) {
				break;
			}
			for ( int i = 1; i < ms.length; ++i ) {
				ms[i] = reader.readln();
			}
			Arrays.sort( ms );
			int bestScore = 0;
			for ( int i = 0; i < 24; ++i ) {
				//				System.out.println( String.format( "%s %s %s %s", ms[0], ms[1], ms[2], ms[3] ) );
				int pos = score( ms[0], ms[1], ms[2], ms[3] );
				bestScore = Math.max( pos, bestScore );
				perm.nextPermutation( ms );
			}
			buffer.append( bestScore ).append( '\n' );
		}
		System.out.print( buffer );
	}

	private int score( String hor1, String vert1, String hor2, String vert2 ) {
		int best = 0;
		for ( int h1 = 1; h1 < 11; ++h1 ) {
			for ( int v1 = 1; v1 < 11; ++v1 ) {
				if ( hor1.charAt( h1 ) == vert1.charAt( v1 ) ) {
					for ( int h2 = 1; h2 < 11; ++h2 ) {
						for ( int v2 = v1 + 2; v2 < 11; ++v2 ) {
							if ( hor2.charAt( h2 ) == vert1.charAt( v2 ) ) {
								int vertsToTry = 12 - Math.max( h1, h2 ) - 1;
								int vGap = v2 - v1;
								for ( int horizontalOffset = 2; horizontalOffset < vertsToTry; ++horizontalOffset ) {
									for ( int v3 = 1; v3 < 11 - vGap; ++v3 ) {
										if ( hor1.charAt( horizontalOffset + h1 ) == vert2.charAt( v3 )
												&& hor2.charAt( horizontalOffset + h2 ) == vert2.charAt( v3 + vGap ) ) {
											//											System.out.println( String.format( "%s %s %s %s", hor1, vert1, hor2, vert2 ) );
											//											System.out.println( String.format( "ul (%d, %d) ll (%d, %d ) ur (%d, %d) lr (%d, %d)", h1, v1, h2, v2,
											//													horizontalOffset + h1, v3, horizontalOffset + h2, v3 + vGap ) );
											best = Math.max( best, ( vGap - 1 ) * ( horizontalOffset - 1 ) );
										}
									}
								}
							}
						}
					}
				}
			}
		}
		return best;
	}

	/**
	  * @since Jul 6, 2020
	  * @author anacharsis
	  */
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

	/**
	  * @since May 14, 2017
	  * @author anacharsis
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

	/**
	  * @since Jul 4, 2020
	  * @author anacharsis
	  */
	public interface Permuter<T extends Comparable<T>> {
		public void nextPermutation( T[] items );

		public void previousPermutation( T[] items );
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}
}
