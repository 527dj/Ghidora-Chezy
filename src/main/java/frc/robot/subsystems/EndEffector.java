package frc.robot.subsystems;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import edu.wpi.first.wpilibj.DigitalInput;
import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
//import com.ctre.phoenix6.controls.PlayTone;
//import com.ctre.phoenix6.controls.PlayChirp;
import java.io.File;
import com.ctre.phoenix6.signals.NeutralModeValue;
import frc.robot.Constants;

public class EndEffector extends SubsystemBase {
    private final TalonFX endEffectorWrist;
    private final TalonFX endEffectorRoller;
    private final double setPoint=0;
    public EndEffector() {
        // Initialize motors (adjust ports as needed)
        endEffectorWrist = new TalonFX(Constants.EndEffector_WRIST_MOTOR_ID);
        endEffectorRoller = new TalonFX(Constants.EndEffector_ROLLER_MOTOR_ID);

        endEffectorWrist.setPosition(Constants.SUPERZERO);
        endEffectorWrist.setNeutralMode(NeutralModeValue.Brake);
    }

    public void moveRoller(double speed){
        endEffectorRoller.set(-speed);
    }

    public void moveWrist(double speed){
        endEffectorWrist.set(-speed);
    }

    public void setWristPosition(double position){
        MotionMagicVoltage motionMagic = new MotionMagicVoltage(position);
        endEffectorWrist.setControl(motionMagic);
        endEffectorWrist.setPosition(position);
    }

    public void zeroWrist(){
        endEffectorWrist.setPosition(Constants.SUPERZERO);

    }

    public void zeroEndPoint(){
        Constants.endEffectorEndPoint = endEffectorWrist.getPosition().getValueAsDouble();
        SmartDashboard.putNumber("End Effector End Point", Constants.endEffectorEndPoint);
    }

    public double getWristPosition(){
        return endEffectorWrist.getPosition().getValueAsDouble();
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Wrist Position", getWristPosition());
        SmartDashboard.putNumber("Wrist Setpoint", setPoint);
        SmartDashboard.putNumber("End Effector End Point", Constants.endEffectorEndPoint);
    }
}