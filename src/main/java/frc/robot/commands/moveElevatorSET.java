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
    public void end(boolean interrupted) {
        System.out.println("Stopping Elevator, interrupted=" + interrupted);

    }

    @Override
    public boolean isFinished() {
        double error = Math.abs(elevator.getMasterPosition() - setPoint);
        return error < 0.5;
    }
}
