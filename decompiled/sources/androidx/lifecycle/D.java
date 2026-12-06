package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class D implements androidx.savedstate.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.savedstate.a f14019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f14021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14022d;

    static final class a extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ O f14023a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(O o10) {
            super(0);
            this.f14023a = o10;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E invoke() {
            return C.e(this.f14023a);
        }
    }

    public D(androidx.savedstate.a savedStateRegistry, O viewModelStoreOwner) {
        kotlin.jvm.internal.q.g(savedStateRegistry, "savedStateRegistry");
        kotlin.jvm.internal.q.g(viewModelStoreOwner, "viewModelStoreOwner");
        this.f14019a = savedStateRegistry;
        this.f14022d = p293vb.k.a(new a(viewModelStoreOwner));
    }

    private final E c() {
        return (E) this.f14022d.getValue();
    }

    @Override // androidx.savedstate.a.c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f14021c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().f().entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((B) entry.getValue()).c().a();
            if (!kotlin.jvm.internal.q.b(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f14020b = false;
        return bundle;
    }

    public final Bundle b(String key) {
        kotlin.jvm.internal.q.g(key, "key");
        d();
        Bundle bundle = this.f14021c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f14021c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f14021c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f14021c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (this.f14020b) {
            return;
        }
        Bundle bundleB = this.f14019a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f14021c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleB != null) {
            bundle.putAll(bundleB);
        }
        this.f14021c = bundle;
        this.f14020b = true;
        c();
    }
}
