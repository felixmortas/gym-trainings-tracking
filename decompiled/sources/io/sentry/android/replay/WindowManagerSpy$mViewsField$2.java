package io.sentry.android.replay;

import java.lang.reflect.Field;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class WindowManagerSpy$mViewsField$2 extends r implements Function0 {
    public static final WindowManagerSpy$mViewsField$2 INSTANCE = new WindowManagerSpy$mViewsField$2();

    WindowManagerSpy$mViewsField$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Field invoke() throws NoSuchFieldException {
        Class windowManagerClass = WindowManagerSpy.INSTANCE.getWindowManagerClass();
        if (windowManagerClass == null) {
            return null;
        }
        Field declaredField = windowManagerClass.getDeclaredField("mViews");
        declaredField.setAccessible(true);
        return declaredField;
    }
}
