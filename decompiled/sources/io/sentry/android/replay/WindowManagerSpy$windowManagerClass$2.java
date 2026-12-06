package io.sentry.android.replay;

import android.util.Log;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class WindowManagerSpy$windowManagerClass$2 extends r implements Function0 {
    public static final WindowManagerSpy$windowManagerClass$2 INSTANCE = new WindowManagerSpy$windowManagerClass$2();

    WindowManagerSpy$windowManagerClass$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Class<?> invoke() {
        try {
            return Class.forName("android.view.WindowManagerGlobal");
        } catch (Throwable th) {
            Log.w("WindowManagerSpy", th);
            return null;
        }
    }
}
