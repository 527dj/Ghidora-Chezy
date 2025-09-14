package frc.robot.subsystems;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix.motorcontrol.ControlMode;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants;

public class Intake extends SubsystemBase {
    private final TalonFX intakeRoller;
    private final TalonFX intakeWrist;
    private final TalonFX indexer;

    public Intake() {
        intakeRoller = new TalonFX(Constants.INTAKE_ROLLER_ID);
        intakeWrist = new TalonFX(Constants.INTAKE_WRIST_ID);
        indexer = new TalonFX(Constants.INDEXER_MOTOR_ID);
    }

    public void moveRoller(double speed) {
        intakeRoller.set(speed);
        indexer.set(speed);
    }

    public double getRealSpeed(){
        return intakeRoller.getVelocity().getValueAsDouble();
    }

    public void moveWrist(double speed) {
        intakeWrist.set(speed);
    }

    public double getWristPosition(){
        return intakeWrist.getPosition().getValueAsDouble();
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Intake Speed (Real):", getRealSpeed());  
        SmartDashboard.putNumber("Intake Speed (Set):", Constants.intakeSpeed); 
        SmartDashboard.putNumber("Wrist Position", getWristPosition());
    }
}