package Queue;

public class QueueImp {
    int arr[] = new int[5];
    int front;
    int rare;
    int size;

    public void enQueue(int data){
        if(size == arr.length){
            System.out.println("Queue is full");
            return;
        }
        arr[rare] = data;
        rare++;
        size++;
    }
    public void deQueue(){
        if(size == 0){
            System.out.println("Queue is empty");
            return;
        }
        int data = arr[front];
        front++;
        size--;
    }
    public void display(){
        if(size==0){
            System.out.println("Queue is empty");
            return;
        }
        for(int i=front ; i<rare ;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        QueueImp q1 = new QueueImp();
        q1.enQueue(10);
        q1.enQueue(20);
        q1.enQueue(30);
        q1.enQueue(40);
        q1.enQueue(50);
        q1.enQueue(60);

        q1.display();

        q1.deQueue();

        q1.display();

    }
}
