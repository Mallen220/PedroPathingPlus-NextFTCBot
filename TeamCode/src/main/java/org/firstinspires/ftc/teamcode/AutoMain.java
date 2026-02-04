package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import dev.nextftc.core.commands.CommandManager;

@Autonomous(name = "Main Autonomous")
public class AutoMain extends LinearOpMode {
  private RobotContainer robotContainer;

  @Override
  public void runOpMode() {
    telemetry.addLine("AutoMain: Initializing...");
    telemetry.update();

    robotContainer = new RobotContainer(hardwareMap, gamepad1, gamepad2, telemetry, this);
    robotContainer.configureAuto();

    telemetry.addLine("AutoMain: Initialization complete");
    telemetry.update();

    waitForStart();

    while (opModeIsActive()) {
        CommandManager.INSTANCE.run();
        robotContainer.run();
        telemetry.update();
    }
  }
}
