package R0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f6275a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f6276b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f6277c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f6278d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Display f6279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f6280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6281g;

    public interface a {
        void a(float[] fArr, float f10);
    }

    public d(Display display, a... aVarArr) {
        this.f6279e = display;
        this.f6280f = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f6276b);
        SensorManager.getOrientation(this.f6276b, this.f6278d);
        return this.f6278d[2];
    }

    private void b(float[] fArr, float f10) {
        for (a aVar : this.f6280f) {
            aVar.a(fArr, f10);
        }
    }

    private void c(float[] fArr) {
        if (!this.f6281g) {
            c.a(this.f6277c, fArr);
            this.f6281g = true;
        }
        float[] fArr2 = this.f6276b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f6276b, 0, this.f6277c, 0);
    }

    private void d(float[] fArr, int i10) {
        if (i10 != 0) {
            int i11 = 129;
            int i12 = 1;
            if (i10 == 1) {
                i12 = 129;
                i11 = 2;
            } else if (i10 == 2) {
                i12 = 130;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                i11 = 130;
            }
            float[] fArr2 = this.f6276b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f6276b, i11, i12, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f6275a, sensorEvent.values);
        d(this.f6275a, this.f6279e.getRotation());
        float fA = a(this.f6275a);
        e(this.f6275a);
        c(this.f6275a);
        b(this.f6275a, fA);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
