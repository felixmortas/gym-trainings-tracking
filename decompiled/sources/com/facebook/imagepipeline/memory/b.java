package com.facebook.imagepipeline.memory;

import java.util.LinkedList;
import java.util.Queue;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Queue f19643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f19644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19645e;

    public b(int i10, int i11, int i12, boolean z10) {
        k.i(i10 > 0);
        k.i(i11 >= 0);
        k.i(i12 >= 0);
        this.f19641a = i10;
        this.f19642b = i11;
        this.f19643c = new LinkedList();
        this.f19645e = i12;
        this.f19644d = z10;
    }

    void a(Object obj) {
        this.f19643c.add(obj);
    }

    public void b() {
        k.i(this.f19645e > 0);
        this.f19645e--;
    }

    public Object c() {
        Object objG = g();
        if (objG != null) {
            this.f19645e++;
        }
        return objG;
    }

    int d() {
        return this.f19643c.size();
    }

    public void e() {
        this.f19645e++;
    }

    public boolean f() {
        return this.f19645e + d() > this.f19642b;
    }

    public Object g() {
        return this.f19643c.poll();
    }

    public void h(Object obj) {
        k.g(obj);
        if (this.f19644d) {
            k.i(this.f19645e > 0);
            this.f19645e--;
            a(obj);
        } else {
            int i10 = this.f19645e;
            if (i10 <= 0) {
                p298w3.a.o("BUCKET", "Tried to release value %s from an empty bucket!", obj);
            } else {
                this.f19645e = i10 - 1;
                a(obj);
            }
        }
    }
}
