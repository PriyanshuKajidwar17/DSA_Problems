public class QueueDataS {
    static class Queue{
        static int arr[];
        static int size;
        static int rear;

        Queue(int n)
        {
            arr= new int[n];
            size=n;
            rear =-1;
        }

        public static boolean isEmpty()
        {
            return rear ==-1;
        } 

        // add function => here the time complexity is : o(n)
        public static void add(int data)
        {
            // check queue is full  or not
            if(rear==size-1){
                System.out.println("queue is full ");
                return;
            }
            rear= rear+1;
            arr[rear]=data;
        }

        // remove function
        public static int remove()
        {
            if(isEmpty())
            {
                System.out.println("queue is emplty bro you don't remove elements ... ");
                return -1;
            }
            int front = arr[0];
            for(int i=0;i<rear;i++)
            {
                arr[i]=arr[i+1];
            }
            rear = rear-1;
            return front;
        }

        // peek function 
        public static int peek()
        {
            if(isEmpty())
            {
                System.out.println("queue is empty ");
                return -1;
            }
            return arr[0];
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.add(2);
        q.add(4);
        q.add(6);
        q.add(8);
        q.add(10);
        while (!q.isEmpty()) {
            System.out.print(q.peek()+" ");
            q.remove();
        } 
    }
}
