package sorting.variationsOfSelectionsort;

import sorting.AbstractSorting;
import static util.Util.*;

public class RecursiveSelectionSort<T extends Comparable<T>> extends
		AbstractSorting<T> {

	/**
	 * Implementação recursiva do selection sort. Você deve implementar apenas
	 * esse método sem usar nenhum outro método auxiliar (exceto
	 * Util.swap(array,int,int)). Para isso, tente definir o caso base do
	 * algoritmo e depois o caso indutivo, que reduz o problema para uma entrada
	 * menor em uma chamada recursiva. Seu algoritmo deve ter complexidade
	 * quadrática O(n^2).
	 */
	@Override
	public void sort(T[] array, int leftIndex, int rightIndex) {
		int indexDoMenor = leftIndex;
		if(array.length == 0 || leftIndex == rightIndex){
			// caso base
		} else {
			for(int i = leftIndex + 1; i <= rightIndex; i ++){
				if(array[i].compareTo(array[indexDoMenor]) < 0){
					indexDoMenor = i;
				}
			}
		swap(array, leftIndex, indexDoMenor);
		sort(array, leftIndex + 1, rightIndex);
		}	
	}
}
