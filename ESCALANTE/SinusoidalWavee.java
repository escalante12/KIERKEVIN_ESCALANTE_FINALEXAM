/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainforsinusoidalwave;

/**
 *
 * @author Admin
 */
public class SinusoidalWave {
    // 1. private encapsulated attributes

    private double amplitude;      // A (in units, e.g., Volts or meters)
    private double frequency;      // f (in Hertz, Hz)
    private double phaseShiftDeg;  // phi (in degrees)

    // 2. default constructor
    public SinusoidalWave() {
        this(5.0, 1.0, 0.0); // Default: 5.0 V peak, 1.0 Hz, 0 deg phase
    }

    // 3. parameterized constructor routing inputs through validated setters
    public SinusoidalWave(double amplitude, double frequency, double phaseShiftDeg) {
        setAmplitude(amplitude);
        setFrequency(frequency);
        setPhaseShiftDeg(phaseShiftDeg);
    }

    // 4. validated Mutators (Setters)
    public void setAmplitude(double amplitude) {
        if (amplitude <= 0) {
            System.out.println("Error: Amplitude (A) must be positive. Defaulting to 1.0.");
            this.amplitude = 1.0;
        } else {
            this.amplitude = amplitude;
        }
    }

    public void setFrequency(double frequency) {
        if (frequency <= 0) {
            System.out.println("Error: Frequency (f) must be positive. Defaulting to 1.0 Hz.");
            this.frequency = 1.0;
        } else {
            this.frequency = frequency;
        }
    }

    public void setPhaseShiftDeg(double phaseShiftDeg) {
        if (phaseShiftDeg < -360.0 || phaseShiftDeg > 360.0) {
            double normalized = ((phaseShiftDeg + 180.0) % 360.0 + 360.0) % 360.0 - 180.0;
            System.out.printf("Notice: Phase shift %.2f deg normalized to %.2f deg ([-180, 180]).%n",
                    phaseShiftDeg, normalized);
            this.phaseShiftDeg = normalized;
        } else {
            this.phaseShiftDeg = phaseShiftDeg;
        }
    }

    // 5. accessors (Getters)
    public double getAmplitude() {
        return amplitude;
    }

    public double getFrequency() {
        return frequency;
    }

    public double getPhaseShiftDeg() {
        return phaseShiftDeg;
    }

    // 6. behavioral & Computational Methods (Modular Engineering Formulas)
    /**
     * angular frequency: omega = 2 * pi * f (rad/s)
     */
    public double getAngularFrequency() {
        return 2.0 * Math.PI * frequency;
    }

    /**
     * period: T = 1 / f (seconds)
     */
    public double getPeriod() {
        return 1.0 / frequency;
    }

    /**
     * phase shift converted to radians
     */
    public double getPhaseShiftRad() {
        return Math.toRadians(phaseShiftDeg);
    }

    /**
     * instantaneous displacement: y(t) = A * sin(omega * t + phi)
     */
    public double getDisplacement(double t) {
        return amplitude * Math.sin(getAngularFrequency() * t + getPhaseShiftRad());
    }

    /**
     * first derivative (rate of change / velocity): dy/dt = A * omega *
     * cos(omega * t + phi)
     */
    public double getRateOfChange(double t) {
        double omega = getAngularFrequency();
        return amplitude * omega * Math.cos(omega * t + getPhaseShiftRad());
    }

    /**
     * second derivative (acceleration): d^2y/dt^2 = -A * omega^2 * sin(omega *
     * t + phi)
     */
    public double getAcceleration(double t) {
        double omega = getAngularFrequency();
        return -amplitude * omega * omega * Math.sin(omega * t + getPhaseShiftRad());
    }

    /**
     * root Mean Square (RMS) value: A / sqrt(2)
     */
    public double getRmsValue() {
        return amplitude / Math.sqrt(2.0);
    }

    /**
     * peak-to-Peak value: 2 * A
     */
    public double getPeakToPeak() {
        return 2.0 * amplitude;
    }

    /**
     * equivalent time shift: delta_t = -phi_rad / omega (seconds)
     */
    public double getTimeShift() {
        return -getPhaseShiftRad() / getAngularFrequency();
    }

    /**
     * generates a parametric sweep across time t in [tStart, tEnd]. Each row
     * contains: { t, phaseAngleDeg, y(t), dy/dt, d^2y/dt^2 }
     */
    public double[][] generateWaveformSweep(double tStart, double tEnd, int numPoints) {
        if (numPoints < 2) {
            numPoints = 2;
        }
        if (tEnd <= tStart) {
            tEnd = tStart + getPeriod();
        }

        double[][] table = new double[numPoints][5];
        double dt = (tEnd - tStart) / (numPoints - 1);
        double omega = getAngularFrequency();
        double phiRad = getPhaseShiftRad();

        for (int i = 0; i < numPoints; i++) {
            double t = tStart + i * dt;
            double totalAngleDeg = Math.toDegrees(omega * t + phiRad);
            table[i][0] = t;
            table[i][1] = totalAngleDeg;
            table[i][2] = getDisplacement(t);
            table[i][3] = getRateOfChange(t);
            table[i][4] = getAcceleration(t);
        }
        return table;
    }
}
