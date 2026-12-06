package E7;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import com.mkuczera.haptic.NativeHapticFeedbackSpec;

/* JADX INFO: loaded from: classes2.dex */
public class p implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f2009a;

    p(int i10) {
        this.f2009a = i10;
    }

    @Override // E7.a
    public void a(Vibrator vibrator) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            if (vibrator.hasVibrator()) {
                vibrator.vibrate(VibrationEffect.createPredefined(this.f2009a));
            }
        } catch (Exception e10) {
            Log.w(NativeHapticFeedbackSpec.NAME, "VibrateWithCreatePredefined failed", e10);
        }
    }
}
