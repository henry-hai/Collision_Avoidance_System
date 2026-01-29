/**
 * Main.java — entry point that boots the UI and background threads.
 *
 * THREAD-SAFETY SUMMARY:
 * - CARWINDOW + CARWORLD HANDLE UI ON THE EDT, WHILE addCar SPAWNS CAR THREADS.
 * - A DEDICATED REPAINT THREAD RUNS IN PARALLEL TO KEEP THE UI RESPONSIVE AS
 *   CARS MOVE UNDER TrafficController CONTROL.
 */
public class Main {

    private static void nap(int ms) {
	try {
	    Thread.sleep(ms);
	} catch (InterruptedException e) {}
    }


    public static void main(String[] a) {
	final CarWindow win = new CarWindow();

	win.pack();
	win.setVisible(true);

	new Thread(new Runnable() { // BACKGROUND THREAD TO DRIVE CONTINUAL REPAINTS
		public void run() {
		    while (true) {
			nap(25);
			win.repaint();
		    }
		}
	    }).start(); // LAUNCH THREAD SO UI REFRESHES CONCURRENTLY WITH CAR THREADS



    }

}
