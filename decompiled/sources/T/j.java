package T;

import Tb.AbstractC0928g;
import Tb.AbstractC0932i;
import Tb.AbstractC0961x;
import Tb.InterfaceC0956u0;
import Tb.InterfaceC0957v;
import Tb.J;
import Tb.L;
import Wb.AbstractC1026f;
import Wb.C;
import Wb.InterfaceC1024d;
import Wb.InterfaceC1025e;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.G;
import p293vb.AbstractC2327e;
import p293vb.C2330h;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class j implements T.h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f7339l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T.w f7340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T.d f7341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J f7342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Wb.v f7343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC1024d f7344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC1024d f7345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final T.k f7346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f7347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Lazy f7348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Lazy f7349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final T.t f7350k;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final class b extends T.s {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f7351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f7352d;

        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f7353a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f7354b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f7356d;

            a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f7354b = obj;
                this.f7356d |= androidx.customview.widget.a.INVALID_ID;
                return b.this.b(this);
            }
        }

        /* JADX INFO: renamed from: T.j$b$b, reason: collision with other inner class name */
        static final class C0156b extends kotlin.coroutines.jvm.internal.l implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f7357a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f7358b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f7359c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f7360d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f7361e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f7362f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f7363g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ j f7364h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ b f7365i;

            /* JADX INFO: renamed from: T.j$b$b$a */
            public static final class a implements T.m {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p041cc.a f7366a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ G f7367b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ kotlin.jvm.internal.J f7368c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ j f7369d;

                /* JADX INFO: renamed from: T.j$b$b$a$a, reason: collision with other inner class name */
                static final class C0157a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f7370a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    Object f7371b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f7372c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f7373d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    Object f7374e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    /* synthetic */ Object f7375f;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    int f7377h;

                    C0157a(Ab.d dVar) {
                        super(dVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f7375f = obj;
                        this.f7377h |= androidx.customview.widget.a.INVALID_ID;
                        return a.this.a(null, this);
                    }
                }

                a(p041cc.a aVar, G g10, kotlin.jvm.internal.J j10, j jVar) {
                    this.f7366a = aVar;
                    this.f7367b = g10;
                    this.f7368c = j10;
                    this.f7369d = jVar;
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // T.m
                public Object a(Function2 function2, Ab.d dVar) throws Throwable {
                    C0157a c0157a;
                    p041cc.a aVar;
                    j jVar;
                    G g10;
                    kotlin.jvm.internal.J j10;
                    p041cc.a aVar2;
                    p041cc.a aVar3;
                    j jVar2;
                    Object obj;
                    kotlin.jvm.internal.J j11;
                    if (dVar instanceof C0157a) {
                        c0157a = (C0157a) dVar;
                        int i10 = c0157a.f7377h;
                        if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                            c0157a.f7377h = i10 - androidx.customview.widget.a.INVALID_ID;
                        } else {
                            c0157a = new C0157a(dVar);
                        }
                    } else {
                        c0157a = new C0157a(dVar);
                    }
                    Object obj2 = c0157a.f7375f;
                    Object objE = Bb.b.e();
                    int i11 = c0157a.f7377h;
                    try {
                        if (i11 == 0) {
                            p293vb.s.b(obj2);
                            aVar = this.f7366a;
                            G g11 = this.f7367b;
                            kotlin.jvm.internal.J j12 = this.f7368c;
                            jVar = this.f7369d;
                            c0157a.f7370a = function2;
                            c0157a.f7371b = aVar;
                            c0157a.f7372c = g11;
                            c0157a.f7373d = j12;
                            c0157a.f7374e = jVar;
                            c0157a.f7377h = 1;
                            if (aVar.a(null, c0157a) != objE) {
                                g10 = g11;
                                j10 = j12;
                            }
                            return objE;
                        }
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = c0157a.f7372c;
                                j11 = (kotlin.jvm.internal.J) c0157a.f7371b;
                                aVar2 = (p041cc.a) c0157a.f7370a;
                                try {
                                    p293vb.s.b(obj2);
                                    j11.f30994a = obj;
                                    j10 = j11;
                                    Object obj3 = j10.f30994a;
                                    aVar2.c(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    aVar2.c(null);
                                    throw th;
                                }
                            }
                            jVar2 = (j) c0157a.f7372c;
                            j10 = (kotlin.jvm.internal.J) c0157a.f7371b;
                            aVar3 = (p041cc.a) c0157a.f7370a;
                            try {
                                p293vb.s.b(obj2);
                                if (!kotlin.jvm.internal.q.b(obj2, j10.f30994a)) {
                                    c0157a.f7370a = aVar3;
                                    c0157a.f7371b = j10;
                                    c0157a.f7372c = obj2;
                                    c0157a.f7377h = 3;
                                    if (jVar2.z(obj2, false, c0157a) != objE) {
                                        obj = obj2;
                                        j11 = j10;
                                        aVar2 = aVar3;
                                        j11.f30994a = obj;
                                        j10 = j11;
                                    }
                                    return objE;
                                }
                                aVar2 = aVar3;
                                Object obj4 = j10.f30994a;
                                aVar2.c(null);
                                return obj4;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar2 = aVar3;
                                aVar2.c(null);
                                throw th;
                            }
                        }
                        j jVar3 = (j) c0157a.f7374e;
                        j10 = (kotlin.jvm.internal.J) c0157a.f7373d;
                        g10 = (G) c0157a.f7372c;
                        p041cc.a aVar4 = (p041cc.a) c0157a.f7371b;
                        Function2 function3 = (Function2) c0157a.f7370a;
                        p293vb.s.b(obj2);
                        jVar = jVar3;
                        function2 = function3;
                        aVar = aVar4;
                        if (g10.f30991a) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        Object obj5 = j10.f30994a;
                        c0157a.f7370a = aVar;
                        c0157a.f7371b = j10;
                        c0157a.f7372c = jVar;
                        c0157a.f7373d = null;
                        c0157a.f7374e = null;
                        c0157a.f7377h = 2;
                        Object objInvoke = function2.invoke(obj5, c0157a);
                        if (objInvoke != objE) {
                            aVar3 = aVar;
                            obj2 = objInvoke;
                            jVar2 = jVar;
                            if (!kotlin.jvm.internal.q.b(obj2, j10.f30994a)) {
                                c0157a.f7370a = aVar3;
                                c0157a.f7371b = j10;
                                c0157a.f7372c = obj2;
                                c0157a.f7377h = 3;
                                if (jVar2.z(obj2, false, c0157a) != objE) {
                                    obj = obj2;
                                    j11 = j10;
                                    aVar2 = aVar3;
                                    j11.f30994a = obj;
                                    j10 = j11;
                                }
                            } else {
                                aVar2 = aVar3;
                            }
                            Object obj6 = j10.f30994a;
                            aVar2.c(null);
                            return obj6;
                        }
                        return objE;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar;
                        aVar2.c(null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0156b(j jVar, b bVar, Ab.d dVar) {
                super(1, dVar);
                this.f7364h = jVar;
                this.f7365i = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Ab.d dVar) {
                return new C0156b(this.f7364h, this.f7365i, dVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Ab.d dVar) {
                return ((C0156b) create(dVar)).invokeSuspend(H.f36859a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
            /* JADX WARN: Code duplicated, block: B:39:0x010d  */
            /* JADX WARN: Code duplicated, block: B:48:0x010c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00a9->B:50:?, LOOP_END, SYNTHETIC] */
            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) throws T.c {
                p041cc.a aVarB;
                G g10;
                kotlin.jvm.internal.J j10;
                kotlin.jvm.internal.J j11;
                G g11;
                p041cc.a aVar;
                Iterator it;
                p041cc.a aVar2;
                G g12;
                kotlin.jvm.internal.J j12;
                a aVar3;
                kotlin.jvm.internal.J j13;
                Function2 function2;
                Object obj2;
                int iHashCode;
                int i10;
                Object objE = Bb.b.e();
                int i11 = this.f7363g;
                if (i11 == 0) {
                    p293vb.s.b(obj);
                    aVarB = p041cc.c.b(false, 1, null);
                    g10 = new G();
                    j10 = new kotlin.jvm.internal.J();
                    j jVar = this.f7364h;
                    this.f7357a = aVarB;
                    this.f7358b = g10;
                    this.f7359c = j10;
                    this.f7360d = j10;
                    this.f7363g = 1;
                    obj = jVar.w(true, this);
                    if (obj != objE) {
                        j11 = j10;
                    }
                    return objE;
                }
                if (i11 == 1) {
                    j10 = (kotlin.jvm.internal.J) this.f7360d;
                    j11 = (kotlin.jvm.internal.J) this.f7359c;
                    g10 = (G) this.f7358b;
                    aVarB = (p041cc.a) this.f7357a;
                    p293vb.s.b(obj);
                } else {
                    if (i11 == 2) {
                        it = (Iterator) this.f7361e;
                        aVar3 = (a) this.f7360d;
                        j12 = (kotlin.jvm.internal.J) this.f7359c;
                        g12 = (G) this.f7358b;
                        aVar2 = (p041cc.a) this.f7357a;
                        p293vb.s.b(obj);
                        while (it.hasNext()) {
                            function2 = (Function2) it.next();
                            this.f7357a = aVar2;
                            this.f7358b = g12;
                            this.f7359c = j12;
                            this.f7360d = aVar3;
                            this.f7361e = it;
                            this.f7363g = 2;
                            if (function2.invoke(aVar3, this) == objE) {
                                return objE;
                            }
                        }
                        j11 = j12;
                        g11 = g12;
                        aVar = aVar2;
                        this.f7365i.f7351c = null;
                        this.f7357a = g11;
                        this.f7358b = j11;
                        this.f7359c = aVar;
                        this.f7360d = null;
                        this.f7361e = null;
                        this.f7363g = 3;
                        if (aVar.a(null, this) != objE) {
                            j13 = j11;
                            g11.f30991a = true;
                            H h10 = H.f36859a;
                            aVar.c(null);
                            obj2 = j13.f30994a;
                            if (obj2 != null) {
                            }
                            T.n nVarQ = this.f7364h.q();
                            this.f7357a = obj2;
                            this.f7358b = null;
                            this.f7359c = null;
                            this.f7362f = iHashCode;
                            this.f7363g = 4;
                            obj = nVarQ.d(this);
                            if (obj != objE) {
                                i10 = iHashCode;
                            }
                        }
                        return objE;
                    }
                    if (i11 == 3) {
                        aVar = (p041cc.a) this.f7359c;
                        j13 = (kotlin.jvm.internal.J) this.f7358b;
                        g11 = (G) this.f7357a;
                        p293vb.s.b(obj);
                        try {
                            g11.f30991a = true;
                            H h11 = H.f36859a;
                            aVar.c(null);
                            obj2 = j13.f30994a;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            T.n nVarQ2 = this.f7364h.q();
                            this.f7357a = obj2;
                            this.f7358b = null;
                            this.f7359c = null;
                            this.f7362f = iHashCode;
                            this.f7363g = 4;
                            obj = nVarQ2.d(this);
                            if (obj != objE) {
                                i10 = iHashCode;
                            }
                            return objE;
                        } catch (Throwable th) {
                            aVar.c(null);
                            throw th;
                        }
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f7362f;
                    obj2 = this.f7357a;
                    p293vb.s.b(obj);
                }
                return new T.e(obj2, i10, ((Number) obj).intValue());
                j10.f30994a = ((T.e) obj).c();
                a aVar4 = new a(aVarB, g10, j11, this.f7364h);
                List list = this.f7365i.f7351c;
                if (list != null) {
                    it = list.iterator();
                    aVar2 = aVarB;
                    g12 = g10;
                    j12 = j11;
                    aVar3 = aVar4;
                    while (it.hasNext()) {
                        function2 = (Function2) it.next();
                        this.f7357a = aVar2;
                        this.f7358b = g12;
                        this.f7359c = j12;
                        this.f7360d = aVar3;
                        this.f7361e = it;
                        this.f7363g = 2;
                        if (function2.invoke(aVar3, this) == objE) {
                            return objE;
                        }
                    }
                    j11 = j12;
                    g11 = g12;
                    aVar = aVar2;
                } else {
                    g11 = g10;
                    aVar = aVarB;
                }
                this.f7365i.f7351c = null;
                this.f7357a = g11;
                this.f7358b = j11;
                this.f7359c = aVar;
                this.f7360d = null;
                this.f7361e = null;
                this.f7363g = 3;
                if (aVar.a(null, this) != objE) {
                    j13 = j11;
                    g11.f30991a = true;
                    H h12 = H.f36859a;
                    aVar.c(null);
                    obj2 = j13.f30994a;
                    if (obj2 != null) {
                    }
                    T.n nVarQ3 = this.f7364h.q();
                    this.f7357a = obj2;
                    this.f7358b = null;
                    this.f7359c = null;
                    this.f7362f = iHashCode;
                    this.f7363g = 4;
                    obj = nVarQ3.d(this);
                    if (obj != objE) {
                        i10 = iHashCode;
                        return new T.e(obj2, i10, ((Number) obj).intValue());
                    }
                }
                return objE;
            }
        }

        public b(j jVar, List initTasksList) {
            kotlin.jvm.internal.q.g(initTasksList, "initTasksList");
            this.f7352d = jVar;
            this.f7351c = AbstractC2399p.F0(initTasksList);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x007c  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // T.s
        protected Object b(Ab.d dVar) throws T.c {
            a aVar;
            b bVar;
            T.e eVar;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i10 = aVar.f7356d;
                if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    aVar.f7356d = i10 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    aVar = new a(dVar);
                }
            } else {
                aVar = new a(dVar);
            }
            Object objW = aVar.f7354b;
            Object objE = Bb.b.e();
            int i11 = aVar.f7356d;
            if (i11 == 0) {
                p293vb.s.b(objW);
                List list = this.f7351c;
                if (list != null) {
                    kotlin.jvm.internal.q.d(list);
                    if (list.isEmpty()) {
                        j jVar = this.f7352d;
                        aVar.f7353a = this;
                        aVar.f7356d = 1;
                        objW = jVar.w(false, aVar);
                        if (objW != objE) {
                            bVar = this;
                            eVar = (T.e) objW;
                        }
                    } else {
                        T.n nVarQ = this.f7352d.q();
                        C0156b c0156b = new C0156b(this.f7352d, this, null);
                        aVar.f7353a = this;
                        aVar.f7356d = 2;
                        objW = nVarQ.e(c0156b, aVar);
                        if (objW != objE) {
                            bVar = this;
                            eVar = (T.e) objW;
                        }
                    }
                } else {
                    j jVar2 = this.f7352d;
                    aVar.f7353a = this;
                    aVar.f7356d = 1;
                    objW = jVar2.w(false, aVar);
                    if (objW != objE) {
                        bVar = this;
                        eVar = (T.e) objW;
                    }
                }
                return objE;
            }
            if (i11 == 1) {
                bVar = (b) aVar.f7353a;
                p293vb.s.b(objW);
                eVar = (T.e) objW;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (b) aVar.f7353a;
                p293vb.s.b(objW);
                eVar = (T.e) objW;
            }
            bVar.f7352d.f7346g.c(eVar);
            return H.f36859a;
        }
    }

    static final class c extends kotlin.jvm.internal.r implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T.n invoke() {
            return j.this.r().d();
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7380b;

        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7382a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC0956u0 f7383b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(InterfaceC0956u0 interfaceC0956u0, Ab.d dVar) {
                super(2, dVar);
                this.f7383b = interfaceC0956u0;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
                return ((a) create(interfaceC1025e, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                return new a(this.f7383b, dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Bb.b.e();
                if (this.f7382a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                this.f7383b.start();
                return H.f36859a;
            }
        }

        static final class b extends kotlin.coroutines.jvm.internal.l implements Jb.n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7384a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC0956u0 f7385b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(InterfaceC0956u0 interfaceC0956u0, Ab.d dVar) {
                super(3, dVar);
                this.f7385b = interfaceC0956u0;
            }

            @Override // Jb.n
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1025e interfaceC1025e, Throwable th, Ab.d dVar) {
                return new b(this.f7385b, dVar).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Bb.b.e();
                if (this.f7384a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                InterfaceC0956u0.a.a(this.f7385b, null, 1, null);
                return H.f36859a;
            }
        }

        static final class c implements InterfaceC1025e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Vb.r f7386a;

            c(Vb.r rVar) {
                this.f7386a = rVar;
            }

            @Override // Wb.InterfaceC1025e
            public final Object m(Object obj, Ab.d dVar) {
                Object objG = this.f7386a.g(obj, dVar);
                return objG == Bb.b.e() ? objG : H.f36859a;
            }
        }

        /* JADX INFO: renamed from: T.j$d$d, reason: collision with other inner class name */
        static final class C0158d extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7387a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f7388b;

            /* JADX INFO: renamed from: T.j$d$d$a */
            static final class a implements InterfaceC1025e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f7389a = new a();

                a() {
                }

                @Override // Wb.InterfaceC1025e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object m(H h10, Ab.d dVar) {
                    return H.f36859a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0158d(j jVar, Ab.d dVar) {
                super(2, dVar);
                this.f7388b = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                return new C0158d(this.f7388b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(J j10, Ab.d dVar) {
                return ((C0158d) create(j10, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Bb.b.e();
                int i10 = this.f7387a;
                if (i10 == 0) {
                    p293vb.s.b(obj);
                    Wb.v vVar = this.f7388b.f7343d;
                    a aVar = a.f7389a;
                    this.f7387a = 1;
                    if (vVar.a(aVar, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p293vb.s.b(obj);
                }
                throw new C2330h();
            }
        }

        d(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Vb.r rVar, Ab.d dVar) {
            return ((d) create(rVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            d dVar2 = j.this.new d(dVar);
            dVar2.f7380b = obj;
            return dVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f7379a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                Vb.r rVar = (Vb.r) this.f7380b;
                InterfaceC0956u0 interfaceC0956u0D = AbstractC0932i.d(rVar, null, L.LAZY, new C0158d(j.this, null), 1, null);
                InterfaceC1024d interfaceC1024dR = AbstractC1026f.r(AbstractC1026f.s(j.this.f7344e, new a(interfaceC0956u0D, null)), new b(interfaceC0956u0D, null));
                c cVar = new c(rVar);
                this.f7379a = 1;
                if (interfaceC1024dR.a(cVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f7391b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Function1 function1, Ab.d dVar) {
            super(1, dVar);
            this.f7391b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new e(this.f7391b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((e) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f7390a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                return obj;
            }
            p293vb.s.b(obj);
            Function1 function1 = this.f7391b;
            this.f7390a = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == objE ? objE : objInvoke;
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f7394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f7395d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7397f;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7395d = obj;
            this.f7397f |= androidx.customview.widget.a.INVALID_ID;
            return j.this.s(null, this);
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f7400c;

        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7402a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f7403b;

            a(Ab.d dVar) {
                super(2, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T.v vVar, Ab.d dVar) {
                return ((a) create(vVar, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                a aVar = new a(dVar);
                aVar.f7403b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Bb.b.e();
                if (this.f7402a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(!(((T.v) this.f7403b) instanceof T.l));
            }
        }

        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7404a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f7405b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ T.v f7406c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(T.v vVar, Ab.d dVar) {
                super(2, dVar);
                this.f7406c = vVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T.v vVar, Ab.d dVar) {
                return ((b) create(vVar, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                b bVar = new b(this.f7406c, dVar);
                bVar.f7405b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Bb.b.e();
                if (this.f7404a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                T.v vVar = (T.v) this.f7405b;
                return kotlin.coroutines.jvm.internal.b.a((vVar instanceof T.e) && vVar.a() <= this.f7406c.a());
            }
        }

        public static final class c implements InterfaceC1024d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC1024d f7407a;

            public static final class a implements InterfaceC1025e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ InterfaceC1025e f7408a;

                /* JADX INFO: renamed from: T.j$g$c$a$a, reason: collision with other inner class name */
                public static final class C0159a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f7409a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f7410b;

                    public C0159a(Ab.d dVar) {
                        super(dVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f7409a = obj;
                        this.f7410b |= androidx.customview.widget.a.INVALID_ID;
                        return a.this.m(null, this);
                    }
                }

                public a(InterfaceC1025e interfaceC1025e) {
                    this.f7408a = interfaceC1025e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Wb.InterfaceC1025e
                public final Object m(Object obj, Ab.d dVar) throws Throwable {
                    C0159a c0159a;
                    if (dVar instanceof C0159a) {
                        c0159a = (C0159a) dVar;
                        int i10 = c0159a.f7410b;
                        if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                            c0159a.f7410b = i10 - androidx.customview.widget.a.INVALID_ID;
                        } else {
                            c0159a = new C0159a(dVar);
                        }
                    } else {
                        c0159a = new C0159a(dVar);
                    }
                    Object obj2 = c0159a.f7409a;
                    Object objE = Bb.b.e();
                    int i11 = c0159a.f7410b;
                    if (i11 == 0) {
                        p293vb.s.b(obj2);
                        InterfaceC1025e interfaceC1025e = this.f7408a;
                        T.v vVar = (T.v) obj;
                        if (vVar instanceof T.q) {
                            throw ((T.q) vVar).b();
                        }
                        if (!(vVar instanceof T.e)) {
                            if (vVar instanceof T.l ? true : vVar instanceof z) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new p293vb.o();
                        }
                        Object objC = ((T.e) vVar).c();
                        c0159a.f7410b = 1;
                        if (interfaceC1025e.m(objC, c0159a) == objE) {
                            return objE;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p293vb.s.b(obj2);
                    }
                    return H.f36859a;
                }
            }

            public c(InterfaceC1024d interfaceC1024d) {
                this.f7407a = interfaceC1024d;
            }

            @Override // Wb.InterfaceC1024d
            public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
                Object objA = this.f7407a.a(new a(interfaceC1025e), dVar);
                return objA == Bb.b.e() ? objA : H.f36859a;
            }
        }

        g(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            return ((g) create(interfaceC1025e, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            g gVar = j.this.new g(dVar);
            gVar.f7400c = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
        
            if (Wb.AbstractC1026f.k(r1, r3, r7) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r7.f7399b
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L32
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                p293vb.s.b(r8)
                goto La7
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1e:
                java.lang.Object r1 = r7.f7398a
                T.v r1 = (T.v) r1
                java.lang.Object r3 = r7.f7400c
                Wb.e r3 = (Wb.InterfaceC1025e) r3
                p293vb.s.b(r8)
                goto L66
            L2a:
                java.lang.Object r1 = r7.f7400c
                Wb.e r1 = (Wb.InterfaceC1025e) r1
                p293vb.s.b(r8)
                goto L4a
            L32:
                p293vb.s.b(r8)
                java.lang.Object r8 = r7.f7400c
                Wb.e r8 = (Wb.InterfaceC1025e) r8
                T.j r1 = T.j.this
                r7.f7400c = r8
                r7.f7399b = r4
                r4 = 0
                java.lang.Object r1 = T.j.o(r1, r4, r7)
                if (r1 != r0) goto L47
                goto La6
            L47:
                r6 = r1
                r1 = r8
                r8 = r6
            L4a:
                T.v r8 = (T.v) r8
                boolean r4 = r8 instanceof T.e
                if (r4 == 0) goto L69
                r4 = r8
                T.e r4 = (T.e) r4
                java.lang.Object r4 = r4.c()
                r7.f7400c = r1
                r7.f7398a = r8
                r7.f7399b = r3
                java.lang.Object r3 = r1.m(r4, r7)
                if (r3 != r0) goto L64
                goto La6
            L64:
                r3 = r1
                r1 = r8
            L66:
                r8 = r1
                r1 = r3
                goto L78
            L69:
                boolean r3 = r8 instanceof T.z
                if (r3 != 0) goto Lb1
                boolean r3 = r8 instanceof T.q
                if (r3 != 0) goto Laa
                boolean r3 = r8 instanceof T.l
                if (r3 == 0) goto L78
                vb.H r8 = p293vb.H.f36859a
                return r8
            L78:
                T.j r3 = T.j.this
                T.k r3 = T.j.c(r3)
                Wb.d r3 = r3.b()
                T.j$g$a r4 = new T.j$g$a
                r5 = 0
                r4.<init>(r5)
                Wb.d r3 = Wb.AbstractC1026f.u(r3, r4)
                T.j$g$b r4 = new T.j$g$b
                r4.<init>(r8, r5)
                Wb.d r8 = Wb.AbstractC1026f.i(r3, r4)
                T.j$g$c r3 = new T.j$g$c
                r3.<init>(r8)
                r7.f7400c = r5
                r7.f7398a = r5
                r7.f7399b = r2
                java.lang.Object r8 = Wb.AbstractC1026f.k(r1, r3, r7)
                if (r8 != r0) goto La7
            La6:
                return r0
            La7:
                vb.H r8 = p293vb.H.f36859a
                return r8
            Laa:
                T.q r8 = (T.q) r8
                java.lang.Throwable r8 = r8.b()
                throw r8
            Lb1:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
                r8.<init>(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: T.j.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f7414c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7416e;

        h(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7414c = obj;
            this.f7416e |= androidx.customview.widget.a.INVALID_ID;
            return j.this.t(this);
        }
    }

    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f7419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f7420d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7422f;

        i(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7420d = obj;
            this.f7422f |= androidx.customview.widget.a.INVALID_ID;
            return j.this.u(false, this);
        }
    }

    /* JADX INFO: renamed from: T.j$j, reason: collision with other inner class name */
    static final class C0160j extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7424b;

        C0160j(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return j.this.new C0160j(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((C0160j) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            T.v qVar;
            Object objE = Bb.b.e();
            int i10 = this.f7424b;
            try {
                if (i10 == 0) {
                    p293vb.s.b(obj);
                    j jVar = j.this;
                    this.f7424b = 1;
                    obj = jVar.w(true, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f7423a;
                        p293vb.s.b(obj);
                        qVar = new T.q(th, ((Number) obj).intValue());
                        return p293vb.w.a(qVar, kotlin.coroutines.jvm.internal.b.a(true));
                    }
                    p293vb.s.b(obj);
                }
                qVar = (T.v) obj;
            } catch (Throwable th2) {
                T.n nVarQ = j.this.q();
                this.f7423a = th2;
                this.f7424b = 2;
                Object objD = nVarQ.d(this);
                if (objD != objE) {
                    th = th2;
                    obj = objD;
                }
                return objE;
            }
            return p293vb.w.a(qVar, kotlin.coroutines.jvm.internal.b.a(true));
        }
    }

    static final class k extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ boolean f7428c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f7430e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(int i10, Ab.d dVar) {
            super(2, dVar);
            this.f7430e = i10;
        }

        public final Object a(boolean z10, Ab.d dVar) {
            return ((k) create(Boolean.valueOf(z10), dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            k kVar = j.this.new k(this.f7430e, dVar);
            kVar.f7428c = ((Boolean) obj).booleanValue();
            return kVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Ab.d) obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r4v0 */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            int iIntValue;
            ?? r10;
            ?? r11;
            T.v vVar;
            ?? r12;
            Object objE = Bb.b.e();
            ?? r13 = this.f7427b;
            try {
                if (r13 == 0) {
                    p293vb.s.b(obj);
                    boolean z10 = this.f7428c;
                    j jVar = j.this;
                    this.f7428c = z10;
                    this.f7427b = 1;
                    obj = jVar.w(z10, this);
                    r13 = z10;
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (r13 != 1) {
                        if (r13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z11 = this.f7428c;
                        th = (Throwable) this.f7426a;
                        p293vb.s.b(obj);
                        r11 = z11;
                        iIntValue = ((Number) obj).intValue();
                        r10 = r11;
                        T.q qVar = new T.q(th, iIntValue);
                        r12 = r10;
                        vVar = qVar;
                        return p293vb.w.a(vVar, kotlin.coroutines.jvm.internal.b.a(r12));
                    }
                    boolean z12 = this.f7428c;
                    p293vb.s.b(obj);
                    r13 = z12;
                }
                vVar = (T.v) obj;
                r12 = r13;
            } catch (Throwable th2) {
                if (r13 != 0) {
                    T.n nVarQ = j.this.q();
                    this.f7426a = th2;
                    this.f7428c = r13;
                    this.f7427b = 2;
                    Object objD = nVarQ.d(this);
                    if (objD != objE) {
                        r11 = r13;
                        th = th2;
                        obj = objD;
                    }
                    return objE;
                }
                ?? r14 = r13;
                th = th2;
                iIntValue = this.f7430e;
                r10 = r14 == true ? 1 : 0;
            }
            return p293vb.w.a(vVar, kotlin.coroutines.jvm.internal.b.a(r12));
        }
    }

    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f7433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f7434d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f7435e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7436f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f7437g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f7439i;

        l(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7437g = obj;
            this.f7439i |= androidx.customview.widget.a.INVALID_ID;
            return j.this.w(false, this);
        }
    }

    static final class m extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ boolean f7442c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f7444e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(int i10, Ab.d dVar) {
            super(2, dVar);
            this.f7444e = i10;
        }

        public final Object a(boolean z10, Ab.d dVar) {
            return ((m) create(Boolean.valueOf(z10), dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            m mVar = j.this.new m(this.f7444e, dVar);
            mVar.f7442c = ((Boolean) obj).booleanValue();
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Ab.d) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x005e  */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            Object obj2;
            int iIntValue;
            int iHashCode;
            Object objE = Bb.b.e();
            int i10 = this.f7441b;
            if (i10 == 0) {
                p293vb.s.b(obj);
                z10 = this.f7442c;
                j jVar = j.this;
                this.f7442c = z10;
                this.f7441b = 1;
                obj = jVar.v(this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                z10 = this.f7442c;
                p293vb.s.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f7440a;
                p293vb.s.b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new T.e(obj2, iHashCode, iIntValue);
            if (z10) {
                T.n nVarQ = j.this.q();
                this.f7440a = obj;
                this.f7441b = 2;
                Object objD = nVarQ.d(this);
                if (objD != objE) {
                    obj2 = obj;
                    obj = objD;
                    iIntValue = ((Number) obj).intValue();
                }
                return objE;
            }
            obj2 = obj;
            iIntValue = this.f7444e;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new T.e(obj2, iHashCode, iIntValue);
        }
    }

    static final class n extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f7447c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f7448d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.H f7449e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(kotlin.jvm.internal.J j10, j jVar, kotlin.jvm.internal.H h10, Ab.d dVar) {
            super(1, dVar);
            this.f7447c = j10;
            this.f7448d = jVar;
            this.f7449e = h10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new n(this.f7447c, this.f7448d, this.f7449e, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((n) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            kotlin.jvm.internal.H h10;
            kotlin.jvm.internal.J j10;
            kotlin.jvm.internal.H h11;
            Object objE = Bb.b.e();
            int i10 = this.f7446b;
            try {
                if (i10 == 0) {
                    p293vb.s.b(obj);
                    j10 = this.f7447c;
                    j jVar = this.f7448d;
                    this.f7445a = j10;
                    this.f7446b = 1;
                    obj = jVar.v(this);
                    if (obj == objE) {
                    }
                    return objE;
                }
                if (i10 == 1) {
                    j10 = (kotlin.jvm.internal.J) this.f7445a;
                    p293vb.s.b(obj);
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        h10 = (kotlin.jvm.internal.H) this.f7445a;
                        p293vb.s.b(obj);
                        h10.f30992a = ((Number) obj).intValue();
                        return H.f36859a;
                    }
                    h11 = (kotlin.jvm.internal.H) this.f7445a;
                    p293vb.s.b(obj);
                }
                h11.f30992a = ((Number) obj).intValue();
                return H.f36859a;
                j10.f30994a = obj;
                h11 = this.f7449e;
                T.n nVarQ = this.f7448d.q();
                this.f7445a = h11;
                this.f7446b = 2;
                obj = nVarQ.d(this);
                if (obj == objE) {
                    return objE;
                }
                h11.f30992a = ((Number) obj).intValue();
            } catch (T.c unused) {
                kotlin.jvm.internal.H h12 = this.f7449e;
                j jVar2 = this.f7448d;
                Object obj2 = this.f7447c.f30994a;
                this.f7445a = h12;
                this.f7446b = 3;
                Object objZ = jVar2.z(obj2, true, this);
                if (objZ != objE) {
                    h10 = h12;
                    obj = objZ;
                }
                return objE;
            }
            return H.f36859a;
        }
    }

    static final class o extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7450a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f7452c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(boolean z10, Ab.d dVar) {
            super(2, dVar);
            this.f7452c = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return j.this.new o(this.f7452c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((o) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        
            if (r5 == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r4.f7450a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r5)
                goto L54
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                p293vb.s.b(r5)     // Catch: java.lang.Throwable -> L1e
                goto L47
            L1e:
                r5 = move-exception
                goto L57
            L20:
                p293vb.s.b(r5)
                T.j r5 = T.j.this
                T.k r5 = T.j.c(r5)
                T.v r5 = r5.a()
                boolean r5 = r5 instanceof T.l
                if (r5 == 0) goto L3c
                T.j r5 = T.j.this
                T.k r5 = T.j.c(r5)
                T.v r5 = r5.a()
                return r5
            L3c:
                T.j r5 = T.j.this     // Catch: java.lang.Throwable -> L1e
                r4.f7450a = r3     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r5 = T.j.k(r5, r4)     // Catch: java.lang.Throwable -> L1e
                if (r5 != r0) goto L47
                goto L53
            L47:
                T.j r5 = T.j.this
                boolean r1 = r4.f7452c
                r4.f7450a = r2
                java.lang.Object r5 = T.j.l(r5, r1, r4)
                if (r5 != r0) goto L54
            L53:
                return r0
            L54:
                T.v r5 = (T.v) r5
                return r5
            L57:
                T.q r0 = new T.q
                r1 = -1
                r0.<init>(r5, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: T.j.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class p extends kotlin.jvm.internal.r implements Function0 {
        p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T.x invoke() {
            return j.this.f7340a.a();
        }
    }

    static final class q extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7455b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ab.g f7457d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2 f7458e;

        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7459a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f7460b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ T.e f7461c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function2 function2, T.e eVar, Ab.d dVar) {
                super(2, dVar);
                this.f7460b = function2;
                this.f7461c = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                return new a(this.f7460b, this.f7461c, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(J j10, Ab.d dVar) {
                return ((a) create(j10, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Bb.b.e();
                int i10 = this.f7459a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p293vb.s.b(obj);
                    return obj;
                }
                p293vb.s.b(obj);
                Function2 function2 = this.f7460b;
                Object objC = this.f7461c.c();
                this.f7459a = 1;
                Object objInvoke = function2.invoke(objC, this);
                return objInvoke == objE ? objE : objInvoke;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(Ab.g gVar, Function2 function2, Ab.d dVar) {
            super(1, dVar);
            this.f7457d = gVar;
            this.f7458e = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return j.this.new q(this.f7457d, this.f7458e, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((q) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws T.c {
            T.e eVar;
            j jVar;
            Object objE = Bb.b.e();
            int i10 = this.f7455b;
            if (i10 == 0) {
                p293vb.s.b(obj);
                j jVar2 = j.this;
                this.f7455b = 1;
                obj = jVar2.w(true, this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                p293vb.s.b(obj);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.f7454a;
                    p293vb.s.b(obj);
                    return obj2;
                }
                eVar = (T.e) this.f7454a;
                p293vb.s.b(obj);
            }
            eVar.b();
            if (!kotlin.jvm.internal.q.b(eVar.c(), obj)) {
                jVar = j.this;
                this.f7454a = obj;
                this.f7455b = 3;
                if (jVar.z(obj, true, this) == objE) {
                    return objE;
                }
            }
            return obj;
            eVar = (T.e) obj;
            Ab.g gVar = this.f7457d;
            a aVar = new a(this.f7458e, eVar, null);
            this.f7454a = eVar;
            this.f7455b = 2;
            obj = AbstractC0928g.g(gVar, aVar, this);
            if (obj != objE) {
                eVar.b();
                if (!kotlin.jvm.internal.q.b(eVar.c(), obj)) {
                    jVar = j.this;
                    this.f7454a = obj;
                    this.f7455b = 3;
                    if (jVar.z(obj, true, this) == objE) {
                    }
                }
                return obj;
            }
            return objE;
        }
    }

    static final class r extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7462a;

        static final class a implements InterfaceC1025e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f7464a;

            a(j jVar) {
                this.f7464a = jVar;
            }

            @Override // Wb.InterfaceC1025e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object m(H h10, Ab.d dVar) {
                if (this.f7464a.f7346g.a() instanceof T.l) {
                    return H.f36859a;
                }
                Object objU = this.f7464a.u(true, dVar);
                return objU == Bb.b.e() ? objU : H.f36859a;
            }
        }

        r(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            return ((r) create(interfaceC1025e, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return j.this.new r(dVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.a(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r4.f7462a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r5)
                goto L4e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                p293vb.s.b(r5)
                goto L30
            L1e:
                p293vb.s.b(r5)
                T.j r5 = T.j.this
                T.j$b r5 = T.j.e(r5)
                r4.f7462a = r3
                java.lang.Object r5 = r5.a(r4)
                if (r5 != r0) goto L30
                goto L4d
            L30:
                T.j r5 = T.j.this
                T.n r5 = T.j.b(r5)
                Wb.d r5 = r5.c()
                Wb.d r5 = Wb.AbstractC1026f.g(r5)
                T.j$r$a r1 = new T.j$r$a
                T.j r3 = T.j.this
                r1.<init>(r3)
                r4.f7462a = r2
                java.lang.Object r5 = r5.a(r1, r4)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                vb.H r5 = p293vb.H.f36859a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: T.j.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class s extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7466b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2 f7468d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(Function2 function2, Ab.d dVar) {
            super(2, dVar);
            this.f7468d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            s sVar = j.this.new s(this.f7468d, dVar);
            sVar.f7466b = obj;
            return sVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((s) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objE = Bb.b.e();
            int i10 = this.f7465a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                return obj;
            }
            p293vb.s.b(obj);
            J j10 = (J) this.f7466b;
            InterfaceC0957v interfaceC0957vB = AbstractC0961x.b(null, 1, null);
            j.this.f7350k.e(new T.p.a(this.f7468d, interfaceC0957vB, j.this.f7346g.a(), j10.X()));
            this.f7465a = 1;
            Object objV = interfaceC0957vB.v(this);
            return objV == objE ? objE : objV;
        }
    }

    static final class t extends kotlin.jvm.internal.r implements Function1 {
        t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return H.f36859a;
        }

        public final void invoke(Throwable th) {
            if (th != null) {
                j.this.f7346g.c(new T.l(th));
            }
            if (j.this.f7348i.i()) {
                j.this.r().close();
            }
        }
    }

    static final class u extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f7470a = new u();

        u() {
            super(2);
        }

        public final void a(T.p.a msg, Throwable th) {
            kotlin.jvm.internal.q.g(msg, "msg");
            InterfaceC0957v interfaceC0957vA = msg.a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            interfaceC0957vA.a0(th);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((T.p.a) obj, (Throwable) obj2);
            return H.f36859a;
        }
    }

    static final class v extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f7472b;

        v(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(T.p.a aVar, Ab.d dVar) {
            return ((v) create(aVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            v vVar = j.this.new v(dVar);
            vVar.f7472b = obj;
            return vVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f7471a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                T.p.a aVar = (T.p.a) this.f7472b;
                j jVar = j.this;
                this.f7471a = 1;
                if (jVar.s(aVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class w extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f7475b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7477d;

        w(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7475b = obj;
            this.f7477d |= androidx.customview.widget.a.INVALID_ID;
            return j.this.z(null, false, this);
        }
    }

    static final class x extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f7480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.H f7481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j f7482e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f7483f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f7484g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(kotlin.jvm.internal.H h10, j jVar, Object obj, boolean z10, Ab.d dVar) {
            super(2, dVar);
            this.f7481d = h10;
            this.f7482e = jVar;
            this.f7483f = obj;
            this.f7484g = z10;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(B b10, Ab.d dVar) {
            return ((x) create(b10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            x xVar = new x(this.f7481d, this.f7482e, this.f7483f, this.f7484g, dVar);
            xVar.f7480c = obj;
            return xVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.e(r7, r6) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r6.f7479b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.f7478a
                kotlin.jvm.internal.H r1 = (kotlin.jvm.internal.H) r1
                java.lang.Object r3 = r6.f7480c
                T.B r3 = (T.B) r3
                p293vb.s.b(r7)
                goto L45
            L26:
                p293vb.s.b(r7)
                java.lang.Object r7 = r6.f7480c
                T.B r7 = (T.B) r7
                kotlin.jvm.internal.H r1 = r6.f7481d
                T.j r4 = r6.f7482e
                T.n r4 = T.j.b(r4)
                r6.f7480c = r7
                r6.f7478a = r1
                r6.f7479b = r3
                java.lang.Object r3 = r4.a(r6)
                if (r3 != r0) goto L42
                goto L5c
            L42:
                r5 = r3
                r3 = r7
                r7 = r5
            L45:
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                r1.f30992a = r7
                java.lang.Object r7 = r6.f7483f
                r1 = 0
                r6.f7480c = r1
                r6.f7478a = r1
                r6.f7479b = r2
                java.lang.Object r7 = r3.e(r7, r6)
                if (r7 != r0) goto L5d
            L5c:
                return r0
            L5d:
                boolean r7 = r6.f7484g
                if (r7 == 0) goto L7d
                T.j r7 = r6.f7482e
                T.k r7 = T.j.c(r7)
                T.e r0 = new T.e
                java.lang.Object r1 = r6.f7483f
                if (r1 == 0) goto L72
                int r2 = r1.hashCode()
                goto L73
            L72:
                r2 = 0
            L73:
                kotlin.jvm.internal.H r3 = r6.f7481d
                int r3 = r3.f30992a
                r0.<init>(r1, r2, r3)
                r7.c(r0)
            L7d:
                vb.H r7 = p293vb.H.f36859a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: T.j.x.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public j(T.w storage, List initTasksList, T.d corruptionHandler, J scope) {
        kotlin.jvm.internal.q.g(storage, "storage");
        kotlin.jvm.internal.q.g(initTasksList, "initTasksList");
        kotlin.jvm.internal.q.g(corruptionHandler, "corruptionHandler");
        kotlin.jvm.internal.q.g(scope, "scope");
        this.f7340a = storage;
        this.f7341b = corruptionHandler;
        this.f7342c = scope;
        InterfaceC1024d interfaceC1024dO = AbstractC1026f.o(new r(null));
        Wb.B.a aVar = Wb.B.f9088a;
        Sb.a.C0152a c0152a = Sb.a.f7295b;
        this.f7343d = AbstractC1026f.t(interfaceC1024dO, scope, C.a(aVar, c0152a.b(), c0152a.b()), 0);
        this.f7344e = AbstractC1026f.o(new g(null));
        this.f7345f = AbstractC1026f.d(new d(null));
        this.f7346g = new T.k();
        this.f7347h = new b(this, initTasksList);
        this.f7348i = p293vb.k.a(new p());
        this.f7349j = p293vb.k.a(new c());
        this.f7350k = new T.t(scope, new t(), u.f7470a, new v(null));
    }

    private final Object p(boolean z10, Function1 function1, Ab.d dVar) {
        return z10 ? function1.invoke(dVar) : q().e(new e(function1, null), dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T.n q() {
        return (T.n) this.f7349j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
    
        if (r9 == r1) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [T.p$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [T.p$a] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3, types: [Tb.v] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(T.p.a r9, Ab.d r10) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T.j.s(T.p$a, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r4.c(r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(Ab.d r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof T.j.h
            if (r0 == 0) goto L13
            r0 = r6
            T.j$h r0 = (T.j.h) r0
            int r1 = r0.f7416e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7416e = r1
            goto L18
        L13:
            T.j$h r0 = new T.j$h
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f7414c
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f7416e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            int r1 = r0.f7413b
            java.lang.Object r0 = r0.f7412a
            T.j r0 = (T.j) r0
            p293vb.s.b(r6)     // Catch: java.lang.Throwable -> L32
            goto L6c
        L32:
            r6 = move-exception
            goto L73
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3c:
            java.lang.Object r2 = r0.f7412a
            T.j r2 = (T.j) r2
            p293vb.s.b(r6)
            goto L57
        L44:
            p293vb.s.b(r6)
            T.n r6 = r5.q()
            r0.f7412a = r5
            r0.f7416e = r4
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L56
            goto L6b
        L56:
            r2 = r5
        L57:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            T.j$b r4 = r2.f7347h     // Catch: java.lang.Throwable -> L6f
            r0.f7412a = r2     // Catch: java.lang.Throwable -> L6f
            r0.f7413b = r6     // Catch: java.lang.Throwable -> L6f
            r0.f7416e = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r6 = r4.c(r0)     // Catch: java.lang.Throwable -> L6f
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            vb.H r6 = p293vb.H.f36859a
            return r6
        L6f:
            r0 = move-exception
            r1 = r6
            r6 = r0
            r0 = r2
        L73:
            T.k r0 = r0.f7346g
            T.q r2 = new T.q
            r2.<init>(r6, r1)
            r0.c(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: T.j.t(Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        if (r11 == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(boolean r10, Ab.d r11) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T.j.u(boolean, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v(Ab.d dVar) {
        return y.a(r(), dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:87:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    public final Object w(boolean z10, Ab.d dVar) throws T.c {
        l lVar;
        j jVar;
        kotlin.jvm.internal.J j10;
        Object objA;
        T.c cVar;
        kotlin.jvm.internal.J j11;
        j jVar2;
        kotlin.jvm.internal.H h10;
        T.c cVar2;
        Function1 nVar;
        kotlin.jvm.internal.H h11;
        kotlin.jvm.internal.J j12;
        j jVar3;
        j jVar4;
        int iHashCode;
        Object objD;
        boolean z11;
        int i10;
        Object obj;
        if (dVar instanceof l) {
            lVar = (l) dVar;
            int i11 = lVar.f7439i;
            if ((i11 & androidx.customview.widget.a.INVALID_ID) != 0) {
                lVar.f7439i = i11 - androidx.customview.widget.a.INVALID_ID;
            } else {
                lVar = new l(dVar);
            }
        } else {
            lVar = new l(dVar);
        }
        Object objD2 = lVar.f7437g;
        Object objE = Bb.b.e();
        ?? r10 = lVar.f7439i;
        try {
            switch (r10) {
                case 0:
                    p293vb.s.b(objD2);
                    try {
                        if (z10) {
                            lVar.f7431a = this;
                            lVar.f7435e = z10;
                            lVar.f7439i = 1;
                            objD2 = v(lVar);
                            if (objD2 != objE) {
                                jVar4 = this;
                                if (objD2 != null) {
                                    try {
                                        iHashCode = objD2.hashCode();
                                    } catch (T.c e10) {
                                        e = e10;
                                        jVar = jVar4;
                                        j10 = new kotlin.jvm.internal.J();
                                        T.d dVar2 = jVar.f7341b;
                                        lVar.f7431a = jVar;
                                        lVar.f7432b = e;
                                        lVar.f7433c = j10;
                                        lVar.f7434d = j10;
                                        lVar.f7435e = z10;
                                        lVar.f7439i = 5;
                                        objA = dVar2.a(e, lVar);
                                        if (objA != objE) {
                                            cVar = e;
                                            objD2 = objA;
                                            j11 = j10;
                                            jVar2 = jVar;
                                            j11.f30994a = objD2;
                                            h10 = new kotlin.jvm.internal.H();
                                            try {
                                                nVar = new n(j10, jVar2, h10, null);
                                                lVar.f7431a = cVar;
                                                lVar.f7432b = j10;
                                                lVar.f7433c = h10;
                                                lVar.f7434d = null;
                                                lVar.f7439i = 6;
                                                if (jVar2.p(z10, nVar, lVar) != objE) {
                                                    h11 = h10;
                                                    j12 = j10;
                                                    Object obj2 = j12.f30994a;
                                                    return new T.e(obj2, obj2 != null ? obj2.hashCode() : 0, h11.f30992a);
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                cVar2 = cVar;
                                                AbstractC2327e.a(cVar2, th);
                                                throw cVar2;
                                            }
                                        }
                                    }
                                } else {
                                    iHashCode = 0;
                                }
                                T.n nVarQ = jVar4.q();
                                lVar.f7431a = jVar4;
                                lVar.f7432b = objD2;
                                lVar.f7435e = z10;
                                lVar.f7436f = iHashCode;
                                lVar.f7439i = 2;
                                objD = nVarQ.d(lVar);
                                if (objD != objE) {
                                    int i12 = iHashCode;
                                    z11 = z10;
                                    i10 = i12;
                                    obj = objD2;
                                    objD2 = objD;
                                    return new T.e(obj, i10, ((Number) objD2).intValue());
                                }
                            }
                        } else {
                            T.n nVarQ2 = q();
                            lVar.f7431a = this;
                            lVar.f7435e = z10;
                            lVar.f7439i = 3;
                            objD2 = nVarQ2.d(lVar);
                            if (objD2 != objE) {
                                jVar3 = this;
                                int iIntValue = ((Number) objD2).intValue();
                                T.n nVarQ3 = jVar3.q();
                                m mVar = jVar3.new m(iIntValue, null);
                                lVar.f7431a = jVar3;
                                lVar.f7435e = z10;
                                lVar.f7439i = 4;
                                objD2 = nVarQ3.b(mVar, lVar);
                                if (objD2 == objE) {
                                }
                                return (T.e) objD2;
                            }
                        }
                    } catch (T.c e11) {
                        e = e11;
                        jVar = this;
                        j10 = new kotlin.jvm.internal.J();
                        T.d dVar3 = jVar.f7341b;
                        lVar.f7431a = jVar;
                        lVar.f7432b = e;
                        lVar.f7433c = j10;
                        lVar.f7434d = j10;
                        lVar.f7435e = z10;
                        lVar.f7439i = 5;
                        objA = dVar3.a(e, lVar);
                        if (objA != objE) {
                            cVar = e;
                            objD2 = objA;
                            j11 = j10;
                            jVar2 = jVar;
                            j11.f30994a = objD2;
                            h10 = new kotlin.jvm.internal.H();
                            nVar = new n(j10, jVar2, h10, null);
                            lVar.f7431a = cVar;
                            lVar.f7432b = j10;
                            lVar.f7433c = h10;
                            lVar.f7434d = null;
                            lVar.f7439i = 6;
                            if (jVar2.p(z10, nVar, lVar) != objE) {
                                h11 = h10;
                                j12 = j10;
                                Object obj3 = j12.f30994a;
                                return new T.e(obj3, obj3 != null ? obj3.hashCode() : 0, h11.f30992a);
                            }
                        }
                    }
                    return objE;
                case 1:
                    z10 = lVar.f7435e;
                    j jVar5 = (j) lVar.f7431a;
                    p293vb.s.b(objD2);
                    jVar4 = jVar5;
                    if (objD2 != null) {
                        iHashCode = objD2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    T.n nVarQ4 = jVar4.q();
                    lVar.f7431a = jVar4;
                    lVar.f7432b = objD2;
                    lVar.f7435e = z10;
                    lVar.f7436f = iHashCode;
                    lVar.f7439i = 2;
                    objD = nVarQ4.d(lVar);
                    if (objD != objE) {
                        int i13 = iHashCode;
                        z11 = z10;
                        i10 = i13;
                        obj = objD2;
                        objD2 = objD;
                        return new T.e(obj, i10, ((Number) objD2).intValue());
                    }
                    return objE;
                case 2:
                    i10 = lVar.f7436f;
                    z11 = lVar.f7435e;
                    obj = lVar.f7432b;
                    jVar4 = (j) lVar.f7431a;
                    try {
                        p293vb.s.b(objD2);
                        return new T.e(obj, i10, ((Number) objD2).intValue());
                    } catch (T.c e12) {
                        e = e12;
                        z10 = z11;
                        jVar = jVar4;
                        j10 = new kotlin.jvm.internal.J();
                        T.d dVar4 = jVar.f7341b;
                        lVar.f7431a = jVar;
                        lVar.f7432b = e;
                        lVar.f7433c = j10;
                        lVar.f7434d = j10;
                        lVar.f7435e = z10;
                        lVar.f7439i = 5;
                        objA = dVar4.a(e, lVar);
                        if (objA != objE) {
                            cVar = e;
                            objD2 = objA;
                            j11 = j10;
                            jVar2 = jVar;
                            j11.f30994a = objD2;
                            h10 = new kotlin.jvm.internal.H();
                            nVar = new n(j10, jVar2, h10, null);
                            lVar.f7431a = cVar;
                            lVar.f7432b = j10;
                            lVar.f7433c = h10;
                            lVar.f7434d = null;
                            lVar.f7439i = 6;
                            if (jVar2.p(z10, nVar, lVar) != objE) {
                                h11 = h10;
                                j12 = j10;
                                Object obj4 = j12.f30994a;
                                return new T.e(obj4, obj4 != null ? obj4.hashCode() : 0, h11.f30992a);
                            }
                        }
                        return objE;
                    }
                case 3:
                    z10 = lVar.f7435e;
                    jVar3 = (j) lVar.f7431a;
                    p293vb.s.b(objD2);
                    int iIntValue2 = ((Number) objD2).intValue();
                    T.n nVarQ5 = jVar3.q();
                    m mVar2 = jVar3.new m(iIntValue2, null);
                    lVar.f7431a = jVar3;
                    lVar.f7435e = z10;
                    lVar.f7439i = 4;
                    objD2 = nVarQ5.b(mVar2, lVar);
                    if (objD2 == objE) {
                        return objE;
                    }
                    return (T.e) objD2;
                case 4:
                    boolean z12 = lVar.f7435e;
                    p293vb.s.b(objD2);
                    return (T.e) objD2;
                case 5:
                    z10 = lVar.f7435e;
                    kotlin.jvm.internal.J j13 = (kotlin.jvm.internal.J) lVar.f7434d;
                    kotlin.jvm.internal.J j14 = (kotlin.jvm.internal.J) lVar.f7433c;
                    cVar = (T.c) lVar.f7432b;
                    j jVar6 = (j) lVar.f7431a;
                    p293vb.s.b(objD2);
                    j11 = j13;
                    j10 = j14;
                    jVar2 = jVar6;
                    j11.f30994a = objD2;
                    h10 = new kotlin.jvm.internal.H();
                    nVar = new n(j10, jVar2, h10, null);
                    lVar.f7431a = cVar;
                    lVar.f7432b = j10;
                    lVar.f7433c = h10;
                    lVar.f7434d = null;
                    lVar.f7439i = 6;
                    if (jVar2.p(z10, nVar, lVar) != objE) {
                        h11 = h10;
                        j12 = j10;
                        Object obj5 = j12.f30994a;
                        return new T.e(obj5, obj5 != null ? obj5.hashCode() : 0, h11.f30992a);
                    }
                    return objE;
                case 6:
                    h11 = (kotlin.jvm.internal.H) lVar.f7433c;
                    j12 = (kotlin.jvm.internal.J) lVar.f7432b;
                    cVar2 = (T.c) lVar.f7431a;
                    try {
                        p293vb.s.b(objD2);
                        Object obj6 = j12.f30994a;
                        return new T.e(obj6, obj6 != null ? obj6.hashCode() : 0, h11.f30992a);
                    } catch (Throwable th2) {
                        th = th2;
                        AbstractC2327e.a(cVar2, th);
                        throw cVar2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (T.c e13) {
            e = e13;
            jVar = r10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object x(boolean z10, Ab.d dVar) {
        return AbstractC0928g.g(this.f7342c.X(), new o(z10, null), dVar);
    }

    private final Object y(Function2 function2, Ab.g gVar, Ab.d dVar) {
        return q().e(new q(gVar, function2, null), dVar);
    }

    @Override // T.h
    public Object a(Function2 function2, Ab.d dVar) {
        A a10 = (A) dVar.getContext().d(A.a.C0153a.f7316a);
        if (a10 != null) {
            a10.c(this);
        }
        return AbstractC0928g.g(new A(a10, this), new s(function2, null), dVar);
    }

    @Override // T.h
    public InterfaceC1024d getData() {
        return this.f7345f;
    }

    public final T.x r() {
        return (T.x) this.f7348i.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(Object obj, boolean z10, Ab.d dVar) {
        w wVar;
        kotlin.jvm.internal.H h10;
        if (dVar instanceof w) {
            wVar = (w) dVar;
            int i10 = wVar.f7477d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                wVar.f7477d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                wVar = new w(dVar);
            }
        } else {
            wVar = new w(dVar);
        }
        Object obj2 = wVar.f7475b;
        Object objE = Bb.b.e();
        int i11 = wVar.f7477d;
        if (i11 == 0) {
            p293vb.s.b(obj2);
            kotlin.jvm.internal.H h11 = new kotlin.jvm.internal.H();
            T.x xVarR = r();
            x xVar = new x(h11, this, obj, z10, null);
            wVar.f7474a = h11;
            wVar.f7477d = 1;
            if (xVarR.a(xVar, wVar) == objE) {
                return objE;
            }
            h10 = h11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h10 = (kotlin.jvm.internal.H) wVar.f7474a;
            p293vb.s.b(obj2);
        }
        return kotlin.coroutines.jvm.internal.b.c(h10.f30992a);
    }
}
