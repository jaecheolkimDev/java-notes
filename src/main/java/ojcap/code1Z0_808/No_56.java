package ojcap.code1Z0_808;
class MyException extends RuntimeException{}; 
public class No_56 {

	public static void main(String[] args) {
		try {
			method1();
		} catch(MyException e) {
			System.out.println("A");
		}
	}
	public static void method1() {
		try {
			// 2025-11-24 : 둘 다, 여기선 무조건 "B"만 출려됨.
//			throw Math.random() > 0.5 ? new MyException() : new RuntimeException();
			throw new MyException();
		} catch(RuntimeException re) {
			System.out.println("B");
		}
	}

}
