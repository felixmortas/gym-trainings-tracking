package kc;

/* JADX INFO: renamed from: kc.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2167n extends C2166m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f30978c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2167n(InterfaceC2178z writer, boolean z10) {
        super(writer);
        kotlin.jvm.internal.q.g(writer, "writer");
        this.f30978c = z10;
    }

    @Override // kc.C2166m
    public void n(String value) {
        kotlin.jvm.internal.q.g(value, "value");
        if (this.f30978c) {
            super.n(value);
        } else {
            super.k(value);
        }
    }
}
