import java.util.ArrayList;
import java.util.List;

class Car {
    private List<String> carList = null;

    public Car() {
        carList = new ArrayList<String>();
    }

    public String getCar() {
        String carName = null;
        switch ((int) (Math.random() * 3)) {
            case 0:
                carName = "SM5";
                break;
            case 1:
                carName = "매그너스";
                break;
            case 2:
                carName = "카렌스";
                break;
        }
        return carName;
    }

    public synchronized String pop() {
        String carName = null;
        if (carList.size() == 0) {
            try {
                System.out.println("차가 없어요 생산할때 까지 " + "기다리세요");
                this.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        carName = (String) carList.remove(
                carList.size() - 1);
        System.out.println("손님이 차를 사갔습니다.." + "손님이  구입한 차 이름은=>\" " + carName + "\"");
        return carName;
    }

    public synchronized void push(String car) {
        carList.add(car);
        System.out.println("차가 만들어졌습니다. " + "차 이름은 \" " + car + "\"");
        if (carList.size() == 5) {
            this.notify(); // 주석 처리를 하게 되면 deadlock 상태에 빠짐
        }
    }
}
    class Producer implements Runnable {
        private Car car;
        public Producer(Car car) {
            this.car = car;
        }
        public void run(){
            String carName=null;
            for (int i = 0; i < 20; i++){
                carName = car.getCar();
                car.push(carName);
                try {
                    Thread.sleep((int) (Math.random() * 200));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public class 스레드비공정성문제해결 {
        public static void main(String args[]) {
            Car c = new Car();
            Producer producer = new Producer(c);
            Thread tProducer = new Thread (producer);
            Customer customer = new Customer(c);
            Thread tCustomer = new Thread (customer);
            tProducer.start();
            tCustomer.start();

    }
}
