package p013ac;

import Tb.G;
import Yb.AbstractC1047n;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f10445i = new c();

    private c() {
        super(l.f10458c, l.f10459d, l.f10460e, l.f10456a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // Tb.G
    public G r1(int i10) {
        AbstractC1047n.a(i10);
        return i10 >= l.f10458c ? this : super.r1(i10);
    }

    @Override // Tb.G
    public String toString() {
        return "Dispatchers.Default";
    }
}
