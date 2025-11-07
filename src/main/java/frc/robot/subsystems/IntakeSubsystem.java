package frc.robot.subsystems;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;

public class IntakeSubsystem extends SubsystemBase {
    private final TalonFX intakeMotor1 = new TalonFX(IntakeConstants.kIntakeMotorID);

    public IntakeSubsystem() {
        setDefaultCommand(StopMotor());
    }

    public Command StartMotor() {
        return run(() -> {intakeMotor1.set(1);});
    }

    private Command StopMotor() {
        return run(() -> {intakeMotor1.set(0);});
    }
}
