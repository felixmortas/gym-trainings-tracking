package androidx.lifecycle;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0.a.b f14014a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0.a.b f14015b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i0.a.b f14016c = new a();

    public static final class a implements i0.a.b {
        a() {
        }
    }

    public static final class b implements i0.a.b {
        b() {
        }
    }

    public static final class c implements i0.a.b {
        c() {
        }
    }

    static final class d extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f14017a = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E invoke(p113i0.a initializer) {
            kotlin.jvm.internal.q.g(initializer, "$this$initializer");
            return new E();
        }
    }

    private static final B a(I1.d dVar, O o10, String str, Bundle bundle) {
        D d10 = d(dVar);
        E e10 = e(o10);
        B b10 = (B) e10.f().get(str);
        if (b10 != null) {
            return b10;
        }
        B bA = B.f14007f.a(d10.b(str), bundle);
        e10.f().put(str, bA);
        return bA;
    }

    public static final B b(p113i0.a aVar) {
        kotlin.jvm.internal.q.g(aVar, "<this>");
        I1.d dVar = (I1.d) aVar.a(f14014a);
        if (dVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        O o10 = (O) aVar.a(f14015b);
        if (o10 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f14016c);
        String str = (String) aVar.a(L.c.f14061d);
        if (str != null) {
            return a(dVar, o10, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    public static final void c(I1.d dVar) {
        kotlin.jvm.internal.q.g(dVar, "<this>");
        AbstractC1203g.b bVarB = dVar.getLifecycle().b();
        if (bVarB != AbstractC1203g.b.INITIALIZED && bVarB != AbstractC1203g.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            D d10 = new D(dVar.getSavedStateRegistry(), (O) dVar);
            dVar.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", d10);
            dVar.getLifecycle().a(new SavedStateHandleAttacher(d10));
        }
    }

    public static final D d(I1.d dVar) {
        kotlin.jvm.internal.q.g(dVar, "<this>");
        androidx.savedstate.a.c cVarC = dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        D d10 = cVarC instanceof D ? (D) cVarC : null;
        if (d10 != null) {
            return d10;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final E e(O o10) {
        kotlin.jvm.internal.q.g(o10, "<this>");
        p113i0.c cVar = new p113i0.c();
        cVar.a(kotlin.jvm.internal.K.b(E.class), d.f14017a);
        return (E) new L(o10, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", E.class);
    }
}
