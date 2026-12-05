package first.robot.subsystems;

import static org.wpilib.units.Units.Degrees;
import static org.wpilib.units.Units.Inches;
import static org.wpilib.units.Units.KilogramSquareMeters;
import static org.wpilib.units.Units.Pounds;

import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.Distance;
import org.wpilib.units.measure.Mass;
import org.wpilib.units.measure.MomentOfInertia;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

public class IntakeConstants {
    public static final int ROLLER_MOTOR_ID = 1;
    public static final int PIVOT_MOTOR_ID = 2;

    public static final double GEAR_RATIO = 44.01;
    public static final Distance COM_TO_ROTATION_AXIS_DISTANCE = Inches.of(8.726682);
    public static final Mass MOVING_MASS = Pounds.of(3.677);
    public static final MomentOfInertia MOI = KilogramSquareMeters.of(0.139632); 
<<<<<<< HEAD
    public static final Angle MIN_ANGLE_COM_WRT_ROTATION_AXIS = Degrees.of(33.04726291);
    public static final Angle MAX_ANGLE_COM_WRT_ROTATION_AXIS = Degrees.of(90);
    public static final double kG = 0.521;
=======
    public static final Angle MIN_ANGLE_COM_WRT_ROTATION_AXIS = Degrees.of(33.04726291); 
    public static final Angle MAX_ANGLE_COM_WRT_ROTATION_AXIS = Degrees.of(90.0); //some amout of safety 
    public static final double kG = 0.240; 
>>>>>>> d3412fbe61b7243887dcf1d62a7d1181277eb25a
    public static final CANBus CAN_BUS = new CANBus("canivore");
    
    public static final TalonFXConfiguration ROLLER_MOTOR_CONFIGURATION = 
    new TalonFXConfiguration()
        .withMotorOutput(
            new MotorOutputConfigs()
                .withInverted(InvertedValue.Clockwise_Positive)); 
    

    public static final TalonFXConfiguration PIVOT_MOTOR_CONFIGURATION = 
    new TalonFXConfiguration()
        .withMotorOutput(
            new MotorOutputConfigs()
                .withInverted(InvertedValue.CounterClockwise_Positive))
        .withSlot0(
            new Slot0Configs()
                .withKA(0.005)
                .withKP(18.328)
                .withKD(0.398)
                .withKV(0.643)
        )
        .withFeedback(
            new FeedbackConfigs()
                .withSensorToMechanismRatio(GEAR_RATIO))
        .withMotionMagic(
            new MotionMagicConfigs()
                .withMotionMagicCruiseVelocity(100.0) // not tuned
                .withMotionMagicAcceleration(100.0)); // not tuned
    

    
}
