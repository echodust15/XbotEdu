package competition.subsystems.drive.commands;

import javax.inject.Inject;

import xbot.common.command.BaseCommand;
import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;

public class TurnLeft90DegreesCommand extends BaseCommand {

    DriveSubsystem drive;
    PoseSubsystem pose;
    double goal;
    double prevError;
    double dt;
    double deltaError;
    double currentRotation;
    static private double normalize(double degrees) {
        return Math.IEEEremainder(degrees, 360);
    }

    @Inject
    public TurnLeft90DegreesCommand(DriveSubsystem driveSubsystem, PoseSubsystem pose) {
        this.drive = driveSubsystem;
        this.pose = pose;
    }

    @Override
    public void initialize() {
        goal = normalize(pose.getCurrentHeading().getDegrees())+90;
    }

    @Override
    public void execute() {
        dt = 0.02;
        currentRotation = pose.getCurrentHeading().getDegrees();
        double error = Math.IEEEremainder(goal - currentRotation, 360);
        error += error * dt;

         deltaError = normalize(error - prevError);
        double derivative = deltaError / dt;
        double power = 0.2 * error + 0.02 * derivative;
        drive.tankDrive(-power,power);

        prevError = error;
    }
    @Override
    public boolean isFinished() {
        currentRotation = pose.getCurrentHeading().getDegrees();
        double error = Math.IEEEremainder(goal - currentRotation, 360);
        error += error * dt;

        boolean atGoal = error > -0.01 && error < 0.01;
        boolean notMoving = deltaError> -0.01 && deltaError < 0.01;
        return atGoal && notMoving;


    }
}