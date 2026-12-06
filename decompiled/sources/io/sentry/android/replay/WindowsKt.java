package io.sentry.android.replay;

import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class WindowsKt {
    public static final Window getPhoneWindow(View view) {
        q.g(view, "<this>");
        WindowSpy windowSpy = WindowSpy.INSTANCE;
        View rootView = view.getRootView();
        q.f(rootView, "getRootView(...)");
        return windowSpy.pullWindow(rootView);
    }
}
