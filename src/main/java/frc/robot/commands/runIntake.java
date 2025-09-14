package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake;
import frc.robot.Constants;

public class runIntake extends Command {
    private final Intake Intake;
    private final double speed; 

    public runIntake  (Intake Intake, double speed) {
        this.speed = speed;
        this.Intake = Intake; 
        addRequirements(Intake); 
    }

    @Override
    public void initialize() {
        System.out.println("Running Intake");
    }

    @Override
    public void execute() {
        Intake.moveRoller(speed);
    }

    @Override
    public void end(boolean interrupted) {
        Intake.moveRoller(Constants.SUPERZERO);
        System.out.println("Stopping Intake");
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}