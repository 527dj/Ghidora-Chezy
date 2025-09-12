package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Elevator;

public class zeroElevator extends Command {
    private final Elevator elevator;

    public zeroElevator(Elevator elevator) {
        this.elevator = elevator; 
        addRequirements(elevator); 
    }

    @Override
    public void initialize() {
        System.out.println("Zeroing Elevator");
    }

    @Override
    public void execute() {
        elevator.zeroElevator();
    }

    @Override
    public void end(boolean interrupted) {
        System.out.println("Elevator Zeroed");
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}