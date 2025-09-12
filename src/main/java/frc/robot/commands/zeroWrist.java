package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.EndEffector;

public class zeroWrist extends Command {
    private final EndEffector endEffector;

    public zeroWrist(EndEffector endEffector) {
        this.endEffector = endEffector; 
        addRequirements(endEffector); 
    }

    @Override
    public void initialize() {
        System.out.println("Zeroing Wrist");
    }

    @Override
    public void execute() {
        endEffector.zeroWrist();
    }

    @Override
    public void end(boolean interrupted) {
        System.out.println("Wrist Zeroed");
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}