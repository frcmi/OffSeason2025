package frc.robot.subsystems;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystem extends SubsystemBase {
    private final TalonFX shooterMotor = new TalonFX(ShooterConstants.kShooterMotorID);

    public ShooterSubsystem() {
        setDefaultCommand(StopMotor());
    }

    public Command StartMotor() {
        return run(() -> shooterMotor.set(1));
    }

    private Command StopMotor() {
        return run(() -> shooterMotor.set(0));
    }
}
