import java.util.Arrays;

public class Locker {
    private String address;
    private boolean[] lockers;

    public Locker(String address, int numberOfLockers) {
        this.address = address;
        this.lockers = new boolean[numberOfLockers];
        Arrays.fill(this.lockers, true);
    }

    public String getAddress() {

        return this.address;
    }

    public int getAvailableLocker() {
        for(int i = 0; i < this.lockers.length; ++i) {
            if (this.lockers[i]) {
                return i;
            }
        }
        return -1;
    }

    public void occupyLocker(int lockerIndex) {
        if (lockerIndex >= 0 && lockerIndex < this.lockers.length) {
            this.lockers[lockerIndex] = false;
        }
    }

    public void releaseLocker(int lockerIndex) {
        if (lockerIndex >= 0 && lockerIndex < this.lockers.length) {
            this.lockers[lockerIndex] = true;
        }
    }
}
