package com.kempf.uva1184b;

import java.util.HashSet;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Collection;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.Stack;
import java.io.InputStream;
import java.util.ArrayList;
class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] seen;
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		for ( int t = 0; t < T; ++t ) {
			int V = reader.nextInt();
			int E = reader.nextInt();
			TopologicalSort<Edge> topper = new DFSTopologicalSort<>();
			DiGraph<Edge> dag = GraphFactory.diGraph( V );
			for ( int e = 0; e < E; ++e ) {
				dag.addEdge( new SimpleEdge( reader.nextInt() - 1, reader.nextInt() - 1 ) );
			}
			List<Integer> partialOrder = topper.computePartialOrdering( dag );
			Collections.reverse( partialOrder );
			seen = new int[ V ];
			Arrays.fill( seen, -1 );
			int troopers = 0;
			for ( int v : partialOrder ) {
				if ( seen[v] == -1 ) {
					++troopers;
					dfs( dag, v, troopers );
				}
			}
			buffer.append( troopers ).append( '\n' );
		}
		System.out.print( buffer );
	}
	private void dfs( DiGraph<Edge> G, int v, int trooper ) {
		seen[v] = trooper;
		for ( Edge e : G.adj( v ) ) {
			if ( seen[e.to()] == -1 ) {
				dfs( G, e.to(), trooper );
			}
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
/**
  * @since May 13, 2017
  * @author anacharsis
  */
private static enum AdjacenyListCollectionsType {
	Set, List;
}
/**
  * @since May 14, 2017
  * @author anacharsis
  */
public interface TopologicalSort<E extends Edge> {
	  public List<Integer> computePartialOrdering( DiGraph<E> G );
	  
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
private static class EdgeManagerSimpleFactory<E extends Edge> implements EdgeManagerFactory<E> {
	@Override
	public EdgeManager<E> getEdgeManager( int V, GraphTypeBuilder type ) {
		EdgeCollectionProviderFactory<E> providerFactory = new EdgeCollectionFactorySimple<E>();
		if ( type.isDirected() ) {
			if ( type.isMultiGraph() ) {
				return new DirectedEdgeManager<E>( V, providerFactory.getCollection( AdjacenyListCollectionsType.List ) );
			} else {
				return new DirectedEdgeManager<E>( V, providerFactory.getCollection( AdjacenyListCollectionsType.Set ) );
			}
		} else {
			if ( type.isMultiGraph() ) {
				return new UndirectedEdgeManager<E>( V, providerFactory.getCollection( AdjacenyListCollectionsType.List ) );
			} else {
				return new UndirectedEdgeManager<E>( V, providerFactory.getCollection( AdjacenyListCollectionsType.Set ) );
			}
		}
	}
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
public interface EdgeManagerFactory<E extends Edge> {
	public EdgeManager<E> getEdgeManager( int V, GraphTypeBuilder type );
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
private static abstract class AbstractEdgeManager<E extends Edge> implements EdgeManager<E> {
	private Collection<E>[] adj;
	private int V;
	private int E;
	protected CollectionProvider<E> collectionProvider;
	@SuppressWarnings( "unchecked" )
	public AbstractEdgeManager( int V, CollectionProvider<E> collectionProvider ) {
		this.V = V;
		this.collectionProvider = collectionProvider;
		adj = new Collection[ V ];
	}
	@Override
	public int V() {
		return V;
	}
	@Override
	public int E() {
		return E;
	}
	@Override
	public Collection<E> adj( int v ) {
		if ( v >= adj.length ) {
			expandAdj( v );
		}
		Collection<E> edges = adj[v];
		if ( edges == null ) {
			edges = adj[v] = collectionProvider.getCollection();
		}
		return edges;
	}
	@Override
	public void addEdge( E edge ) {
		Collection<E> adj = adj( edge.from() );
		int adjCt = adj.size();
		adj.add( edge );
		if ( adjCt != adj.size() ) {
			++E;
		}
	}
	@Override
	public void removeEdge( E edge ) {
		Collection<E> adj = adj( edge.from() );
		int adjCt = adj.size();
		adj.remove( edge );
		if ( adjCt != adj.size() ) {
			--E;
		}
	}
	@SuppressWarnings( "unchecked" )
	@Override
	public void removeVertex( int v ) {
		Collection<E> adj = adj( v );
		for ( E edge : adj ) {
			removeEdge( (E) edge.flip() );
		}
		adj.clear();
	}
	@SuppressWarnings( "unchecked" )
	private void expandAdj( int v ) {
		int newVertCount = Math.max( v, 2 * V() );
		Collection<E>[] newAdj = new Collection[ newVertCount ];
		System.arraycopy( adj, 0, newAdj, 0, V() );
		V = newVertCount;
		adj = newAdj;
	}
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
public interface CollectionProvider<E extends Edge> {
	public Collection<E> getCollection();
}
/**
  * @since Apr 24, 2017
  * @author anacharsis
  */
private static class SimpleEdge implements Edge {
	private final int from;
	private final int to;
	public SimpleEdge( int from, int to ) {
		this.from = from;
		this.to = to;
	}
	@Override
	public int from() {
		return from;
	}
	@Override
	public int to() {
		return to;
	}
	@Override
	public int other( int v ) {
		if ( v == from ) {
			return to;
		} else {
			return from;
		}
	}
	@Override
	public Edge flip() {
		return new SimpleEdge( to(), from() );
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + from;
		result = prime * result + to;
		return result;
	}
	@Override
	public boolean equals( Object obj ) {
		if ( this == obj )
			return true;
		if ( obj == null )
			return false;
		if ( getClass() != obj.getClass() )
			return false;
		SimpleEdge other = (SimpleEdge) obj;
		if ( from != other.from )
			return false;
		if ( to != other.to )
			return false;
		return true;
	}
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
private static class GraphTypeBuilder {
	private int typeMask;
	public GraphTypeBuilder addType( GraphType type ) {
		typeMask |= type.getMask();
		return this;
	}
	public GraphTypeBuilder build() {
		if ( !GraphType.isConsistent( typeMask ) ) {
			throw new RuntimeException( "Graph cannot be directed AND undirected" );
		}
		
		return this;
	}
	public boolean isDirected() {
		return GraphType.isDirected( typeMask );
	}
	public boolean isUndirected() {
		return GraphType.isUndirected( typeMask );
	}
	public boolean isMultiGraph() {
		return GraphType.isMultiGraph( typeMask );
	}
}
/**
  * @since May 14, 2017
  * @author anacharsis
  */
private static class DFSTopologicalSort<E extends Edge> implements TopologicalSort<E> {
	private boolean[] seen;
	private Stack<Integer> postorder;
	@Override
	public List<Integer> computePartialOrdering( DiGraph<E> G ) {
		seen = new boolean[ G.V() ];
		postorder = new Stack<Integer>();
		for ( int v = 0, V = G.V(); v < V; ++v ) {
			if ( !seen[v] ) {
				dfs( G, v );
			}
		}
		return new ArrayList<Integer>( postorder );
	}
	private void dfs( DiGraph<E> G, int v ) {
		seen[v] = true;
		for ( E edge : G.adj( v ) ) {
			if ( !seen[edge.to()] ) {
				dfs( G, edge.to() );
			}
		}
		postorder.add( v );
	}
}
/**
  * @since May 14, 2017
  * @author anacharsis
  */
private static class GraphFactory {
	//TODO - replace these instanceofs with reflection so that future types are supported
	public static <E extends Edge> Graph<E> copyEmpty( Graph<E> G ) {
		EdgeManager<E> em = null;
		if ( G instanceof AbstractGraph ) {
			em = ( (AbstractGraph<E>) G ).edges.createEmptyEdgeManager();
			if ( G instanceof SimpleGraph ) {
				return new SimpleGraph<E>( em );
			} else if ( G instanceof DiGraph ) {
				return new DiGraphImpl<E>( em );
			}
		}
		return null;
	}
	public static <E extends Edge> Graph<E> copy( Graph<E> G ) {
		return null;
	}
	public static <E extends Edge> Graph<E> graph( int V ) {
		EdgeManager<E> undirected = new EdgeManagerSimpleFactory<E>().getEdgeManager( V,
				new GraphTypeBuilder().addType( GraphType.Undirected ).build() );
		return new SimpleGraph<E>( undirected );
	}
	public static <E extends Edge> Graph<E> multiGraph( int V ) {
		EdgeManager<E> undirectedMulti = new EdgeManagerSimpleFactory<E>().getEdgeManager( V,
				new GraphTypeBuilder().addType( GraphType.Undirected ).addType( GraphType.MultiGraph ).build() );
		return new SimpleGraph<E>( undirectedMulti );
	}
	public static <E extends Edge> DiGraph<E> diGraph( int V ) {
		EdgeManager<E> directed = new EdgeManagerSimpleFactory<E>().getEdgeManager( V,
				new GraphTypeBuilder().addType( GraphType.Directed ).build() );
		return new DiGraphImpl<E>( directed );
	}
	public static <E extends Edge> DiGraph<E> multiDiGraph( int V ) {
		EdgeManager<E> directedMulti = new EdgeManagerSimpleFactory<E>().getEdgeManager( V,
				new GraphTypeBuilder().addType( GraphType.Directed ).addType( GraphType.MultiGraph ).build() );
		return new DiGraphImpl<E>( directedMulti );
	}
}
/**
  * @since May 11, 2017
  * @author anacharsis
  */
private static abstract class AbstractGraph<E extends Edge> implements Graph<E> {
	protected EdgeManager<E> edges;
	public AbstractGraph( EdgeManager<E> edges ) {
		this.edges = edges;
	}
	@Override
	public int V() {
		return edges.V();
	}
	@Override
	public int E() {
		return edges.E();
	}
	@Override
	public Collection<E> adj( int v ) {
		return edges.adj( v );
	}
	@Override
	public void addEdge( E edge ) {
		edges.addEdge( edge );
	}
	@Override
	public void removeEdge( E edge ) {
		edges.removeEdge( edge );
	}
	
}
/**
  * @since Apr 24, 2017
  * @author anacharsis
  */
public interface Edge {
	public int from();
	public int to();
	public int other( int v );
	
	public Edge flip();
	
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
public interface EdgeCollectionProviderFactory<E extends Edge> {
	public CollectionProvider<E> getCollection( AdjacenyListCollectionsType type );
}
/**
  * @since May 11, 2017
  * @author anacharsis
  */
public interface DiGraph<E extends Edge> extends Graph<E> {
	public DiGraph<E> reverse();
	
	public Collection<E> ins( int v );
	
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
private static class EdgeCollectionFactorySimple<E extends Edge> implements EdgeCollectionProviderFactory<E> {
	@Override
	public CollectionProvider<E> getCollection( AdjacenyListCollectionsType type ) {
		if ( type == AdjacenyListCollectionsType.Set ) {
			return new SetCollectionProvider<E>();
		} else if ( type == AdjacenyListCollectionsType.List ) {
			return new ListCollectionProvider<E>();
		} else {
			return new ListCollectionProvider<E>();
		}
	}
	private static class ListCollectionProvider<E extends Edge> implements CollectionProvider<E> {
		@Override
		public Collection<E> getCollection() {
			return new ArrayList<E>();
		}
	}
	private static class SetCollectionProvider<E extends Edge> implements CollectionProvider<E> {
		@Override
		public Collection<E> getCollection() {
			return new HashSet<E>();
		}
	}
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
private static class UndirectedEdgeManager<E extends Edge> extends AbstractEdgeManager<E> {
	public UndirectedEdgeManager( int V, CollectionProvider<E> collectionProvider ) {
		super( V, collectionProvider );
	}
	@Override
	public int E() {
		return super.E() / 2;
	}
	@SuppressWarnings( "unchecked" )
	@Override
	public void addEdge( E edge ) {
		super.addEdge( edge );
		super.addEdge( (E) edge.flip() );
	}
	@SuppressWarnings( "unchecked" )
	@Override
	public void removeEdge( E edge ) {
		super.removeEdge( edge );
		super.removeEdge( (E) edge.flip() );
	}
	@Override
	public EdgeManager<E> createEmptyEdgeManager() {
		return new UndirectedEdgeManager<E>( V(), collectionProvider );
	}
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
public interface EdgeManager<E extends Edge> {
	public int V();
	public int E();
	public Collection<E> adj( int v );
	public void addEdge( E edge );
	public void removeEdge( E edge );
	public void removeVertex( int v );
	public EdgeManager<E> createEmptyEdgeManager();
	
}
/**
  * @since Apr 24, 2017
  * @author anacharsis
  */
public interface Graph<E extends Edge> {
	public int V();
	public int E();
	public Collection<E> adj( int v );
	public void addEdge( E edge );
	public void removeEdge( E edge );
}
/**
  * @since Apr 24, 2017
  * @author anacharsis
  */
private static enum GraphType {
	Directed( 1 ), Undirected( 2 ), MultiGraph( 4 );
	public static boolean isConsistent( int compositeTypeMask ) {
		return ( isDirected( compositeTypeMask ) || isUndirected( compositeTypeMask ) )
				&& !( isDirected( compositeTypeMask ) && isUndirected( compositeTypeMask ) );
	}
	public static boolean isDirected( int compositeTypeMask ) {
		return ( compositeTypeMask & Directed.mask ) == Directed.mask;
	}
	public static boolean isUndirected( int compositeTypeMask ) {
		return ( compositeTypeMask & Undirected.mask ) == Undirected.mask;
	}
	public static boolean isMultiGraph( int compositeTypeMask ) {
		return ( compositeTypeMask & MultiGraph.mask ) == MultiGraph.mask;
	}
	public int getMask() {
		return mask;
	}
	private int mask;
	private GraphType( int mask ) {
		this.mask = mask;
	}
}
/**
  * @since May 11, 2017
  * @author anacharsis
  */
private static class SimpleGraph<E extends Edge> extends AbstractGraph<E> {
	public SimpleGraph( EdgeManager<E> edges ) {
		super( edges );
	}
}
/**
  * @since May 13, 2017
  * @author anacharsis
  */
private static class DirectedEdgeManager<E extends Edge> extends AbstractEdgeManager<E> {
	public DirectedEdgeManager( int V, CollectionProvider<E> collectionProvider ) {
		super( V, collectionProvider );
	}
	@Override
	public EdgeManager<E> createEmptyEdgeManager() {
		return new DirectedEdgeManager<E>( V(), collectionProvider );
	}
}
/**
  * @since May 14, 2017
  * @author anacharsis
  */
private static class DiGraphImpl<E extends Edge> extends AbstractGraph<E> implements DiGraph<E> {
	public DiGraphImpl( EdgeManager<E> edges ) {
		super( edges );
	}
	@Override
	public DiGraph<E> reverse() {
		return new DiGraphImpl<E>( reverseEdges() );
	}
	@Override
	public Collection<E> ins( int v ) {
		// TODO Auto-generated method stub
		return null;
	}
	@SuppressWarnings( "unchecked" )
	private EdgeManager<E> reverseEdges() {
		EdgeManager<E> reversed = edges.createEmptyEdgeManager();
		for ( int v = 0, V = V(); v < V; ++v ) {
			for ( E edge : adj( v ) ) {
				reversed.addEdge( (E) edge.flip() );
			}
		}
		return reversed;
	}
}
	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}
}

