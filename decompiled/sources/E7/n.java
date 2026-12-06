package E7;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import com.mkuczera.haptic.NativeHapticFeedbackSpec;

/* JADX INFO: loaded from: classes2.dex */
public class n implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f2007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f2008c;

    public n(int i10, float f10, a aVar) {
        this.f2006a = i10;
        this.f2007b = f10;
        this.f2008c = aVar;
    }

    @Override // E7.a
    public void a(Vibrator vibrator) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31) {
            return;
        }
        try {
            if (vibrator.hasVibrator() && vibrator.arePrimitivesSupported(this.f2006a)[0]) {
                VibrationEffect vibrationEffectCompose = VibrationEffect.startComposition().addPrimitive(this.f2006a, this.f2007b).compose();
                if (i10 < 33) {
                    vibrator.vibrate(vibrationEffectCompose);
                    return;
                } else {
                    g.a();
                    vibrator.vibrate(vibrationEffectCompose, f.a().setUsage(18).build());
                    return;
                }
            }
        } catch (Exception e10) {
            Log.w(NativeHapticFeedbackSpec.NAME, "VibrateWithComposition failed", e10);
        }
        a aVar = this.f2008c;
        if (aVar != null) {
            aVar.a(vibrator);
        }
    }
}
