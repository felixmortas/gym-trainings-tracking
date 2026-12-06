package Y2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class m implements SensorEventListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9819b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f9820a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        void onShake();
    }

    public final void a(b bVar) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            this.f9820a = bVar;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(sensor, "sensor");
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(event, "event");
            b bVar = this.f9820a;
            if (bVar != null) {
                float[] fArr = event.values;
                double d10 = fArr[0] / 9.80665f;
                double d11 = fArr[1] / 9.80665f;
                double d12 = fArr[2] / 9.80665f;
                if (Math.sqrt((d10 * d10) + (d11 * d11) + (d12 * d12)) > 2.3d) {
                    bVar.onShake();
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
