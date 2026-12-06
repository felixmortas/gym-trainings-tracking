package com.bumptech.glide.manager;

import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1210n;
import androidx.lifecycle.InterfaceC1211o;
import androidx.lifecycle.w;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class LifecycleLifecycle implements j, InterfaceC1210n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f19088a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1203g f19089b;

    LifecycleLifecycle(AbstractC1203g abstractC1203g) {
        this.f19089b = abstractC1203g;
        abstractC1203g.a(this);
    }

    @Override // com.bumptech.glide.manager.j
    public void b(k kVar) {
        this.f19088a.remove(kVar);
    }

    @Override // com.bumptech.glide.manager.j
    public void c(k kVar) {
        this.f19088a.add(kVar);
        if (this.f19089b.b() == AbstractC1203g.b.DESTROYED) {
            kVar.onDestroy();
        } else if (this.f19089b.b().b(AbstractC1203g.b.STARTED)) {
            kVar.onStart();
        } else {
            kVar.onStop();
        }
    }

    @w(AbstractC1203g.a.ON_DESTROY)
    public void onDestroy(InterfaceC1211o interfaceC1211o) {
        Iterator it = S2.l.k(this.f19088a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onDestroy();
        }
        interfaceC1211o.getLifecycle().d(this);
    }

    @w(AbstractC1203g.a.ON_START)
    public void onStart(InterfaceC1211o interfaceC1211o) {
        Iterator it = S2.l.k(this.f19088a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onStart();
        }
    }

    @w(AbstractC1203g.a.ON_STOP)
    public void onStop(InterfaceC1211o interfaceC1211o) {
        Iterator it = S2.l.k(this.f19088a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onStop();
        }
    }
}
