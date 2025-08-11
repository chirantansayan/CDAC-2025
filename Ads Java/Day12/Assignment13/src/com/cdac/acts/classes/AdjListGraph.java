package com.cdac.acts.classes;

import com.cdac.acts.interfaces.Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class AdjListGraph implements Graph {
	class EdgeInfo {
		int adjVertex;
		int weight;
		
		public EdgeInfo(int v, int w) {
			adjVertex = v;
			weight = w;
		}
	}

	List<List<EdgeInfo>> adjList;
	int vertexCount;
	boolean isDirected;

	public AdjListGraph(int n) {
		
		vertexCount = n;
		
		adjList = new ArrayList<>(vertexCount);
		for (int i = 0; i < vertexCount; ++i) {
			adjList.add(new ArrayList<>());
		}
	}

	@Override
	public void addEdge(int u, int v) {
		addEdge(u, v);
	}

	@Override
	public void printBFS(int startVertex) {
		Boolean[] visited = new Boolean[vertexCount];
		Queue <Integer> queue = new LinkedList<>();
		visited[startVertex] = true;
		queue.add(startVertex);
		
		while(!queue.isEmpty())
		{
			int vertex = queue.poll();
			System.out.println(vertex+" ");
			for(int neighbour : adjList.get(vertex)) {
				if(!visited[neighbour]) {
					visited[neighbour] = true;
					queue.add(neighbour);
				}
			}
		}
	}
		public static void main(String[] args) {
	        AdjListGraph graph = new AdjListGraph(5);
	        graph.addEdge(0, 1);
	        graph.addEdge(0, 2);
	        graph.addEdge(1, 3);
	        graph.addEdge(2, 4);
	        System.out.println("BFS Traversal:");
	        graph.printBFS(0);
	}
}
