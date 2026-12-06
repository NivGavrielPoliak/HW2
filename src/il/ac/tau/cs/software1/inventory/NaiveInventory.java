package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] items;
    private int count;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	public NaiveInventory() {

		this.items = new Collectible[INITIAL_CAPACITY];
        this.count = 0;
	}

	@Override
	public void collect(Collectible collectible) {

		if (count == items.length)
		{
            Collectible[] newItems = new Collectible[items.length * 2];

            for (int i = 0; i < count; i++)
			{
                newItems[i] = items[i];
            }
            items = newItems;
        }

        items[count] = collectible;
        count++;
	}

	@Override
	public float getTotalWeight() {

		float totalWeight = 0.0f;
        for (int i = 0; i < count; i++)
		{
            totalWeight += items[i].getWeight();
        }
        return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return items;
	}
}
