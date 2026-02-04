package org.firstinspires.ftc.teamcode;

import com.pedropathingplus.pathing.NamedCommands;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.CommandManager;
import dev.nextftc.core.commands.utility.InstantCommand;
import dev.nextftc.core.commands.groups.SequentialGroup;
import dev.nextftc.core.commands.delays.Delay;
import dev.nextftc.bindings.Button;
import dev.nextftc.bindings.BindingManager;
import java.io.IOException;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.AutoChooser;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.BlueLeaveBigTri;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.BlueLeaveLittleTri;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.BlueTwelveArtifact;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.BlueTwelveArtifactFromObelisk;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.RedLeaveBigTri;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.RedLeaveLittleTri;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.RedTwelveArtifact;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.RedTwelveArtifactFromObelisk;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.reg;
import org.firstinspires.ftc.teamcode.Commands.BombshellPushUpCommand;
import org.firstinspires.ftc.teamcode.Commands.BombshellReverseCommand;
import org.firstinspires.ftc.teamcode.Commands.DriveCommand;
import org.firstinspires.ftc.teamcode.Commands.ExpelIntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.ExpelStorageAndIntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.OuttakeCommand;
import org.firstinspires.ftc.teamcode.Commands.OuttakeFastCommand;
import org.firstinspires.ftc.teamcode.Commands.StoreArtifactsCommand;
import org.firstinspires.ftc.teamcode.Commands.TransferToStorageCommand;
import org.firstinspires.ftc.teamcode.Subsystems.BombshellServo;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake;
import org.firstinspires.ftc.teamcode.Subsystems.Storage;

public class RobotContainer {
  // Subsystems
  private Drivetrain drive;
  private Drivetrain autoDrive;
  private Intake intake;
  private Outtake outtake;
  private BombshellServo bombshellServo;

  private Storage storage;

  // Dependencies
  private final HardwareMap hardwareMap;
  private final Telemetry telemetry;
  private final Gamepad gamepad1;
  private final Gamepad gamepad2;
  private final LinearOpMode opMode;

  public enum gameMode {
    Auto,
    TeleOp
  }

  private gameMode currentGameMode = null;

  public enum AutoMode {
    DoNothingAuto,
    ExampleAuto,
    reg,
    BlueTwelveArtifact,
    RedTwelveArtifact,
    BlueTwelveArtifactFromObelisk,
    RedTwelveArtifactFromObelisk,
    BlueLeaveLittleTri,
    RedLeaveLittleTri,
    BlueLeaveBigTri,
    RedLeaveBigTri;
  }

  private AutoMode currentAuto;

  public RobotContainer(
      final HardwareMap hardwareMap,
      final Gamepad gamepad1,
      final Gamepad gamepad2,
      final Telemetry telemetry,
      final LinearOpMode opMode) {
    this.hardwareMap = hardwareMap;
    this.gamepad1 = gamepad1;
    this.gamepad2 = gamepad2;
    this.telemetry = telemetry;
    this.opMode = opMode;
  }

  public LinearOpMode getJavaBot() {
    return opMode;
  }

  public void initializeSubsystems() {
    intake = new Intake(hardwareMap);
    drive = new Drivetrain(hardwareMap, telemetry);
    autoDrive = drive;
    outtake = new Outtake(hardwareMap, telemetry);
    storage = new Storage(hardwareMap);
    bombshellServo = new BombshellServo(hardwareMap, telemetry);
  }

  public void configureTeleOp() {
    currentGameMode = gameMode.TeleOp;
    initializeSubsystems();

    CommandManager.INSTANCE.scheduleCommand(new DriveCommand(drive, gamepad1));

    configureButtonBindings();
  }

  public void configureAuto() {
    currentGameMode = gameMode.Auto;
    initializeSubsystems();
    registerNamedCommands();

    CommandManager.INSTANCE.scheduleCommand(new AutoChooser(this, gamepad1, telemetry));
  }

