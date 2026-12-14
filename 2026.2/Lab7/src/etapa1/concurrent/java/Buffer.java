import java.util.ArrayList;
import java.util.List;

class Buffer {
    private final List<Integer> data = new ArrayList<>();
    
    public synchronized void put(int value) throws InterruptedException {
        while(data.size() >= 50){
            wait();
        }
        data.add(value);
        System.out.println("Inserted: " + value + " | Buffer size: " + data.size());
        notifyAll();
        
    }
    
    public synchronized int remove() throws InterruptedException {
        if (data.isEmpty()) {
            wait();
        }
        int value = data.remove(0);
        System.out.println("Removed: " + value + " | Buffer size: " + data.size());
        notifyAll();
        return value;
    }
}
