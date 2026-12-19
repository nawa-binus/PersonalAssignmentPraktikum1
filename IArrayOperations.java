/**
 * IArrayOperations
 */
record SearchResult<T>(int index, T value){}

public interface IArrayOperations<T extends Comparable<T>> {
    public String traversal();
    public SearchResult<T> linearSearch(T val);
    public SearchResult<T> binarySearch(T val);
    public void insert(int index, T input);
    public void remove(int index);
    public void sort();
}
