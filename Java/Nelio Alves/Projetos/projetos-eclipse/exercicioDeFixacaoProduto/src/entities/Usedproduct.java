package entities;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Usedproduct extends Product {

	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/YYYY");

	private Date manufacturedDate;

	public Usedproduct() {
	}

	public Usedproduct(String name, Double price, Date manufacturedDate) {
		super(name, price);
		this.manufacturedDate = manufacturedDate;
	}

	public Date getManufacturedDate() {
		return manufacturedDate;
	}

	public void setManufacturedDate(Date manufacturedDate) {
		this.manufacturedDate = manufacturedDate;
	}

	@Override
	public String priceTag() {
		return getName() + " (used) $ " + String.format("%.2f", getPrice()) + " (Manufactured date: "
				+ sdf.format(getManufacturedDate()) + ")";
	}

}
