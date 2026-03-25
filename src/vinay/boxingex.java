package vinay;
class boxingexample{
	void autoboxing(Integer a) {
		System.out.println(a);
	}
	void autounboxing(int b) {
		System.out.println(b);
	}
}
public class boxingex {
	public static void main(String[] args) {
		int a=10;
		Integer b=20;
		boxingexample obj = new boxingexample();
		obj.autoboxing(a);
		obj.autounboxing(b);
	}
}
