package com.kempf.uva452b;

import java.util.Arrays;
import java.util.Collection;
import java.io.IOException;
import java.util.HashMap;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Map;
import java.io.BufferedReader;
import java.util.Collections;
import java.io.InputStream;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		IR reader = new IR( System.in );
		int T = reader.nextInt();
		reader.readln();
		for ( int t = 0; t < T; ++t ) {
			if ( t > 0 ) {
				buffer.append( '\n' );
			}
			String line = null;
			ST table = new STI();
			List<ED> edges = new ArrayList<>();
			while ( ( line = reader.readln() ) != null ) {
				if ( line.trim().isEmpty() ) {
					break;
				}
				ED ed = ED.parse( line );
				table.addSymbol( ed.v );
				edges.add( ed );
			}
			getLongestPath( edges, table );
		}
		System.out.print( buffer );
	}

	private void getLongestPath( List<ED> edges, ST table ) {
		DG<Edge> G = G( edges, table );
		int weights[] = new int[ table.getSymbolCount() ];
		Map<Integer, Integer> vertexToDays = new HashMap<>();
		for ( ED e : edges ) {
			vertexToDays.put( table.getId( e.getVertex() ), e.getDays() );
			weights[table.getId( e.getVertex() )] = e.getDays();
		}
		TS<Edge> topper = new TSI<Edge>();
		List<Integer> partialOrder = topper.po( G );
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

	private DG<Edge> G( List<ED> edges, ST table ) {
		DG<Edge> dag = diGraph( table.getSymbolCount() );
		for ( ED e : edges ) {
			for ( int i = 0; i < e.p.length(); ++i ) {
				dag.addEdge( new SE( table.getId( String.valueOf( e.p.charAt( i ) ) ), table.getId( e.v ) ) );
			}
		}
		return dag;
	}

	private static class ED {
		public static ED parse( String line ) {
			String[] chunks = line.split( "\\s+" );
			if ( chunks.length == 2 ) {
				return new ED( chunks[0].trim(), Integer.parseInt( chunks[1].trim() ), "" );
			}
			return new ED( chunks[0].trim(), Integer.parseInt( chunks[1].trim() ), chunks[2].trim() );
		}

		private String v;
		private int d;
		private String p;

		public ED( String v, int d, String p ) {
			this.v = v;
			this.d = d;
			this.p = p;
		}

		public String getVertex() {
			return v;
		}

		public int getDays() {
			return d;
		}
	}

	private static class EMSF<E extends Edge> implements EMF<E> {

		public EM<E> getEM( int V ) {
			return new DEM<E>( V, new ECFS<E>().getCollection( ALC.Set ) );
		}
	}

	public interface EMF<E extends Edge> {
		public EM<E> getEM( int V );
	}

	private static abstract class AEM<E extends Edge> implements EM<E> {
		private Collection<E>[] adj;
		private int V;
		private int E;
		protected CP<E> cp;

		public AEM( int V, CP<E> cp ) {
			this.V = V;
			this.cp = cp;
			adj = new Collection[ V ];
		}

		public int V() {
			return V;
		}

		public int E() {
			return E;
		}

		public Collection<E> adj( int v ) {
			Collection<E> edges = adj[v];
			if ( edges == null ) {
				edges = adj[v] = cp.gc();
			}
			return edges;
		}

		public void addEdge( E edge ) {
			Collection<E> adj = adj( edge.from() );
			int adjCt = adj.size();
			adj.add( edge );
			if ( adjCt != adj.size() ) {
				++E;
			}
		}

	}

	public interface CP<E extends Edge> {
		public Collection<E> gc();
	}

	public interface ST {
		public int getSymbolCount();

		public void addSymbol( String symbol );

		public String getSymbol( int id );

		public int getId( String symbol );

		public boolean containsId( int id );
	}

	private static class IR {
		private BufferedReader r;
		private StringTokenizer t;

		public IR( InputStream stream ) {
			r = new BufferedReader( new InputStreamReader( stream ) );
			t = null;
		}

		public String readln() throws IOException {
			return r.readLine();
		}

		public String next() {
			while ( t == null || !t.hasMoreTokens() ) {
				try {
					t = new StringTokenizer( r.readLine() );
				} catch ( Throwable e ) {
					return null;
				}
			}
			return t.nextToken();
		}

		public int nextInt() {
			String next = next();
			if ( next == null ) {
				return -1;
			}
			return Integer.parseInt( next );
		}
	}

	private static class TSI<E extends Edge> implements TS<E> {
		private boolean[] s;
		private Stack<Integer> po;

		public List<Integer> po( DG<E> G ) {
			s = new boolean[ G.V() ];
			po = new Stack<Integer>();
			for ( int v = 0, V = G.V(); v < V; ++v ) {
				if ( !s[v] ) {
					dfs( G, v );
				}
			}
			return new ArrayList<Integer>( po );
		}

		private void dfs( DG<E> G, int v ) {
			s[v] = true;
			for ( E edge : G.adj( v ) ) {
				if ( !s[edge.to()] ) {
					dfs( G, edge.to() );
				}
			}
			po.add( v );
		}
	}

	private static abstract class AG<E extends Edge> implements G<E> {
		protected EM<E> e;

		public AG( EM<E> edges ) {
			this.e = edges;
		}

		public int V() {
			return e.V();
		}

		public int E() {
			return e.E();
		}

		public Collection<E> adj( int v ) {
			return e.adj( v );
		}

		public void addEdge( E edge ) {
			e.addEdge( edge );
		}

	}

	public interface Edge {
		public int from();

		public int to();

		public int other( int v );

		public Edge flip();

	}

	public interface ECPF<E extends Edge> {
		public CP<E> getCollection( ALC type );
	}

	public interface DG<E extends Edge> extends G<E> {

	}

	private static class ECFS<E extends Edge> implements ECPF<E> {

		public CP<E> getCollection( ALC type ) {
			if ( type == ALC.Set ) {
				return new SCP<E>();
			} else if ( type == ALC.List ) {
				return new LCP<E>();
			} else {
				return new LCP<E>();
			}
		}

		private static class LCP<E extends Edge> implements CP<E> {

			public Collection<E> gc() {
				return new ArrayList<E>();
			}
		}

		private static class SCP<E extends Edge> implements CP<E> {

			public Collection<E> gc() {
				return new HashSet<E>();
			}
		}
	}

	public interface EM<E extends Edge> {
		public int V();

		public int E();

		public Collection<E> adj( int v );

		public void addEdge( E edge );

	}

	private static class DEM<E extends Edge> extends AEM<E> {
		public DEM( int V, CP<E> cp ) {
			super( V, cp );
		}

	}

	private static class DGI<E extends Edge> extends AG<E> implements DG<E> {
		public DGI( EM<E> edges ) {
			super( edges );
		}

	}

	private static enum ALC {
		Set, List;
	}

	public interface TS<E extends Edge> {
		public List<Integer> po( DG<E> G );

	}

	private static class SE implements Edge {
		private   int f;
		private int t;

		public SE( int from, int to ) {
			this.f = from;
			this.t = to;
		}

		public int from() {
			return f;
		}

		public int to() {
			return t;
		}

		public int other( int v ) {
			if ( v == f ) {
				return t;
			} else {
				return f;
			}
		}

		public Edge flip() {
			return new SE( to(), from() );
		}

		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + f;
			result = prime * result + t;
			return result;
		}

		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			SE other = (SE) obj;
			if ( f != other.f )
				return false;
			if ( t != other.t )
				return false;
			return true;
		}
	}

	private static class STI implements ST {
		private Map<String, Integer> ni = new HashMap<String, Integer>();
		private Map<Integer, String> in = new HashMap<Integer, String>();
		private int n;
		private int s;

		public STI() {
			this( 0 );
		}

		public STI( int startId ) {
			this.s = startId;
			this.n = startId;
		}

		public int getSymbolCount() {
			return n - s;
		}

		public void addSymbol( String symbol ) {
			getId( symbol );
		}

		public String getSymbol( int id ) {
			return in.get( id );
		}

		public int getId( String symbol ) {
			Integer id = ni.get( symbol );
			if ( id == null ) {
				id = n;
				ni.put( symbol, id );
				in.put( id, symbol );
				++n;
			}
			return id;
		}

		public boolean containsId( int id ) {
			return in.containsKey( id );
		}
	}

	public static <E extends Edge> DG<E> diGraph( int V ) {
		return new DGI<E>( new EMSF<E>().getEM( V ) );
	}

	public interface G<E extends Edge> {
		public int V();

		public int E();

		public Collection<E> adj( int v );

		public void addEdge( E edge );

	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}
}
