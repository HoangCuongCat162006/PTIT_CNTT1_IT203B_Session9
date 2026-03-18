package Session9;

public class TrafficLight implements Runnable {

    public enum State {
        GREEN, YELLOW, RED
    }

    private State state = State.RED;

    public State getState(){
        return state;
    }

    @Override
    public void run(){
        try {
            while (true){

                state = State.GREEN;
                System.out.println("[LIGHT] GREEN");
                Thread.sleep(3000);

                state = State.YELLOW;
                System.out.println("[LIGHT] YELLOW");
                Thread.sleep(2000);

                state = State.RED;
                System.out.println("[LIGHT] RED");
                Thread.sleep(3000);
            }
        } catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}