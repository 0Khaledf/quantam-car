//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    interface Engine{
       public void incspeed(int ne);
        public void dicspeed(int ne);
        public void updspeed(int ne);
    }
    static class Gasengine implements Engine{
        int speed =0;
        public void incspeed(int ne){
            while(ne>speed)
            {
                speed++;
            }
        }
        public void dicspeed(int ne){
            while(ne<speed)
            {
                speed--;
            }
        }
        public void updspeed(int ne)
        {
            if(ne>speed)
            {
                this.incspeed( ne);
            }
            else{
                this.dicspeed(ne);
            }
        }


    }
   static class Elecengine implements Engine{
        int speed =0;
        public void incspeed(int ne){
            while(ne>speed)
            {
                speed++;
            }
        }
        public void dicspeed(int ne){
            while(ne<speed)
            {
                speed--;
            }
        }
        public void updspeed(int ne)
        {
            if(ne>speed)
            {
                this.incspeed( ne);
            }
            else{
                this.dicspeed(ne);
            }
        }


    }
   static class Hypengine implements Engine{
        int speed =0;
        private Gasengine gas = new Gasengine();
        private Elecengine electric = new Elecengine();

        public void incspeed(int ne){
            while(ne>speed)
            {
                speed++;
                if(speed>=50)
                {

                  gas.incspeed(speed);
                }
                else{

                    electric.incspeed(speed);
                }
            }
        }
        public void dicspeed(int ne){
            while(ne<speed)
            {

                if(speed>=50)
                {

                    gas.dicspeed(speed-1);
                }
                else{

                    electric.dicspeed(speed-1);
                }
                speed --;
            }
        }
        public void updspeed(int ne)
        {
            if(ne>speed)
            {
                this.incspeed( ne);
            }
            else{
                this.dicspeed(ne);
            }
        }



    }

   static class Car {
        private Engine engine;
        private int speed = 0;

        public Car(Engine engine) {
            this.engine = engine;
        }

        public void setEngine(Engine engine) {
            this.engine = engine;
        }

        public void start() {
            speed = 0;
            engine.updspeed(speed);
            System.out.println("Car started");
        }

        public void stop() {
            speed = 0;
            engine.updspeed(speed);
            System.out.println("Car stopped");
        }

        public void accelerate() {
            if (speed < 200) {
                speed += 20;
                engine.updspeed(speed);
                System.out.println("Car speed: " + speed);
            }
        }

        public void brake() {
            if (speed > 0) {
                speed -= 20;
                engine.updspeed(speed);
                System.out.println("Car speed: " + speed);
            }
        }
    }
    static class CarFactory {

        public static Car createCar(String type) {
            if (type.equals("gas")) {
                return new Car(new Gasengine());

            } else if (type.equals("electric") ){
                return new Car(new Elecengine());

            } else if (type.equals("hybrid")) {
                return new Car(new Hypengine());
            }

            throw new IllegalArgumentException("Invalid engine type");
        }

        public static void changeEngine(Car car, String type) {
            if (type.equals("gas")) {
                car.setEngine(new Gasengine());

            } else if (type.equals("electric")) {
                car.setEngine(new Elecengine());

            } else if (type.equals("hybrid")) {
                car.setEngine(new Hypengine());
            }
        }
    }
    public static void main(String[] args) {


        Car car = CarFactory.createCar("hybrid");

        car.start();

        car.accelerate();
        car.accelerate();
        car.accelerate();

        car.brake();

        CarFactory.changeEngine(car, "gas");

        car.accelerate();
    }
    }
