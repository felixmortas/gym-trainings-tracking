package com.bumptech.glide.manager;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f19110a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f19111b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19112c;

    public boolean a(com.bumptech.glide.request.d dVar) {
        boolean z10 = true;
        if (dVar == null) {
            return true;
        }
        boolean zRemove = this.f19110a.remove(dVar);
        if (!this.f19111b.remove(dVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            dVar.clear();
        }
        return z10;
    }

    public void b() {
        Iterator it = S2.l.k(this.f19110a).iterator();
        while (it.hasNext()) {
            a((com.bumptech.glide.request.d) it.next());
        }
        this.f19111b.clear();
    }

    public boolean c() {
        return this.f19112c;
    }

    public void d() {
        this.f19112c = true;
        for (com.bumptech.glide.request.d dVar : S2.l.k(this.f19110a)) {
            if (dVar.isRunning() || dVar.g()) {
                dVar.clear();
                this.f19111b.add(dVar);
            }
        }
    }

    public void e() {
        this.f19112c = true;
        for (com.bumptech.glide.request.d dVar : S2.l.k(this.f19110a)) {
            if (dVar.isRunning()) {
                dVar.pause();
                this.f19111b.add(dVar);
            }
        }
    }

    public void f() {
        for (com.bumptech.glide.request.d dVar : S2.l.k(this.f19110a)) {
            if (!dVar.g() && !dVar.e()) {
                dVar.clear();
                if (this.f19112c) {
                    this.f19111b.add(dVar);
                } else {
                    dVar.i();
                }
            }
        }
    }

    public void g() {
        this.f19112c = false;
        for (com.bumptech.glide.request.d dVar : S2.l.k(this.f19110a)) {
            if (!dVar.g() && !dVar.isRunning()) {
                dVar.i();
            }
        }
        this.f19111b.clear();
    }

    public void h(com.bumptech.glide.request.d dVar) {
        this.f19110a.add(dVar);
        if (!this.f19112c) {
            dVar.i();
            return;
        }
        dVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f19111b.add(dVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f19110a.size() + ", isPaused=" + this.f19112c + "}";
    }
}
