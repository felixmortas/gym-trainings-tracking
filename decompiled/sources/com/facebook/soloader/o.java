package com.facebook.soloader;

/* JADX INFO: loaded from: classes2.dex */
public class o implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f20566a;

    public o(x xVar) {
        this.f20566a = xVar;
    }

    @Override // com.facebook.soloader.x
    public void a(String str, int i10) {
        U4.b.j(this.f20566a, "load", i10);
        try {
            this.f20566a.a(str, i10);
            U4.b.i(null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                U4.b.i(th);
                throw th2;
            }
        }
    }
}
