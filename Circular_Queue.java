public class Circular_Queue {
    static class Queue{
        static int arr[];
        static int size;
        static int rear;
        static int front;

        Queue(int n)
        {
            arr= new int[n];
            size=n;
            rear =-1;
            front = -1;
        }

        public static boolean isEmpty()
        {
            return rear ==-1  && front == -1;
        } 

        public static boolean isFull(){
            return (rear+1)%size==front;
        }
        // add function => here the time complexity is : o(n)
        public static void add(int data)
        {
            // check queue is full  or not
            if(isFull()){
                System.out.println("queue is full ");
                return;
            }

            // add first element
            if(front==-1)
            {
                front =0;
            }
            rear= (rear+1)%size;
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
            int result = arr[front];
            if(rear==front)
            {
                rear = front=-1;
            }else{
                front = (front+1)%size;
            }
                        
            
            return result;
        }

        // peek function 
        public static int peek()
        {
            if(isEmpty())
            {
                System.out.println("queue is empty ");
                return -1;
            }
            return arr[front];
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.add(2);
        q.add(4);
        q.add(6);
        q.add(8);
        q.add(10);
        System.out.println(q.remove());
        q.add(12);
        while (!q.isEmpty()) {
            System.out.print(q.peek()+" ");
            q.remove();
        } 
    }
}
