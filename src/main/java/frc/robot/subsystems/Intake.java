package frc.robot.subsystems;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix.motorcontrol.ControlMode;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants;

public class Intake extends SubsystemBase {
    private final TalonFX intakeMotor;

    public Intake(int motorID) {
        intakeMotor = new TalonFX(Constants.INTAKE_MOTOR_ID);
    }

    public void run(double speed) {
        intakeMotor.set(speed);
    }

    public void stop() {
        intakeMotor.set(0);
    }

    public double getRealSpeed(){
        return intakeMotor.getVelocity().getValueAsDouble();
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Intake Speed (Real):", getRealSpeed());  
        SmartDashboard.putNumber("Intake Speed (Set):", Constants.intakeSpeed); 
    }
}