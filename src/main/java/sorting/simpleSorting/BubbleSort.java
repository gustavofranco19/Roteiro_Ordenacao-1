package sorting.simpleSorting;

import sorting.AbstractSorting;

import static util.Util.*;

/**
 * The bubble sort algorithm iterates over the array multiple times, pushing big
 * elements to the right by swapping adjacent elements, until the array is
 * sorted.
 */
public class BubbleSort<T extends Comparable<T>> extends AbstractSorting<T> {

	@Override
	public void sort(T[] array, int leftIndex, int rightIndex) {
		boolean trocou = true;
		int n = rightIndex;
		while(trocou){
			trocou = false;
			for(int i = leftIndex; i < n; i ++){
				if(array[i].compareTo(array[i + 1]) > 0){
					swap(array, i, i + 1);
					trocou = true;
				}
			}
			n = n - 1;
		}
	}
}
