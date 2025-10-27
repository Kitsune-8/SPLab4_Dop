class ChickenEgg {
    private static String winner = null;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Спор начинается!");

        Thread chicken = new Thread(new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Курица!");
                    try { Thread.sleep(200); } catch (InterruptedException e) {}
                }
                if (winner == null) {
                    winner = "Курица";
                    System.out.println("Курица появилась первой!");
                }
            }
        });

        Thread egg = new Thread(new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Яйцо!");
                    try { Thread.sleep(200); } catch (InterruptedException e) {}
                }
                if (winner == null) {
                    winner = "Яйцо";
                    System.out.println("Яйцо появилось первым!");
                }
            }
        });

        chicken.start();
        egg.start();

        chicken.join();
        egg.join();

        System.out.println("\nСпор окончен!");
        System.out.println("Победитель: " + winner);
    }
}