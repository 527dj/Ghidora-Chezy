package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Elevator;

public class moveElevatorSET extends Command {
    private final Elevator elevator;
    private final double setPoint;

    public moveElevatorSET(Elevator elevator, double setPoint) {
        this.elevator = elevator;
        this.setPoint = setPoint;
        addRequirements(elevator); 
    }

    @Override
    public void initialize() {
        // Send the Motion Magic request once
        elevator.setSetpoint(setPoint);
        System.out.println("Moving Elevator To SetPoint: " + setPoint);
    }

    @Override
    public void execute() {
        // Nothing needed here — TalonFX is handling motion magic internally
    }

    @Override
    public void end(boolean interrupted) {
        System.out.println("Stopping Elevator, interrupted=" + interrupted);
        // optional: cut power if you don’t want to hold position
        // elevator.setSpeed(0);
    }

    @Override
    public boolean isFinished() {
        // End when elevator is close enough to the target
        double error = Math.abs(elevator.getMasterPosition() - setPoint);
        return error < 0.5; // tune tolerance as needed
    }
}
