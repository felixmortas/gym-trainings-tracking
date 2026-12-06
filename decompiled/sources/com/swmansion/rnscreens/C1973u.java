package com.swmansion.rnscreens;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: renamed from: com.swmansion.rnscreens.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1973u extends ReactViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f27052a;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.u$a */
    public interface a {
        void a(boolean z10, int i10, int i11, int i12, int i13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1973u(ReactContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
    }

    public final a getDelegate$react_native_screens_release() {
        return this.f27052a;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        a aVar = this.f27052a;
        if (aVar != null) {
            aVar.a(z10, i10, i11, i12, i13);
        }
    }

    public final void setDelegate$react_native_screens_release(a aVar) {
        this.f27052a = aVar;
    }
}
