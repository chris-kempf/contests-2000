package com.kempf.uva12218b;

import java.util.HashSet;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Map;
import java.util.Set;
import java.io.IOException;
import java.util.HashMap;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.util.ArrayList;

class Main {
	private static int[] masks;
	static {
		masks = new int[ 8 ];
		masks[0] = 1;
		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] * 2;
		}
	}
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Map<String, Integer> keyToCt = init();
		int T = reader.nextInt();
		StringBuilder cur = new StringBuilder();
		Set<String> usedKeys = new HashSet<>();
		for ( int t = 0; t < T; ++t ) {
			String nums = reader.next();
			char[] ds = nums.toCharArray();
			int lim = nums.length();
			usedKeys.clear();
			int ps = 0;
			int max = 1 << nums.length();
			for ( int i = 1; i < max; ++i ) {
				cur.setLength( 0 );
				for ( int j = 0; j < lim; ++j ) {
					if ( ( masks[j] & i ) == masks[j] ) {
						cur.append( ds[j] );
					}
				}
				String key = getCanonicalRep( cur.toString() );
				if ( !usedKeys.contains( key ) ) {
					ps += keyToCt.getOrDefault( key, 0 );
					usedKeys.add( key );
				}
			}
			buffer.append( ps ).append( '\n' );
		}
		System.out.print( buffer );
	}

	private Map<String, Integer> init() {
		List<Integer> ps = new PrimeSieveSimple().primesToN( 10_000_000 );
		Map<String, Integer> pDigitsToPrimeCount = new HashMap<>();
		for ( int p : ps ) {
			String key = getCanonicalRep( String.valueOf( p ) );
			pDigitsToPrimeCount.put( key, pDigitsToPrimeCount.getOrDefault( key, 0 ) + 1 );
		}
		return pDigitsToPrimeCount;
	}

	private String getCanonicalRep( String p ) {
		char[] ds = p.toCharArray();
		Arrays.sort( ds );
		return new String( ds );
	}

	/**
	 * @since May 20, 2017 9:03:37 PM
	 * @author anacharis
	 */
	public interface PrimeSieve {
		public List<Integer> primesToN( int N );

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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}
}
