package E7;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import com.mkuczera.haptic.NativeHapticFeedbackSpec;

/* JADX INFO: loaded from: classes2.dex */
public class q implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long[] f2010a;

    public q(long[] jArr) {
        this.f2010a = jArr;
    }

    @Override // E7.a
    public void a(Vibrator vibrator) {
        try {
            if (vibrator.hasVibrator()) {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 33) {
                    VibrationEffect vibrationEffectCreateWaveform = VibrationEffect.createWaveform(this.f2010a, -1);
                    g.a();
                    vibrator.vibrate(vibrationEffectCreateWaveform, f.a().setUsage(18).build());
                } else if (i10 >= 26) {
                    vibrator.vibrate(VibrationEffect.createWaveform(this.f2010a, -1));
                } else {
                    vibrator.vibrate(this.f2010a, -1);
                }
            }
        } catch (Exception e10) {
            Log.w(NativeHapticFeedbackSpec.NAME, "VibrateWithDuration failed", e10);
        }
    }
}
