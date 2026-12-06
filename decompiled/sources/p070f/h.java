package p070f;

import kotlin.jvm.internal.q;
import p084g.d;
import p084g.f;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27790c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f27792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f27793f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f.InterfaceC0544f f27788a = f.c.f28240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27789b = d.f28235b.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f.b f27791d = f.b.a.f28238a;

    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f27796c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f27798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f27799f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f.InterfaceC0544f f27794a = f.c.f28240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27795b = d.f28235b.a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f.b f27797d = f.b.a.f28238a;

        public final h a() {
            h hVar = new h();
            hVar.k(this.f27794a);
            hVar.j(this.f27795b);
            hVar.l(this.f27796c);
            hVar.i(this.f27797d);
            hVar.h(this.f27798e);
            hVar.g(this.f27799f);
            return hVar;
        }

        public final a b(f.InterfaceC0544f mediaType) {
            q.g(mediaType, "mediaType");
            this.f27794a = mediaType;
            return this;
        }
    }

    public final long a() {
        return this.f27793f;
    }

    public final f.b b() {
        return this.f27791d;
    }

    public final int c() {
        return this.f27789b;
    }

    public final f.InterfaceC0544f d() {
        return this.f27788a;
    }

    public final boolean e() {
        return this.f27792e;
    }

    public final boolean f() {
        return this.f27790c;
    }

    public final void g(long j10) {
        this.f27793f = j10;
    }

    public final void h(boolean z10) {
        this.f27792e = z10;
    }

    public final void i(f.b bVar) {
        q.g(bVar, "<set-?>");
        this.f27791d = bVar;
    }

    public final void j(int i10) {
        this.f27789b = i10;
    }

    public final void k(f.InterfaceC0544f interfaceC0544f) {
        q.g(interfaceC0544f, "<set-?>");
        this.f27788a = interfaceC0544f;
    }

    public final void l(boolean z10) {
        this.f27790c = z10;
    }
}
