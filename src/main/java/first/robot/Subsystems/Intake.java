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

    public Intake() {
        this.intakeMotor = new TalonFX(IntakeConstants.intakeID, new CANBus("canivore"));
        this.armMotor = new TalonFX(IntakeConstants.armID, new CANBus("canivore"));
        // Initialize intake subsystem
    }
  public void moveArm (Angle targetAngle){
        armMotor.setControl(new MotionMagicVoltage(targetAngle));
        .withFeedForward();
    }

    public void onTransition(){
        switch (intakeState){
            case INTAKE:
                intakeMotor.setControl(new VoltageOut(1));
                break;
            case EXTAKE:
                intakeMotor.setControl(new VoltageOut(-1));
                break; 
            case STOP:
                intakeMotor.setControl(new VoltageOut(0));
                break;
        }
    }

    @Override
    public void periodic(Intake currentState){
    }

}
