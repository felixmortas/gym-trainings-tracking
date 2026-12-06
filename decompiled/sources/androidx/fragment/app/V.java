package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.C1213q;
import androidx.lifecycle.InterfaceC1202f;

/* JADX INFO: loaded from: classes.dex */
class V implements InterfaceC1202f, I1.d, androidx.lifecycle.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f13846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.N f13847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f13848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.lifecycle.L.b f13849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C1213q f13850e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private I1.c f13851f = null;

    V(Fragment fragment, androidx.lifecycle.N n10, Runnable runnable) {
        this.f13846a = fragment;
        this.f13847b = n10;
        this.f13848c = runnable;
    }

    void a(AbstractC1203g.a aVar) {
        this.f13850e.i(aVar);
    }

    void b() {
        if (this.f13850e == null) {
            this.f13850e = new C1213q(this);
            I1.c cVarA = I1.c.a(this);
            this.f13851f = cVarA;
            cVarA.c();
            this.f13848c.run();
        }
    }

    boolean c() {
        return this.f13850e != null;
    }

    void d(Bundle bundle) {
        this.f13851f.d(bundle);
    }

    void e(Bundle bundle) {
        this.f13851f.e(bundle);
    }

    void f(AbstractC1203g.b bVar) {
        this.f13850e.n(bVar);
    }

    @Override // androidx.lifecycle.InterfaceC1202f
    public p113i0.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f13846a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        p113i0.d dVar = new p113i0.d();
        if (application != null) {
            dVar.c(androidx.lifecycle.L.a.f14054h, application);
        }
        dVar.c(androidx.lifecycle.C.f14014a, this.f13846a);
        dVar.c(androidx.lifecycle.C.f14015b, this);
        if (this.f13846a.getArguments() != null) {
            dVar.c(androidx.lifecycle.C.f14016c, this.f13846a.getArguments());
        }
        return dVar;
    }

    @Override // androidx.lifecycle.InterfaceC1202f
    public androidx.lifecycle.L.b getDefaultViewModelProviderFactory() {
        Application application;
        androidx.lifecycle.L.b defaultViewModelProviderFactory = this.f13846a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f13846a.mDefaultFactory)) {
            this.f13849d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f13849d == null) {
            Context applicationContext = this.f13846a.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f13846a;
            this.f13849d = new androidx.lifecycle.F(application, fragment, fragment.getArguments());
        }
        return this.f13849d;
    }

    @Override // androidx.lifecycle.InterfaceC1211o
    public AbstractC1203g getLifecycle() {
        b();
        return this.f13850e;
    }

    @Override // I1.d
    public androidx.savedstate.a getSavedStateRegistry() {
        b();
        return this.f13851f.b();
    }

    @Override // androidx.lifecycle.O
    public androidx.lifecycle.N getViewModelStore() {
        b();
        return this.f13847b;
    }
}
