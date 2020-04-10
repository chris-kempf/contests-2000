package com.kempf.uva12218;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.kempf.contest.input.InputReader;
import com.kempf.maths.primes.PrimeSieveSimple;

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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
