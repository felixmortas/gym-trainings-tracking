package S0;

import java.io.EOFException;
import p152l0.C2212t;
import p152l0.InterfaceC2204k;

/* JADX INFO: renamed from: S0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0881m implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f6751a = new byte[4096];

    @Override // S0.O
    public int b(InterfaceC2204k interfaceC2204k, int i10, boolean z10, int i11) throws EOFException {
        int i12 = interfaceC2204k.read(this.f6751a, 0, Math.min(this.f6751a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // S0.O
    public void e(p191o0.B b10, int i10, int i11) {
        b10.V(i10);
    }

    @Override // S0.O
    public void d(C2212t c2212t) {
    }

    @Override // S0.O
    public void a(long j10, int i10, int i11, int i12, O.a aVar) {
    }
}
