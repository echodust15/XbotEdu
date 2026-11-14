package competition.subsystems.drive.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import xbot.common.command.BaseCommand;
import xbot.common.command.BaseSequentialCommandGroup;

import javax.inject.Inject;

public class DriveInSquareCommandGroup extends BaseSequentialCommandGroup {

    @Inject
    public DriveInSquareCommandGroup(RelativeDistanceCommand relativeDistanceCommand,
                                           TurnLeft90DegreesCommand turnLeft90DegreesCommand) {
        relativeDistanceCommand.setDistanceTravel(5);
        new SequentialCommandGroup(
                relativeDistanceCommand
                . andThen(turnLeft90DegreesCommand)
        );

    }
}

