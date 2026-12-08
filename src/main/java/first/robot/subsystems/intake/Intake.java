package first.robot.subsystems.intake;

import org.wpilib.units.measure.Angle;

import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.team6962.lib.StateMachine;
/**
 * Has 3 states; Intaking, Extaking, and Idle
 * pivotMotor controls arm motion and rollerMotor intakes Algae
 * Intake
 */
public class Intake extends StateMachine<IntakeState> {
    private TalonFX rollerMotor;
    private TalonFX pivotMotor;
    private VoltageOut voltageRequest = new VoltageOut(0.0);
    private MotionMagicVoltage motionMagicRequest= new MotionMagicVoltage(0);

    public Intake() {
        this.pivotMotor = new TalonFX(IntakeConstants.PIVOT_MOTOR_ID, IntakeConstants.CAN_BUS);
        this.rollerMotor = new TalonFX(IntakeConstants.ROLLER_MOTOR_ID, IntakeConstants.CAN_BUS);
        pivotMotor.getConfigurator().apply(IntakeConstants.PIVOT_MOTOR_CONFIGURATION);
        rollerMotor.getConfigurator().apply(IntakeConstants.ROLLER_MOTOR_CONFIGURATION);

        setState(IntakeState.IDLE);
    }

    private void setPivotAngle(Angle targetAngle) {
        pivotMotor.setControl(motionMagicRequest.withPosition(targetAngle)
            .withFeedForward(IntakeConstants.kG * Math.cos(pivotMotor.getPosition().getValueAsDouble() * 2 * Math.PI)));
    }

    private void setRollerVoltage(double Voltage) {
        rollerMotor.setControl(voltageRequest.withOutput(Voltage));
    }

    public void zeroPivot() {
        pivotMotor.setPosition(IntakeConstants.MIN_ANGLE_ARM);
    }


    @Override
    public void periodic(IntakeState currentState) {

        switch (currentState) {
            case IDLE -> {setPivotAngle(IntakeState.IDLE.getAngle()); setRollerVoltage(IntakeState.IDLE.getVoltage());}
            case INTAKING -> {setPivotAngle(IntakeState.INTAKING.getAngle()); setRollerVoltage(IntakeState.INTAKING.getVoltage());}
            case EXTAKING -> {setPivotAngle(IntakeState.EXTAKING.getAngle()); setRollerVoltage(IntakeState.EXTAKING.getVoltage());}
        }
    }
}
