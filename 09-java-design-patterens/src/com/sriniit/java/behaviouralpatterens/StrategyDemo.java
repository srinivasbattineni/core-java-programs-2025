package com.sriniit.java.behaviouralpatterens;

interface SortingStrategy {
    void sort(int[] numbers);
}


class BubbleSort implements SortingStrategy {
    @Override
    public void sort(int[] numbers) {
        System.out.println("Sorting using Bubble Sort...");
        int n = numbers.length;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n - i; j++) {
                if (numbers[j - 1] > numbers[j]) {
                    int temp = numbers[j - 1];
                    numbers[j - 1] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }
    }
}

class QuickSort implements SortingStrategy {
    @Override
    public void sort(int[] numbers) {
        System.out.println("Sorting using Quick Sort...");
        java.util.Arrays.sort(numbers); // delegate for simplicity
    }
}


class Sorter {
    private SortingStrategy strategy;

    public Sorter(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void sortNumbers(int[] numbers) {
        strategy.sort(numbers);
        System.out.println("Result: " + java.util.Arrays.toString(numbers));
    }
}

public class StrategyDemo {
    public static void main(String[] args) {
        int[] numbers = {5, 2, 9, 1, 3};

        // Use BubbleSort
        Sorter sorter = new Sorter(new BubbleSort());
        sorter.sortNumbers(numbers);

        // Switch to QuickSort at runtime
        sorter.setStrategy(new QuickSort());
        sorter.sortNumbers(new int[]{8, 4, 7, 2});
    }
}
