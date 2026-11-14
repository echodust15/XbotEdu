package competition.subsystems.drive.commands;

import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;
import edu.wpi.first.math.MathUtil;
import xbot.common.command.BaseCommand;

import javax.inject.Inject;

public class RelativeDistanceCommand extends BaseCommand {
    DriveSubsystem drive;
    PoseSubsystem pose;
    double start;
    private double velocity = 0;
    private double distanceTravel;
    public double previousPosition;

    @Inject
    public RelativeDistanceCommand(DriveSubsystem driveSubsystem, PoseSubsystem poseSubsystem) {
    this.drive = driveSubsystem;
    this.pose = poseSubsystem;
}

public void setDistanceTravel(double distanceTravel) {
    this.distanceTravel = distanceTravel;
}


@Override
public void initialize() {
    start = pose.getPosition();
    previousPosition = start;
    velocity = 0;
}


@Override
public void execute() {
    double currentPosition = pose.getPosition();
    double error = start + distanceTravel - currentPosition;
    velocity = currentPosition - previousPosition;
    previousPosition = currentPosition;
    double power = error * 2 - velocity * 50;
    power = MathUtil.clamp(power, -1, 1);
    drive.tankDrive(power,power);



}
@Override
public boolean isFinished() {
    double currentPosition = pose.getPosition();
    double error = start + distanceTravel - currentPosition;
    boolean atGoal = error > -0.01 && error < 0.01;
    boolean notMoving = velocity > -0.01 && velocity < 0.01;
    return atGoal && notMoving;
}
}