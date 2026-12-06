package com.bumptech.glide;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Q2.e f19128a = Q2.c.c();

    private n c() {
        return this;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final n clone() {
        try {
            return (n) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    final Q2.e b() {
        return this.f19128a;
    }

    public final n e(Q2.e eVar) {
        this.f19128a = (Q2.e) S2.k.d(eVar);
        return c();
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            return S2.l.e(this.f19128a, ((n) obj).f19128a);
        }
        return false;
    }

    public int hashCode() {
        Q2.e eVar = this.f19128a;
        if (eVar != null) {
            return eVar.hashCode();
        }
        return 0;
    }
}
