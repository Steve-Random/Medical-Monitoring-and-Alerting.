public class Queue {

    public class QueueRecord {

        public QueueRecord(Alert alert) {
            data = alert;
            next = null;
        }

        public Alert data;
        public QueueRecord next;

    }

    private QueueRecord head = null;
    private QueueRecord tail = null;

    public Queue() {
        head = null;
        tail = null;
    }

    public void enqueue(Alert alert) {
        QueueRecord new_record = new QueueRecord(alert);

        if (tail == null) {
            head = new_record;
            tail = new_record;
        } else {
            tail.next = new_record;
            tail = new_record;
        }

    }

    public Alert dequeue() {
        Alert return_alert = null;
        if (head != null) {
            return_alert = head.data;
        }
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            head = head.next;
        }
        return return_alert;
    }

    // To count the number of alerts
    public int length() {
        QueueRecord alert = head;
        int count = 0;
        while (alert != null) {
            count++;
            alert = alert.next;
        }
        return count;
    }


    //Unit test
    public static void UnitTest() {
        Queue queue = new Queue();

        //Testing it enqueues and dequeues properly
        queue.enqueue(new Alert("Patient 1", "one", 0));
        System.out.println("dequeue: " + queue.dequeue());

        //Testing it dequeues in the correct order
        queue.enqueue(new Alert("Patient 2", "two", 0));
        queue.enqueue(new Alert("Patient 3", "three", 0));
        queue.enqueue(new Alert("Patient 4", "four", 0));
        queue.enqueue(new Alert("Patient 5", "five", 0));
        System.out.println("dequeue: " + queue.dequeue());
        System.out.println("dequeue: " + queue.dequeue());
        System.out.println("dequeue: " + queue.dequeue());
        System.out.println("dequeue: " + queue.dequeue());

        // Test to verify if the is actually empty
        if (queue.dequeue() != null) {
            System.out.println("error; queue nonempty, expected to be empty");
        }

// Test with result expected to be null
        System.out.println("dequeue: " + queue.dequeue());

// Queue presently empty, enqueuing and dequeuing again
        queue.enqueue(new Alert("Patient 6", "six", 0));
        System.out.println("dequeue: " + queue.dequeue());
    }
}
