package p041cc;

import Ab.g;
import Yb.C;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes3.dex */
final class f extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReferenceArray f17221e;

    public f(long j10, f fVar, int i10) {
        super(j10, fVar, i10);
        this.f17221e = new AtomicReferenceArray(e.f17220f);
    }

    @Override // Yb.C
    public int n() {
        return e.f17220f;
    }

    @Override // Yb.C
    public void o(int i10, Throwable th, g gVar) {
        r().set(i10, e.f17219e);
        p();
    }

    public final AtomicReferenceArray r() {
        return this.f17221e;
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f9892c + ", hashCode=" + hashCode() + ']';
    }
}
