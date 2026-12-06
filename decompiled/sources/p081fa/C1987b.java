package p081fa;

import java.util.function.Consumer;

/* JADX INFO: renamed from: fa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1987b implements p081fa.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p081fa.l f28084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p081fa.q f28085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p081fa.h f28086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p081fa.f f28087e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final w f28089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final A f28090h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p081fa.r f28083a = new C1987b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final InterfaceC1986a f28088f = new a();

    /* JADX INFO: renamed from: fa.b$a */
    class a implements InterfaceC1986a {
        a() {
        }
    }

    /* JADX INFO: renamed from: fa.b$b, reason: collision with other inner class name */
    private static class C0538b implements p081fa.d {
        private C0538b() {
        }

        /* synthetic */ C0538b(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$c */
    private static class c implements p081fa.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final p081fa.d f28091a = new C0538b(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final u f28092b = new a();

        /* JADX INFO: renamed from: fa.b$c$a */
        class a implements u {
            a() {
            }
        }

        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$d */
    private static class d {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$e */
    private static class e implements p081fa.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final v f28093a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final p081fa.m f28094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final d f28095c;

        /* JADX INFO: renamed from: fa.b$e$a */
        class a implements v {
            a() {
            }
        }

        static {
            a aVar = null;
            f28094b = new m(aVar);
            f28095c = new d(aVar);
        }

        private e() {
        }

        @Override // p081fa.f
        public p081fa.m a() {
            return f28094b;
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$f */
    private static class f implements p081fa.g {
        private f() {
        }

        /* synthetic */ f(a aVar) {
            this();
        }

        @Override // p081fa.g
        public void b(double d10, X9.g gVar) {
        }
    }

    /* JADX INFO: renamed from: fa.b$g */
    private static class g implements p081fa.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final p081fa.g f28096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final p081fa.o f28097b;

        static {
            a aVar = null;
            f28096a = new f(aVar);
            f28097b = new o(aVar);
        }

        private g() {
        }

        @Override // p081fa.h
        public p081fa.g a() {
            return f28096a;
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        @Override // p081fa.h
        public p081fa.h b(String str) {
            return this;
        }

        @Override // p081fa.h
        public p081fa.h setDescription(String str) {
            return this;
        }
    }

    /* JADX INFO: renamed from: fa.b$h */
    private static class h implements p081fa.i {
        private h() {
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$i */
    private static class i implements p081fa.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final p081fa.i f28098a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final x f28099b = new C0539b();

        /* JADX INFO: renamed from: fa.b$i$a */
        class a extends h {
            a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: fa.b$i$b, reason: collision with other inner class name */
        class C0539b implements x {
            C0539b() {
            }
        }

        private i() {
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$j */
    private static class j implements p081fa.k {
        private j() {
        }

        /* synthetic */ j(a aVar) {
            this();
        }

        @Override // p081fa.k
        public void a(long j10, X9.g gVar) {
        }
    }

    /* JADX INFO: renamed from: fa.b$k */
    private static class k implements p081fa.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final p081fa.k f28100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final y f28101b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final p081fa.e f28102c;

        /* JADX INFO: renamed from: fa.b$k$a */
        class a implements y {
            a() {
            }
        }

        static {
            a aVar = null;
            f28100a = new j(aVar);
            f28102c = new c(aVar);
        }

        private k() {
        }

        @Override // p081fa.l
        public p081fa.k a() {
            return f28100a;
        }

        /* synthetic */ k(a aVar) {
            this();
        }

        @Override // p081fa.l
        public p081fa.l b(String str) {
            return this;
        }

        @Override // p081fa.l
        public p081fa.l setDescription(String str) {
            return this;
        }
    }

    /* JADX INFO: renamed from: fa.b$l */
    private static class l {
        private l() {
        }

        /* synthetic */ l(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$m */
    private static class m implements p081fa.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final z f28103a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final l f28104b = new l(null);

        /* JADX INFO: renamed from: fa.b$m$a */
        class a implements z {
            a() {
            }
        }

        private m() {
        }

        @Override // p081fa.m
        public z a(Consumer consumer) {
            return f28103a;
        }

        /* synthetic */ m(a aVar) {
            this();
        }

        @Override // p081fa.m
        public p081fa.m b(String str) {
            return this;
        }

        @Override // p081fa.m
        public p081fa.m setDescription(String str) {
            return this;
        }
    }

    /* JADX INFO: renamed from: fa.b$n */
    private static class n implements p081fa.n {
        private n() {
        }

        /* synthetic */ n(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$o */
    private static class o implements p081fa.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final p081fa.n f28105a = new n(null);

        private o() {
        }

        /* synthetic */ o(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$p */
    private static class p implements p081fa.p {
        private p() {
        }

        /* synthetic */ p(a aVar) {
            this();
        }

        @Override // p081fa.p
        public void a(long j10, X9.g gVar) {
        }
    }

    /* JADX INFO: renamed from: fa.b$q */
    private static class q implements p081fa.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final p081fa.p f28106a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final B f28107b = new C0540b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final p081fa.j f28108c = new i(null);

        /* JADX INFO: renamed from: fa.b$q$a */
        class a extends p {
            a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: fa.b$q$b, reason: collision with other inner class name */
        class C0540b implements B {
            C0540b() {
            }
        }

        private q() {
        }

        @Override // p081fa.q
        public p081fa.p a() {
            return f28106a;
        }

        /* synthetic */ q(a aVar) {
            this();
        }

        @Override // p081fa.q
        public p081fa.q b(String str) {
            return this;
        }

        @Override // p081fa.q
        public p081fa.q setDescription(String str) {
            return this;
        }
    }

    /* JADX INFO: renamed from: fa.b$r */
    private static class r implements w {
        private r() {
        }

        /* synthetic */ r(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: fa.b$s */
    private static class s implements A {
        private s() {
        }

        /* synthetic */ s(a aVar) {
            this();
        }

        @Override // p081fa.A
        public void a(long j10, X9.g gVar) {
        }
    }

    static {
        a aVar = null;
        f28084b = new k(aVar);
        f28085c = new q(aVar);
        f28086d = new g(aVar);
        f28087e = new e(aVar);
        f28089g = new r(aVar);
        f28090h = new s(aVar);
    }

    private C1987b() {
    }

    static p081fa.r e() {
        return f28083a;
    }

    @Override // p081fa.r
    public p081fa.q a(String str) {
        return f28085c;
    }

    @Override // p081fa.r
    public p081fa.l b(String str) {
        return f28084b;
    }

    @Override // p081fa.r
    public p081fa.f c(String str) {
        return f28087e;
    }

    @Override // p081fa.r
    public p081fa.h d(String str) {
        return f28086d;
    }
}
