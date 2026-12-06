package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes2.dex */
final class W implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile U f21177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f21178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f21179c;

    W(U u10) {
        u10.getClass();
        this.f21177a = u10;
    }

    @Override // com.google.android.gms.internal.auth.U
    public final Object a() {
        if (!this.f21178b) {
            synchronized (this) {
                try {
                    if (!this.f21178b) {
                        U u10 = this.f21177a;
                        u10.getClass();
                        Object objA = u10.a();
                        this.f21179c = objA;
                        this.f21178b = true;
                        this.f21177a = null;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f21179c;
    }

    public final String toString() {
        Object obj = this.f21177a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.f21179c + ">";
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
