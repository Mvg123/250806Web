package nested;

public class A {
	class B{}
	// 중첩
	// 인스턴스 멤버 안에 클래스도 들어갈 수 있다.
	// A$B.class
	static class C{}
	// static도 마찬가지
	// A$C.class
	void method() {
		class D{
			int field1;
			static int field2;
		}
		D d1 = new D();
		d1.field1 = 700;
		D.field2 = 100;
	}
	public static void main(String[] ar) {
//		A a1 = new A();
//		B b1 = a1.new B();
		B b1 = new A().new B();
		
		A.C c1 = new A.C();
	}
}
