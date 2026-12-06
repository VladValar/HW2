package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	private Collectible[] collArr;
	private int count;

	public NaiveInventory() {
		// TODO: implement
		this.collArr = new Collectible[INITIAL_CAPACITY];
		this.count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == collArr.length) {
			Collectible[] newCollArr = new Collectible[collArr.length * 2];
			for (int i = 0; i < collArr.length; i++) {
				newCollArr[i] = collArr[i];
			}
			collArr = newCollArr;
		}
		collArr[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for (int i = 0; i < count; i++) {
			totalWeight += collArr[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		// TODO: implement
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		// TODO: implement
		return collArr;
	}
}
