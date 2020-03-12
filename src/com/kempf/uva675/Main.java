package com.kempf.uva675;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.kempf.contest.input.InputReader;
import com.kempf.geo.Point;
import com.kempf.geo.PointFactory;
import com.kempf.geo.algorithms.ConvexHull;
import com.kempf.geo.algorithms.StackBasedConvexHull;
import com.kempf.geo.lines.shapes.ConvexPolygon;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private ConvexHull huller = new StackBasedConvexHull();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		String point = null;
		List<Point> points = new ArrayList<>();
		boolean didOne = false;
		boolean done = false;

		while ( !done ) {
			point = reader.readln();

			if ( point == null || "done".equals( point ) ) {
				point = "";
				done = true;
			}

			point = point.trim();
			if ( point.isEmpty() ) {
				if ( didOne ) {
					buffer.append( '\n' );
				}

				findHull( points );
				points.clear();
			} else {
				String[] xy = point.split( "," );
				points.add( PointFactory.point( Integer.parseInt( xy[0].trim() ), Integer.parseInt( xy[1].trim() ) ) );
			}

			didOne = true;
		}

		System.out.print( buffer );
	}

	private void findHull( List<Point> ps ) {
		ConvexPolygon hull = huller.getHull( ps );
		List<Point> hullPs = hull.getPoints();

		int i = findStartingIndex( ps, hullPs );

		int pts = hullPs.size();
		int printed = 0;
		while ( printed <= pts ) {
			Point next = hullPs.get( i );

			++i;
			i %= pts;
			++printed;

			buffer.append( next.getXi() ).append( ", " ).append( next.getYi() ).append( '\n' );
		}
	}

	private int findStartingIndex( List<Point> allPs, List<Point> hullPs ) {
		Set<Point> hullSet = new HashSet<>( hullPs );

		for ( int i = 0, lim = allPs.size(); i < lim; ++i ) {
			if ( hullSet.contains( allPs.get( i ) ) ) {
				Point start = allPs.get( i );

				for ( int j = 0, hlim = hullPs.size(); j < hlim; ++j ) {
					if ( start.equals( hullPs.get( j ) ) ) {
						return j;
					}
				}
			}
		}

		return 0;
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
