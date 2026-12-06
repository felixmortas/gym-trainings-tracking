package com.swmansion.reanimated.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.Display;
import com.facebook.react.uimanager.Spacing;
import com.swmansion.reanimated.nativeProxy.SensorSetter;

/* JADX INFO: loaded from: classes2.dex */
public class ReanimatedSensorListener implements SensorEventListener {
    private final Display display;
    private final double interval;
    private SensorSetter setter;
    private double lastRead = System.currentTimeMillis();
    private float[] rotation = new float[9];
    private float[] orientation = new float[3];
    private float[] quaternion = new float[4];

    ReanimatedSensorListener(SensorSetter sensorSetter, double d10, Display display) {
        this.setter = sensorSetter;
        this.interval = d10;
        this.display = display;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int i10;
        double dCurrentTimeMillis = System.currentTimeMillis();
        if (dCurrentTimeMillis - this.lastRead < this.interval) {
            return;
        }
        int type = sensorEvent.sensor.getType();
        this.lastRead = dCurrentTimeMillis;
        int rotation = this.display.getRotation();
        if (rotation == 1) {
            i10 = 90;
        } else if (rotation != 2) {
            i10 = rotation != 3 ? 0 : 270;
        } else {
            i10 = 180;
        }
        if (type == 2 || type == 4) {
            float[] fArr = sensorEvent.values;
            this.setter.sensorSetter(new float[]{fArr[0], fArr[1], fArr[2]}, i10);
            return;
        }
        switch (type) {
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
                float[] fArr2 = sensorEvent.values;
                this.setter.sensorSetter(new float[]{-fArr2[0], -fArr2[1], -fArr2[2]}, i10);
                return;
            case Spacing.BLOCK_START /* 11 */:
                SensorManager.getQuaternionFromVector(this.quaternion, sensorEvent.values);
                SensorManager.getRotationMatrixFromVector(this.rotation, sensorEvent.values);
                SensorManager.getOrientation(this.rotation, this.orientation);
                float[] fArr3 = this.quaternion;
                float f10 = fArr3[1];
                float f11 = fArr3[3];
                float f12 = -fArr3[2];
                float f13 = fArr3[0];
                float[] fArr4 = this.orientation;
                this.setter.sensorSetter(new float[]{f10, f11, f12, f13, -fArr4[0], -fArr4[1], fArr4[2]}, i10);
                return;
            default:
                throw new IllegalArgumentException("[Reanimated] Unknown sensor type.");
        }
    }
}
