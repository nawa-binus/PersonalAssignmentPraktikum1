import java.util.Arrays;
import java.util.Objects;

/**
 * ArrayOperations
 */

public class ArrayOperations<T extends Comparable<T>> implements IArrayOperations<T>{
    private T[] data;

    ArrayOperations(T[] data) {
        this.data = data;
    }

	@Override
	public String traversal() {
	    String output = "[";
	    for(int i = 0; i < this.data.length; i++) {
			output += this.data[i];

			if (i != this.data.length - 1) {
			    output += ", ";
			} else {
			    output += "]";
			}
		}

		return output;
	}

	@Override
	public SearchResult<T> linearSearch(T val) {
	    for (int i = 0; i < this.data.length; i++) {
			if (Objects.equals(val, this.data[i])) {
			    return new SearchResult<T>(i, this.data[i]);
			}
		}
		return null;
	}

	@Override
	public SearchResult<T> binarySearch(T val) {
	    if (this.data.length == 0) {
			return null;
		}

		this.sort();

		int left = 0;
		int right = this.data.length - 1;

		while(left <= right) {
		    int mid = left + (right - left) / 2;

			int comparison = this.data[mid].compareTo(val);

			if (comparison == 0) {
			    return new SearchResult<T>(mid, this.data[mid]);
			} else if (comparison < 0) {
			    left = + mid + 1; // target -> search right half
			} else {
			    right = mid - 1; // target -> search left
			}
		}

		return null;
	}

	@Override
	public void insert(int index, T input) {
	    if (index < 0 || index > this.data.length) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.data.length);
		}

		T[] newArray = Arrays.copyOf(this.data, this.data.length + 1);

		newArray[index] = input;

		if (index > 0) {
		    System.arraycopy(this.data, 0, newArray, 0, index);
		}

		System.arraycopy(this.data, index, newArray, index + 1, this.data.length - index);

		this.data = newArray;
	}

	@Override
	public void remove(int index) {
	    T[] newArray = Arrays.copyOf(this.data, this.data.length - 1);

		System.arraycopy(this.data, index + 1, newArray, index, newArray.length - index);

		this.data = newArray;
	}

	@Override
	public void sort() {
	    Arrays.sort(this.data);
	}

}
