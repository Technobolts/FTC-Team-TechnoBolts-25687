package TechnoBolts;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;


@TeleOp(name="Claw - TechnoBolts Manual Run - Final", group="TechnoBolts - OpMode")
public class TechnoBolts extends LinearOpMode {
    // Declare OpMode members for each of the 4 motors.
    //private ElapsedTime runtime = new ElapsedTime();
    public DcMotor leftFrontDrive = null;
    public DcMotor leftBackDrive = null;
    public DcMotor rightFrontDrive = null;
    public DcMotor rightBackDrive = null;
    public DcMotor intake = null;
    public Servo Spinner = null;
    public Servo intake1 = null;
    public Servo wrist1 = null;
    public DcMotor arm = null;
    public CRServo intakeservo = null;


    @Override
    public void runOpMode() {


        //This is Siya


        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        leftFrontDrive  = hardwareMap.get(DcMotor.class, "leftFront");
        leftBackDrive  = hardwareMap.get(DcMotor.class, "leftBack");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "rightFront");
        rightBackDrive = hardwareMap.get(DcMotor.class, "rightBack");
        intake = hardwareMap.get(DcMotor.class, "par0");
        Spinner = hardwareMap.get(Servo.class, "SpinClaw");
        intake1 = hardwareMap.get(Servo.class, "intake1");
        wrist1 = hardwareMap.get(Servo.class, "wrist1");
        arm = hardwareMap.get(DcMotor.class, "arm1");
        intakeservo = hardwareMap.get(CRServo.class, "intakeservo");
        // ########################################################################################
        // !!!            IMPORTANT Drive Information. Test your motor directions.            !!!!!
        // ########################################################################################
        // Most robots need the motors on one side to be reversed to drive forward.
        // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft)
        // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
        // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
        // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
        // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward
        // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);


//        arm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        arm.setDirection(DcMotor.Direction.REVERSE);


        // Wait for the game to start (driver presses PLAY)
        telemetry.addData("Status", "Initialized");
        telemetry.update();














        waitForStart();
        // runtime.reset();
        final double INTAKE_COLLECT    = -1.0;
        final double INTAKE_OFF        =  0.0;
        final double INTAKE_DEPOSIT    =  0.5;


        /* Variables to store the positions that the wrist should be set to when folding in, or folding out. */
        final double WRIST_FOLDED_IN   = 0.8333;
        final double WRIST_FOLDED_OUT  = 0.5;


        final double ARM_UP_POWER = 0.5;  // Power to move arm up
        final double ARM_DOWN_POWER = -0.5; // Power to move arm down
        final double ARM_STOP_POWER = 0.0; // Power when arm is stopped
        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            double max;


            // POV Mode uses left joystick to go forward & strafe, and right joystick to rotate.
            double axial   = gamepad1.left_stick_y;  // Note: pushing stick forward gives negative value
            double lateral = - gamepad1.left_stick_x;
            double yaw     = - gamepad1.right_stick_x;


            // Combine the joystick requests for each axis-motion to determine each wheel's power.
            // Set up a variable for each drive wheel to save the power level for telemetry.
            double leftFrontPower  = axial + lateral + yaw;
            double rightFrontPower = axial - lateral - yaw;
            double leftBackPower   = axial - lateral + yaw;
            double rightBackPower  = axial + lateral - yaw;


            // Normalize the values so no wheel power exceeds 100%
            // This ensures that the robot maintains the desired motion.
            max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
            max = Math.max(max, Math.abs(leftBackPower));
            max = Math.max(max, Math.abs(rightBackPower));


            if (max > 1.0) {
                leftFrontPower  /= max;
                rightFrontPower /= max;
                leftBackPower   /= max;
                rightBackPower  /= max;
            }


            // Send calculated power to wheels
            leftFrontDrive.setPower(leftFrontPower);
            rightFrontDrive.setPower(rightFrontPower);
            leftBackDrive.setPower(leftBackPower);
            rightBackDrive.setPower(rightBackPower);


            // Show the elapsed game time and wheel power.
            //telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Front left/Right", "%4.2f, %4.2f", leftFrontPower, rightFrontPower);
            telemetry.addData("Back  left/Right", "%4.2f, %4.2f", leftBackPower, rightBackPower);
            telemetry.update();








            //  intake.setPower(-gamepad2.left_stick_y);


            intakeservo.setDirection(CRServo.Direction.REVERSE);
            //       intakeservo.scaleRange(-1,1);


            intakeservo.setPower(-gamepad2.left_stick_y);





            if (gamepad2.left_bumper){
                wrist1.setPosition(0.4);
            }
            if (gamepad2.right_bumper) {
                wrist1.setPosition(0.6);
            }
            if (gamepad2.dpad_right) {
                wrist1.setPosition(0);
            }
            if (gamepad2.dpad_left) {
                wrist1.setPosition(0.8);
            }
            if (gamepad2.dpad_up) {
                wrist1.setPosition(0.3);
            }


            // wrist1.setPower(gamepad2.left_stick_x);
            double MotorZeroPosition = 0.0;


            if (gamepad2.x) {
                Spinner.setPosition(0);
            }
            if (gamepad2.y) {
                Spinner.setPosition(0.3);
            }
            if (gamepad2.dpad_down) {
                Spinner.setPosition(0.65);
            }


            //arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            leftBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


            arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


//            arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
//            if (arm.getCurrentPosition() < 5000) {
            arm.setPower(-gamepad2.right_stick_y);
//            }




            /* Make sure that the intake is off, and the wrist is folded in. */
            //}
            /* Wait for the game driver to press play */
            //waitForStart();


            /* Run until the driver presses stop */
            //while (opModeIsActive()){


           /* Set the drive and turn variables to follow the joysticks on the gamepad.
           the joysticks decrease as you push them up. So reverse the Y axis. */


            //  one cycle. Which can cause strange behavior.
            //servo intake


//            intake1.setDirection(CRServo.Direction.REVERSE);


            //close claw
            if (gamepad2.a) {
                intake1.setPosition(-0.2);
//                intake2.setPower(-1);
            }
            else if (gamepad2.x) {
//                intake1.setPower(INTAKE_OFF);
//                intake2.setPower(INTAKE_OFF);
            }
            else if (gamepad2.b) {
                intake1.setPosition(0.2); //Open claw
//                intake2.setPower(0.2);
            }
        }
    }
}

