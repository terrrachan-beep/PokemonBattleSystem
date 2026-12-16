package poke;

public class fib {
	public fib() {
	}
	//Array
	int f2(int n) {
		int[] arr = new int[n+1];
		for (int i=0;i<=n;i++) {
			
			if (i==1) {
				arr[i]=3;
			}
			else if (i==2) {
				arr[i]=5;
			}
			else if (i>2) {
				arr[i]=3*arr[i-1]-2*arr[i-2]+3;
			}
		}
		return arr[n];
	}
	
	//Recursive （再帰）
	int f(int n) {
		
		if (n==1) {
			return 3;
		}
		if (n==2) {
		return 5;
		}
		return 3 * f(n-1) -2 * f(n-2) + 3;
	}
	//Training(カウントダウン)
	static void training(int n) {
		if (n <= 0) {
		System.out.println(" 訓練完成！ "); 
		return;
		}
		System.out.println(n);
		training(n - 1);
	}
	
	public static void main(String[] args) {
		fib f1 = new fib();
		
		System.out.println("Array");
		System.out.println(f1.f2(5));
		
		System.out.println("Recursive");
		System.out.println(f1.f(5));
		
		System.out.println("Training");
		training(5);
	}
}
