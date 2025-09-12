package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.EndEffector;
import frc.robot.Constants;

public class moveRoller extends Command {
    private final EndEffector endEffector;
    private final double speed; 

    public moveRoller (EndEffector endEffector, double speed) {
        this.speed = speed;
        this.endEffector = endEffector; 
        addRequirements(endEffector); 
    }

    @Override
    public void initialize() {
        System.out.println("Moving Roller");
    }

    @Override
    public void execute() {
        endEffector.moveRoller(speed);
    }

    @Override
    public void end(boolean interrupted) {
        endEffector.moveRoller(Constants.SUPERZERO);
        System.out.println("Stopping Roller");
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}