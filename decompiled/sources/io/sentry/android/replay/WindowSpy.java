package io.sentry.android.replay;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.internal.StabilityInferred;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.jvm.internal.q;
import p293vb.k;
import p293vb.n;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"PrivateApi"})
public final class WindowSpy {
    public static final int $stable;
    public static final WindowSpy INSTANCE = new WindowSpy();
    private static final Lazy decorViewClass$delegate;
    private static final Lazy windowField$delegate;

    static {
        n nVar = n.NONE;
        decorViewClass$delegate = k.b(nVar, WindowSpy$decorViewClass$2.INSTANCE);
        windowField$delegate = k.b(nVar, WindowSpy$windowField$2.INSTANCE);
        $stable = 8;
    }

    private WindowSpy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class<?> getDecorViewClass() {
        return (Class) decorViewClass$delegate.getValue();
    }

    private final Field getWindowField() {
        return (Field) windowField$delegate.getValue();
    }

    public final Window pullWindow(View maybeDecorView) throws IllegalAccessException {
        Field windowField;
        q.g(maybeDecorView, "maybeDecorView");
        Class<?> decorViewClass = getDecorViewClass();
        if (decorViewClass == null || !decorViewClass.isInstance(maybeDecorView) || (windowField = INSTANCE.getWindowField()) == null) {
            return null;
        }
        Object obj = windowField.get(maybeDecorView);
        q.e(obj, "null cannot be cast to non-null type android.view.Window");
        return (Window) obj;
    }
}
