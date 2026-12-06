package S0;

import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f6622a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6628g;

    public void a(O o10, O.a aVar) {
        if (this.f6624c > 0) {
            o10.a(this.f6625d, this.f6626e, this.f6627f, this.f6628g, aVar);
            this.f6624c = 0;
        }
    }

    public void b() {
        this.f6623b = false;
        this.f6624c = 0;
    }

    public void c(O o10, long j10, int i10, int i11, int i12, O.a aVar) {
        AbstractC2240a.h(this.f6628g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f6623b) {
            int i13 = this.f6624c;
            int i14 = i13 + 1;
            this.f6624c = i14;
            if (i13 == 0) {
                this.f6625d = j10;
                this.f6626e = i10;
                this.f6627f = 0;
            }
            this.f6627f += i11;
            this.f6628g = i12;
            if (i14 >= 16) {
                a(o10, aVar);
            }
        }
    }

    public void d(InterfaceC0885q interfaceC0885q) {
        if (this.f6623b) {
            return;
        }
        interfaceC0885q.n(this.f6622a, 0, 10);
        interfaceC0885q.e();
        if (AbstractC0870b.j(this.f6622a) == 0) {
            return;
        }
        this.f6623b = true;
    }
}
