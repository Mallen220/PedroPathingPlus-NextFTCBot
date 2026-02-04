package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import dev.nextftc.core.commands.CommandManager;

@TeleOp(name = "Main TeleOp 2025-26")
public class TeleOpMain extends LinearOpMode {
  private RobotContainer robotContainer;

  @Override
  public void runOpMode() {
    robotContainer = new RobotContainer(hardwareMap, gamepad1, gamepad2, telemetry, this);
    robotContainer.configureTeleOp();

    waitForStart();

    while (opModeIsActive()) {
        CommandManager.INSTANCE.run();
        robotContainer.run();
        telemetry.update();
    }
  }
}
