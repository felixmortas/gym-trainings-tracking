package p061e4;

import android.app.ActivityManager;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.TimeUnit;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class o implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f27633b = TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ActivityManager f27634a;

    public o(ActivityManager activityManager) {
        this.f27634a = activityManager;
    }

    private int b() {
        int iMin = Math.min(this.f27634a.getMemoryClass() * 1048576, ViewDefaults.NUMBER_OF_LINES);
        if (iMin < 33554432) {
            return 4194304;
        }
        if (iMin < 67108864) {
            return 6291456;
        }
        return iMin / 4;
    }

    @Override // p285v3.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public y get() {
        return new y(b(), 256, ViewDefaults.NUMBER_OF_LINES, ViewDefaults.NUMBER_OF_LINES, ViewDefaults.NUMBER_OF_LINES, f27633b);
    }
}
