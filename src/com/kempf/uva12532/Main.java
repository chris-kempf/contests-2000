package com.kempf.uva12532;

import java.io.IOException;

import com.kempf.contest.input.InputReader;
import com.kempf.datastructures.SegmentTree;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			int Q = reader.nextInt();
			int[] ns = new int[ N ];

			for ( int n = 0; n < N; ++n ) {
				ns[n] = signVal( reader.nextInt() );
			}

			SegmentTree segsey = new SegmentTree( ns, ( a, b ) -> a * b );
			while ( Q > 0 ) {
				String op = reader.next().toUpperCase();

				switch ( op ) {
					case "C" :
						segsey.update( reader.nextInt() - 1, signVal( reader.nextInt() ) );
						break;
					case "P" :
						buffer.append( sign( segsey.query( reader.nextInt() - 1, reader.nextInt(), 1 ) ) );
				}
				--Q;
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private char sign( int n ) {
		switch ( n ) {
			case 1 :
				return '+';
			case -1 :
				return '-';
			case 0 :
				return '0';

			default:
				return 0;
		}

	}

	private int signVal( int n ) {
		if ( n < 0 ) {
			return -1;
		} else if ( n > 0 ) {
			return 1;
		} else {
			return n;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
