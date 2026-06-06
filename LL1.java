public class LL1 {

    static class Node {
        int data;
        Node next;

        Node(int d) {
            this.data = d;
            this.next = null;
        }
    }

    public static Node addAtHead(Node head, int val) {
        Node newNode = new Node(val);
        if (head == null) {
            return newNode;
        }
        newNode.next = head;
        return newNode;
    }

    static Node addAtTail(Node head, int val) {
        Node newNode = new Node(val);
        if (head == null) {
            return newNode;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }

    static Node addAtIndex(Node head, int pos, int val) {
        Node newNode = new Node(val);
        if (pos == 2) {
            return addAtHead(head, val);
        }
        Node temp = head;
        for (int i = 1; i < pos - 2; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        return head;
    }

    static Node deleteHead(Node head) {
        if (head == null) return null;
        return head.next;
    }

    static Node deleteTail(Node head) {
        if (head == null || head.next == null) return null;

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }

    static Node deleteAtPosNode(Node head, int pos) {
        if (head == null) return null;

        if (pos == 1) {
            return deleteHead(head);
        }

        Node temp = head;
        for (int i = 1; i < pos - 2; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
        return head;
    }

    static Node deleteWithData(Node head, int key) {
        if (head == null || (head.next == null && head.data == key)) {
            return null;
        }

        if (head.data == key) {
            return head.next;
        }

        Node temp = head;
        while (temp.next != null && temp.next.data != key) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }

        return head;
    }

    static Node UpdateAtPos(Node head, int pos, int val) {
        if (head == null) return null;

        Node temp = head;
        for (int i = 1; i < pos; i++) {
            temp = temp.next;
        }

        temp.data = val;
        return head;
    }

    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // SAME AS YOU WROTE
    static Node findMiddle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    static boolean detectCycle(Node head) {
        if (head == null) return false;

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) return true;
        }

        return false;
    }

    public static void main(String[] args) {

    Node head1 = new Node(10);
    head1.next = new Node(20);
    head1.next.next = new Node(30);
    head1.next.next.next = new Node(40);

    head1.next.next.next.next = head1.next;

    System.out.println(detectCycle(head1));
}

    public static void main(String[] args) {

        Node head = null;

        head = addAtHead(head, 10);
        head = addAtTail(head, 20);
        head = addAtTail(head, 30);
        head = addAtTail(head, 40);
        head = addAtTail(head, 50);

        printList(head);

        Node mid = findMiddle(head);
        System.out.println("Middle = " + mid.data);

        System.out.println(detectCycle(head));
    }
} 