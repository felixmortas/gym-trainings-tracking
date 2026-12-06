package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f19127a = Collections.newSetFromMap(new WeakHashMap());

    public void b() {
        this.f19127a.clear();
    }

    public List i() {
        return S2.l.k(this.f19127a);
    }

    public void j(P2.j jVar) {
        this.f19127a.add(jVar);
    }

    public void k(P2.j jVar) {
        this.f19127a.remove(jVar);
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
        Iterator it = S2.l.k(this.f19127a).iterator();
        while (it.hasNext()) {
            ((P2.j) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
        Iterator it = S2.l.k(this.f19127a).iterator();
        while (it.hasNext()) {
            ((P2.j) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
        Iterator it = S2.l.k(this.f19127a).iterator();
        while (it.hasNext()) {
            ((P2.j) it.next()).onStop();
        }
    }
}
