package first.robot;

import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.command3.button.RobotModeTriggers;
import org.wpilib.framework.OpModeRobot;

import first.robot.subsystems.intake.Intake;
import first.robot.subsystems.intake.IntakeState;

public class Robot extends OpModeRobot {
  private final CommandXboxController driver = new CommandXboxController(0);
  private final Intake intake = new Intake();

  public Robot() {
    configureBindings();
  }

  private void configureBindings() {
    driver.rightBumper().and(RobotModeTriggers.teleop())
        .onTrue(intake.setStateCommand(IntakeState.INTAKING))
        .onFalse(intake.setStateCommand(IntakeState.IDLE));

    driver.leftBumper().and(RobotModeTriggers.teleop())
        .onTrue(intake.setStateCommand(IntakeState.EXTAKING))
        .onFalse(intake.setStateCommand(IntakeState.IDLE));
    driver.a().and(RobotModeTriggers.disabled())
        .onTrue(Command.noRequirements(coroutine -> intake.zeroPivot()).named("Zero Intake"));
  }

  public Intake getIntake() {
    return intake;
  }

  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
  }
}