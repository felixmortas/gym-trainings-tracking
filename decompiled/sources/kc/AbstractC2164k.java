package kc;

import p306wb.C2391h;

/* JADX INFO: renamed from: kc.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2164k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2391h f30971a = new C2391h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30972b;

    protected final void a(char[] array) {
        kotlin.jvm.internal.q.g(array, "array");
        synchronized (this) {
            try {
                if (this.f30972b + array.length < AbstractC2162i.f30969a) {
                    this.f30972b += array.length;
                    this.f30971a.addLast(array);
                }
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final char[] b(int i10) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.f30971a.r();
            if (cArr != null) {
                this.f30972b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i10] : cArr;
    }
}
