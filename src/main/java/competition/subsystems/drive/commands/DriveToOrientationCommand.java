package competition.subsystems.drive.commands;

import javax.inject.Inject;

import competition.subsystems.pose.PoseSubsystem;
import edu.wpi.first.math.MathUtil;
import xbot.common.command.BaseCommand;
import competition.subsystems.drive.DriveSubsystem;

public class DriveToOrientationCommand extends BaseCommand {

    DriveSubsystem drive;
    PoseSubsystem pose;

    double target = 0 ;
    double prevError = 0;
    double error = 0;
    double errorDelta = 0;
    double derivative = 0;


    @Inject
    public DriveToOrientationCommand(DriveSubsystem driveSubsystem, PoseSubsystem poseSubsystem) {
        this.drive = driveSubsystem;
        this.pose = poseSubsystem;
    }

    public void setTargetHeading(double heading) {
        target = heading;
        prevError = target - pose.getCurrentHeading().getDegrees();
        error = prevError;
        // This method will be called by the test, and will give you a goal heading.
        // You'll need to remember this target position and use it in your calculations.
    }

    @Override
    public void initialize() {
        // If you have some one-time setup, do it here.
    }

    @Override
    public void execute() {
        double dt = .02;
        double current = pose.getCurrentHeading().getDegrees();
        error = Math.IEEEremainder(target - current, 360);
        errorDelta = Math.IEEEremainder(error - prevError, 360);
        derivative = errorDelta / dt;
        prevError = error;
        double power = 0.1 * error + 0.05 * derivative;
        power = MathUtil.clamp(power, -1, 1);
        drive.tankDrive(-power,power);
        // Here you'll need to figure out a technique that:
        // - Gets the robot to turn to the target orientation
        // - Gets the robot stop (or at least be moving really really slowly) at the
        // target position
        // How you do this is up to you. If you get stuck, ask a mentor or student for
        // some hints!
    }

    @Override
    public boolean isFinished() {
        // Modify this to return true once you have met your goal,
        // and you're moving fairly slowly (ideally stopped)
        return Math.abs(error) < 2.0 && Math.abs(derivative) < 0.5;
    }
}
