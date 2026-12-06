package U0;

import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7812f;

    private d(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f7807a = i10;
        this.f7808b = i11;
        this.f7809c = i12;
        this.f7810d = i13;
        this.f7811e = i14;
        this.f7812f = i15;
    }

    public static d c(B b10) {
        int iU = b10.u();
        b10.V(12);
        int iU2 = b10.u();
        int iU3 = b10.u();
        int iU4 = b10.u();
        b10.V(4);
        int iU5 = b10.u();
        int iU6 = b10.u();
        b10.V(8);
        return new d(iU, iU2, iU3, iU4, iU5, iU6);
    }

    public long a() {
        return N.h1(this.f7811e, ((long) this.f7809c) * 1000000, this.f7810d);
    }

    public int b() {
        int i10 = this.f7807a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        q.h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f7807a));
        return -1;
    }

    @Override // U0.a
    public int getType() {
        return 1752331379;
    }
}
