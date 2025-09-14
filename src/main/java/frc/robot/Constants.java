package frc.robot;

public class Constants {
    public static final double SUPERZERO = 0.0; //Just a default setpoint for all, sets everything to 0, or whatever you change it to

    //====================DEVICE IDS====================
    //Elevator
    public static final int ELEVATOR_MASTER_ID = 19;
    public static final int ELEVATOR_SLAVE_ID = 20;
    //Intake
    public static final int INTAKE_ROLLER_ID = 3;
    public static final int INTAKE_WRIST_ID = 4;
    public static final int INDEXER_MOTOR_ID = 5;
    //EndEffector
    public static final int EndEffector_WRIST_MOTOR_ID = 17;
    public static final int EndEffector_ROLLER_MOTOR_ID = 18;
    //====================CONSTANTS====================
    //Elevator Constants
    public static final double elevatorVelocity = 150.0;
    public static final double elevatorAcceleration = 300.0;
    public static final double elevatorCurrentLimit = 80.0;
    public static final double elevatorSpeed = 0.1;
    public static final double elevatorSpeedDown = -0.15;
    //Elevator Setpoints
    public static final double elevatorL2= -5.25;
    public static final double elevatorL3= -11.5;
    public static final double elevatorL4= -24.14;
    
    //Intake Constants
    public static final double intakeSpeed = 0.5;
    public static final double intakeWristSpeed = 0.25;

    //EndEffector Constants
    public static final double wristSpeed = 0.1;
    public static final double rollerSpeed = 0.5;
    public static double endEffectorEndPoint = 0.0;

}