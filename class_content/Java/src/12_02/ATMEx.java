class ATM implements Runnable {
    private int depositeMoney = 10000;

    @Override
    public void run() {
        synchronized( this ) {
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(333);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (getDepositeMoney() <= 0)
                break;
            withDraw(1000);
        }
        }

    }

    public void withDraw(int howMuch) {
        if (getDepositeMoney() > 0) {
            depositeMoney -= howMuch;
            System.out.print(Thread.currentThread().getName() + " , ");
            System.out.println("잔액 : " + getDepositeMoney());
        } else {
            System.out.print(Thread.currentThread().getName() + " , ");
            System.out.println("잔액이 부족합니다");
        }
    }

    public int getDepositeMoney() {
        return depositeMoney;
    }
}

public class ATMEx {
    public static void main(String args[]) {
        ATM a = new ATM();
        Thread at = new Thread(a, "엄마");
        at.start();

//        ATM b = new ATM();
        Thread bt = new Thread(a , "아들");
        bt.start();

    }
}
