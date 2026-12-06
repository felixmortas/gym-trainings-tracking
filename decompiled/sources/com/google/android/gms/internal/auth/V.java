package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
final class V implements Serializable, U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final U f21174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient boolean f21175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object f21176c;

    V(U u10) {
        u10.getClass();
        this.f21174a = u10;
    }

    @Override // com.google.android.gms.internal.auth.U
    public final Object a() {
        if (!this.f21175b) {
            synchronized (this) {
                try {
                    if (!this.f21175b) {
                        Object objA = this.f21174a.a();
                        this.f21176c = objA;
                        this.f21175b = true;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f21176c;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Suppliers.memoize(");
        if (this.f21175b) {
            obj = "<supplier that returned " + this.f21176c + ">";
        } else {
            obj = this.f21174a;
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
