package org.firstinspires.ftc.teamcode.types;

public class MovementParams {
    private final PolarVector moveVector;
    private final double turnAbs;

    public MovementParams(PolarVector moveVector, double turnAbs) {
        this.moveVector = moveVector;
        this.turnAbs = turnAbs;
    }

    public MovementParams(float x, float y, double rx) {
        this.moveVector = new PolarVector(x, y);
        this.turnAbs = rx;
    }

    public PolarVector getMoveVector() {
        return moveVector;
    }

    public double getTurnAbs() {
        return turnAbs;
    }
}
