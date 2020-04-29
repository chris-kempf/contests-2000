package com.kempf.uva12086;

import java.io.IOException;

import com.kempf.contest.input.InputReader;
import com.kempf.datastructures.SegmentTree;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int serial = 1;

		while ( ( N = reader.nextInt() ) != 0 ) {
			int[] ns = new int[ N ];
			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
			}

			if ( serial > 1 ) {
				buffer.append( '\n' );
			}
			
			buffer.append( "Case " ).append( serial++ ).append( ":\n" );
			SegmentTree tree = new SegmentTree( ns, ( a, b ) -> a + b );
			String op = null;

			do {
				op = reader.next().toUpperCase();

				switch ( op ) {
					case "S" :
						tree.update( reader.nextInt() - 1, reader.nextInt() );
						break;
					case "M" :
						int L = reader.nextInt() - 1;
						int R = reader.nextInt();
						buffer.append( tree.query( L, R ) ).append( '\n' );
				}
			} while ( !"END".equals( op ) );

		}

		System.out.print( buffer );
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
