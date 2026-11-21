package semester1.practice11;

public class SimpleArrayList {
    private Object[] data = new Object[10];
    private int size = 0;

    public void add(Object element) {
        if (size == data.length) {
            int newCapacity = data.length + (data.length >> 1);
            Object[] newData = new Object[newCapacity];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
        }
        data[size++] = element;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Індекс: " + index + ", size: " + size);
        }
        return data[index];
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return data.length;
    }
}
