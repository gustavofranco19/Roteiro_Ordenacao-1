package sorting.simpleSorting;

import sorting.AbstractSorting;

import static util.Util.*;

/**
 * The selection sort algorithm chooses the smallest element from the array and
 * puts it in the first position. Then chooses the second smallest element and
 * stores it in the second position, and so on until the array is sorted.
 */
public class SelectionSort<T extends Comparable<T>> extends AbstractSorting<T> {

	private int encontrarIndexDoMenor(T[] array, int leftIndex, int rightIndex){
		int index = leftIndex;
		for(int i = leftIndex + 1; i <= rightIndex; i ++){
			if(array[i].compareTo(array[index]) < 0){
				index = i;
			}
		}
		return index;
	}

	@Override
	public void sort(T[] array, int leftIndex, int rightIndex) {
		for(int i = leftIndex; i <= rightIndex; i ++){
			int indexMin = encontrarIndexDoMenor(array, i, rightIndex);
			swap(array, indexMin, i);
		}
	}
}
