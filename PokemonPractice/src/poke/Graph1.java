package poke;
import java.util.ArrayList;
public class Graph1 {
		ArrayList<String> City=new ArrayList<>();
		int edge[][];
		public Graph1(String[] city) {
		for (int i = 0;i<city.length;i++) {
			this.City.add(city[i]);
		}
		this.edge = new int[city.length][city.length];
	}
	public void addedge(String c1,String c2) {
		int c1n = City.indexOf(c1);
		int c2n = City.indexOf(c2);
		this.edge[c1n][c2n];
		this.edge[c2n][c1n];
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String c1[]= {"真新鎮","華藍市","深灰市","常青市","枯葉市"};
		Graph1 g1=new Graph1(c1);
		g1.addedge("真新鎮");
		g1.addedge("華藍市");
		g1.addedge("深灰市");
		g1.addedge("常青市");
		g1.addedge("枯葉市");
	}
	
	public void bfs() {
	    boolean[] visited = new boolean[City.size()];

	    for (boolean i : visited) {
	        i = false;
	    }

	    int start = 3;

	    Queue<String> 佇列 =
	            new LinkedList<String>();

	    佇列.offer(City.get(start));
	    visited[start] = true;

	    while (!佇列.isEmpty()) {
	        String 目前 = 佇列.poll();

	        // 取出最前面的節點
	        System.out.println(目前);

	        for (int i = 0; i < City.size(); i++)

	
}

