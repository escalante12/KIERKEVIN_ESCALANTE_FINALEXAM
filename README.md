# Sinusoidal Wave Parameter & Phase Shift Analyzer

**Author:** Kierkiven Escalante  
**Course:** Programming Logic and Design (CpE & ECE)  
**Paradigm:** Object-Oriented Programming (Classes, Objects, Constructors, Encapsulation)

## Overview
A Java console engineering solver and simulator that models a sinusoidal waveform:

$$y(t) = A\sin(\omega t + \phi)$$

It computes core wave parameters ($A$, $f$, $T$, $\omega$, $y_{\text{rms}}$, $y_{\text{pp}}$, time shift $\Delta t$), evaluates instantaneous displacement, velocity ($y'(t)$), and acceleration ($y''(t)$), and generates an aligned parametric time-sweep table.

## Project Structure
- `SinusoidalWave.java` — Domain/Solver model class (encapsulated `private` fields, validated setters, default and parameterized constructors, 9+ computational methods, zero `Scanner` calls).
- `Main.java` — Driver class handling console menus, input validation, and `System.out.printf` table formatting.

## How to Compile & Run
```bash
javac SinusoidalWave.java Main.java
java Main
