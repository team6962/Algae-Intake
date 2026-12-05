package first.robot.Subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.swerve.utility.WheelForceCalculator.Feedforwards;
import com.team6962.lib.StateMachine;

import org.wpilib.tunable.TunableOption.OnTune;
import org.wpilib.units.measure.Angle;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.controls.MotionMagicVoltage;

import first.robot.Subsystems.IntakeState;

public class Intake extends StateMachine<Intake>
{
    private TalonFX intakeMotor;
    private TalonFX armMotor;
    private IntakeState intakeState = IntakeState.STOP;
    private VoltageOut voltageRequest = new VoltageOut(0.0);
    private MotionMagicVoltage motionMagicRequest= new MotionMagicVoltage(0);

    public Intake() {
        this.intakeMotor = new TalonFX(IntakeConstants.intakeID, new CANBus("canivore"));
        this.armMotor = new TalonFX(IntakeConstants.armID, new CANBus("canivore"));
        armMotor.getConfigurator().apply(IntakeConstants.PIVOT_MOTOR_CONFIGURATION);
        intakeMotor.getConfigurator().apply(IntakeConstants.ROLLER_MOTOR_CONFIGURATION);
        // Initialize intake subsystem
    }
    private void moveArm (Angle targetAngle){
        armMotor.setControl(motionMagicRequest.withPosition(targetAngle)).withFeedForward(IntakeConstants.kG * Math.cos(pivotMotor.getPosition().getValueAsDouble() * 2 * Math.PI))
    }
    private void startIntake (Double Voltage){
        intakeMotor.setControl(voltageRequest.withOutput(Voltage));    
    }

    public void periodic(IntakeState currentState) {

        switch (currentState) {
            case STOP -> {moveArm(IntakeState.STOP.getAngle()); startIntake(IntakeState.STOP.getVoltage());}
            case INTAKE -> {moveArm(IntakeState.INTAKE.getAngle()); startIntake(IntakeState.INTAKE.getVoltage());}
            case EXTAKE -> {moveArm(IntakeState.EXTAKE.getAngle()); startIntake(IntakeState.EXTAKE.getVoltage());}
        }
    }
}

}
