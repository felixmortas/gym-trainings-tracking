package p179n1;

import S0.AbstractC0886s;
import S0.InterfaceC0885q;
import java.util.Arrays;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f32418a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f32419b = new B(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32420c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32422e;

    e() {
    }

    private int a(int i10) {
        int i11;
        int i12 = 0;
        this.f32421d = 0;
        do {
            int i13 = this.f32421d;
            int i14 = i10 + i13;
            f fVar = this.f32418a;
            if (i14 >= fVar.f32429g) {
                break;
            }
            int[] iArr = fVar.f32432j;
            this.f32421d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public f b() {
        return this.f32418a;
    }

    public B c() {
        return this.f32419b;
    }

    public boolean d(InterfaceC0885q interfaceC0885q) {
        int i10;
        AbstractC2240a.g(interfaceC0885q != null);
        if (this.f32422e) {
            this.f32422e = false;
            this.f32419b.Q(0);
        }
        while (!this.f32422e) {
            if (this.f32420c < 0) {
                if (!this.f32418a.c(interfaceC0885q) || !this.f32418a.a(interfaceC0885q, true)) {
                    return false;
                }
                f fVar = this.f32418a;
                int iA = fVar.f32430h;
                if ((fVar.f32424b & 1) == 1 && this.f32419b.g() == 0) {
                    iA += a(0);
                    i10 = this.f32421d;
                } else {
                    i10 = 0;
                }
                if (!AbstractC0886s.e(interfaceC0885q, iA)) {
                    return false;
                }
                this.f32420c = i10;
            }
            int iA2 = a(this.f32420c);
            int i11 = this.f32420c + this.f32421d;
            if (iA2 > 0) {
                B b10 = this.f32419b;
                b10.c(b10.g() + iA2);
                if (!AbstractC0886s.d(interfaceC0885q, this.f32419b.e(), this.f32419b.g(), iA2)) {
                    return false;
                }
                B b11 = this.f32419b;
                b11.T(b11.g() + iA2);
                this.f32422e = this.f32418a.f32432j[i11 + (-1)] != 255;
            }
            if (i11 == this.f32418a.f32429g) {
                i11 = -1;
            }
            this.f32420c = i11;
        }
        return true;
    }

    public void e() {
        this.f32418a.b();
        this.f32419b.Q(0);
        this.f32420c = -1;
        this.f32422e = false;
    }

    public void f() {
        if (this.f32419b.e().length == 65025) {
            return;
        }
        B b10 = this.f32419b;
        b10.S(Arrays.copyOf(b10.e(), Math.max(65025, this.f32419b.g())), this.f32419b.g());
    }
}
