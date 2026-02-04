package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.hardware.Gamepad;
import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Utils.Utils;

public class DriveCommand extends Command {
  private final Drivetrain drive;
  private final Gamepad gamepad;

  private final double tolerance = 0.1; // Tolerance for joystick input

  public DriveCommand(final Drivetrain drive, final Gamepad gamepad) {
    this.drive = drive;
    this.gamepad = gamepad;
    requires(drive);
  }

  @Override
  public void start() {
  }

  @Override
  public void update() {
    if (!Utils.isWithinTolerance(0, gamepad.left_stick_y, tolerance)
        || !Utils.isWithinTolerance(0, gamepad.left_stick_x, tolerance)
        || !Utils.isWithinTolerance(0, gamepad.right_stick_x, tolerance)) {
      drive.driveFieldCentric(-gamepad.left_stick_y, -gamepad.left_stick_x, -gamepad.right_stick_x);
    } else {
      drive.stopMotors();
    }
  }

  @Override
  public void stop(final boolean interrupted) {
    if (interrupted || isDone()) {
      drive.stopMotors();
    }
  }

  @Override
  public boolean isDone() {
    return false;
  }
}
