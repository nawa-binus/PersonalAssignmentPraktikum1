import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/**
 * ArrayListOperations
 */
public class ArrayListOperations<T extends Comparable<T>> implements IArrayOperations<T> {

    private ArrayList<T> data;

    ArrayListOperations(ArrayList<T> data) {
        this.data = data;
    }

	@Override
	public String traversal() {
    	String output = "[";
        for(int i = 0; i < this.data.size(); i++) {
            output += this.data.get(i);

            if (i != this.data.size() - 1) {
               output += ", ";
            } else {
               output += "]";
            }
        }

        return output;
	}

	@Override
	public SearchResult<T> linearSearch(T val) {
        for (int i = 0; i < this.data.size(); i++) {
            if (Objects.equals(val, this.data.get(i))) {
               return new SearchResult<T>(i, this.data.get(i));
            }
        }

        return null;
	}

	@Override
	public SearchResult<T> binarySearch(T val) {
    	if (this.data.size() == 0) {
            return null;
        }

        this.sort();

        int left = 0;
        int right = this.data.size() - 1;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            int comparison = this.data.get(mid).compareTo(val);

            if (comparison == 0) {
               return new SearchResult<T>(mid, this.data.get(mid));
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
	    this.data.add(index, input);
	}

	@Override
	public void remove(int index) {
	    this.data.remove(index);
	}

	@Override
	public void sort() {
	    Collections.sort(this.data);
	}

}
