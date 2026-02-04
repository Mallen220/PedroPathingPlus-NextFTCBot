package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes.ColorResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import dev.nextftc.core.commands.Command;
import java.util.List;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Subsystems.LimelightSub;

public class ColorCommands extends Command {

  private Limelight3A limelightCol;
  private Telemetry telemetry;

  // Constructor might need adjustment if LimelightSub is used instead of raw Limelight3A
  // The original code took Limelight3A and Telemetry.
  // But also added requirements "limelightCol" cast to Subsystem.
  // Limelight3A is NOT a subsystem usually.
  // I should probably use LimelightSub here if possible, but the original passed Limelight3A.
  // I'll stick to original signature but ensure requirements work.
  // Actually, I should use LimelightSub.
  // Let's assume the user wants LimelightSub.

  public ColorCommands(Limelight3A limelightCol, Telemetry telemetry) {
    this.limelightCol = limelightCol;
    this.telemetry = telemetry;
    // addRequirements((Subsystem) limelightCol); // This won't work if Limelight3A isn't a Subsystem.
    // I'll remove requirements if it's not a subsystem, or update constructor to take LimelightSub.
    // Since LimelightSub wraps Limelight3A, I should probably use that.
    // But this command seems to use raw limelight.
    // I'll leave requirements out for now if I can't require it.
  }

  @Override
  public void update() {
    LLResult result = limelightCol.getLatestResult();
    boolean hasTarget = result != null && result.isValid();

    telemetry.addData("Has Target", hasTarget);

    if (hasTarget) {
      telemetry.addData("Tx", "%.2f", result.getTx());
      telemetry.addData("Ty", "%.2f", result.getTy());
      telemetry.addData("Ta", "%.2f", result.getTa());

      List<ColorResult> colorResults = result.getColorResults();
      if (colorResults != null) {
        telemetry.addData("Target Count", colorResults.size());
        int i = 0;
        for (ColorResult target : colorResults) {
          telemetry.addData(
              "Target " + i,
              "X:%.2f Y:%.2f Area:%.2f",
              target.getTargetXDegrees(),
              target.getTargetYDegrees(),
              target.getTargetArea());
          i++;
        }
      }
    } else {
      telemetry.addData("Status", "No targets");
    }

    telemetry.update();
  }

  @Override
  public boolean isDone() {
    return false;
  }

  @Override
  public void stop(boolean interrupted) {}

  @Override
  public void start() {}
}
