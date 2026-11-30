public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student s = search(studentId);
        if (s != null) {
            s.grade = newGrade;
            return true;
        }
        return false;
    }

    public boolean delete(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                if (current == head) {
                    head = current.next;
                } else {
                    current.prev.next = current.next;
                }

                if (current == tail) {
                    tail = current.prev;
                } else {
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void displayForward() {
        Node current = head;
        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node minNode = current;
            Node runner = current.next;

            while (runner != null) {
                if (runner.data.grade < minNode.data.grade) {
                    minNode = runner;
                }
                runner = runner.next;
            }

            if (minNode != current) {
                Student temp = current.data;
                current.data = minNode.data;
                minNode.data = temp;
            }

            current = current.next;
        }
    }

    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Student key = current.data;
            Node prevNode = current.prev;

            while (prevNode != null && prevNode.data.grade > key.grade) {
                prevNode.next.data = prevNode.data;
                prevNode = prevNode.prev;
            }

            if (prevNode == null) {
                head.data = key;
            } else {
                prevNode.next.data = key;
            }

            current = current.next;
        }
    }
}