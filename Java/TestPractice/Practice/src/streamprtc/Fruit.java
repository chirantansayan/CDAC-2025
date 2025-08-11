package streamprtc;

import java.util.Objects;

public class Fruit implements Comparable<Fruit> {

	private String fruitName;
	private String fruitColour;
	private String fruitTaste;
	private Double fruitPrice;
	
	public Fruit() {

	}

	public Fruit(String fruitName, String fruitColour, String fruitTaste, Double fruitPrice) {
		super();
		this.fruitName = fruitName;
		this.fruitColour = fruitColour;
		this.fruitTaste = fruitTaste;
		this.fruitPrice = fruitPrice;
	}

	public String getFruitName() {
		return fruitName;
	}

	public void setFruitName(String fruitName) {
		this.fruitName = fruitName;
	}

	public String getFruitColour() {
		return fruitColour;
	}

	public void setFruitColour(String fruitColour) {
		this.fruitColour = fruitColour;
	}

	public String getFruitTaste() {
		return fruitTaste;
	}

	public void setFruitTaste(String fruitTaste) {
		this.fruitTaste = fruitTaste;
	}

	public Double getFruitPrice() {
		return fruitPrice;
	}

	public void setFruitPrice(Double fruitPrice) {
		this.fruitPrice = fruitPrice;
	}
	
	@Override
	public int compareTo(Fruit f) {
		return this.fruitPrice.compareTo(f.fruitPrice);
	}

	@Override
	public int hashCode() {
		return Objects.hash(fruitColour, fruitName, fruitPrice, fruitTaste);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Fruit other = (Fruit) obj;
		return Objects.equals(fruitColour, other.fruitColour) && Objects.equals(fruitName, other.fruitName)
				&& Objects.equals(fruitPrice, other.fruitPrice) && Objects.equals(fruitTaste, other.fruitTaste);
	}

	@Override
	public String toString() {
		return "Fruit [fruitName=" + fruitName + ", fruitColour=" + fruitColour + ", fruitTaste=" + fruitTaste
				+ ", fruitPrice=" + fruitPrice + "]";
	}
	
	
	
	
	
}
