package com.kempf.uva452;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kempf.contest.input.InputReader;
import com.kempf.graph.DiGraph;
import com.kempf.graph.GraphFactory;
import com.kempf.graph.algorithms.topological.DFSTopologicalSort;
import com.kempf.graph.algorithms.topological.TopologicalSort;
import com.kempf.graph.datastructures.SymbolTable;
import com.kempf.graph.datastructures.SymbolTableImpl;
import com.kempf.graph.edge.Edge;
import com.kempf.graph.edge.SimpleEdge;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		reader.readln();

		for ( int t = 0; t < T; ++t ) {
			if ( t > 0 ) {
				buffer.append( '\n' );
			}

			String line = null;
			SymbolTable table = new SymbolTableImpl();
			List<EdgeDescription> edges = new ArrayList<>();

			while ( ( line = reader.readln() ) != null ) {
				if ( line.trim().isEmpty() ) {
					break;
				}

				EdgeDescription ed = EdgeDescription.parse( line );
				table.addSymbol( ed.vertex );
				edges.add( ed );
			}

			getLongestPath( edges, table );
		}

		System.out.print( buffer );
	}

	private void getLongestPath( List<EdgeDescription> edges, SymbolTable table ) {
		DiGraph<Edge> G = getGraph( edges, table );

		int weights[] = new int[ table.getSymbolCount() ];
		Map<Integer, Integer> vertexToDays = new HashMap<>();
		for ( EdgeDescription e : edges ) {
			vertexToDays.put( table.getId( e.getVertex() ), e.getDays() );
			weights[table.getId( e.getVertex() )] = e.getDays();
		}

		TopologicalSort<Edge> topper = new DFSTopologicalSort<Edge>();
		List<Integer> partialOrder = topper.computePartialOrdering( G );
		Collections.reverse( partialOrder );

		for ( int v : partialOrder ) {
			for ( Edge w : G.adj( v ) ) {
				int to = w.to();
				int cost = vertexToDays.get( to );
				weights[to] = Math.max( weights[to], cost + weights[v] );
			}
		}

		buffer.append( Arrays.stream( weights ).max().getAsInt() ).append( '\n' );
	}

	private DiGraph<Edge> getGraph( List<EdgeDescription> edges, SymbolTable table ) {
		DiGraph<Edge> dag = GraphFactory.diGraph( 8 );
		dag = GraphFactory.diGraph( table.getSymbolCount() );

		for ( EdgeDescription e : edges ) {
			for ( int i = 0; i < e.prereqs.length(); ++i ) {
				dag.addEdge( new SimpleEdge( table.getId( String.valueOf( e.prereqs.charAt( i ) ) ), table.getId( e.vertex ) ) );
			}
		}

		return dag;
	}

	private static class EdgeDescription {
		public static EdgeDescription parse( String line ) {
			String[] chunks = line.split( "\\s+" );

			if ( chunks.length == 2 ) {
				return new EdgeDescription( chunks[0].trim(), Integer.parseInt( chunks[1].trim() ), "" );
			}

			return new EdgeDescription( chunks[0].trim(), Integer.parseInt( chunks[1].trim() ), chunks[2].trim() );
		}

		private String vertex;
		private int days;
		private String prereqs;

		public EdgeDescription( String vertex, int days, String prereqs ) {
			this.vertex = vertex;
			this.days = days;
			this.prereqs = prereqs;
		}

		public String getVertex() {
			return vertex;
		}

		public int getDays() {
			return days;
		}

	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
