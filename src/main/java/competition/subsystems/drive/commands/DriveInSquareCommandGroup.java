package competition.subsystems.drive.commands;

import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import xbot.common.command.BaseCommand;
import xbot.common.command.BaseSequentialCommandGroup;

import javax.inject.Inject;

public class DriveInSquareCommandGroup extends BaseSequentialCommandGroup {

    @Inject
    public DriveInSquareCommandGroup(DriveSubsystem driveSubsystem,
                                     PoseSubsystem poseSubsystem
                                     ) {
        for (int i = 1; i <= 4; i++){
            RelativeDistanceCommand relativeDistanceCommand = new RelativeDistanceCommand(driveSubsystem,
                     poseSubsystem);
            relativeDistanceCommand.setDistanceTravel(5);
            addCommands(relativeDistanceCommand, new TurnLeft90DegreesCommand(driveSubsystem,
                     poseSubsystem));
        }
    }
}

