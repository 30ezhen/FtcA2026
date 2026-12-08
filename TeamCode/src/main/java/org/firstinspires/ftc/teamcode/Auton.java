package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "Auton")
public class Auton extends LinearOpMode {
    // Tune these
    final double DRIVE_POWER = 1;
    final double SHOOTER_POWER=0.6;

    // Same signs you use in Movement (order: FL, BL, FR, BR)
    final int[] dir = {-1, 1, 1, 1};

    DcMotor frontLeftDrive, backLeftDrive, frontRightDrive, backRightDrive;
    DcMotor intakeMotor, middleMotor1, middleMotor2, shooterMotor;

    @Override
    public void runOpMode() {
        frontLeftDrive = hardwareMap.get(DcMotor.class, "leftFront");
        backLeftDrive = hardwareMap.get(DcMotor.class, "leftBack");
        frontRightDrive = hardwareMap.get(DcMotor.class, "rightFront");
        backRightDrive = hardwareMap.get(DcMotor.class, "rightBack");
        middleMotor1=hardwareMap.get(DcMotor.class, "middle1");
        middleMotor2=hardwareMap.get(DcMotor.class, "middle2");
        shooterMotor=hardwareMap.get(DcMotor.class, "shooter");
        intakeMotor=hardwareMap.get(DcMotor.class, "intake");
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        middleMotor1.setDirection(DcMotor.Direction.REVERSE);
        middleMotor2.setDirection(DcMotor.Direction.REVERSE);
        intakeMotor.setDirection(DcMotor.Direction.REVERSE);
        shooterMotor.setDirection(DcMotor.Direction.FORWARD);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);
        for (DcMotor m : new DcMotor[]{frontLeftDrive, backLeftDrive, frontRightDrive, backRightDrive}) {
            m.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }

        telemetry.addLine("Ready");
        telemetry.update();
        waitForStart();

        drive(DRIVE_POWER, 3.0, "Forward");
        shoot(SHOOTER_POWER, 15);
        turnRight(1, 0.5);
        drive(-DRIVE_POWER, 3.0, "Backward");
    }

    // y > 0 = forward, y < 0 = backward
    private void drive(double y, double seconds, String label) {
        frontLeftDrive.setPower(dir[0] * y);
        backLeftDrive.setPower(dir[1] * y);
        frontRightDrive.setPower(dir[2] * y);
        backRightDrive.setPower(dir[3] * y);

        telemetry.addData("Step", label);
        telemetry.update();

        long end = System.currentTimeMillis() + (long) (seconds * 1000);
        while (opModeIsActive() && System.currentTimeMillis() < end) {
            idle();
        }
        frontLeftDrive.setPower(0);
        backLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backRightDrive.setPower(0);
    }
    private void shoot(double shooterPower, double seconds){
        middleMotor1.setPower(1);
        middleMotor2.setPower(1);
        intakeMotor.setPower(1);
        shooterMotor.setPower(shooterPower);

        long end = System.currentTimeMillis() + (long) (seconds * 1000);
        while (opModeIsActive() && System.currentTimeMillis() < end) {
            idle();
        }
        intakeMotor.setPower(0);
        middleMotor2.setPower(0);
        middleMotor1.setPower(0);
        shooterMotor.setPower(0);
    }

    private void turnRight(double power, double seconds){
        double yaw=power;
        double frontLeftPower=yaw;
        double frontRightPower=-yaw;
        double backLeftPower=yaw;
        double backRightPower=-yaw;
        frontLeftDrive.setPower(frontLeftPower);
        frontRightDrive.setPower(frontRightPower);
        backLeftDrive.setPower(backLeftPower);
        backRightDrive.setPower(backRightPower);
        long end = System.currentTimeMillis() + (long) (seconds * 1000);
        while (opModeIsActive() && System.currentTimeMillis() < end) {
            idle();
        }
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backLeftDrive.setPower(0);
        backRightDrive.setPower(0);
    }
}