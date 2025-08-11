package streamprtc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FruitTester {

	public static void main(String[] args) {
		
		List<Fruit> list = new ArrayList<>();
		list.add(new Fruit("Apple","Red","Sour",240.00));
		list.add(new Fruit("Mango","Red","Sweet",200.00));
		list.add(new Fruit("Watermelon","Green","Sour",240.00));
		list.add(new Fruit("Apple","Red","Sour",245.00));
		
		list.stream()
		.sorted().forEach(System.out::println);
		list.stream()
		.sorted(Comparator.comparing(Fruit::getFruitName).thenComparing(Fruit::getFruitPrice))
		.forEach(System.out::println);
		
		Set<Fruit> fruitSet = list.stream()
				.collect(Collectors.toSet());
		System.out.println(fruitSet);
		
		list.stream()
		.filter((s)->(s.getFruitColour().equals("Red")))
		.forEach(System.out::println);
		
		
	}
	

	
}
