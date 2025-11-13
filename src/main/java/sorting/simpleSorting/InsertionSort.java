package sorting.simpleSorting;

import sorting.AbstractSorting;

import static util.Util.*;

/**
 * As the insertion sort algorithm iterates over the array, it makes the
 * assumption that the visited positions are already sorted in ascending order,
 * which means it only needs to find the right position for the current element
 * and insert it there.
 */
public class InsertionSort<T extends Comparable<T>> extends AbstractSorting<T> {

	private void insereOrdenado(T[] array, int leftIndex, int rightIndex){
		int i = rightIndex;
		while(i > leftIndex && array[i].compareTo(array[i - 1]) < 0){
			swap(array, i, i - 1);
			i = i - 1;
		}
	}

	@Override
	public void sort(T[] array, int leftIndex, int rightIndex) {
		for(int i = leftIndex + 1; i <= rightIndex; i ++){
			insereOrdenado(array, leftIndex, i);
		}
	}
}
