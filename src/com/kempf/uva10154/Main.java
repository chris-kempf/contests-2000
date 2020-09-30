package com.kempf.uva10154;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Turtle[] X = load( reader );
		int N = X.length;
		Arrays.sort( X );

		long[] W = new long[ N ];
		int[] M = new int[ N + 1 ];
		int L = 0;

		for ( int i = 0; i < N; ++i ) {
			// Binary search for the largest positive j ≤ L
			// such that X[M[j]] <= X[i]
			int lo = 1;
			int hi = L;
			while ( lo <= hi ) {
				int mid = ( lo + hi ) / 2 + ( lo + hi ) % 2;

				Turtle cur = X[i];
				if ( canStack( cur, W[L] ) ) {
					lo = mid + 1;
				} else {
					hi = mid - 1;
				}
			}
			// After searching, lo is 1 greater than the
			// length of the longest prefix of X[i]
			int newL = lo;

			if ( newL <= L ) {
				long last = W[newL] - X[M[newL]].weight;

				if ( last + X[i].weight < W[newL] ) {
					M[newL] = i;
					W[newL] = last + X[i].weight;
				}
			}

			if ( newL > L ) {
				L = newL;
				M[newL] = i;
				W[newL] = W[newL - 1] + X[i].weight;
			}
		}

		buffer.append( L ).append( '\n' );
		System.out.print( buffer );
	}

	private boolean canStack( Turtle t, long weightAbove ) {
		return t.capacity >= weightAbove;
	}

	private Turtle[] load( InputReader reader ) {
		List<Turtle> ts = new ArrayList<>();

		while ( true ) {
			int W = reader.nextInt();
			int S = reader.nextInt();

			if ( W == -1 && S == -1 ) {
				break;
			}

			if ( S >= W ) {
				ts.add( new Turtle( W, S ) );
			}
		}

		return ts.toArray( new Turtle[ 0 ] );
	}

	private static class Turtle implements Comparable<Turtle> {
		private long weight;
		private long strength;
		private long capacity;

		public Turtle( long weight, long strength ) {
			this.weight = weight;
			this.strength = strength;

			capacity = strength - weight;
		}

		@Override
		public String toString() {
			return "Turtle [weight=" + weight + ", strength=" + strength + "]";
		}

		//		@Override
		//		public int compareTo( Turtle o ) {
		//			long dif = capacity - o.capacity;
		//
		//			if ( dif < 0 ) {
		//				return -1;
		//			} else if ( dif > 0 ) {
		//				return 1;
		//			}
		//
		//			dif = weight - o.weight;
		//			if ( dif < 0 ) {
		//				return -1;
		//			} else if ( dif > 0 ) {
		//				return 1;
		//			}
		//
		//			return 0;
		//		}

				@Override
				public int compareTo( Turtle o ) {
					long dif = strength - o.strength;
		
					if ( dif < 0 ) {
						return -1;
					} else if ( dif > 0 ) {
						return 1;
					}
		
					dif = weight - o.weight;
		
					if ( dif < 0 ) {
						return -1;
					} else if ( dif > 0 ) {
						return 1;
					}
		
					return 0;
				}

//		@Override
//		public int compareTo( Turtle o ) {
//			long dif = weight - o.weight;
//
//			if ( dif < 0 ) {
//				return -1;
//			} else if ( dif > 0 ) {
//				return 1;
//			}
//
//			dif = strength - o.strength;
//
//			if ( dif < 0 ) {
//				return -1;
//			} else if ( dif > 0 ) {
//				return 1;
//			}
//
//			return 0;
//		}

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
