package competition.subsystems.drive.commands;

import javax.inject.Inject;

import edu.wpi.first.math.MathUtil;
import xbot.common.command.BaseCommand;
import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;
import xbot.common.properties.DoubleProperty;
import xbot.common.properties.PropertyFactory;

public class DriveToPositionCommand extends BaseCommand {

    DriveSubsystem drive;
    PoseSubsystem pose;
    double goal;
    //DoubleProperty pProperty;
    //DoubleProperty dProperty;
    double velocity = 0;
    double currentPosition;
    double previousPosition;



    @Inject
    public DriveToPositionCommand(DriveSubsystem driveSubsystem, PoseSubsystem pose, PropertyFactory propertyFactory) {
        this.drive = driveSubsystem;
        this.pose = pose;
        propertyFactory.setPrefix(this);
        //pProperty = propertyFactory.createPersistentProperty("p",1);
       // dProperty = propertyFactory.createPersistentProperty("d", 1);
    }

    public void setTargetPosition(double position) {
        this.goal = position;
        // This method will be called by the test, and will give you a goal distance.
        // You'll need to remember this target position and use it in your calculations.
    }
    @Override
    public void initialize() {
        // If you have some one-time setup, do it here.
    }

    @Override
    public void execute() {
        currentPosition = pose.getPosition();
        double error = goal - currentPosition;

        velocity = currentPosition - previousPosition;
        double power = error * 2 - velocity * 50;
        power = MathUtil.clamp(power, -1, 1);
        drive.tankDrive(power,power);
        previousPosition = currentPosition;
        // Here you'll need to figure out a technique that:
        // - Gets the robot to move to the target position
        // - Hint: use pose.getPosition() to find out where you are
        // - Gets the robot stop (or at least be moving really really slowly) at the
        // target position
        // How you do this is up to you. If you get stuck, ask a mentor or student for
        // some hints!
        //drive.tankDrive(0.25,0.25);
        //pose.getPosition();
    }

    @Override
    public boolean isFinished() {
        currentPosition = pose.getPosition();
        double error = goal-currentPosition;
        velocity = currentPosition - previousPosition;
        boolean atGoal = error > -0.01 && error < 0.01;
        boolean notMoving = velocity > -0.01 && velocity < 0.01;
        return atGoal && notMoving;
        //double currentPosition = pose.getPosition();
        //double error = goal-currentPosition;
       // return error > -0.01 && error < 0.01;

    }
        // Modify this to return true once you have met your goal,
        // and you're moving fairly slowly (ideally stopped)

}
