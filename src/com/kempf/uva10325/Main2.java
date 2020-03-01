package com.kempf.uva10325;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int N = reader.nextInt();

			if ( N == -1 ) {
				break;
			}

			int M = reader.nextInt();
			int[] ms = new int[ M ];
			for ( int m = 0; m < M; ++m ) {
				ms[m] = reader.nextInt();
			}

			buffer.append( getOffLimitTicketCount( ms, N ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int getOffLimitTicketCount( int[] ms, int N ) {
		Arrays.sort( ms );
		int offs = findOffLimitTicketsInRange( ms[0], N );

		for ( int i = 1; i < ms.length; ++i ) {
			int iOffs = findOffLimitTicketsInRange( ms[i], N );

			for ( int j = 0; j < ms.length; ++j ) {
				if ( i != j ) {
					if ( ms[i] % ms[j] == 0 ) {
						iOffs = 0;
						continue;
					}

					iOffs -= findOffLimitTicketsInRange( lcm( ms[i], ms[j] ), N );
				}
			}

			offs += iOffs;
		}

		return N - offs;
	}

	private int lcm( int a, int b ) {
		return a * b / gcd( a, b );
	}

	private int gcd( int a, int b ) {
		if ( b == 0 ) {
			return a;
		}

		return gcd( b, a % b );
	}

	private int findOffLimitTicketsInRange( int div, int N ) {
		return N / div;
	}

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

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

		private static final Factor EMPTY = new Factor( 0, 0 );
		private List<Factor> factors = new ArrayList<Factor>();

		private PrimeFactors( List<Factor> factors ) {
			this.factors = factors;
		}

		public int getMultiples( PrimeFactors other ) {
			Set<Integer> uns = new HashSet<>();
			uns.addAll( this.getFactorSet() );
			uns.addAll( other.getFactorSet() );

			int fact = 1;
			for ( int f : uns ) {
				fact *= f;
			}
			return fact;
		}

		private Set<Integer> getFactorSet() {
			return factors.stream()
					.map( f -> f.getFactor() )
					.collect( Collectors.toSet() );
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
