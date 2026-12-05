import java.util.Scanner;

public class DieselEnginePerformanceCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println(" DIESEL ENGINE PERFORMANCE CALCULATOR");
        System.out.println("======================================");

        System.out.println("Measurement System: Metric");

        System.out.println("\n<<Enter Engine Operating Data>>");

        //input engine speed in RPM
        double engineSpeed;

        do {
            System.out.print("Enter Engine Speed (RPM): ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Error: Please enter a valid number.");
                scanner.next();

                System.out.print("Enter Engine Speed (RPM): ");
            }

            engineSpeed = scanner.nextDouble();

            if (!Double.isFinite(engineSpeed)) {
                System.out.println("Error: Engine speed must be a finite number.");
            } else if (engineSpeed <= 0) {
                System.out.println("Error: Engine speed must be greater than zero.");
            }

        } while (!Double.isFinite(engineSpeed) || engineSpeed <= 0);

        //input engine torque in N.m
        double engineTorque;

        do {
            System.out.print("Enter Engine Torque (N.m): ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Error: Please enter a valid number.");
                scanner.next();

                System.out.print("Enter Engine Torque (N.m): ");
            }

            engineTorque = scanner.nextDouble();

            if (!Double.isFinite(engineTorque)) {
                System.out.println("Error: Engine torque must be a finite number.");
            } else if (engineTorque <= 0) {
                System.out.println("Error: Engine torque must be greater than zero.");
            }

        } while (!Double.isFinite(engineTorque) || engineTorque <= 0);

        //input power calculation method
        System.out.println("\n<<Select Indicated Power Calculation Method>>");
        System.out.println("1. Direct Measurement");
        System.out.println("2. IMEP Calculation");

        int powerMethod;

        do {
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid whole number.");
                scanner.next();

                System.out.print("Enter your choice: ");
            }

            powerMethod = scanner.nextInt();

            if (powerMethod != 1 && powerMethod != 2) {
                System.out.println("Error: Please select either 1 or 2.");
            }

        } while (powerMethod != 1 && powerMethod != 2);

        // Declare variables needed by both calculation paths
        int engineCycle = 0;
        double cylinderBore = 0;
        double cylinderStroke = 0;
        int numberOfCylinders = 0;
        double imep = 0;
        double displacementInLiters = 0;
        double indicatedPowerIMEP = 0;

        //input engine cycle
        System.out.println("\n<<Select Engine Cycle>>");
        if (powerMethod == 2) {
            System.out.println("Note: IMEP calculation is based on engine cycle selection.");
    
            System.out.println("1. Two-Stroke");
            System.out.println("2. Four-Stroke");

            do {
                System.out.print("Enter your choice: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Error: Please enter a valid whole number.");
                    scanner.next();

                    System.out.print("Enter your choice: ");
                }

                engineCycle = scanner.nextInt();

                if (engineCycle != 1 && engineCycle != 2) {
                    System.out.println("Error: Please select either 1 or 2.");
                }

            } while (engineCycle != 1 && engineCycle != 2);

            System.out.println("\n<<Enter Engine Specifications>>");

            //input cylinder bore in mm

            do {
                System.out.print("Enter Bore (mm): ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Error: Please enter a valid number.");
                    scanner.next();

                    System.out.print("Enter Bore (mm): ");
                }

                cylinderBore = scanner.nextDouble();

                if (!Double.isFinite(cylinderBore)) {
                    System.out.println("Error: Bore must be a finite number.");
                } else if (cylinderBore <= 0) {
                    System.out.println("Error: Bore must be greater than zero.");
                }

            } while (!Double.isFinite(cylinderBore) || cylinderBore <= 0);

            //input cylinder stroke in mm

            do {
                System.out.print("Enter Stroke (mm): ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Error: Please enter a valid number.");
                    scanner.next();

                    System.out.print("Enter Stroke (mm): ");
                }

                cylinderStroke = scanner.nextDouble();

                if (!Double.isFinite(cylinderStroke)) {
                    System.out.println("Error: Stroke must be a finite number.");
                } else if (cylinderStroke <= 0) {
                    System.out.println("Error: Stroke must be greater than zero.");
                }

            } while (!Double.isFinite(cylinderStroke) || cylinderStroke <= 0);

            //input number of cylinders

            do {
                System.out.print("Enter Number of Cylinders: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Error: Please enter a valid whole number.");
                    scanner.next();

                    System.out.print("Enter Number of Cylinders: ");
                }

                numberOfCylinders = scanner.nextInt();

            if (numberOfCylinders <= 0) {
                System.out.println("Error: Number of cylinders must be greater than zero.");
            }

            } while (numberOfCylinders <= 0);

            //print engine data summary
            System.out.println("\n<<Engine Data Summary>>");
            System.out.println("Engine Speed: " + engineSpeed + " RPM");
            System.out.println("Engine Torque: " + engineTorque + " N.m");
            System.out.println("Engine Cycle: " + (engineCycle == 1 ? "Two-Stroke" : "Four-Stroke"));
            System.out.println("Cylinder Bore: " + cylinderBore + " mm");
            System.out.println("Stroke Length: " + cylinderStroke + " mm");
            System.out.println("Number of Cylinders: " + numberOfCylinders);

            double boreInMeters = cylinderBore / 1000;
            double strokeInMeters = cylinderStroke / 1000;

            //calculate cylinder volume in cubic meters
            double cylinderVolume =
                    (Math.PI / 4) *
                    Math.pow(boreInMeters, 2) *
                    strokeInMeters;

            //calculate total engine displacement in cubic meters
            double totalDisplacement =
                    cylinderVolume * numberOfCylinders;

            displacementInLiters = totalDisplacement * 1000;

            System.out.println("\n<<Engine Displacement Results>>");

            System.out.printf(
                "Total Engine Displacement: %.3f L%n",
                displacementInLiters
            );

            System.out.println("\n<<Enter Indicated Mean Effective Pressure>>");

            //input Indicated Mean Effective Pressure (IMEP) in kPa

            do {
                System.out.print("Enter IMEP (kPa): ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Error: Please enter a valid number.");
                    scanner.next();

                    System.out.print("Enter IMEP (kPa): ");
                }

                imep = scanner.nextDouble();

                if (!Double.isFinite(imep)) {
                    System.out.println("Error: IMEP must be a finite number.");
                } else if (imep <= 0) {
                    System.out.println("Error: IMEP must be greater than zero.");
                }

            } while (!Double.isFinite(imep) || imep <= 0);

            System.out.println("IMEP: " + imep + " kPa");

            //calculate indicated power in kW
            double powerStrokeFactor;

            if (engineCycle == 1) {
                powerStrokeFactor = 1;
            } else {
                powerStrokeFactor = 2;
            }

            //calculate indicated power in kW using IMEP
           indicatedPowerIMEP =
                    (imep * totalDisplacement * engineSpeed) /
                    (60 * powerStrokeFactor);
            
            System.out.println("\n<<IMEP-Based Performance Results>>");

            System.out.printf(
                    "Calculated Indicated Power: %.2f kW%n",
                    indicatedPowerIMEP
            );
        }

        System.out.println("\n<<Enter Engine Weight>>");

        //input engine mass in kg
        double engineMass;

        do {
            System.out.print("Enter Engine Mass (kg): ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Error: Please enter a valid number.");
                scanner.next();

                System.out.print("Enter Engine Mass (kg): ");
            }

            engineMass = scanner.nextDouble();

            if (!Double.isFinite(engineMass)) {
                System.out.println("Error: Engine mass must be a finite number.");
            } else if (engineMass <= 0) {
                System.out.println("Error: Engine mass must be greater than zero.");
            }

        } while (!Double.isFinite(engineMass) || engineMass <= 0);

        //calculate brake power in kW
        double brakePower = (2 * Math.PI * engineSpeed * engineTorque) / 60000;

        System.out.println("\n<<Engine Performance Results>>");
        System.out.printf("Brake Power: %.2f kW%n", brakePower);

        //calculate power-to-weight ratio in kW/kg
        double powerToWeightRatio = brakePower / engineMass;

        System.out.println("\n<<Power-to-Weight Results>>");

        System.out.printf(
                "Power-to-Weight Ratio: %.3f kW/kg%n",
                powerToWeightRatio
        );

        System.out.println("\n<<Enter Fuel Data>>");

        //input fuel consumption in kg/h
        double fuelConsumption;

        do {
            System.out.print("Enter Fuel Consumption (kg/h): ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Error: Please enter a valid number.");
                scanner.next();

                System.out.print("Enter Fuel Consumption (kg/h): ");
            }

            fuelConsumption = scanner.nextDouble();

            if (!Double.isFinite(fuelConsumption)) {
                System.out.println("Error: Fuel consumption must be a finite number.");
            } else if (fuelConsumption <= 0) {
                System.out.println("Error: Fuel consumption must be greater than zero.");
            }

        } while (!Double.isFinite(fuelConsumption) || fuelConsumption <= 0);

        //input fuel calorific value in kJ/kg
        double calorificValue;

        do {
            System.out.print("Enter Calorific Value (kJ/kg): ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Error: Please enter a valid number.");
                scanner.next();

                System.out.print("Enter Calorific Value (kJ/kg): ");
            }

            calorificValue = scanner.nextDouble();

            if (!Double.isFinite(calorificValue)) {
                System.out.println("Error: Calorific value must be a finite number.");
            } else if (calorificValue <= 0) {
                System.out.println("Error: Calorific value must be greater than zero.");
            }

        } while (!Double.isFinite(calorificValue) || calorificValue <= 0);

        //print fuel data summary
        System.out.println("\n<<Fuel Data Summary>>");
        System.out.println("Fuel Consumption: " + fuelConsumption + " kg/h");
        System.out.println("Calorific Value: " + calorificValue + " kJ/kg");

        //calculate brake specific fuel consumption (BSFC) in kg/kWh
        double bsfc = fuelConsumption / brakePower;

        // calculate brake thermal efficiency in percentage
        double brakeThermalEfficiency =(brakePower * 3600) / (fuelConsumption * calorificValue) * 100;

        System.out.println("\n<<Fuel Performance Results>>");
        System.out.printf("BSFC: %.3f kg/kWh%n", bsfc);
        System.out.printf(
            "Brake Thermal Efficiency: %.2f%%%n",
            brakeThermalEfficiency
        );

        //calculate indicated power based on user selection
        double indicatedPower;

        if (powerMethod == 1) {

            do {
                System.out.print("Enter Indicated Power (kW): ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Error: Please enter a valid number.");
                    scanner.next();

                    System.out.print("Enter Indicated Power (kW): ");
                }

                indicatedPower = scanner.nextDouble();

                if (!Double.isFinite(indicatedPower)) {
                    System.out.println("Error: Indicated power must be a finite number.");
                } else if (indicatedPower <= 0) {
                    System.out.println("Error: Indicated power must be greater than zero.");
                }

            } while (!Double.isFinite(indicatedPower) || indicatedPower <= 0);

        } else {

            indicatedPower = indicatedPowerIMEP;

        }

        System.out.printf("Selected Indicated Power: %.2f kW%n", indicatedPower);

        //calculate mechanical efficiency in percentage 
        double mechanicalEfficiency =
        (brakePower / indicatedPower) * 100;

        System.out.println("\n<<Mechanical Performance Results>>");

        System.out.printf(
            "Mechanical Efficiency: %.2f%%%n",
            mechanicalEfficiency
        );

        //calculate indicated thermal efficiency in percentage
        double indicatedThermalEfficiency = (indicatedPower * 3600) / (fuelConsumption * calorificValue) * 100;

        System.out.println("\n<<Indicated Thermal Performance>>");

        System.out.printf(
            "Indicated Thermal Efficiency: %.2f%%%n",
            indicatedThermalEfficiency
        );

        //print final summary of all results
        System.out.println("\n===========================================================================");
        System.out.println("                   FINAL ENGINE PERFORMANCE SUMMARY");
        System.out.println("=============================================================================");
        System.out.println("---------------------------Input Parameters------------------------------");
        System.out.printf("Engine Speed: %.2f RPM%n", engineSpeed);
        System.out.printf("Engine Torque: %.2f N.m%n", engineTorque);
        System.out.printf("Indicated Power Method: %s%n",
                (powerMethod == 1 ? "Direct Measurement" : "IMEP Calculation"));
        if (powerMethod == 2) {
            System.out.printf("Engine Cycle: %s%n",
                    (engineCycle == 1 ? "Two-Stroke" : "Four-Stroke"));
            System.out.printf("Cylinder Bore: %.2f mm%n", cylinderBore);
            System.out.printf("Stroke Length: %.2f mm%n", cylinderStroke);
            System.out.printf("Number of Cylinders: %d%n", numberOfCylinders);
        }        
        System.out.printf("Engine Mass: %.2f kg%n", engineMass);
        System.out.printf("Fuel Consumption: %.2f kg/h%n", fuelConsumption);
        System.out.printf("Calorific Value: %.2f kJ/kg%n", calorificValue);
        if (powerMethod == 2) {
            System.out.printf("IMEP: %.2f kPa%n", imep);
        }
        System.out.println("---------------------------Output Parameters------------------------------");
        if (powerMethod == 2) {
            System.out.printf("Total Engine Displacement: %.3f L%n", displacementInLiters);
        }
        System.out.printf("Indicated Power: %.2f kW%n", indicatedPower);
        System.out.printf("Brake Power: %.2f kW%n", brakePower);
        System.out.printf("Power-to-Weight Ratio: %.3f kW/kg%n", powerToWeightRatio);
        System.out.printf("BSFC: %.3f kg/kWh%n", bsfc);
        System.out.printf("Brake Thermal Efficiency: %.2f%%%n", brakeThermalEfficiency);
        System.out.printf("Mechanical Efficiency: %.2f%%%n", mechanicalEfficiency);
        System.out.printf("Indicated Thermal Efficiency: %.2f%%%n", indicatedThermalEfficiency);
        if (brakeThermalEfficiency > 100) {
            System.out.println(
                "Warning: Brake Thermal Efficiency exceeds 100%. Please check your input data."
            );
        }
        if (mechanicalEfficiency > 100) {
            System.out.println(
                "Warning: Mechanical Efficiency exceeds 100%. Please check your input data."
            );
        }
        if (indicatedThermalEfficiency > 100) {
            System.out.println(
                "Warning: Indicated Thermal Efficiency exceeds 100%. Please check your input data."
            );
        }
        System.out.println("============================================================");
        scanner.close();
    }
}