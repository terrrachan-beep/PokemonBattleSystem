
package poke;

import java.util.*;

public class Graph {

    ArrayList<String> City = new ArrayList<>();
    ArrayList<ArrayList<Integer>> edge = new ArrayList<>();

    public Graph() {
    }

    // 都市を追加
    public void addCity(String cityname) {
        this.City.add(cityname);
        this.edge.add(new ArrayList<Integer>());
    }

    // 一方向の道路を追加（有向グラフ）
    public void addedge(String c1, String c2) {
        int c1n = this.City.indexOf(c1);
        int c2n = this.City.indexOf(c2);

        if (c1n == -1 || c2n == -1 || c1n == c2n) {
            return;
        }

        if (!edge.get(c1n).contains(c2n)) {
            edge.get(c1n).add(c2n);
        }
    }

    // 接続されている都市を取得
    public ArrayList<Integer> get_connect(String cityname) {
        int cityn = this.City.indexOf(cityname);

        if (cityn == -1) {
            return new ArrayList<Integer>();
        }

        return edge.get(cityn);
    }

    // BFS：幅優先探索
    public void bfs() {
        int start = 0;

        boolean visited[] = new boolean[City.size()];

        Queue<Integer> 佇列 = new LinkedList<Integer>();

        佇列.add(start);
        visited[start] = true;

        while (!佇列.isEmpty()) {

            int 目前 = 佇列.poll();

            System.out.println(City.get(目前));

            for (int item : edge.get(目前)) {

                if (visited[item] == false) {
                    visited[item] = true;
                    佇列.add(item);
                }
            }
        }
    }

    // DFS：深さ優先探索
    public void dfs() {
        int start = 3;

        boolean visited[] = new boolean[City.size()];

        Stack<Integer> 堆疊 = new Stack<Integer>();

        堆疊.push(start);

        while (!堆疊.isEmpty()) {

            int 目前 = 堆疊.pop();

            if (visited[目前]) {
                continue;
            }

            visited[目前] = true;

            System.out.println(City.get(目前));

            ArrayList<Integer> neighbors = edge.get(目前);

            for (int i = neighbors.size() - 1; i >= 0; i--) {

                int item = neighbors.get(i);

                if (!visited[item]) {
                    堆疊.push(item);
                }
            }
        }
    }

    public static void main(String[] args) {

        Graph g1 = new Graph();

        // 都市を追加（資料33ページの番号順）
        g1.addCity("真新鎮"); // 0
        g1.addCity("常青市"); // 1
        g1.addCity("深灰市"); // 2
        g1.addCity("華藍市"); // 3
        g1.addCity("枯葉市"); // 4
        g1.addCity("玉虹市"); // 5
        g1.addCity("金黃市"); // 6

        // 一方向の道路を追加
        g1.addedge("真新鎮", "常青市");
        g1.addedge("常青市", "深灰市");

        g1.addedge("深灰市", "華藍市");
        g1.addedge("深灰市", "枯葉市");
        g1.addedge("深灰市", "玉虹市");

        g1.addedge("華藍市", "真新鎮");
        g1.addedge("枯葉市", "金黃市");
        g1.addedge("玉虹市", "金黃市");

        System.out.println("===== BFS =====");
        g1.bfs();

        System.out.println("===== DFS =====");
        g1.dfs();
    }
}




//package poke;
//import java.io.*;
//import java.util.*;
//public class Graph {
//	ArrayList<String> City=new ArrayList<>();
//	ArrayList<ArrayList<Integer>> edge
//	=new ArrayList<>();
//	public Graph() {
//		// TODO Auto-generated constructor stub
//	}
//	public void addCity(String cityname) {
//		this.City.add(cityname);
//	}
//	public void addedge(String c1,String c2) {
//		int c1n = this.City.indexOf(c1);
//		int c2n = this.City.indexOf(c2);
//		ArrayList<Integer> e1 = new ArrayList<Integer>();
//		e1.add(c1n);
//		e1.add(c2n);
//		ArrayList<Integer> e2 = new ArrayList<Integer>();
//		e1.add(c2n);
//		e1.add(c1n);
//		this.edge.add(e2);
//	}
//	
//	public ArrayList<Integer> get_connect(String Cityn) {
//	    ArrayList<Integer> list =
//	            new ArrayList<Integer>();
//
//	    for (ArrayList<Integer> e:edge) {
//	    	if (e.get(0)==
//	    			this.City.indexOf(Cityn)) {
//	    		list.add(e.get(1));
//	    	}
//	    }
//	    return list;
//	}
//
//	public void bfs() {
//	    int start = 0;
//	    boolean visited[] = new boolean[City.size()];
//	    Queue<String> 佇列 = new LinkedList<String>();
//
//	    佇列.add(City.get(start));
//	    visited[start] = true;
//
//	    while (!佇列.isEmpty()) {
//	        String 目前 = 佇列.poll();  // 取り出す
//	        System.out.println(目前);
//
//	        for (int item : get_connect(目前)) {
//	            { // 把它的子節點排到佇列後面
//	                if (visited[item] == false) {
//	                    visited[item] = true;
//	                    佇列.add(City.get(item));
//	                }
//	            }
//	        }
//	    }
//
//	    public void dfs() {
//	        int start = 3;
//	        boolean visited[] = new boolean[City.size()];
//
//	        Stack<String> 堆疊 = new Stack<String>();
//
//	        堆疊.push(City.get(start));
//
//	        while (!堆疊.isEmpty()) {
//	            String 目前 = 堆疊.pop();
//
//	            if (visited[City.indexOf(目前)])
//	                continue;
//
//	            visited[City.indexOf(目前)] = true;
//
//	            System.out.println(目前);
//
//	            for (int item : get_connect(目前)) {
//	                if (!visited[item]) {
//	                    堆疊.push(City.get(item));
//	                }
//	            }
//	        }
//	    }
//
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Graph g1  = new Graph();
//		g1.addCity("真新鎮");
//		g1.addCity("華藍市");
//		g1.addCity("深灰市");
//		g1.addCity("常青市");
//		g1.addCity("枯葉市");
//		g1.addCity("真新鎮","華藍市");
//		g1.addCity("真新鎮","深灰市");
//		g1.addCity("真新鎮","常青市");
//		g1.addCity("華藍市","深灰市");
//		g1.addCity("常青市","深灰市");
//		g1.addCity("枯葉市","深灰市");
//		g1.addCity("常青市","枯葉市");
//	}
//}

