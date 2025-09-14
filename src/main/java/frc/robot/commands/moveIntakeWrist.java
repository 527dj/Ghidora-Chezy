package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake;
import frc.robot.Constants;

public class moveIntakeWrist extends Command {
    private final Intake intake;
    private final double speed; 

    public moveIntakeWrist  (Intake intake, double speed) {
        this.speed = speed;
        this.intake = intake; 
        addRequirements(intake); 
    }

    @Override
    public void initialize() {
        System.out.println("Moving Wrist");
    }

    @Override
    public void execute() {
        intake.moveWrist(speed);
    }

    @Override
    public void end(boolean interrupted) {
        intake.moveWrist(Constants.SUPERZERO);
        System.out.println("Stopping Wrist");
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}