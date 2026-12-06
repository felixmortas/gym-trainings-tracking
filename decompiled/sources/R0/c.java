package R0;

import android.opengl.Matrix;
import p191o0.AbstractC2251l;
import p191o0.G;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f6271a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f6272b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G f6273c = new G();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6274d;

    public static void a(float[] fArr, float[] fArr2) {
        AbstractC2251l.k(fArr);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        float f12 = fArr2[10];
        fArr[0] = f12 / fSqrt;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12 / fSqrt;
    }

    private static void b(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = -fArr2[1];
        float f12 = -fArr2[2];
        float length = Matrix.length(f10, f11, f12);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
        } else {
            AbstractC2251l.k(fArr);
        }
    }

    public boolean c(float[] fArr, long j10) {
        float[] fArr2 = (float[]) this.f6273c.j(j10);
        if (fArr2 == null) {
            return false;
        }
        b(this.f6272b, fArr2);
        if (!this.f6274d) {
            a(this.f6271a, this.f6272b);
            this.f6274d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f6271a, 0, this.f6272b, 0);
        return true;
    }

    public void d() {
        this.f6273c.c();
        this.f6274d = false;
    }

    public void e(long j10, float[] fArr) {
        this.f6273c.a(j10, fArr);
    }
}