  private void configureButtonBindings() {
    // Instantiate commands for bindings
    Command transferCmd = new TransferToStorageCommand(intake, storage);
    new Button(() -> gamepad1.dpad_up)
        .whenBecomesTrue(transferCmd)
        .whenBecomesFalse(new InstantCommand(() -> CommandManager.INSTANCE.cancelCommand(transferCmd)));

    new Button(() -> gamepad1.b)
        .whenBecomesTrue(new InstantCommand(() -> {
            intake.stop();
            storage.stop();
        }));

    Command expelStorageCmd = new ExpelStorageAndIntakeCommand(intake, storage);
    new Button(() -> gamepad1.dpad_down)
        .whenBecomesTrue(expelStorageCmd)
        .whenBecomesFalse(new InstantCommand(() -> CommandManager.INSTANCE.cancelCommand(expelStorageCmd)));

    Command storeCmd = new StoreArtifactsCommand(storage);
    new Button(() -> gamepad1.dpad_right)
        .whenBecomesTrue(storeCmd)
        .whenBecomesFalse(new InstantCommand(() -> CommandManager.INSTANCE.cancelCommand(storeCmd)));

    Command intakeCmd = new IntakeCommand(intake);
    new Button(() -> gamepad1.a)
        .whenBecomesTrue(intakeCmd)
        .whenBecomesFalse(new InstantCommand(() -> CommandManager.INSTANCE.cancelCommand(intakeCmd)));

    Command expelIntakeCmd = new ExpelIntakeCommand(intake);
    new Button(() -> gamepad1.y)
        .whenBecomesTrue(expelIntakeCmd)
        .whenBecomesFalse(new InstantCommand(() -> CommandManager.INSTANCE.cancelCommand(expelIntakeCmd)));

    new Button(() -> gamepad2.x)
        .whenBecomesTrue(new OuttakeCommand(outtake));

    new Button(() -> gamepad2.y)
        .whenBecomesTrue(new InstantCommand(() -> outtake.stop()));

    new Button(() -> gamepad2.a)
        .whenBecomesTrue(new OuttakeFastCommand(outtake));

    Command pushUpCmd = new BombshellPushUpCommand(bombshellServo);
    new Button(() -> gamepad2.right_bumper)
        .whenBecomesTrue(pushUpCmd)
        .whenBecomesFalse(new InstantCommand(() -> CommandManager.INSTANCE.cancelCommand(pushUpCmd)));

    Command reverseCmd = new BombshellReverseCommand(bombshellServo);
    new Button(() -> gamepad2.left_bumper)
        .whenBecomesTrue(reverseCmd)
        .whenBecomesFalse(new InstantCommand(() -> CommandManager.INSTANCE.cancelCommand(reverseCmd)));
  }

  public void scheduleAutoCommands(final AutoMode selectedAutoMode) {
    telemetry.addData("Starting Auto Mode", selectedAutoMode);
    telemetry.update();

    try {
      if (selectedAutoMode == AutoMode.DoNothingAuto) {
        CommandManager.INSTANCE.scheduleCommand(new InstantCommand(() -> {}));
      } else if (selectedAutoMode == AutoMode.reg) {
        CommandManager.INSTANCE.scheduleCommand(new reg(autoDrive, hardwareMap));
      } else if (selectedAutoMode == AutoMode.BlueTwelveArtifact) {
        CommandManager.INSTANCE.scheduleCommand(new BlueTwelveArtifact(autoDrive, intake, storage, outtake));
      } else if (selectedAutoMode == AutoMode.RedTwelveArtifact) {
        CommandManager.INSTANCE.scheduleCommand(new RedTwelveArtifact(autoDrive, intake));
      } else if (selectedAutoMode == AutoMode.BlueTwelveArtifactFromObelisk) {
        CommandManager.INSTANCE.scheduleCommand(new BlueTwelveArtifactFromObelisk(autoDrive, intake));
      } else if (selectedAutoMode == AutoMode.RedTwelveArtifactFromObelisk) {
        CommandManager.INSTANCE.scheduleCommand(new RedTwelveArtifactFromObelisk(autoDrive, intake));
      } else if (selectedAutoMode == AutoMode.BlueLeaveLittleTri) {
        CommandManager.INSTANCE.scheduleCommand(new BlueLeaveLittleTri(autoDrive));
      } else if (selectedAutoMode == AutoMode.RedLeaveLittleTri) {
        CommandManager.INSTANCE.scheduleCommand(new RedLeaveLittleTri(autoDrive));
      } else if (selectedAutoMode == AutoMode.BlueLeaveBigTri) {
        CommandManager.INSTANCE.scheduleCommand(new BlueLeaveBigTri(autoDrive));
      } else if (selectedAutoMode == AutoMode.RedLeaveBigTri) {
        CommandManager.INSTANCE.scheduleCommand(new RedLeaveBigTri(autoDrive));
      } else {
        telemetry.addLine("No auto was selected! There was likely an error.");
        telemetry.update();
      }
    } catch (final IOException error) {
      telemetry.addLine("A critical IOException error has occurred. Doing nothing. ");
      telemetry.update();
      CommandManager.INSTANCE.scheduleCommand(new InstantCommand(() -> {}));
    }
  }

  private void registerNamedCommands() {
    NamedCommands.registerCommand(
        "IntakeOn", new InstantCommand(() -> intake.intake()), "Turn intake on (intake mode)");

    NamedCommands.registerCommand(
        "IntakeOff", new InstantCommand(() -> intake.stop()), "Turn intake off");
    NamedCommands.registerCommand(
        "ShootCenter",
        new SequentialGroup(new OuttakeFastCommand(outtake), new Delay(3000)),
        "Outtakes artifacts");

    NamedCommands.listAllCommands(telemetry);
  }

  public void run() {
    BindingManager.INSTANCE.update();

    drive.periodic();
    intake.periodic();
    outtake.periodic();
    storage.periodic();
    bombshellServo.periodic();
  }
}
