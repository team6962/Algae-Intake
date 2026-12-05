package first.robot;

public enum IntakeState {
    Idle,
    Intaking,
    Extaking;

    public final double intakeRollerVelocity = -10;
    public final double extakeRollerVelocity = 10;
}