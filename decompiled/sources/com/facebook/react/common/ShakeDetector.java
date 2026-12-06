package com.facebook.react.common;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class ShakeDetector implements SensorEventListener {
    private float accelerationX;
    private float accelerationY;
    private float accelerationZ;
    private long lastShakeTimestamp;
    private long lastTimestamp;
    private final int minNumShakes;
    private int numShakes;
    private SensorManager sensorManager;
    private final ShakeListener shakeListener;

    public interface ShakeListener {
        void onShake();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShakeDetector(ShakeListener shakeListener) {
        this(shakeListener, 0, 2, null);
        q.g(shakeListener, "shakeListener");
    }

    private final boolean atLeastRequiredForce(float f10) {
        return Math.abs(f10) > 13.042845f;
    }

    private final void maybeDispatchShake(long j10) {
        if (this.numShakes >= this.minNumShakes * 8) {
            reset();
            this.shakeListener.onShake();
        }
        if (j10 - this.lastShakeTimestamp > ShakeDetectorKt.SHAKING_WINDOW_NS) {
            reset();
        }
    }

    private final void recordShake(long j10) {
        this.lastShakeTimestamp = j10;
        this.numShakes++;
    }

    private final void reset() {
        this.numShakes = 0;
        this.accelerationX = 0.0f;
        this.accelerationY = 0.0f;
        this.accelerationZ = 0.0f;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
        q.g(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        q.g(sensorEvent, "sensorEvent");
        if (sensorEvent.timestamp - this.lastTimestamp < ShakeDetectorKt.MIN_TIME_BETWEEN_SAMPLES_NS) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2] - 9.80665f;
        this.lastTimestamp = sensorEvent.timestamp;
        if (atLeastRequiredForce(f10) && this.accelerationX * f10 <= 0.0f) {
            recordShake(sensorEvent.timestamp);
            this.accelerationX = f10;
        } else if (atLeastRequiredForce(f11) && this.accelerationY * f11 <= 0.0f) {
            recordShake(sensorEvent.timestamp);
            this.accelerationY = f11;
        } else if (atLeastRequiredForce(f12) && this.accelerationZ * f12 <= 0.0f) {
            recordShake(sensorEvent.timestamp);
            this.accelerationZ = f12;
        }
        maybeDispatchShake(sensorEvent.timestamp);
    }

    public final void start(SensorManager manager) {
        q.g(manager, "manager");
        Sensor defaultSensor = manager.getDefaultSensor(1);
        if (defaultSensor == null) {
            return;
        }
        this.sensorManager = manager;
        this.lastTimestamp = -1L;
        manager.registerListener(this, defaultSensor, 2);
        this.lastShakeTimestamp = 0L;
        reset();
    }

    public final void stop() {
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        this.sensorManager = null;
    }

    public ShakeDetector(ShakeListener shakeListener, int i10) {
        q.g(shakeListener, "shakeListener");
        this.shakeListener = shakeListener;
        this.minNumShakes = i10;
    }

    public /* synthetic */ ShakeDetector(ShakeListener shakeListener, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(shakeListener, (i11 & 2) != 0 ? 1 : i10);
    }
}
