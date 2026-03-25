package vinay;
import java.util.*;
public class studentdetails {
	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<>();
		names.add("vinay");
		names.add("arjun");
		names.add("vijay");
		HashSet <String> codes = new HashSet<>();
		codes.add("CS31");
		codes.add("cs32");
		codes.add("cs33");
		Iterator<String> it = names.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println("sub codes");
		for(String s:codes)
			System.out.println(s);
	}
}
