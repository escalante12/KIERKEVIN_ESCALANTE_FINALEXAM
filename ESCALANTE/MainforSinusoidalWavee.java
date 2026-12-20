/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainforsinusoidalwave;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class MainforSinusoidalWave {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("   SINUSOIDAL WAVE PARAMETER & PHASE SHIFT ANALYZER");
        System.out.println("   Model: y(t) = A * sin(omega * t + phi)");

        // initial wave setup via user input
        double amp = readDouble(scanner, "Enter Amplitude A (e.g., 5.0): ");
        double freq = readDouble(scanner, "Enter Frequency f in Hz (e.g., 1.0): ");
        double phase = readDouble(scanner, "Enter Phase Shift phi in degrees (e.g., 30.0): ");

        SinusoidalWave wave = new SinusoidalWave(amp, freq, phase);

        boolean running = true;
        while (running) {
            System.out.println("-------------- MAIN MENU --------------");
            System.out.println("1. Display Wave Parameters & Summary");
            System.out.println("2. Run Waveform Table Sweep (y(t) vs. Time)");
            System.out.println("3. Evaluate Wave at a Specific Time t");
            System.out.println("4. Update Wave Parameters (A, f, phi)");
            System.out.println("5. Exit");
            System.out.print("Select an option (1-5): ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    printWaveSummary(wave);
                    break;
                case 2:
                    runSweepMenu(scanner, wave);
                    break;
                case 3:
                    double t = readDouble(scanner, "Enter time t (seconds): ");
                    System.out.println("--- Instantaneous Evaluation ---");
                    System.out.printf("At t = %.4f s:%n", t);
                    System.out.printf("  Displacement  y(t)   = %.4f%n", wave.getDisplacement(t));
                    System.out.printf("  Rate of Chg.  y'(t)  = %.4f /s%n", wave.getRateOfChange(t));
                    System.out.printf("  Acceleration  y''(t) = %.4f /s^2%n", wave.getAcceleration(t));
                    break;
                case 4:
                    double newAmp = readDouble(scanner, "New Amplitude A: ");
                    double newFreq = readDouble(scanner, "New Frequency f (Hz): ");
                    double newPhase = readDouble(scanner, "New Phase Shift phi (deg): ");
                    wave.setAmplitude(newAmp);
                    wave.setFrequency(newFreq);
                    wave.setPhaseShiftDeg(newPhase);
                    System.out.println("Wave parameters updated.");
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting analyzer. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 5.");
            }
        }

        scanner.close();
    }

    private static void printWaveSummary(SinusoidalWave wave) {
        System.out.println(" WAVE PARAMETERS ");
        System.out.printf("Equation              : y(t) = %.3f * sin(%.3f*t %+.3f rad)%n",
                wave.getAmplitude(), wave.getAngularFrequency(), wave.getPhaseShiftRad());
        System.out.printf("Amplitude (A)         : %.4f%n", wave.getAmplitude());
        System.out.printf("Peak-to-Peak (2A)     : %.4f%n", wave.getPeakToPeak());
        System.out.printf("RMS Value (A/sqrt(2)) : %.4f%n", wave.getRmsValue());
        System.out.printf("Frequency (f)         : %.4f Hz%n", wave.getFrequency());
        System.out.printf("Period (T = 1/f)      : %.4f s%n", wave.getPeriod());
        System.out.printf("Angular Freq (omega)  : %.4f rad/s%n", wave.getAngularFrequency());
        System.out.printf("Phase Shift (phi)     : %.4f deg (%.4f rad)%n",
                wave.getPhaseShiftDeg(), wave.getPhaseShiftRad());
        System.out.printf("Time Shift (dt)       : %.4f s (%s)%n",
                wave.getTimeShift(),
                wave.getPhaseShiftDeg() > 0 ? "Leading" : (wave.getPhaseShiftDeg() < 0 ? "Lagging" : "In Phase"));
        System.out.println("--------------------------------------------------");
    }

    private static void runSweepMenu(Scanner scanner, SinusoidalWave wave) {
        double tStart = readDouble(scanner, "Enter start time t_start (s) [e.g., 0]: ");
        double defaultEnd = tStart + wave.getPeriod();
        System.out.printf("Enter end time t_end (s) [1 full period ends at %.4f]: ", defaultEnd);
        double tEnd = readDouble(scanner, "");
        int numPoints = (int) readDouble(scanner, "Enter number of table rows (e.g., 13): ");

        if (numPoints < 2) {
            System.out.println("Notice: Number of rows must be at least 2. Using 13 rows.");
            numPoints = 13;
        }
        if (tEnd <= tStart) {
            System.out.println("Notice: t_end must be greater than t_start. Defaulting to 1 full period.");
            tEnd = defaultEnd;
        }

        double[][] data = wave.generateWaveformSweep(tStart, tEnd, numPoints);

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-12s | %-13s | %-12s | %-13s | %-14s%n",
                "t (s)", "Phase (deg)", "y(t)", "y'(t) (/s)", "y''(t) (/s^2)");
        System.out.println("--------------------------------------------------------------------------");

        for (double[] row : data) {
            System.out.printf("%-12.4f | %-13.2f | %-12.4f | %-13.4f | %-14.4f%n",
                    row[0], row[1], row[2], row[3], row[4]);
        }
        System.out.println("--------------------------------------------------------------------------");
    }

    /**
     * helper method to safely read a double without crashing on invalid input
     */
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            if (!prompt.isEmpty()) {
                System.out.print(prompt);
            }
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                scanner.nextLine(); // consume newline
                return val;
            } else {
                System.out.print("Invalid number. Please enter a numeric value: ");
                scanner.nextLine();
            }
        }
    }

    /**
     * helper method to safely read an integer
     */
    private static int readInt(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } else {
                System.out.print("Invalid input. Enter a whole number (1-5): ");
                scanner.nextLine();
            }
        }
    }
}
