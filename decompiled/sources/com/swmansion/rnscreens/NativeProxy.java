package com.swmansion.rnscreens;

import android.util.Log;
import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.fabric.FabricUIManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26832a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f26833b = new ConcurrentHashMap();

    @DoNotStrip
    private final HybridData mHybridData = initHybrid();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i10, r view) {
            kotlin.jvm.internal.q.g(view, "view");
            NativeProxy.f26833b.put(Integer.valueOf(i10), new WeakReference(view));
        }

        public final void b() {
            NativeProxy.f26833b.clear();
        }

        public final void c(int i10) {
            NativeProxy.f26833b.remove(Integer.valueOf(i10));
        }

        private a() {
        }
    }

    private final native HybridData initHybrid();

    public final native void nativeAddMutationsListener(FabricUIManager fabricUIManager);

    @DoNotStrip
    public final void notifyScreenRemoved(int i10) {
        WeakReference weakReference = (WeakReference) f26833b.get(Integer.valueOf(i10));
        if (weakReference == null) {
            return;
        }
        r rVar = (r) weakReference.get();
        if (rVar != null) {
            rVar.t();
            return;
        }
        Log.w("[RNScreens]", "Reference stored in NativeProxy for tag " + i10 + " no longer points to valid object.");
    }
}
