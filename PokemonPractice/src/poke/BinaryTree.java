package poke;
import java.util.Queue;
public class BinaryTree {
	String name;
	BinaryTree Left;
	BinaryTree Rigth;
	public BinaryTree() {
		// TODO Auto-generated method stub
	}
	public BinaryTree(String name,BinaryTree l,BinaryTree r) {
		this.name=name;
		this.Left=l;
		this.Rigth=r;
	}
	public String get_name() {
		return this.name;
	}
	public BinaryTree get_left() {
		return this.Left;
	}
	public BinaryTree get_rigth() {
		return this.Rigth;
	}
	public void set_left(BinaryTree l) {
		this.Left = l;
	}
	public void set_rigth(BinaryTree r) {
		this.Left = r;
	}
	void showall(BinaryTree start) {
		//DFS走訪（深さ優先探索）
		if(start == null) {
			System.out.println(start.get_name());
			showall(start.Left);
			showall(start.Rigth);
		}
	}
	void bfs_showall() {
		//幅優先探索
       Queue<BinaryTree> 佇列 =
           new LinkedList<BinaryTree>();
       佇列.add(this);
       while (!佇列.isEmpty()) {
       	BinaryTree 目前 = 佇列.poll();
       	if(目前 != null) {
       		System.out.println(目前.get_name());
       		佇列.add(目前.Left);
       		佇列.add(目前.Rigth);
       	}else {
       		System.out.println(目前.get_name());
           }
       }
   }
	
	public static void main(String[] args) {
		BinaryTree 走路草=new BinaryTree("走路草",null,null);
		BinaryTree 臭臭花=new BinaryTree("臭臭花",null,null);
		走路草.set_left(臭臭花);
		BinaryTree 霸王花=new BinaryTree("霸王花",null,null);
		BinaryTree 美麗花=new BinaryTree("美麗花",null,null);
		臭臭花.set_rigth(霸王花);
		臭臭花.set_rigth(美麗花);
		走路草.showall(走路草);
		System.out.println();
		走路草.bfs_showall();
		
	}
}

