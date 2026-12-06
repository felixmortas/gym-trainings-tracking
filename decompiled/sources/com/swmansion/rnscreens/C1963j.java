package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.L0;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.swmansion.rnscreens.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1963j implements androidx.core.view.I, LifecycleEventListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f26938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f26939e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1963j f26935a = new C1963j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ArrayList f26936b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WeakReference f26937c = new WeakReference(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f26940f = true;

    private C1963j() {
    }

    private final boolean c() {
        return !f26938d || f26937c.get() == null;
    }

    private final View d() {
        return (View) f26937c.get();
    }

    public final void a(androidx.core.view.I listener) {
        kotlin.jvm.internal.q.g(listener, "listener");
        f26936b.add(listener);
    }

    @Override // androidx.core.view.I
    public L0 b(View v10, L0 insets) {
        kotlin.jvm.internal.q.g(v10, "v");
        kotlin.jvm.internal.q.g(insets, "insets");
        L0 l0Z = f26940f ? AbstractC1099b0.Z(v10, insets) : insets;
        kotlin.jvm.internal.q.d(l0Z);
        Iterator it = f26936b.iterator();
        while (it.hasNext()) {
            l0Z = ((androidx.core.view.I) it.next()).b(v10, insets);
        }
        return l0Z;
    }

    public final boolean e(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        if (!c()) {
            return false;
        }
        AbstractC1099b0.B0(view, this);
        f26937c = new WeakReference(view);
        f26938d = true;
        return true;
    }

    public final void f(ReactApplicationContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        if (f26939e) {
            Log.w("[RNScreens]", "InsetObserverProxy registers on new context while it has not been invalidated on the old one. Please report this as issue at https://github.com/software-mansion/react-native-screens/issues");
        }
        f26939e = true;
        context.addLifecycleEventListener(this);
    }

    public final void g(androidx.core.view.I listener) {
        kotlin.jvm.internal.q.g(listener, "listener");
        f26936b.remove(listener);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        View viewD = d();
        if (f26938d && viewD != null) {
            AbstractC1099b0.B0(viewD, null);
            f26938d = false;
            f26937c.clear();
        }
        f26939e = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
