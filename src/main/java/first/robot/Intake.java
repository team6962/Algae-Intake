package first.robot;

import static org.wpilib.units.Units.Volts;

import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.Voltage;

import com.ctre.phoenix6.CANBus;
//import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.team6962.lib.StateMachine;


public class Intake extends StateMachine<IntakeState> {

    private TalonFX armMotor; //change later
    private TalonFX rollerMotor;
    
    //private double armVoltage = 12.0;
    //private double rollerVoltage = 12.0;

    public Intake() {
        rollerMotor = new TalonFX(IntakeConstants.ARM_ID, new CANBus("subsystems"));
        armMotor = new TalonFX(IntakeConstants.ARM_ID, new CANBus("subsystems"));
        rollerMotor.getConfigurator().apply(IntakeConstants.ROLLER_CONFIGS);
        armMotor.getConfigurator().apply(IntakeConstants.ARM_CONFIGS);
    }

    private void rotateAngle(Angle targetAngle) {
        armMotor.setControl(new MotionMagicVoltage(targetAngle)
            .withFeedForward(IntakeConstants.ARM_CONFIGS.Slot0.kG*Math.cos(armMotor.getPosition().getValueAsDouble()* 2* Math.PI)));
    }
    
    private void runRollers(Voltage targetVoltage) {
        rollerMotor.setControl(new VoltageOut(targetVoltage));
    }

    @Override
    public void periodic(IntakeState currentState) {
        IntakeState nextState = getNextState(currentState);
        if (nextState != currentState) {
            setState(nextState);
            return;
        }

        IntakeState intakeState = IntakeState.Idle;

        switch (intakeState) {
            case Idle:

            case Intaking:
                rotateAngle(IntakeConstants.MIN_ANGLE_COM_WRT_ROTATION_AXIS);
                runRollers(Volts.of(7));
            case Extaking:
                rotateAngle(IntakeConstants.MAX_ANGLE_COM_WRT_ROTATION_AXIS);
            default:
        }
        
    }
}