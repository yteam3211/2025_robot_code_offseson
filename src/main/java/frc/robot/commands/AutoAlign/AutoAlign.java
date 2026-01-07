// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.AutoAlign;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SelectCommand;
import frc.lib.util.DriveToPointFactory;
import frc.robot.subsystems.drive.Drive;

/** Add your docs here. */
public class AutoAlign {
  private Drive drive;
  private DriveToPointFactory driveToPointFactory;
  private SelectCommand<Pose2d> command;

  public AutoAlign(Drive drive, DriveToPointFactory driveToPointFactory, List<Pose2d> PoseList) {
    this.drive = drive;
    this.driveToPointFactory = driveToPointFactory;
    Map<Pose2d, Command> commandMap = new HashMap<>();
    for (var pose : PoseList.toArray()) {
      commandMap.put((Pose2d) pose, driveToPointFactory.driveToPose((Pose2d) pose));
    }
    command = new SelectCommand<Pose2d>(commandMap, () -> drive.getPose().nearest(PoseList));
  }

  public Command getCommand() {
    return command;
  }

  public static List<Pose2d> createList(Pose2d[] arr) {
    List<Pose2d> list = new ArrayList<>();
    for (Pose2d pose : arr) {
      list.add(pose);
    }
    return list;
  }

  public static <T> List<Pose2d> createList(Map<Pose2d, T> map) {
    List<Pose2d> list = new ArrayList<>();
    list.addAll(map.keySet());
    return list;
  }
}
