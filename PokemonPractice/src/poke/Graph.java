package poke;
import java.io.*;
import java.util.*;
public class Graph {
	ArrayList<String> City=new ArrayList<>();
	ArrayList<ArrayList<Integer>> edge
	=new ArrayList<>();
	public Graph() {
		// TODO Auto-generated constructor stub
	}
	public void addCity(String cityname) {
		this.City.add(cityname);
	}
	public void addedge(String c1,String c2) {
		int c1n = this.City.indexOf(c1);
		int c2n = this.City.indexOf(c2);
		ArrayList<Integer> e1 = new ArrayList<Integer>();
		e1.add(c1n);
		e1.add(c2n);
		ArrayList<Integer> e2 = new ArrayList<Integer>();
		e1.add(c2n);
		e1.add(c1n);
		this.edge.add(e2);
	}
	public void bfs() {
	    int start = 0;
	    boolean visited[] = new boolean[City.size()];
	    Queue<String> 佇列 = new LinkedList<String>();

	    佇列.add(City.get(start));
	    visited[start] = true;
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Graph g1  = new Graph();
		g1.addCity("真新鎮");
		g1.addCity("華藍市");
		g1.addCity("深灰市");
		g1.addCity("常青市");
		g1.addCity("枯葉市");
		g1.addCity("真新鎮","華藍市");
		g1.addCity("真新鎮","深灰市");
		g1.addCity("真新鎮","常青市");
		g1.addCity("華藍市","深灰市");
		g1.addCity("常青市","深灰市");
		g1.addCity("枯葉市","深灰市");
		g1.addCity("常青市","枯葉市");
	}
}

