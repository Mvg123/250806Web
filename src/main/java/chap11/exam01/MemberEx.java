package chap11.exam01;

public class MemberEx {

	
	public static void main (String[] args) {
		Member obj1 = new Member("blue");
		Member obj2 = new Member("blue");
		Member obj3 = new Member("red");
		
		//해시코드: 객체의 메모리 번지를 이용해 만들어 리턴
		System.out.println(obj1.hashCode());
		System.out.println(obj2.hashCode());
		System.out.println(obj3.hashCode());
		
		System.out.println(obj2.id.hashCode());
		System.out.println(obj3.id.hashCode());
		
		if (obj1.equals(obj2)) {
			System.out.println("같다");
		}else {
			System.out.println("다르다");
		}
		
		if (obj1.equals(obj3)) {
			System.out.println("같다");
		}else {
			System.out.println("다르다");
		}
	}
}
