package W9;

import p081fa.t;

/* JADX INFO: loaded from: classes2.dex */
final class a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f9074b = new a(p149ka.a.a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p149ka.a f9075a;

    a(p149ka.a aVar) {
        this.f9075a = aVar;
    }

    static c c() {
        return f9074b;
    }

    @Override // W9.c
    public t b() {
        return t.a();
    }

    public String toString() {
        return "DefaultOpenTelemetry{propagators=" + this.f9075a + "}";
    }
}
