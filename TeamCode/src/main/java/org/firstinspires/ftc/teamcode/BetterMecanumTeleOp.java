package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Launcher;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

/*
 * Experiment for Mecanum drive
 * The program will allow the robot to drive field relative in order to aim and drive
 * the robot with much more accuracy.
 * Made outside the club probably
 * Maybe
 */
@TeleOp (name="Main TeleOp", group="buzz")
public class BetterMecanumTeleOp extends OpMode {
    // calls drive object from MecanumDrive class
    MecanumDrive drive = new MecanumDrive();
    // calls intake object from Intake class
    Intake intake = new Intake();
    Launcher launcher = new Launcher();

    double forward;
    double strafe;
    double rotate;
    boolean intakeOn = false;
    boolean launcherOn = false;
    boolean lastA = false;
    boolean lastB = false;
    boolean lastX = false;

    @Override
    public void init(){
        telemetry.addData("Controller 1", "Press A + Start to initialize!");

        //initializes all motors to the current hardware map
        drive.init(hardwareMap);
        intake.init(hardwareMap);
        launcher.init(hardwareMap);
    }

    @Override
    public void loop(){
        // variables for wheels
        forward = gamepad1.left_stick_y;
        strafe = -gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        // if statement that toggles intake if A is pressed, NOT held
        if (gamepad1.a && !lastA) {
            intakeOn = !intakeOn;
        }

        if (gamepad1.x && !lastX) {
            launcherOn = !launcherOn;
        }

        // manually resets orientation if drifting
        if (gamepad1.b && !lastB) {

            drive.resetOrientation();

        }

        // right trigger hold on/off feeder
        if(gamepad1.right_trigger > 0)
            launcher.feederOn();
        else
            launcher.feederOff();


        // Toggles intake
        if (intakeOn) {
            intake.intakeOn();

            // reverses intake
            if (gamepad1.left_bumper)
                intake.reverse();
            else
                intake.forward();
        }
        else {
            intake.intakeOff();
        }

        // Toggle launcher
        if (launcherOn) {
            launcher.launcherOn();
        }
        else {
            launcher.launcherOff();
        }


        lastA = gamepad1.a; // variable to track if A button is being held
        lastB = gamepad1.b; // resets yaw (in case of drift)
        lastX = gamepad1.x; // tracks if X button is held

        // function for mecanum drive
        drive.driveFieldRelative(forward, strafe, rotate);

        telemetry.addData("Intake On", intakeOn);
        telemetry.addData("Angle", drive.returnAngle());
        telemetry.update();
    }
}