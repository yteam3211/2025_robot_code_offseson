package frc.robot;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.RobotBase;
import frc.lib.util.DriveToPointFactory;
import frc.lib.util.ReefPositions;
import frc.robot.commands.AutoAlign.AutoAlign;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.GyroIO;
import frc.robot.subsystems.drive.GyroIONavX;
import frc.robot.subsystems.drive.ModuleIOSim;
import frc.robot.subsystems.drive.ModuleIOTalonFX;
import frc.robot.subsystems.drive.TunerConstants;

public class RobotSubsystems {
  // subsystems
  // public final elevator elevator;
  // public final elevator2 elevator2;
  // public final ArmGriper ArmGriper;
  // public final armPitch armpitch;
  // public final IntakePitchSim IntakePitchSim;
  // public final IntakeGriper IntakeGriper;
  // public final IntakePitch intakepitch;
  // public final IntakeIndexer intakeindexer;
  // public final SwerveSubsystem swerve;
  public final Drive drive;
  // public final DriveToPointFactory driveToPointFactory;
  // public final ClimbSubsystem ClimbSubsystem;
  // public final Vision vision;

  public final DriveToPointFactory driveToPointFactory;
  public final AutoAlign autoAlign;

  public RobotSubsystems() {
    if (RobotBase.isReal()) {
      drive =
          new Drive(
              new GyroIONavX(),
              new ModuleIOTalonFX(TunerConstants.FrontLeft),
              new ModuleIOTalonFX(TunerConstants.FrontRight),
              new ModuleIOTalonFX(TunerConstants.BackLeft),
              new ModuleIOTalonFX(TunerConstants.BackRight));
      // vision =
      //     new Vision(
      //         drive::addVisionMeasurement,
      //         new VisionIOLimelight("limelight-right", drive.getPose()::getRotation),
      //         new VisionIOLimelight("limelight-left", drive.getPose()::getRotation));
      // elevator2 = new elevator2(new elevatorIOreal());
      // IntakePitchSim = new IntakePitchSim(new IntakePitchIOreal());
    } else {
      drive =
          new Drive(
              new GyroIO() {},
              new ModuleIOSim(TunerConstants.FrontLeft),
              new ModuleIOSim(TunerConstants.FrontRight),
              new ModuleIOSim(TunerConstants.BackLeft),
              new ModuleIOSim(TunerConstants.BackRight));
      // vision =
      //     new Vision(
      //         drive::addVisionMeasurement,
      //         new VisionIOPhotonVisionSim(
      //             "limelight-right", new Transform3d(new Pose3d(), new Pose3d()),
      // drive::getPose),
      //         new VisionIOPhotonVisionSim(
      //             "limelight-left", new Transform3d(new Pose3d(), new Pose3d()),
      // drive::getPose));
      // IntakePitchSim = new IntakePitchSim(new IntakePitchIOSim());
      // elevator2 = new elevator2(new elevatorIOsim());
    }
    // ClimbSubsystem = new ClimbSubsystem();
    // ArmGriper = new ArmGriper();
    // armpitch = new armPitch();
    // IntakeGriper = new IntakeGriper();
    // intakeindexer = new IntakeIndexer();
    // swerve = new SwerveSubsystem();
    driveToPointFactory = new DriveToPointFactory(drive);
    Pose2d[] arr = new Pose2d[ReefPositions.getReefPositions().length];
    for (int i = 0; i < ReefPositions.getReefPositions().length; i++) {
      arr[i] =
          new Pose2d(
              ReefPositions.getReefPositions()[i].getRight(),
              ReefPositions.getReefPositions()[i].getAngle());
    }
    autoAlign = new AutoAlign(drive, driveToPointFactory, AutoAlign.createList(arr));
  }
}
