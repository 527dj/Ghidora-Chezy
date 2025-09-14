// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.*;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;
import frc.robot.commands.moveElevatorSET;
import frc.robot.commands.moveWrist;
import frc.robot.commands.zeroElevator;
import frc.robot.commands.runElevator;
import frc.robot.commands.moveRoller;
import frc.robot.commands.setWristEndpoint;
import frc.robot.commands.zeroWrist;
import frc.robot.commands.runIntake;
import frc.robot.commands.moveIntakeWrist;
import frc.robot.subsystems.EndEffector;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Elevator;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.RobotModeTriggers;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine.Direction;

import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.CommandSwerveDrivetrain;

public class RobotContainer {
    private double MaxSpeed = TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); // kSpeedAt12Volts desired top speed
    private double MaxAngularRate = RotationsPerSecond.of(0.75).in(RadiansPerSecond); // 3/4 of a rotation per second max angular velocity
    private final Elevator elevator = new Elevator();
    private final EndEffector endEffector = new EndEffector();
    private final Intake Intake = new Intake();

    /* Setting up bindings for necessary control of the swerve drive platform */
    private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
            .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1) // Add a 10% deadband
            .withDriveRequestType(DriveRequestType.OpenLoopVoltage); // Use open-loop control for drive motors
    private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake();
    private final SwerveRequest.PointWheelsAt point = new SwerveRequest.PointWheelsAt();

    private final Telemetry logger = new Telemetry(MaxSpeed);

    private final CommandXboxController joystick = new CommandXboxController(0);
    private final CommandXboxController operatorController = new CommandXboxController(1);
    public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
        // Note that X is defined as forward according to WPILib convention,
        // and Y is defined as to the left according to WPILib convention.
        drivetrain.setDefaultCommand(
            // Drivetrain will execute this command periodically
            drivetrain.applyRequest(() ->
                drive.withVelocityX(-joystick.getLeftY() * MaxSpeed) // Drive forward with negative Y (forward)
                    .withVelocityY(-joystick.getLeftX() * MaxSpeed) // Drive left with negative X (left)
                    .withRotationalRate(-joystick.getRightX() * MaxAngularRate) // Drive counterclockwise with negative X (left)
            )
        );

        // Idle while the robot is disabled. This ensures the configured
        // neutral mode is applied to the drive motors while disabled.
        final var idle = new SwerveRequest.Idle();
        RobotModeTriggers.disabled().whileTrue(
            drivetrain.applyRequest(() -> idle).ignoringDisable(true)
        );

        joystick.a().whileTrue(drivetrain.applyRequest(() -> brake));
        joystick.b().whileTrue(drivetrain.applyRequest(() ->
            point.withModuleDirection(new Rotation2d(-joystick.getLeftY(), -joystick.getLeftX()))
        ));

        // Run SysId routines when holding back/start and X/Y.
        // Note that each routine should be run exactly once in a single log.
        joystick.back().and(joystick.y()).whileTrue(drivetrain.sysIdDynamic(Direction.kForward));
        joystick.back().and(joystick.x()).whileTrue(drivetrain.sysIdDynamic(Direction.kReverse));
        joystick.start().and(joystick.y()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kForward));
        joystick.start().and(joystick.x()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kReverse));

        // reset the field-centric heading on left bumper press
        joystick.leftBumper().onTrue(drivetrain.runOnce(() -> drivetrain.seedFieldCentric()));

        drivetrain.registerTelemetry(logger::telemeterize);

        //=================DRIVER CONTROLS=================
        //joystick.povDown().whileTrue(new moveElevatorSET(elevator, Constants.elevatorL2));
        joystick.leftBumper().whileTrue(new moveWrist(endEffector, Constants.wristSpeed));
        joystick.leftTrigger().whileTrue(new moveWrist(endEffector, -Constants.wristSpeed));
        joystick.rightBumper().whileTrue(new moveRoller(endEffector, Constants.rollerSpeed));
        joystick.rightTrigger().whileTrue(new moveRoller(endEffector, -Constants.rollerSpeed));
        joystick.povUp().whileTrue(new moveIntakeWrist(Intake, Constants.intakeWristSpeed));
        joystick.povDown().whileTrue(new moveIntakeWrist(Intake, -Constants.intakeWristSpeed));
        joystick.povLeft().whileTrue(new runIntake(Intake, Constants.intakeSpeed));
        joystick.povRight().whileTrue(new runIntake(Intake, -Constants.intakeSpeed));

        //=================OPERATOR CONTROLS=================
        //Zeroing
        operatorController.povRight().whileTrue(new zeroWrist(endEffector));
        operatorController.povLeft().whileTrue(new setWristEndpoint(endEffector));
        operatorController.x().whileTrue(new zeroElevator(elevator));
        //Jogging
        operatorController.y().whileTrue(new runElevator(elevator, Constants.elevatorSpeed));
        operatorController.a().whileTrue(new runElevator(elevator, Constants.elevatorSpeedDown) );
    }

    public Command getAutonomousCommand() {
        return Commands.print("No autonomous command configured");
    }
}
