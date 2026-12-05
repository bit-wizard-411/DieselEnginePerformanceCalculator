# Diesel Engine Performance Calculator

A Java-based console application designed to calculate and evaluate the performance of a diesel engine using standard engineering formulas.

This project demonstrates the application of Java programming concepts and Mechanical Engineering principles through automated engine performance calculations.

## Project Overview

The Diesel Engine Performance Calculator accepts engine operating parameters and fuel data to calculate important performance indicators, including engine power, fuel efficiency, thermal efficiency, and mechanical efficiency.

It supports two methods of determining indicated power:

- **Direct Measurement** – Accepts an indicated power value provided by the user.
- **IMEP Calculation** – Calculates indicated power using Indicated Mean Effective Pressure (IMEP), engine displacement, engine speed, and engine cycle.

## Features

- Calculates **Brake Power (BP)** using engine speed and torque.
- Calculates **Indicated Power (IP)** using either direct measurement or IMEP.
- Supports both **two-stroke and four-stroke engines**.
- Calculates total engine displacement based on cylinder bore, stroke, and number of cylinders.
- Calculates **Brake Specific Fuel Consumption (BSFC)**.
- Calculates **Brake Thermal Efficiency (BTE)**.
- Calculates **Indicated Thermal Efficiency (ITE)**.
- Calculates **Mechanical Efficiency**.
- Calculates **Power-to-Weight Ratio**.
- Uses the Metric measurement system.
- Includes input validation to prevent invalid numerical entries.
- Displays warnings when calculated efficiencies exceed 100%.
- Generates a final engine performance summary.

## Engineering Formulas

The calculator uses the following engineering formulas:

### 1. Brake Power (BP)

Calculates the engine's output power using engine speed and torque.

\[
BP = \frac{2\pi NT}{60,000}
\]

Where:
- \(N\) = Engine speed (RPM)
- \(T\) = Engine torque (N·m)
- \(BP\) = Brake power (kW)

### 2. Engine Displacement

Calculates the total swept volume of all engine cylinders.

\[
V_d = \frac{\pi}{4}B^2L \times n
\]

Where:
- \(B\) = Cylinder bore (m)
- \(L\) = Stroke length (m)
- \(n\) = Number of cylinders
- \(V_d\) = Total engine displacement (m³)

To convert cubic meters to liters:

\[
V_d(L) = V_d(m^3) \times 1000
\]

### 3. Indicated Power Using IMEP

\[
IP = \frac{p_m V_d N}{60r}
\]

Where:
- \(p_m\) = Indicated Mean Effective Pressure (kPa)
- \(V_d\) = Total engine displacement (m³)
- \(N\) = Engine speed (RPM)
- \(r\) = 1 for two-stroke engines or 2 for four-stroke engines
- \(IP\) = Indicated power (kW)

### 4. Brake Specific Fuel Consumption (BSFC)

\[
BSFC = \frac{\dot{m}_f}{BP}
\]

Where:
- \(\dot{m}_f\) = Fuel consumption (kg/h)
- \(BP\) = Brake power (kW)

### 5. Brake Thermal Efficiency (BTE)

\[
BTE = \frac{BP \times 3600}{\dot{m}_f \times CV} \times 100
\]

### 6. Indicated Thermal Efficiency (ITE)

\[
ITE = \frac{IP \times 3600}{\dot{m}_f \times CV} \times 100
\]

### 7. Mechanical Efficiency

\[
\eta_m = \frac{BP}{IP} \times 100
\]

### 8. Power-to-Weight Ratio

\[
PWR = \frac{BP}{M}
\]

Where:
- \(M\) = Engine mass (kg)
- \(PWR\) = Power-to-weight ratio (kW/kg)

**Additional notation:**
- \(CV\) = Fuel calorific value (kJ/kg)

## Technologies Used

- **Java** – Main programming language.
- **Java Standard Library** – Uses `Scanner` for console input and `Math` for mathematical calculations.
- **Visual Studio Code** – Development environment.
- **Git and GitHub** – Version control and project hosting.

## Installation and Execution

### Prerequisites

- Java Development Kit (JDK) installed.
- Visual Studio Code or another Java-compatible development environment.

### Steps

1. Clone this repository:

   ```bash
   git clone https://github.com/bit-wizard-411/DieselEnginePerformanceCalculator
   ```

2. Navigate to the project directory:

   ```bash
   cd DieselEnginePerformanceCalculator
   ```

3. Compile the Java source file:

   ```bash
   javac DieselEnginePerformanceCalculator.java
   ```

4. Run the application:

   ```bash
   java DieselEnginePerformanceCalculator
   ```

5. Follow the console prompts and enter the requested engine and fuel parameters.

## Sample Output

The following example shows the calculator's final performance summary using the IMEP Calculation method.

```text
===========================================================================
                   FINAL ENGINE PERFORMANCE SUMMARY
=============================================================================
---------------------------Input Parameters------------------------------
Engine Speed: 2000.00 RPM
Engine Torque: 250.00 N.m
Indicated Power Method: IMEP Calculation
Engine Cycle: Two-Stroke
Cylinder Bore: 100.00 mm
Stroke Length: 120.00 mm
Number of Cylinders: 4
Engine Mass: 320.00 kg
Fuel Consumption: 10.00 kg/h
Calorific Value: 45500.00 kJ/kg
IMEP: 800.00 kPa
---------------------------Output Parameters------------------------------
Total Engine Displacement: 3.770 L
Indicated Power: 100.53 kW
Brake Power: 52.36 kW
Power-to-Weight Ratio: 0.164 kW/kg
BSFC: 0.191 kg/kWh
Brake Thermal Efficiency: 41.43%
Mechanical Efficiency: 52.08%
Indicated Thermal Efficiency: 79.54%
============================================================
```

### Validation and Warnings

The application validates user inputs to ensure that numerical values are finite and within acceptable limits.

It also checks calculated efficiency values and displays warnings when mechanical efficiency, brake thermal efficiency, or indicated thermal efficiency exceeds 100%. These warnings help identify potentially inconsistent input data.

## Author

**Armand Boy Crispo**

- GitHub: [bit-wizard-411](https://github.com/bit-wizard-411)
- Portfolio: [Java Developer Portfolio](https://bit-wizard-411.github.io/java-developer-portfolio/)

## Project Status

Completed – Developed as a portfolio project to demonstrate Java programming skills and the application of Mechanical Engineering principles.