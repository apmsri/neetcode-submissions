class DynamicArray {

    int[] arr;
    int size = 0;

    public DynamicArray(int capacity) {
        arr = new int[capacity];
    }

    public int get(int i) {
        return arr[i];
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    public void pushback(int n) {
        if (size == arr.length) {
            resize();
        }
        arr[size] = n;
        size++;
    }

    public int popback() {
        int ret = arr[size - 1];
        arr[size - 1] = 0;
        size--;
        return ret;
    }

    private void resize() {
        int[] temp = new int[arr.length * 2];
        for (int i = 0; i < size; i++) {
            temp[i] = arr[i];
        }
        arr = temp;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return arr.length;
    }
}
