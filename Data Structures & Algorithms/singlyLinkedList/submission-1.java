class Node {

    int val;
    Node next;

    public Node(int val) {
        this.val = val;
        this.next = null;
    }

}

class LinkedList {

    Node head;
    Node tail;

    public LinkedList() {
        head = null;
        tail = null;
    }

    public int get(int index) {
        Node temp = head;
        if (temp == null) {
            return -1;
        }
        while (index > 0 && temp.next != null) {
            temp = temp.next;
            index--;
        }
        if (index > 0) {
            return -1;
        } else {
            return temp.val;
        }
    }

    public void insertHead(int val) {
        Node temp = head;
        head = new Node(val);
        head.next = temp;
        if (head.next == null) {
            tail = head;
        }
    }

    public void insertTail(int val) {
        if (head == null) {
            head = new Node(val);
            tail = head;
        } else {
            Node temp = tail;
            tail = new Node(val);
            temp.next = tail;
        }
    }

    public boolean remove(int index) {
        if (index == 0) {
            if (head == null) {
                return false;
            } else if (head.next == null) {
                head = null;
                tail = null;
                return true;
            } else {
                head = head.next;
                return true;
            }
        } else {
            int count = 0;
            Node temp = head;
            while (temp != null) {
                if (count == index - 1) {
                    if (temp.next == null) {
                        return false;
                    }
                    if (temp.next.next != null) {
                        temp.next = temp.next.next;
                    } else {
                        temp.next = null;
                        tail = temp;
                    }
                    return true;
                }
                count++;
                temp = temp.next;
            }
        }
        return false;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> vals = new ArrayList<>();
        Node temp = head;
        while (temp != null) {
            vals.add(temp.val);
            temp = temp.next;
        }
        return vals;
    }
}
