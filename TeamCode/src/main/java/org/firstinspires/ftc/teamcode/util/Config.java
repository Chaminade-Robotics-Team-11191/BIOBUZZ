package org.firstinspires.ftc.teamcode.util;

@com.acmerobotics.dashboard.config.Config
public class Config {
    public static Hardware hardware = new Hardware();
    public static Gains gains = new Gains();
    public static Intake intake = new Intake();
    public static SmallShooter smallShooter = new SmallShooter();

    public static class Hardware {
        public ControlHub ControlHub = new ControlHub();
        public ExpansionHub ExpansionHub = new ExpansionHub();

        public static class ControlHub {
            public String[] motors = {"", "", "", ""};
            public String[] servos = {"leftArm", "rightArm", "smallTurret", "largeTurret", "intakeGateServo", ""};
            public String usb = "limelight";
        }

        public static class ExpansionHub {
            public String[] motors = {"intake", "smallShooter", "largeShooter", ""};
            public String[] servos = {"", "", "", "", "", ""};
        }
    }

    public static class Gains {
        public gains smallShooter = new gains(0.001, 0, 0, 0, 0.03, 0.00015);
        public gains intake = new gains(0, 0, 0, 0, 0, 0);

        public static class gains {
            public double kP, kI, kD;
            public double kS, kV, kA;

            public gains(double kP, double kI, double kD, double kS, double kV, double kA) {
                this.kP = kP;
                this.kI = kI;
                this.kD = kD;
                this.kS = kS;
                this.kV = kV;
                this.kA = kA;
            }
        }
    }

    public static class Intake {
        public double targetRPM = 1150, offRPM = 0.0;
        public double rotationsPerCount = 1.0 / 28.0;
        public GatePositions gatePositions = new GatePositions();
        public ArmPositions armPositions = new ArmPositions();

        public static class GatePositions {
            public double open = 0.0, closed = 0.5;
        }

        public static class ArmPositions {
            public ArmPose up = new ArmPose(0.4, 0.6);
            public ArmPose down = new ArmPose(0.95, 0.05);

            public static class ArmPose {
                public double leftArm, rightArm;

                public ArmPose(double leftArm, double rightArm) {
                    this.leftArm = leftArm;
                    this.rightArm = rightArm;
                }
            }
        }
    }

    public static class SmallShooter {
        public double targetRpm = 3400.0;
        public double velocityToleranceRpm = 25.0;
        public double offRpm = 0.0;
        public double offThrottle = 0.0;
        public double rotationsPerCount = 1.0 / 28.0;
        public TurretPositions turretPositions = new TurretPositions();

        public static class TurretPositions {
            public double smallTurret = 0.5;
            public double pwmMin = 500.0;
            public double pwmMax = 2500.0;
        }
    }
}
