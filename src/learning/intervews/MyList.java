package learning.intervews;

import java.util.Arrays;

public class MyList<T> {
    @Override
    public String toString() {
        return "MyList{" +
                "array=" + Arrays.toString(array) +
                ", size=" + size +
                '}';
    }

    private Object[] array;
    private int size;

    public MyList() {
        array = new Object[2];
    }

    public void add(T element) {
        ensurecapacity();
        array[size++] = element;
    }

    public void ensurecapacity() {
        if (size == array.length) {
            array = Arrays.copyOf(array,array.length*2);
        }
    }

    public void remove(int index) {
        if (index < 0 && index >= array.length) {
            throw new ArrayIndexOutOfBoundsException("Index value is more than array length");
        }
        System.arraycopy(array, index + 1, array, index, size - index - 1);
        size--;

    }
    public void addAll(T[] elements){

        for(T element:elements){
            add(element);
        }
    }
    public void removeAll(){
        array = new Object[2];
    }

    public static void main(String[] args) {
        MyList<Integer> list = new MyList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println(list.toString());
    }
}
