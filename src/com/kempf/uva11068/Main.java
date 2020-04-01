package com.kempf.uva11068;

import java.io.IOException;

import com.kempf.contest.input.InputReader;
import com.kempf.geo.lines.Intersection;
import com.kempf.geo.lines.Line;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int A;
		int B;
		int C;

		int D;
		int E;
		int F;

		while ( true ) {
			A = reader.nextInt();
			B = reader.nextInt();
			C = reader.nextInt();

			D = reader.nextInt();
			E = reader.nextInt();
			F = reader.nextInt();

			if ( A == 0 && B == 0 && C == 0 && D == 0 && E == 0 && F == 0 ) {
				break;
			}

			Line first = Line.fromStandardForm( A, B, C );
			Line second = Line.fromStandardForm( D, E, F );

			if ( A == 0 && B == 0 || D == 0 && E == 0 || first.vertical() && second.vertical() || first.horizontal() && second.horizontal()
					|| Math.abs( first.getSlope() - second.getSlope() ) < 1e-7 ) {

				buffer.append( "No fixed point exists.\n" );
			} else {
				Intersection i = Line.pointIntersection( first, second );
				buffer.append( String.format( "The fixed point is at %.2f %.2f.\n", i.getPoint().getXd(), i.getPoint().getYd() ) );
			}
		}

		System.out.print( buffer );
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
