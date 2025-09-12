package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.EndEffector;
import frc.robot.Constants;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class setWristEndpoint extends Command {
    private final EndEffector endEffector;

    public setWristEndpoint(EndEffector endEffector) {
        this.endEffector = endEffector; 
        addRequirements(endEffector); 
    }

    @Override
    public void initialize() {
        System.out.println("Seting Wrist Endpoint");
    }

    @Override
    public void execute() {
        Constants.endEffectorEndPoint = endEffector.getWristPosition();
    }

    @Override
    public void end(boolean interrupted) {
        System.out.println("Wrist Endpoint Set");
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}