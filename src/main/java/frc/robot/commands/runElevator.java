package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Elevator;
import frc.robot.Constants;

public class runElevator extends Command {
    private final Elevator elevator;
    private final double speed; 

    public runElevator  (Elevator elevator, double speed) {
        this.speed = speed;
        this.elevator = elevator; 
        addRequirements(elevator); 
    }

    @Override
    public void initialize() {
        System.out.println("Moving Elevator");
    }

    @Override
    public void execute() {
        elevator.setSpeed(speed);
    }

    @Override
    public void end(boolean interrupted) {
        elevator.setSpeed(Constants.SUPERZERO);
        System.out.println("Stopping Elevator");
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}