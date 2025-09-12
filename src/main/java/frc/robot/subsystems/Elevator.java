package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import frc.robot.Constants;

public class Elevator extends SubsystemBase {
    private final TalonFX elevatorMaster;
    private final TalonFX elevatorSlave;

    // Track the current commanded setpoint for dashboard/debug
    private double setPoint = 0;

    // Cache a MotionMagic request object
    private final MotionMagicVoltage m_request =
        new MotionMagicVoltage(0).withEnableFOC(true);

    public Elevator() {
        elevatorMaster = new TalonFX(Constants.ELEVATOR_MASTER_ID);
        elevatorSlave = new TalonFX(Constants.ELEVATOR_SLAVE_ID);

        var elevatorMotorConfigs = new TalonFXConfiguration();

        // Zero encoders on startup
        elevatorMaster.setPosition(Constants.SUPERZERO);
        elevatorSlave.setPosition(Constants.SUPERZERO);

        // Brake Mode
        elevatorMotorConfigs.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        // Motion Magic settings
        MotionMagicConfigs motionMagicConfigs = elevatorMotorConfigs.MotionMagic;
        motionMagicConfigs.MotionMagicCruiseVelocity = Constants.elevatorVelocity;
        motionMagicConfigs.MotionMagicAcceleration = Constants.elevatorAcceleration;

        // Current limits
        var limitConfigs = elevatorMotorConfigs.CurrentLimits;
        limitConfigs.StatorCurrentLimit = Constants.elevatorCurrentLimit;
        limitConfigs.StatorCurrentLimitEnable = true;

        // Apply configs
        elevatorMaster.getConfigurator().apply(elevatorMotorConfigs);
        elevatorSlave.getConfigurator().apply(elevatorMotorConfigs);

        // Brake mode
        elevatorSlave.setNeutralMode(NeutralModeValue.Brake);
        elevatorMaster.setNeutralMode(NeutralModeValue.Brake);

        // Make slave follow the master automatically
        elevatorSlave.setControl(new MotionMagicVoltage(0)); // default
    }

    public void setSetpoint(double setPoint) {
        System.out.println("ITS DOING THE THINGS");
        this.setPoint = setPoint;
        elevatorMaster.setControl(m_request.withPosition(setPoint));
        elevatorSlave.setControl(m_request.withPosition(setPoint));
    }

    /** Open-loop manual control */
    public void setSpeed(double speed) {
        elevatorMaster.set(-speed);
        elevatorSlave.set(-speed);
    }

    /** Reset encoder position to zero reference */
    public void zeroElevator() {
        elevatorMaster.setPosition(Constants.SUPERZERO);
        elevatorSlave.setPosition(Constants.SUPERZERO);
    }

    public double getMasterPosition() {
        return elevatorMaster.getPosition().getValueAsDouble();
    }

    public double getSlavePosition() {
        return elevatorSlave.getPosition().getValueAsDouble();
    }

    public double getMasterVelocity() {
        return elevatorMaster.getVelocity().getValueAsDouble();
    }

    public double getSlaveVelocity() {
        return elevatorSlave.getVelocity().getValueAsDouble();
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Elevator Position (Master):", getMasterPosition());
        SmartDashboard.putNumber("Elevator Position (Slave):", getSlavePosition());
        SmartDashboard.putNumber("Elevator Velocity Real (Master):", getMasterVelocity());
        SmartDashboard.putNumber("Elevator Velocity Real (Slave):", getSlaveVelocity());
        SmartDashboard.putNumber("Elevator Velocity Set:", Constants.elevatorVelocity);
        SmartDashboard.putNumber("Elevator Setpoint:", setPoint);
    }
}
