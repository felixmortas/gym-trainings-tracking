package R5;

import P5.C0838b;
import S5.AbstractC0905q;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class I implements Q5.f.b, Q5.f.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q5.a f6432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J f6434c;

    public I(Q5.a aVar, boolean z10) {
        this.f6432a = aVar;
        this.f6433b = z10;
    }

    private final J e() {
        AbstractC0905q.m(this.f6434c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        return this.f6434c;
    }

    @Override // R5.InterfaceC0856i
    public final void a(C0838b c0838b) {
        e().i0(c0838b, this.f6432a, this.f6433b);
    }

    @Override // R5.InterfaceC0851d
    public final void b(Bundle bundle) {
        e().b(bundle);
    }

    @Override // R5.InterfaceC0851d
    public final void c(int i10) {
        e().c(i10);
    }

    public final void d(J j10) {
        this.f6434c = j10;
    }
}
