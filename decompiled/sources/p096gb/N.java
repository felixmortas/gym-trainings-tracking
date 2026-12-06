package p096gb;

import p215pb.b;

/* JADX INFO: loaded from: classes2.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC2019b f28744c = InterfaceC2019b.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f28745d = b.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f28746e = 2000;

    N() {
    }

    public M a() {
        return M.b(this.f28742a, this.f28743b, this.f28744c, this.f28745d, this.f28746e);
    }

    public N b(InterfaceC2019b interfaceC2019b) {
        if (!(interfaceC2019b instanceof p137jb.b)) {
            throw new IllegalArgumentException("Custom Aggregation implementations are currently not supported. Use one of the standard implementations returned by the static factories in the Aggregation class.");
        }
        this.f28744c = interfaceC2019b;
        return this;
    }
}
