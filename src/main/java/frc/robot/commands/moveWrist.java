package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.EndEffector;
import frc.robot.Constants;

public class moveWrist extends Command {
    private final EndEffector endEffector;
    private final double speed; 

    public moveWrist  (EndEffector endEffector, double speed) {
        this.speed = speed;
        this.endEffector = endEffector; 
        addRequirements(endEffector); 
    }

    @Override
    public void initialize() {
        System.out.println("Moving Wrist");
    }

    @Override
    public void execute() {
        endEffector.moveWrist(speed);
    }

    @Override
    public void end(boolean interrupted) {
        endEffector.moveWrist(Constants.SUPERZERO);
        System.out.println("Stopping Wrist");
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}