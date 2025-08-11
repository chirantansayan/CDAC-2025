package collectionPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class random {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(0);
		
		System.out.println(list);
		
		Collections.sort(list);
		
		System.out.println(list);
	}

}
