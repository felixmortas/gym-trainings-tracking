package p179n1;

import S0.AbstractC0886s;
import S0.InterfaceC0885q;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import p152l0.C;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f32425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f32427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f32428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f32432j = new int[SetSpanOperation.SPAN_MAX_PRIORITY];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final B f32433k = new B(SetSpanOperation.SPAN_MAX_PRIORITY);

    f() {
    }

    public boolean a(InterfaceC0885q interfaceC0885q, boolean z10) throws C {
        b();
        this.f32433k.Q(27);
        if (!AbstractC0886s.b(interfaceC0885q, this.f32433k.e(), 0, 27, z10) || this.f32433k.J() != 1332176723) {
            return false;
        }
        int iH = this.f32433k.H();
        this.f32423a = iH;
        if (iH != 0) {
            if (z10) {
                return false;
            }
            throw C.d("unsupported bit stream revision");
        }
        this.f32424b = this.f32433k.H();
        this.f32425c = this.f32433k.v();
        this.f32426d = this.f32433k.x();
        this.f32427e = this.f32433k.x();
        this.f32428f = this.f32433k.x();
        int iH2 = this.f32433k.H();
        this.f32429g = iH2;
        this.f32430h = iH2 + 27;
        this.f32433k.Q(iH2);
        if (!AbstractC0886s.b(interfaceC0885q, this.f32433k.e(), 0, this.f32429g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f32429g; i10++) {
            this.f32432j[i10] = this.f32433k.H();
            this.f32431i += this.f32432j[i10];
        }
        return true;
    }

    public void b() {
        this.f32423a = 0;
        this.f32424b = 0;
        this.f32425c = 0L;
        this.f32426d = 0L;
        this.f32427e = 0L;
        this.f32428f = 0L;
        this.f32429g = 0;
        this.f32430h = 0;
        this.f32431i = 0;
    }

    public boolean c(InterfaceC0885q interfaceC0885q) {
        return d(interfaceC0885q, -1L);
    }

    public boolean d(InterfaceC0885q interfaceC0885q, long j10) {
        AbstractC2240a.a(interfaceC0885q.getPosition() == interfaceC0885q.g());
        this.f32433k.Q(4);
        while (true) {
            if ((j10 != -1 && interfaceC0885q.getPosition() + 4 >= j10) || !AbstractC0886s.b(interfaceC0885q, this.f32433k.e(), 0, 4, true)) {
                break;
            }
            this.f32433k.U(0);
            if (this.f32433k.J() == 1332176723) {
                interfaceC0885q.e();
                return true;
            }
            interfaceC0885q.j(1);
        }
        do {
            if (j10 != -1 && interfaceC0885q.getPosition() >= j10) {
                break;
            }
        } while (interfaceC0885q.b(1) != -1);
        return false;
    }
}
