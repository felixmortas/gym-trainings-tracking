package tc;

import Cc.InterfaceC0716g;
import kotlin.jvm.internal.q;
import nc.E;
import nc.x;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f36061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0716g f36063c;

    public h(String str, long j10, InterfaceC0716g source) {
        q.g(source, "source");
        this.f36061a = str;
        this.f36062b = j10;
        this.f36063c = source;
    }

    @Override // nc.E
    public long contentLength() {
        return this.f36062b;
    }

    @Override // nc.E
    public x contentType() {
        String str = this.f36061a;
        if (str != null) {
            return x.f32992e.b(str);
        }
        return null;
    }

    @Override // nc.E
    public InterfaceC0716g source() {
        return this.f36063c;
    }
}
