package com.kempf.uva11226b;

import java.util.HashSet;
import java.util.List;
import java.util.StringTokenizer;
import java.util.function.BiFunction;
import java.util.Set;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.util.ArrayList;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] lsopf = new int[ 500_001 ];
	private SegmentTree tree;
	private Primes ps = new Primes( new PrimeSieveSimple().primesToN( 500_001 ) );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		init();
		int T = reader.nextInt();
		for ( int t = 0; t < T; ++t ) {
			int L = reader.nextInt();
			int R = reader.nextInt();
			if ( L > R ) {
				int temp = L;
				L = R;
				R = temp;
			}
			buffer.append( "Case #" ).append( t + 1 ).append( ":\n" );
			buffer.append( tree.query( L, R + 1 ) ).append( '\n' );
		}
		System.out.print( buffer );
	}

	private void init() {
		lsopf[1] = 1;
		for ( int p : ps.getPrimes() ) {
			lsopf[p] = 1;
		}
		for ( int i = 2; i < lsopf.length; ++i ) {
			calc( i );
		}
		tree = new SegmentTree( lsopf, ( a, b ) -> a > b ? a : b );
	}

	private void calc( int n ) {
		int steps = 0;
		int original = n;
		while ( true ) {
			++steps;
			PrimeFactors fs = PrimeFactors.factorize( n, ps );
			int next = fs.getFactors().stream().mapToInt( f -> f.getCount() * f.getFactor() ).sum();
			if ( next == n ) {
				lsopf[original] = steps;
				break;
			} else if ( lsopf[next] != 0 ) {
				lsopf[original] = steps + lsopf[next];
				break;
			}
			n = next;
		}
	}

	/**
	 * @since May 20, 2017 9:22:49 PM
	 * @author anacharis
	 */
	private static class PrimeFactors {
		public static PrimeFactors factorize( long num ) {
			int max = (int) Math.ceil( Math.sqrt( num ) );
			List<Factor> factors = new ArrayList<Factor>();
			for ( int i = 2; i <= max && num > 1; ++i ) {
				int occs = 0;
				while ( num % i == 0 ) {
					++occs;
					num /= i;
				}
				if ( occs > 0 ) {
					factors.add( new Factor( i, occs ) );
				}
			}
			if ( num != 1 ) {
				factors.add( new Factor( (int) num, 1 ) );
			}
			return new PrimeFactors( factors );
		}

		public static PrimeFactors factorize( long num, Primes primes ) {
			int root = (int) Math.ceil( Math.sqrt( num ) );
			List<Factor> factors = new ArrayList<Factor>();
			for ( int prime : primes.getPrimes() ) {
				int occs = 0;
				while ( num % prime == 0 ) {
					num /= prime;
					++occs;
				}
				if ( occs > 0 ) {
					factors.add( new Factor( prime, occs ) );
				}
				if ( num == 1 || prime > root || primes.isPrime( (int) num ) ) {
					break;
				}
			}
			if ( num != 1 ) {
				factors.add( new Factor( (int) num, 1 ) );
			}
			return new PrimeFactors( factors );
		}

		private static final Factor EMPTY = new Factor( 0, 0 );
		private List<Factor> factors = new ArrayList<Factor>();

		private PrimeFactors( List<Factor> factors ) {
			this.factors = factors;
		}

		public List<Factor> getFactors() {
			return factors;
		}

		public boolean isPrime() {
			return factors.isEmpty();
		}

		public int largestFactor() {
			return factors.stream().mapToInt( f -> f.getFactor() ).max().getAsInt();
		}

		public int factorCount( int factor ) {
			return factors.stream().filter( f -> f.getFactor() == factor ).findFirst().orElse( EMPTY ).getCount();
		}
	}

	/**
	 * @since May 20, 2017 9:03:37 PM
	 * @author anacharis
	 */
	public interface PrimeSieve {
		public List<Integer> primesToN( int N );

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

		private void buildTree() {
			for ( int i = sz - 1; i > 0; --i ) {
				tree[i] = op.apply( tree[i << 1], tree[i << 1 | 1] );
			}
		}
	}

	/**
	 * @since May 20, 2017 9:23:36 PM
	 * @author anacharis
	 */
	private static class Factor implements Comparable<Factor> {
		private final int factor;
		private final int count;

		public Factor( int factor, int count ) {
			this.factor = factor;
			this.count = count;
		}

		public int getFactor() {
			return factor;
		}

		public int getCount() {
			return count;
		}

		@Override
		public int compareTo( Factor o ) {
			return factor - o.factor;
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

	/**
	 * @since May 20, 2017 9:05:42 PM
	 * @author anacharis
	 */
	private static class PrimeSieveSimple implements PrimeSieve {
		@Override
		public List<Integer> primesToN( int N ) {
			boolean[] notPrime = new boolean[ N + 1 ];
			for ( int i = 3; i <= N; ++i ) {
				if ( !notPrime[i] ) {
					for ( int j = i + i; j <= N; j += i ) {
						notPrime[j] = true;
					}
				}
			}
			return collect( notPrime );
		}

		private List<Integer> collect( boolean[] notPrime ) {
			List<Integer> ps = new ArrayList<>();
			if ( notPrime.length > 2 ) {
				ps.add( 2 );
			}
			for ( int i = 3; i < notPrime.length; i += 2 ) {
				if ( !notPrime[i] ) {
					ps.add( i );
				}
			}
			return ps;
		}
	}

	/**
	 * @since May 20, 2017 9:32:17 PM
	 * @author anacharis
	 */
	private static class Primes {
		private List<Integer> primes;
		private Set<Integer> primeSet;

		public Primes( List<Integer> primes ) {
			this.primes = primes;
		}

		public List<Integer> getPrimes() {
			return primes;
		}

		public boolean isPrime( int num ) {
			if ( primeSet == null ) {
				primeSet = new HashSet<>( primes );
			}
			return primeSet.contains( num );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}
}
