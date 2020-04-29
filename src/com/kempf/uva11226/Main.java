package com.kempf.uva11226;

import java.io.IOException;

import com.kempf.contest.input.InputReader;
import com.kempf.datastructures.SegmentTree;
import com.kempf.maths.primes.PrimeFactors;
import com.kempf.maths.primes.PrimeSieveSimple;
import com.kempf.maths.primes.Primes;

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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
