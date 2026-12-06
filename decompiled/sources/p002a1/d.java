package p002a1;

import S0.InterfaceC0885q;
import S0.z;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class d extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10213b;

    public d(InterfaceC0885q interfaceC0885q, long j10) {
        super(interfaceC0885q);
        AbstractC2240a.a(interfaceC0885q.getPosition() >= j10);
        this.f10213b = j10;
    }

    @Override // S0.z, S0.InterfaceC0885q
    public long g() {
        return super.g() - this.f10213b;
    }

    @Override // S0.z, S0.InterfaceC0885q
    public long getLength() {
        return super.getLength() - this.f10213b;
    }

    @Override // S0.z, S0.InterfaceC0885q
    public long getPosition() {
        return super.getPosition() - this.f10213b;
    }
}
