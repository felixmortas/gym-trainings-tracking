package com.onesignal.internal;

import Tb.AbstractC0928g;
import Tb.AbstractC0930h;
import Tb.AbstractC0961x;
import Tb.InterfaceC0957v;
import Tb.J;
import android.content.Context;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.CoreModule;
import com.onesignal.session.SessionModule;
import com.onesignal.user.UserModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.G;
import p293vb.AbstractC2327e;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.onesignal.c, K7.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Exception f24794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.onesignal.internal.f f24795d;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f24805n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final K7.c f24806o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Lazy f24807p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f24808q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Boolean f24809r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f24810s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f24811t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f24812u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f24813v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile boolean f24814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Lazy f24815x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Lazy f24816y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Lazy f24817z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile InterfaceC0957v f24792a = AbstractC0961x.b(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.onesignal.internal.a f24793b = com.onesignal.internal.a.NOT_STARTED;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f24796e = com.onesignal.common.g.f23679a.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Z7.a f24797f = new p009a8.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Lazy f24798g = p293vb.k.a(new q());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Lazy f24799h = p293vb.k.a(new d());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Lazy f24800i = p293vb.k.a(new s());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Lazy f24801j = p293vb.k.a(new u());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Lazy f24802k = p293vb.k.a(new r());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Lazy f24803l = p293vb.k.a(new j());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Lazy f24804m = p293vb.k.a(new e());

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24818a;

        static {
            int[] iArr = new int[com.onesignal.internal.a.values().length];
            try {
                iArr[com.onesignal.internal.a.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.onesignal.internal.a.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.onesignal.internal.a.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24818a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.internal.b$b, reason: collision with other inner class name */
    static final class C0438b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f24821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24822d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24824f;

        C0438b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24822d = obj;
            this.f24824f |= androidx.customview.widget.a.INVALID_ID;
            return b.this.K(null, null, this);
        }
    }

    static final class c extends kotlin.jvm.internal.r implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.core.internal.config.a invoke() {
            return (com.onesignal.core.internal.config.a) ((com.onesignal.core.internal.config.b) b.this.f24806o.l(com.onesignal.core.internal.config.b.class)).a();
        }
    }

    static final class d extends kotlin.jvm.internal.r implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.identity.b invoke() {
            return (com.onesignal.user.internal.identity.b) b.this.f24806o.l(com.onesignal.user.internal.identity.b.class);
        }
    }

    static final class e extends kotlin.jvm.internal.r implements Function0 {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.core.internal.config.impl.c invoke() {
            return (com.onesignal.core.internal.config.impl.c) b.this.f24806o.l(com.onesignal.core.internal.config.impl.c.class);
        }
    }

    static final class f extends kotlin.jvm.internal.r implements Function0 {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p023b8.j invoke() {
            return (p023b8.j) b.this.f24806o.l(p023b8.j.class);
        }
    }

    static final class g extends kotlin.jvm.internal.r implements Function0 {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.core.internal.features.d invoke() {
            return (com.onesignal.core.internal.features.d) b.this.f24806o.l(com.onesignal.core.internal.features.d.class);
        }
    }

    static final class h extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24830a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f24832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f24833d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Context context, String str, Ab.d dVar) {
            super(1, dVar);
            this.f24832c = context;
            this.f24833d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return b.this.new h(this.f24832c, this.f24833d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((h) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24830a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            b.this.c0(this.f24832c, this.f24833d);
            return H.f36859a;
        }
    }

    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24834a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f24836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f24837d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Context context, String str, Ab.d dVar) {
            super(2, dVar);
            this.f24836c = context;
            this.f24837d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new i(this.f24836c, this.f24837d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((i) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24834a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                G g10 = new G();
                kotlin.jvm.internal.J j10 = new kotlin.jvm.internal.J();
                Object obj2 = b.this.f24811t;
                b bVar = b.this;
                synchronized (obj2) {
                    try {
                        if (bVar.f24793b.b()) {
                            g10.f30991a = false;
                            j10.f30994a = bVar.f24792a;
                        } else {
                            g10.f30991a = true;
                            j10.f30994a = null;
                            bVar.f24793b = com.onesignal.internal.a.IN_PROGRESS;
                            bVar.f24792a = AbstractC0961x.b(null, 1, null);
                            bVar.f24794c = new IllegalStateException("OneSignal initWithContext failed.");
                        }
                        H h10 = H.f36859a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (g10.f30991a) {
                    return kotlin.coroutines.jvm.internal.b.a(b.this.c0(this.f24836c, this.f24837d));
                }
                com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "initWithContext: init already in progress or completed, awaiting completion");
                Object obj3 = j10.f30994a;
                kotlin.jvm.internal.q.d(obj3);
                this.f24834a = 1;
                if (((InterfaceC0957v) obj3).v(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
            }
            return kotlin.coroutines.jvm.internal.b.a(b.this.f24793b == com.onesignal.internal.a.SUCCESS);
        }
    }

    static final class j extends kotlin.jvm.internal.r implements Function0 {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.jwt.c invoke() {
            return (com.onesignal.user.internal.jwt.c) b.this.f24806o.l(com.onesignal.user.internal.jwt.c.class);
        }
    }

    static final class k extends kotlin.jvm.internal.r implements Function0 {
        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.location.a invoke() {
            return (com.onesignal.location.a) b.this.f24806o.l(com.onesignal.location.a.class);
        }
    }

    static final class l extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24840a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.onesignal.user.internal.d.a f24842c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(com.onesignal.user.internal.d.a aVar, Ab.d dVar) {
            super(1, dVar);
            this.f24842c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return b.this.new l(this.f24842c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((l) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24840a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                com.onesignal.user.internal.d dVarT = b.this.T();
                com.onesignal.user.internal.d.a aVar = this.f24842c;
                this.f24840a = 1;
                if (dVarT.a(aVar, this) == objE) {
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

    static final class m extends kotlin.jvm.internal.r implements Function0 {
        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.d invoke() {
            return new com.onesignal.user.internal.d(b.this.P(), b.this.Z(), b.this.V(), b.this.O(), b.this.S(), b.this.f24812u);
        }
    }

    static final class n extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24844a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.onesignal.user.internal.e.a f24846c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(com.onesignal.user.internal.e.a aVar, Ab.d dVar) {
            super(1, dVar);
            this.f24846c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return b.this.new n(this.f24846c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((n) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24844a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            b.this.U().a(this.f24846c);
            return H.f36859a;
        }
    }

    static final class o extends kotlin.jvm.internal.r implements Function0 {
        o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.e invoke() {
            return new com.onesignal.user.internal.e(b.this.P(), b.this.Z(), b.this.V(), b.this.O(), b.this.Y(), b.this.Q(), b.this.f24812u);
        }
    }

    static final class p extends kotlin.jvm.internal.r implements Function0 {
        p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.notifications.k invoke() {
            return (com.onesignal.notifications.k) b.this.f24806o.l(com.onesignal.notifications.k.class);
        }
    }

    static final class q extends kotlin.jvm.internal.r implements Function0 {
        q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final U7.e invoke() {
            return (U7.e) b.this.f24806o.l(U7.e.class);
        }
    }

    static final class r extends kotlin.jvm.internal.r implements Function0 {
        r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final W7.a invoke() {
            return (W7.a) b.this.f24806o.l(W7.a.class);
        }
    }

    static final class s extends kotlin.jvm.internal.r implements Function0 {
        s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.properties.b invoke() {
            return (com.onesignal.user.internal.properties.b) b.this.f24806o.l(com.onesignal.user.internal.properties.b.class);
        }
    }

    static final class t extends kotlin.jvm.internal.r implements Function0 {
        t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Q8.a invoke() {
            return (Q8.a) b.this.f24806o.l(Q8.a.class);
        }
    }

    static final class u extends kotlin.jvm.internal.r implements Function0 {
        u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.subscriptions.e invoke() {
            return (com.onesignal.user.internal.subscriptions.e) b.this.f24806o.l(com.onesignal.user.internal.subscriptions.e.class);
        }
    }

    static final class v extends kotlin.jvm.internal.r implements Function0 {
        v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final V8.a invoke() {
            return (V8.a) b.this.f24806o.l(V8.a.class);
        }
    }

    static final class w extends kotlin.jvm.internal.r implements Function0 {

        static final class a extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f24856a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context) {
                super(0);
                this.f24856a = context;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Context invoke() {
                return this.f24856a;
            }
        }

        w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.l invoke() {
            Context contextG = ((L7.f) b.this.f24806o.l(L7.f.class)).g();
            return new com.onesignal.user.internal.l(b.this.W(), b.this.V(), b.this.f24806o, null, b.this.P(), b.this.X(), b.this.Y(), b.this.O(), null, com.onesignal.common.b.f23646a.a(contextG), Build.VERSION.RELEASE, null, new a(contextG), 2312, null);
        }
    }

    static final class x extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24857a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24859c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(String str, Ab.d dVar) {
            super(2, dVar);
            this.f24859c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new x(this.f24859c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((x) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24857a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                b bVar = b.this;
                String str = this.f24859c;
                this.f24857a = 1;
                if (bVar.j0(str, this) == objE) {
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

    public b() throws IllegalAccessException, InstantiationException {
        List listN = AbstractC2399p.n("com.onesignal.notifications.NotificationsModule", "com.onesignal.inAppMessages.InAppMessagesModule", "com.onesignal.location.LocationModule");
        this.f24805n = listN;
        K7.b bVar = new K7.b();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CoreModule());
        arrayList.add(new SessionModule());
        arrayList.add(new UserModule());
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName((String) it.next()).newInstance();
                kotlin.jvm.internal.q.e(objNewInstance, "null cannot be cast to non-null type com.onesignal.common.modules.IModule");
                arrayList.add((J7.a) objNewInstance);
            } catch (ClassNotFoundException e10) {
                e10.printStackTrace();
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((J7.a) it2.next()).a(bVar);
        }
        this.f24806o = bVar.a();
        this.f24807p = p293vb.k.a(new c());
        this.f24811t = new Object();
        this.f24812u = new Object();
        this.f24813v = new Object();
        this.f24815x = p293vb.k.a(new w());
        this.f24816y = p293vb.k.a(new m());
        this.f24817z = p293vb.k.a(new o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K(InterfaceC0957v interfaceC0957v, String str, Ab.d dVar) throws Exception {
        C0438b c0438b;
        b bVar;
        String str2;
        long j10;
        String str3;
        if (dVar instanceof C0438b) {
            c0438b = (C0438b) dVar;
            int i10 = c0438b.f24824f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0438b.f24824f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0438b = new C0438b(dVar);
            }
        } else {
            c0438b = new C0438b(dVar);
        }
        Object obj = c0438b.f24822d;
        Object objE = Bb.b.e();
        int i11 = c0438b.f24824f;
        if (i11 == 0) {
            p293vb.s.b(obj);
            com.onesignal.debug.internal.logging.a.d("Waiting for init to complete...", null, 2, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            c0438b.f24819a = this;
            c0438b.f24820b = str;
            c0438b.f24821c = jCurrentTimeMillis;
            c0438b.f24824f = 1;
            if (interfaceC0957v.v(c0438b) == objE) {
                return objE;
            }
            bVar = this;
            str2 = str;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c0438b.f24821c;
            str2 = (String) c0438b.f24820b;
            bVar = (b) c0438b.f24819a;
            p293vb.s.b(obj);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j10;
        if (str2 != null) {
            str3 = "OneSignalImp initialization completed before '" + str2 + "' (took " + jCurrentTimeMillis2 + "ms)";
        } else {
            str3 = "OneSignalImp initialization completed (took " + jCurrentTimeMillis2 + "ms)";
        }
        com.onesignal.debug.internal.logging.a.d(str3, null, 2, null);
        if (bVar.f24793b != com.onesignal.internal.a.FAILED) {
            return H.f36859a;
        }
        Exception exc = bVar.f24794c;
        if (exc != null) {
            throw exc;
        }
        throw new IllegalStateException("Initialization failed. Cannot proceed.");
    }

    private final com.onesignal.core.internal.startup.c L() {
        com.onesignal.core.internal.startup.c cVar = new com.onesignal.core.internal.startup.c(this.f24806o);
        cVar.b();
        return cVar;
    }

    private final void M(com.onesignal.internal.a aVar) {
        if (aVar != com.onesignal.internal.a.SUCCESS && aVar != com.onesignal.internal.a.FAILED) {
            throw new IllegalArgumentException(("completeInit requires a terminal state, got " + aVar).toString());
        }
        synchronized (this.f24811t) {
            this.f24793b = aVar;
            this.f24792a.b0(H.f36859a);
        }
    }

    private final void N(Context context) {
        if (this.f24814w) {
            return;
        }
        synchronized (this.f24813v) {
            if (this.f24814w) {
                return;
            }
            L7.f fVar = (L7.f) this.f24806o.l(L7.f.class);
            kotlin.jvm.internal.q.e(fVar, "null cannot be cast to non-null type com.onesignal.core.internal.application.impl.ApplicationService");
            ((com.onesignal.core.internal.application.impl.c) fVar).B(context);
            com.onesignal.debug.internal.logging.a.f24212a.p(fVar);
            this.f24814w = true;
            H h10 = H.f36859a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.core.internal.config.a O() {
        return (com.onesignal.core.internal.config.a) this.f24807p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.user.internal.identity.b P() {
        return (com.onesignal.user.internal.identity.b) this.f24799h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.core.internal.config.impl.c Q() {
        return (com.onesignal.core.internal.config.impl.c) this.f24804m.getValue();
    }

    private final Tb.G R() {
        return com.onesignal.common.threading.b.f23724a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.user.internal.jwt.c S() {
        return (com.onesignal.user.internal.jwt.c) this.f24803l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.user.internal.d T() {
        return (com.onesignal.user.internal.d) this.f24816y.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.user.internal.e U() {
        return (com.onesignal.user.internal.e) this.f24817z.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final U7.e V() {
        return (U7.e) this.f24798g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final W7.a W() {
        return (W7.a) this.f24802k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.user.internal.properties.b X() {
        return (com.onesignal.user.internal.properties.b) this.f24800i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.user.internal.subscriptions.e Y() {
        return (com.onesignal.user.internal.subscriptions.e) this.f24801j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.user.internal.l Z() {
        return (com.onesignal.user.internal.l) this.f24815x.getValue();
    }

    private final void a0(Context context) {
        com.onesignal.internal.f fVar = new com.onesignal.internal.f(context, new g(), null, null, null, null, null, 124, null);
        fVar.k();
        this.f24795d = fVar;
        W7.b.f9043a.a(context);
        N(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c0(Context context, String str) {
        try {
            if (!AndroidUtils.f23642a.q(context)) {
                com.onesignal.debug.internal.logging.a.x("initWithContext called when device storage is locked, no user data is accessible!", null, 2, null);
                M(com.onesignal.internal.a.FAILED);
                return false;
            }
            a0(context);
            com.onesignal.core.internal.startup.c cVarL = L();
            com.onesignal.internal.f fVar = this.f24795d;
            if (fVar != null) {
                fVar.q((com.onesignal.core.internal.config.b) this.f24806o.l(com.onesignal.core.internal.config.b.class));
            }
            com.onesignal.user.internal.a aVarA = com.onesignal.user.internal.b.a(str, O(), W());
            if (aVarA.b()) {
                IllegalStateException illegalStateException = new IllegalStateException("suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext().");
                Exception exc = this.f24794c;
                if (exc != null) {
                    AbstractC2327e.a(exc, illegalStateException);
                }
                com.onesignal.debug.internal.logging.a.x("suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext().", null, 2, null);
                M(com.onesignal.internal.a.FAILED);
                return false;
            }
            com.onesignal.core.internal.config.a aVarO = O();
            String strA = aVarA.a();
            kotlin.jvm.internal.q.d(strA);
            aVarO.X0(strA);
            boolean zC = aVarA.c();
            f0();
            Z().e(zC);
            cVarL.c();
            M(com.onesignal.internal.a.SUCCESS);
            return true;
        } catch (Exception e10) {
            com.onesignal.debug.internal.logging.a.e("OneSignal: internalInit threw unexpectedly; marking init FAILED", e10);
            Exception exc2 = this.f24794c;
            if (exc2 != null) {
                AbstractC2327e.a(exc2, e10);
            }
            M(com.onesignal.internal.a.FAILED);
            return false;
        }
    }

    private final String e0(String str) {
        if (str == null) {
            return "Must call 'initWithContext' before use";
        }
        return "Must call 'initWithContext' before '" + str + '\'';
    }

    private final void f0() {
        if (this.f24808q != null) {
            com.onesignal.core.internal.config.a aVarO = O();
            Boolean bool = this.f24808q;
            kotlin.jvm.internal.q.d(bool);
            aVarO.a1(bool);
        }
        if (this.f24809r != null) {
            com.onesignal.core.internal.config.a aVarO2 = O();
            Boolean bool2 = this.f24809r;
            kotlin.jvm.internal.q.d(bool2);
            aVarO2.Z0(bool2);
        }
        if (this.f24810s != null) {
            com.onesignal.core.internal.config.a aVarO3 = O();
            Boolean bool3 = this.f24810s;
            kotlin.jvm.internal.q.d(bool3);
            aVarO3.b1(bool3.booleanValue());
        }
    }

    private final Object g0(Function0 function0) {
        i0(this, null, 1, null);
        return function0.invoke();
    }

    private final void h0(String str) {
        if (this.f24793b == com.onesignal.internal.a.SUCCESS) {
            return;
        }
        AbstractC0930h.b(null, new x(str, null), 1, null);
    }

    static /* synthetic */ void i0(b bVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        bVar.h0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j0(String str, Ab.d dVar) throws Exception {
        com.onesignal.internal.a aVar;
        InterfaceC0957v interfaceC0957v;
        synchronized (this.f24811t) {
            try {
                aVar = this.f24793b;
                interfaceC0957v = aVar == com.onesignal.internal.a.IN_PROGRESS ? this.f24792a : null;
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int i10 = a.f24818a[aVar.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException(e0(str));
        }
        if (i10 == 2) {
            kotlin.jvm.internal.q.d(interfaceC0957v);
            Object objK = K(interfaceC0957v, str, dVar);
            return objK == Bb.b.e() ? objK : H.f36859a;
        }
        if (i10 != 3) {
            return H.f36859a;
        }
        Exception exc = this.f24794c;
        if (exc != null) {
            throw exc;
        }
        throw new IllegalStateException("Initialization failed. Cannot proceed.");
    }

    @Override // com.onesignal.c
    public void a() {
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "Calling deprecated logout()");
        h0("logout");
        com.onesignal.user.internal.e.a aVarB = U().b();
        if (aVarB == null) {
            return;
        }
        com.onesignal.common.threading.c.d(new n(aVarB, null));
    }

    @Override // com.onesignal.c
    public void b(boolean z10) {
        this.f24808q = Boolean.valueOf(z10);
        if (d0()) {
            O().a1(Boolean.valueOf(z10));
        }
    }

    public Object b0(Context context, String str, Ab.d dVar) {
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "initWithContext(context: " + context + ", appId: " + str + ')');
        com.onesignal.common.threading.b.f23724a.f();
        return AbstractC0928g.g(R(), new i(context, str, null), dVar);
    }

    @Override // com.onesignal.c
    public void c(String externalId, String str) {
        kotlin.jvm.internal.q.g(externalId, "externalId");
        Z7.b bVar = Z7.b.DEBUG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Calling deprecated login(externalId: ");
        sb2.append(externalId);
        sb2.append(", jwtBearerToken: ...");
        sb2.append(str != null ? Rb.m.b1(str, 8) : null);
        sb2.append(')');
        com.onesignal.debug.internal.logging.a.l(bVar, sb2.toString());
        h0("login");
        com.onesignal.user.internal.d.a aVarB = T().b(externalId, str);
        if (aVarB == null) {
            return;
        }
        com.onesignal.common.threading.c.d(new l(aVarB, null));
    }

    @Override // K7.a
    public boolean d(Class c10) {
        kotlin.jvm.internal.q.g(c10, "c");
        return this.f24806o.d(c10);
    }

    public boolean d0() {
        return this.f24793b == com.onesignal.internal.a.SUCCESS;
    }

    @Override // com.onesignal.c
    public boolean e(Context context, String appId) throws Exception {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(appId, "appId");
        Z7.b bVar = Z7.b.DEBUG;
        com.onesignal.debug.internal.logging.a.l(bVar, "Calling deprecated initWithContext(context: " + context + ", appId: " + appId + ')');
        com.onesignal.common.threading.b.f23724a.f();
        synchronized (this.f24811t) {
            if (this.f24793b.b()) {
                com.onesignal.debug.internal.logging.a.l(bVar, "initWithContext: SDK already initialized or in progress");
                return true;
            }
            this.f24794c = new IllegalStateException("OneSignal initWithContext failed.");
            this.f24793b = com.onesignal.internal.a.IN_PROGRESS;
            this.f24792a = AbstractC0961x.b(null, 1, null);
            H h10 = H.f36859a;
            try {
                N(context);
                com.onesignal.common.threading.c.d(new h(context, appId, null));
                return true;
            } catch (Exception e10) {
                Exception exc = this.f24794c;
                if (exc != null) {
                    AbstractC2327e.a(exc, e10);
                }
                M(com.onesignal.internal.a.FAILED);
                throw e10;
            }
        }
    }

    @Override // com.onesignal.c
    public void f(boolean z10) {
        Boolean bool = this.f24809r;
        this.f24809r = Boolean.valueOf(z10);
        if (d0()) {
            O().Z0(Boolean.valueOf(z10));
            if (kotlin.jvm.internal.q.b(bool, Boolean.valueOf(z10)) || !z10) {
                return;
            }
            V().a();
        }
    }

    @Override // com.onesignal.c
    public p023b8.j g() {
        return (p023b8.j) g0(new f());
    }

    @Override // com.onesignal.c
    public Q8.a getSession() {
        return (Q8.a) g0(new t());
    }

    @Override // com.onesignal.c
    public V8.a getUser() {
        return (V8.a) g0(new v());
    }

    @Override // com.onesignal.c
    public Object h(Context context, Ab.d dVar) {
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "initWithContext(context: " + context + ')');
        return b0(context, null, dVar);
    }

    @Override // com.onesignal.c
    public com.onesignal.notifications.k i() {
        return (com.onesignal.notifications.k) g0(new p());
    }

    @Override // K7.a
    public List j(Class c10) {
        kotlin.jvm.internal.q.g(c10, "c");
        return this.f24806o.j(c10);
    }

    @Override // com.onesignal.c
    public Z7.a k() {
        return this.f24797f;
    }

    @Override // K7.a
    public Object l(Class c10) {
        kotlin.jvm.internal.q.g(c10, "c");
        return this.f24806o.l(c10);
    }

    @Override // com.onesignal.c
    public void m(String str) {
        com.onesignal.c.a.a(this, str);
    }

    @Override // com.onesignal.c
    public com.onesignal.location.a n() {
        return (com.onesignal.location.a) g0(new k());
    }
}
