package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class SpringAnimation extends AnimationDriver {
    public static final Companion Companion = new Companion(null);
    private static final double MAX_DELTA_TIME_SEC = 0.064d;
    private int currentLoop;
    private final PhysicsState currentState;
    private double displacementFromRestThreshold;
    private double endValue;
    private double initialVelocity;
    private int iterations;
    private long lastTime;
    private double originalValue;
    private boolean overshootClampingEnabled;
    private double restSpeedThreshold;
    private double springDamping;
    private double springMass;
    private boolean springStarted;
    private double springStiffness;
    private double startValue;
    private double timeAccumulator;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static final class PhysicsState {
        private double position;
        private double velocity;

        public PhysicsState() {
            this(0.0d, 0.0d, 3, null);
        }

        public static /* synthetic */ PhysicsState copy$default(PhysicsState physicsState, double d10, double d11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                d10 = physicsState.position;
            }
            if ((i10 & 2) != 0) {
                d11 = physicsState.velocity;
            }
            return physicsState.copy(d10, d11);
        }

        public final double component1() {
            return this.position;
        }

        public final double component2() {
            return this.velocity;
        }

        public final PhysicsState copy(double d10, double d11) {
            return new PhysicsState(d10, d11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PhysicsState)) {
                return false;
            }
            PhysicsState physicsState = (PhysicsState) obj;
            return Double.compare(this.position, physicsState.position) == 0 && Double.compare(this.velocity, physicsState.velocity) == 0;
        }

        public final double getPosition() {
            return this.position;
        }

        public final double getVelocity() {
            return this.velocity;
        }

        public int hashCode() {
            return (Double.hashCode(this.position) * 31) + Double.hashCode(this.velocity);
        }

        public final void setPosition(double d10) {
            this.position = d10;
        }

        public final void setVelocity(double d10) {
            this.velocity = d10;
        }

        public String toString() {
            return "PhysicsState(position=" + this.position + ", velocity=" + this.velocity + ")";
        }

        public PhysicsState(double d10, double d11) {
            this.position = d10;
            this.velocity = d11;
        }

        public /* synthetic */ PhysicsState(double d10, double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0.0d : d10, (i10 & 2) != 0 ? 0.0d : d11);
        }
    }

    public SpringAnimation(ReadableMap config) {
        q.g(config, "config");
        PhysicsState physicsState = new PhysicsState(0.0d, 0.0d, 3, null);
        this.currentState = physicsState;
        physicsState.setVelocity(config.getDouble("initialVelocity"));
        resetConfig(config);
    }

    private final void advance(double d10) {
        double dSin;
        double dSin2;
        if (isAtRest()) {
            return;
        }
        double d11 = MAX_DELTA_TIME_SEC;
        if (d10 <= MAX_DELTA_TIME_SEC) {
            d11 = d10;
        }
        this.timeAccumulator += d11;
        double d12 = this.springDamping;
        double d13 = this.springMass;
        double d14 = this.springStiffness;
        double d15 = -this.initialVelocity;
        double dSqrt = d12 / (((double) 2) * Math.sqrt(d14 * d13));
        double dSqrt2 = Math.sqrt(d14 / d13);
        double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
        double d16 = this.endValue - this.startValue;
        double d17 = this.timeAccumulator;
        if (dSqrt < 1.0d) {
            double dExp = Math.exp((-dSqrt) * dSqrt2 * d17);
            double d18 = dSqrt2 * dSqrt;
            double d19 = d15 + (d18 * d16);
            double d20 = d17 * dSqrt3;
            dSin2 = this.endValue - ((((d19 / dSqrt3) * Math.sin(d20)) + (Math.cos(d20) * d16)) * dExp);
            dSin = ((d18 * dExp) * (((Math.sin(d20) * d19) / dSqrt3) + (Math.cos(d20) * d16))) - (dExp * ((Math.cos(d20) * d19) - ((dSqrt3 * d16) * Math.sin(d20))));
        } else {
            double dExp2 = Math.exp((-dSqrt2) * d17);
            double d21 = this.endValue - (((((dSqrt2 * d16) + d15) * d17) + d16) * dExp2);
            dSin = dExp2 * ((d15 * ((d17 * dSqrt2) - ((double) 1))) + (d17 * d16 * dSqrt2 * dSqrt2));
            dSin2 = d21;
        }
        this.currentState.setPosition(dSin2);
        this.currentState.setVelocity(dSin);
        if (isAtRest() || (this.overshootClampingEnabled && isOvershooting())) {
            if (this.springStiffness > 0.0d) {
                double d22 = this.endValue;
                this.startValue = d22;
                this.currentState.setPosition(d22);
            } else {
                double position = this.currentState.getPosition();
                this.endValue = position;
                this.startValue = position;
            }
            this.currentState.setVelocity(0.0d);
        }
    }

    private final double getDisplacementDistanceForState(PhysicsState physicsState) {
        return Math.abs(this.endValue - physicsState.getPosition());
    }

    private final boolean isAtRest() {
        if (Math.abs(this.currentState.getVelocity()) <= this.restSpeedThreshold) {
            return getDisplacementDistanceForState(this.currentState) <= this.displacementFromRestThreshold || this.springStiffness == 0.0d;
        }
        return false;
    }

    private final boolean isOvershooting() {
        if (this.springStiffness <= 0.0d) {
            return false;
        }
        if (this.startValue >= this.endValue || this.currentState.getPosition() <= this.endValue) {
            return this.startValue > this.endValue && this.currentState.getPosition() < this.endValue;
        }
        return true;
    }

    @Override // com.facebook.react.animated.AnimationDriver
    public void resetConfig(ReadableMap config) {
        q.g(config, "config");
        this.springStiffness = config.getDouble("stiffness");
        this.springDamping = config.getDouble("damping");
        this.springMass = config.getDouble("mass");
        this.initialVelocity = this.currentState.getVelocity();
        this.endValue = config.getDouble("toValue");
        this.restSpeedThreshold = config.getDouble("restSpeedThreshold");
        this.displacementFromRestThreshold = config.getDouble("restDisplacementThreshold");
        this.overshootClampingEnabled = config.getBoolean("overshootClamping");
        int i10 = config.hasKey("iterations") ? config.getInt("iterations") : 1;
        this.iterations = i10;
        this.hasFinished = i10 == 0;
        this.currentLoop = 0;
        this.timeAccumulator = 0.0d;
        this.springStarted = false;
    }

    @Override // com.facebook.react.animated.AnimationDriver
    public void runAnimationStep(long j10) {
        ValueAnimatedNode valueAnimatedNode = this.animatedValue;
        if (valueAnimatedNode == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        long j11 = j10 / ((long) 1000000);
        if (!this.springStarted) {
            if (this.currentLoop == 0) {
                this.originalValue = valueAnimatedNode.nodeValue;
                this.currentLoop = 1;
            }
            this.currentState.setPosition(valueAnimatedNode.nodeValue);
            this.startValue = this.currentState.getPosition();
            this.lastTime = j11;
            this.timeAccumulator = 0.0d;
            this.springStarted = true;
        }
        advance((j11 - this.lastTime) / 1000.0d);
        this.lastTime = j11;
        valueAnimatedNode.nodeValue = this.currentState.getPosition();
        if (isAtRest()) {
            int i10 = this.iterations;
            if (i10 != -1 && this.currentLoop >= i10) {
                this.hasFinished = true;
                return;
            }
            this.springStarted = false;
            valueAnimatedNode.nodeValue = this.originalValue;
            this.currentLoop++;
        }
    }
}
