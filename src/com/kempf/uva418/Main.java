package com.kempf.uva418;

import java.io.IOException;
import java.util.Arrays;

import com.kempf.algorithms.perms.KnuthLexicographicPermuter;
import com.kempf.algorithms.perms.Permuter;
import com.kempf.contest.input.InputReader;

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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
