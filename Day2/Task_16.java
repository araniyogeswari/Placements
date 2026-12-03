 interface RemoteControl {
    abstract void turnOn();
    
    default void batteryStatus() {
        System.out.println("Remote battery is 100%");
    }
 }
 class TV implements RemoteControl {
    @Override
    public void turnOn() {
        System.out.println("TV is turned ON");
    }
 }
    class AC implements RemoteControl {
        @Override
        public void turnOn() {
            System.out.println("AC is turned ON");
        }
    }
     class Task_16 {
        public static void main(String[] args) {
            TV r1 = new TV();
            AC r2 = new AC();
            r1.turnOn();
            r1.batteryStatus();
            r2.turnOn();
            r2.batteryStatus();
        }
    }