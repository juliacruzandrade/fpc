import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Buffer {
    private final List<Integer> data = new ArrayList<Integer>();
    private final Lock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();
    public final int tam_max_buffer = 50;


    public void put(int value) throws InterruptedException {
        lock.lock();

        while(data.size() >= tam_max_buffer){
            condition.await();
        }
        data.add(value);
        System.out.println("Inserted: " + value + " | Buffer size: " + data.size());
        condition.signalAll();
        lock.unlock();
        return;
        
    }
    
    public int remove() throws InterruptedException {
        
        lock.lock();
        
        while (data.isEmpty()) {
            condition.await();
        }
        int value = data.remove(0);
        System.out.println("Removed: " + value + " | Buffer size: " + data.size());
        condition.signalAll();
        lock.unlock();
        return value;
        
    }
}
