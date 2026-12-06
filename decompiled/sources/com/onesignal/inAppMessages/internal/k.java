package com.onesignal.inAppMessages.internal;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.onesignal.common.AndroidUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O;
import org.json.JSONArray;
import org.json.JSONObject;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements p023b8.j, com.onesignal.core.internal.startup.b, com.onesignal.user.internal.subscriptions.a, com.onesignal.common.modeling.e, p093g8.a, com.onesignal.inAppMessages.internal.triggers.b, com.onesignal.session.internal.session.a, L7.e, com.onesignal.user.internal.jwt.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Set f24551A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Set f24552B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final List f24553C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final p041cc.a f24554D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final List f24555E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final p041cc.a f24556F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private volatile Long f24557G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private volatile String f24558H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private volatile F7.b f24559I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f24560Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Set f24561R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final C0427k f24562S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f24563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.session.internal.session.b f24564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final R8.a f24565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f24566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final V8.a f24567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f24568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.b f24569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final T8.a f24570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p160l8.a f24571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p107h8.a f24572j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p147k8.a f24573k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p037c8.b f24574l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.onesignal.inAppMessages.internal.triggers.a f24575m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.onesignal.inAppMessages.internal.triggers.d f24576n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p065e8.a f24577o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p093g8.b f24578p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final S7.a f24579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final X7.a f24580r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final H7.c f24581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f24582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f24583u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.onesignal.common.events.b f24584v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.onesignal.common.events.b f24585w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f24586x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Set f24587y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Set f24588z;

    static final class A extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24591c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24593e;

        A(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24591c = obj;
            this.f24593e |= androidx.customview.widget.a.INVALID_ID;
            return k.this.K0(null, this);
        }
    }

    static final class B extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24597d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24599f;

        B(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24597d = obj;
            this.f24599f |= androidx.customview.widget.a.INVALID_ID;
            return k.this.L0(null, this);
        }
    }

    static final class C extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24600a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f24602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f24603d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C(a aVar, List<? extends com.onesignal.inAppMessages.internal.prompt.impl.b> list, Ab.d dVar) {
            super(1, dVar);
            this.f24602c = aVar;
            this.f24603d = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new C(this.f24602c, this.f24603d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((C) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24600a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                k kVar = k.this;
                a aVar = this.f24602c;
                List list = this.f24603d;
                this.f24600a = 1;
                if (kVar.P0(aVar, list, this) == objE) {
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

    static final class D extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24607d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f24608e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f24610g;

        D(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24608e = obj;
            this.f24610g |= androidx.customview.widget.a.INVALID_ID;
            return k.this.P0(null, null, this);
        }
    }

    static final class E extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24612b;

        E(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new E(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((E) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0062 A[LOOP:0: B:18:0x005c->B:20:0x0062, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List list;
            Iterator it;
            Object objE = Bb.b.e();
            int i10 = this.f24612b;
            if (i10 == 0) {
                p293vb.s.b(obj);
                p147k8.a aVar = k.this.f24573k;
                this.f24612b = 1;
                if (aVar.a(this) != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                p293vb.s.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.f24611a;
                p293vb.s.b(obj);
            }
            list.addAll((Collection) obj);
            it = k.this.f24555E.iterator();
            while (it.hasNext()) {
                ((a) it.next()).r(false);
            }
            return H.f36859a;
            List list2 = k.this.f24555E;
            p147k8.a aVar2 = k.this.f24573k;
            this.f24611a = list2;
            this.f24612b = 2;
            Object objC = aVar2.c(this);
            if (objC != objE) {
                list = list2;
                obj = objC;
                list.addAll((Collection) obj);
                it = k.this.f24555E.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).r(false);
                }
                return H.f36859a;
            }
            return objE;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.k$a, reason: case insensitive filesystem */
    static final class C1803a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24617d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24619f;

        C1803a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24617d = obj;
            this.f24619f |= androidx.customview.widget.a.INVALID_ID;
            return k.this.s0(this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.k$b, reason: case insensitive filesystem */
    static final class C1804b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24622c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24624e;

        C1804b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24622c = obj;
            this.f24624e |= androidx.customview.widget.a.INVALID_ID;
            return k.this.u0(this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.k$c, reason: case insensitive filesystem */
    static final class C1805c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f24627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24628d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24630f;

        C1805c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24628d = obj;
            this.f24630f |= androidx.customview.widget.a.INVALID_ID;
            return k.this.v0(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.k$d, reason: case insensitive filesystem */
    static final class C1806d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f24635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f24636f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f24638h;

        C1806d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24636f = obj;
            this.f24638h |= androidx.customview.widget.a.INVALID_ID;
            return k.this.w0(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.k$e, reason: case insensitive filesystem */
    static final class C1807e extends kotlin.jvm.internal.r implements Function0 {
        C1807e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(k.this.f24580r.getCurrentTimeMillis() - k.this.f24564b.getStartTime());
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24640a;

        f(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new f(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((f) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0055  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            if (r1.w0(r7, r6) == r0) goto L22;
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
                int r1 = r6.f24640a
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                p293vb.s.b(r7)
                goto L60
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1d:
                p293vb.s.b(r7)
                goto L51
            L21:
                p293vb.s.b(r7)
                goto L46
            L25:
                p293vb.s.b(r7)
                com.onesignal.inAppMessages.internal.k r7 = com.onesignal.inAppMessages.internal.k.this
                V8.a r7 = com.onesignal.inAppMessages.internal.k.k0(r7)
                java.lang.String r7 = r7.a()
                com.onesignal.inAppMessages.internal.k r1 = com.onesignal.inAppMessages.internal.k.this
                H7.c r1 = com.onesignal.inAppMessages.internal.k.c0(r1)
                F7.a r5 = new F7.a
                r5.<init>(r7)
                r6.f24640a = r4
                java.lang.Object r7 = r1.a(r5, r6)
                if (r7 != r0) goto L46
                goto L5f
            L46:
                Tb.v r7 = (Tb.InterfaceC0957v) r7
                r6.f24640a = r3
                java.lang.Object r7 = r7.v(r6)
                if (r7 != r0) goto L51
                goto L5f
            L51:
                F7.b r7 = (F7.b) r7
                if (r7 == 0) goto L60
                com.onesignal.inAppMessages.internal.k r1 = com.onesignal.inAppMessages.internal.k.this
                r6.f24640a = r2
                java.lang.Object r7 = com.onesignal.inAppMessages.internal.k.O(r1, r7, r6)
                if (r7 != r0) goto L60
            L5f:
                return r0
            L60:
                vb.H r7 = p293vb.H.f36859a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24644c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24646e;

        g(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24644c = obj;
            this.f24646e |= androidx.customview.widget.a.INVALID_ID;
            return k.this.z0(null, null, this);
        }
    }

    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f24649c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(b bVar, Ab.d dVar) {
            super(2, dVar);
            this.f24649c = bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p023b8.c cVar, Ab.d dVar) {
            return ((h) create(cVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            h hVar = new h(this.f24649c, dVar);
            hVar.f24648b = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24647a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            ((p023b8.c) this.f24648b).a(this.f24649c);
            return H.f36859a;
        }
    }

    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24653d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24655f;

        i(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24653d = obj;
            this.f24655f |= androidx.customview.widget.a.INVALID_ID;
            return k.this.B0(null, null, this);
        }
    }

    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24658c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24660e;

        j(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24658c = obj;
            this.f24660e |= androidx.customview.widget.a.INVALID_ID;
            return k.this.C0(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.k$k, reason: collision with other inner class name */
    public static final class C0427k implements com.onesignal.common.modeling.e {

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.k$k$a */
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24662a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f24663b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f24664c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k kVar, String str, Ab.d dVar) {
                super(1, dVar);
                this.f24663b = kVar;
                this.f24664c = str;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Ab.d dVar) {
                return new a(this.f24663b, this.f24664c, dVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Ab.d dVar) {
                return ((a) create(dVar)).invokeSuspend(H.f36859a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x004d  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
            
                if (r1.w0(r7, r6) == r0) goto L22;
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
                    int r1 = r6.f24662a
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r4) goto L21
                    if (r1 == r3) goto L1d
                    if (r1 != r2) goto L15
                    p293vb.s.b(r7)
                    goto L58
                L15:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1d:
                    p293vb.s.b(r7)
                    goto L49
                L21:
                    p293vb.s.b(r7)
                    goto L3e
                L25:
                    p293vb.s.b(r7)
                    com.onesignal.inAppMessages.internal.k r7 = r6.f24663b
                    H7.c r7 = com.onesignal.inAppMessages.internal.k.c0(r7)
                    F7.a r1 = new F7.a
                    java.lang.String r5 = r6.f24664c
                    r1.<init>(r5)
                    r6.f24662a = r4
                    java.lang.Object r7 = r7.a(r1, r6)
                    if (r7 != r0) goto L3e
                    goto L57
                L3e:
                    Tb.v r7 = (Tb.InterfaceC0957v) r7
                    r6.f24662a = r3
                    java.lang.Object r7 = r7.v(r6)
                    if (r7 != r0) goto L49
                    goto L57
                L49:
                    F7.b r7 = (F7.b) r7
                    if (r7 == 0) goto L58
                    com.onesignal.inAppMessages.internal.k r1 = r6.f24663b
                    r6.f24662a = r2
                    java.lang.Object r7 = com.onesignal.inAppMessages.internal.k.O(r1, r7, r6)
                    if (r7 != r0) goto L58
                L57:
                    return r0
                L58:
                    vb.H r7 = p293vb.H.f36859a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.C0427k.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        C0427k() {
        }

        @Override // com.onesignal.common.modeling.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void M(com.onesignal.user.internal.identity.a model, String tag) {
            kotlin.jvm.internal.q.g(model, "model");
            kotlin.jvm.internal.q.g(tag, "tag");
            k.this.f24558H = null;
            k.this.f24559I = null;
        }

        @Override // com.onesignal.common.modeling.e
        public void d(com.onesignal.common.modeling.h args, String tag) {
            kotlin.jvm.internal.q.g(args, "args");
            kotlin.jvm.internal.q.g(tag, "tag");
            if (kotlin.jvm.internal.q.b(args.e(), "onesignal_id")) {
                Object objC = args.c();
                kotlin.jvm.internal.q.e(objC, "null cannot be cast to non-null type kotlin.String");
                Object objB = args.b();
                kotlin.jvm.internal.q.e(objB, "null cannot be cast to non-null type kotlin.String");
                String str = (String) objB;
                com.onesignal.common.c cVar = com.onesignal.common.c.f23648a;
                if (!cVar.b((String) objC) || cVar.b(str)) {
                    return;
                }
                com.onesignal.common.threading.c.d(new a(k.this, str, null));
            }
        }
    }

    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24667c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24669e;

        l(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24667c = obj;
            this.f24669e |= androidx.customview.widget.a.INVALID_ID;
            return k.this.H0(null, false, this);
        }
    }

    static final class m extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f24670a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(a aVar) {
            super(1);
            this.f24670a = aVar;
        }

        public final void a(p023b8.g it) {
            kotlin.jvm.internal.q.g(it, "it");
            it.b(new e(this.f24670a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p023b8.g) obj);
            return H.f36859a;
        }
    }

    static final class n extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24671a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ F7.b f24673c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(F7.b bVar, Ab.d dVar) {
            super(1, dVar);
            this.f24673c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new n(this.f24673c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((n) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24671a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                k kVar = k.this;
                F7.b bVar = this.f24673c;
                this.f24671a = 1;
                if (kVar.w0(bVar, this) == objE) {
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

    static final class o extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f24675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f24676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f24677d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(c cVar, a aVar, k kVar, Ab.d dVar) {
            super(1, dVar);
            this.f24675b = cVar;
            this.f24676c = aVar;
            this.f24677d = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new o(this.f24675b, this.f24676c, this.f24677d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((o) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0073  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
        
            if (r8.z0(r1, r3, r7) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r7.f24674a
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2d
                if (r1 == r5) goto L29
                if (r1 == r4) goto L25
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                p293vb.s.b(r8)
                goto L91
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L21:
                p293vb.s.b(r8)
                goto L73
            L25:
                p293vb.s.b(r8)
                goto L5d
            L29:
                p293vb.s.b(r8)
                goto L4a
            L2d:
                p293vb.s.b(r8)
                com.onesignal.inAppMessages.internal.c r8 = r7.f24675b
                com.onesignal.inAppMessages.internal.a r1 = r7.f24676c
                boolean r1 = r1.t()
                r8.k(r1)
                com.onesignal.inAppMessages.internal.k r8 = r7.f24677d
                com.onesignal.inAppMessages.internal.a r1 = r7.f24676c
                com.onesignal.inAppMessages.internal.c r6 = r7.f24675b
                r7.f24674a = r5
                java.lang.Object r8 = com.onesignal.inAppMessages.internal.k.R(r8, r1, r6, r7)
                if (r8 != r0) goto L4a
                goto L90
            L4a:
                com.onesignal.inAppMessages.internal.k r8 = r7.f24677d
                com.onesignal.inAppMessages.internal.a r1 = r7.f24676c
                com.onesignal.inAppMessages.internal.c r5 = r7.f24675b
                java.util.List r5 = r5.f()
                r7.f24674a = r4
                java.lang.Object r8 = com.onesignal.inAppMessages.internal.k.J(r8, r1, r5, r7)
                if (r8 != r0) goto L5d
                goto L90
            L5d:
                com.onesignal.inAppMessages.internal.k r8 = r7.f24677d
                com.onesignal.inAppMessages.internal.c r1 = r7.f24675b
                com.onesignal.inAppMessages.internal.k.P(r8, r1)
                com.onesignal.inAppMessages.internal.k r8 = r7.f24677d
                com.onesignal.inAppMessages.internal.a r1 = r7.f24676c
                com.onesignal.inAppMessages.internal.c r4 = r7.f24675b
                r7.f24674a = r3
                java.lang.Object r8 = com.onesignal.inAppMessages.internal.k.S(r8, r1, r4, r7)
                if (r8 != r0) goto L73
                goto L90
            L73:
                com.onesignal.inAppMessages.internal.k r8 = r7.f24677d
                com.onesignal.inAppMessages.internal.c r1 = r7.f24675b
                com.onesignal.inAppMessages.internal.k.U(r8, r1)
                com.onesignal.inAppMessages.internal.k r8 = r7.f24677d
                com.onesignal.inAppMessages.internal.a r1 = r7.f24676c
                java.lang.String r1 = r1.a()
                com.onesignal.inAppMessages.internal.c r3 = r7.f24675b
                java.util.List r3 = r3.e()
                r7.f24674a = r2
                java.lang.Object r8 = com.onesignal.inAppMessages.internal.k.Q(r8, r1, r3, r7)
                if (r8 != r0) goto L91
            L90:
                return r0
            L91:
                vb.H r8 = p293vb.H.f36859a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class p extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f24679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f24680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f24681d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(c cVar, a aVar, k kVar, Ab.d dVar) {
            super(1, dVar);
            this.f24679b = cVar;
            this.f24680c = aVar;
            this.f24681d = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new p(this.f24679b, this.f24680c, this.f24681d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((p) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r6.t0(r1, r3, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r5.f24678a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r6)
                goto L4e
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                p293vb.s.b(r6)
                goto L3b
            L1e:
                p293vb.s.b(r6)
                com.onesignal.inAppMessages.internal.c r6 = r5.f24679b
                com.onesignal.inAppMessages.internal.a r1 = r5.f24680c
                boolean r1 = r1.t()
                r6.k(r1)
                com.onesignal.inAppMessages.internal.k r6 = r5.f24681d
                com.onesignal.inAppMessages.internal.a r1 = r5.f24680c
                com.onesignal.inAppMessages.internal.c r4 = r5.f24679b
                r5.f24678a = r3
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.k.R(r6, r1, r4, r5)
                if (r6 != r0) goto L3b
                goto L4d
            L3b:
                com.onesignal.inAppMessages.internal.k r6 = r5.f24681d
                com.onesignal.inAppMessages.internal.a r1 = r5.f24680c
                com.onesignal.inAppMessages.internal.c r3 = r5.f24679b
                java.util.List r3 = r3.f()
                r5.f24678a = r2
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.k.J(r6, r1, r3, r5)
                if (r6 != r0) goto L4e
            L4d:
                return r0
            L4e:
                com.onesignal.inAppMessages.internal.k r6 = r5.f24681d
                com.onesignal.inAppMessages.internal.c r0 = r5.f24679b
                com.onesignal.inAppMessages.internal.k.P(r6, r0)
                com.onesignal.inAppMessages.internal.k r6 = r5.f24681d
                com.onesignal.inAppMessages.internal.c r0 = r5.f24679b
                com.onesignal.inAppMessages.internal.k.l0(r6, r0)
                vb.H r6 = p293vb.H.f36859a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class q extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24682a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f24684c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.onesignal.inAppMessages.internal.g f24685d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(a aVar, com.onesignal.inAppMessages.internal.g gVar, Ab.d dVar) {
            super(1, dVar);
            this.f24684c = aVar;
            this.f24685d = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new q(this.f24684c, this.f24685d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((q) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24682a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                k kVar = k.this;
                a aVar = this.f24684c;
                com.onesignal.inAppMessages.internal.g gVar = this.f24685d;
                this.f24682a = 1;
                if (kVar.C0(aVar, gVar, this) == objE) {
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

    static final class r extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24686a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f24688c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(a aVar, Ab.d dVar) {
            super(1, dVar);
            this.f24688c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new r(this.f24688c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((r) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24686a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                k kVar = k.this;
                a aVar = this.f24688c;
                this.f24686a = 1;
                if (k.I0(kVar, aVar, false, this, 2, null) == objE) {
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

    static final class s extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f24689a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(a aVar) {
            super(1);
            this.f24689a = aVar;
        }

        public final void a(p023b8.g it) {
            kotlin.jvm.internal.q.g(it, "it");
            it.c(new e(this.f24689a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p023b8.g) obj);
            return H.f36859a;
        }
    }

    static final class t extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24690a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f24693d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(String str, a aVar, Ab.d dVar) {
            super(1, dVar);
            this.f24692c = str;
            this.f24693d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new t(this.f24692c, this.f24693d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((t) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            t tVar;
            Object objE = Bb.b.e();
            int i10 = this.f24690a;
            try {
                if (i10 == 0) {
                    p293vb.s.b(obj);
                    p037c8.b bVar = k.this.f24574l;
                    String appId = ((com.onesignal.core.internal.config.a) k.this.f24566d.a()).getAppId();
                    String id = k.this.f24569g.J().c().getId();
                    String str = this.f24692c;
                    String strA = this.f24693d.a();
                    this.f24690a = 1;
                    tVar = this;
                    try {
                        if (bVar.a(appId, id, str, strA, tVar) == objE) {
                            return objE;
                        }
                    } catch (I7.a unused) {
                        k.this.f24588z.remove(tVar.f24693d.a());
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p293vb.s.b(obj);
                    tVar = this;
                }
                k.this.f24572j.e(k.this.f24588z);
            } catch (I7.a unused2) {
                tVar = this;
            }
            return H.f36859a;
        }
    }

    static final class u extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f24694a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(a aVar) {
            super(1);
            this.f24694a = aVar;
        }

        public final void a(p023b8.g it) {
            kotlin.jvm.internal.q.g(it, "it");
            it.d(new e(this.f24694a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p023b8.g) obj);
            return H.f36859a;
        }
    }

    static final class v extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f24695a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(a aVar) {
            super(1);
            this.f24695a = aVar;
        }

        public final void a(p023b8.g it) {
            kotlin.jvm.internal.q.g(it, "it");
            it.a(new e(this.f24695a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p023b8.g) obj);
            return H.f36859a;
        }
    }

    static final class w extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24696a;

        w(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new w(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((w) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24696a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                k kVar = k.this;
                this.f24696a = 1;
                if (kVar.u0(this) == objE) {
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

    static final class x extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24698a;

        x(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new x(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((x) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24698a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                k kVar = k.this;
                this.f24698a = 1;
                if (kVar.u0(this) == objE) {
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

    static final class y extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24700a;

        y(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new y(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((y) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24700a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            k.this.f24577o.a();
            return H.f36859a;
        }
    }

    static final class z extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24704c;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k f24706a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k kVar) {
                super(1);
                this.f24706a = kVar;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(com.onesignal.inAppMessages.internal.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                return Boolean.valueOf(!this.f24706a.f24575m.q(it) || it.j() || this.f24706a.f24587y.contains(it.a()));
            }
        }

        z(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return k.this.new z(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((z) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        
            if (r8.s0(r7) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r7.f24704c
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                p293vb.s.b(r8)
                goto L70
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1e:
                p293vb.s.b(r8)
                goto L65
            L22:
                java.lang.Object r1 = r7.f24703b
                com.onesignal.inAppMessages.internal.k r1 = (com.onesignal.inAppMessages.internal.k) r1
                java.lang.Object r4 = r7.f24702a
                cc.a r4 = (p041cc.a) r4
                p293vb.s.b(r8)
                goto L47
            L2e:
                p293vb.s.b(r8)
                com.onesignal.inAppMessages.internal.k r8 = com.onesignal.inAppMessages.internal.k.this
                cc.a r8 = com.onesignal.inAppMessages.internal.k.Y(r8)
                com.onesignal.inAppMessages.internal.k r1 = com.onesignal.inAppMessages.internal.k.this
                r7.f24702a = r8
                r7.f24703b = r1
                r7.f24704c = r4
                java.lang.Object r4 = r8.a(r5, r7)
                if (r4 != r0) goto L46
                goto L6f
            L46:
                r4 = r8
            L47:
                java.util.List r8 = com.onesignal.inAppMessages.internal.k.X(r1)     // Catch: java.lang.Throwable -> L73
                com.onesignal.inAppMessages.internal.k$z$a r6 = new com.onesignal.inAppMessages.internal.k$z$a     // Catch: java.lang.Throwable -> L73
                r6.<init>(r1)     // Catch: java.lang.Throwable -> L73
                p306wb.AbstractC2399p.E(r8, r6)     // Catch: java.lang.Throwable -> L73
                r4.c(r5)
                com.onesignal.inAppMessages.internal.k r8 = com.onesignal.inAppMessages.internal.k.this
                r7.f24702a = r5
                r7.f24703b = r5
                r7.f24704c = r3
                java.lang.Object r8 = com.onesignal.inAppMessages.internal.k.K(r8, r7)
                if (r8 != r0) goto L65
                goto L6f
            L65:
                com.onesignal.inAppMessages.internal.k r8 = com.onesignal.inAppMessages.internal.k.this
                r7.f24704c = r2
                java.lang.Object r8 = com.onesignal.inAppMessages.internal.k.I(r8, r7)
                if (r8 != r0) goto L70
            L6f:
                return r0
            L70:
                vb.H r8 = p293vb.H.f36859a
                return r8
            L73:
                r8 = move-exception
                r4.c(r5)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.z.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public k(L7.f _applicationService, com.onesignal.session.internal.session.b _sessionService, R8.a _influenceManager, com.onesignal.core.internal.config.b _configModelStore, V8.a _userManager, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.user.internal.subscriptions.b _subscriptionManager, T8.a _outcomeEventsController, p160l8.a _state, p107h8.a _prefs, p147k8.a _repository, p037c8.b _backend, com.onesignal.inAppMessages.internal.triggers.a _triggerController, com.onesignal.inAppMessages.internal.triggers.d _triggerModelStore, p065e8.a _displayer, p093g8.b _lifecycle, S7.a _languageContext, X7.a _time, H7.c _consistencyManager, com.onesignal.user.internal.jwt.c _jwtTokenStore, com.onesignal.core.internal.config.impl.c _identityVerificationService) {
        kotlin.jvm.internal.q.g(_applicationService, "_applicationService");
        kotlin.jvm.internal.q.g(_sessionService, "_sessionService");
        kotlin.jvm.internal.q.g(_influenceManager, "_influenceManager");
        kotlin.jvm.internal.q.g(_configModelStore, "_configModelStore");
        kotlin.jvm.internal.q.g(_userManager, "_userManager");
        kotlin.jvm.internal.q.g(_identityModelStore, "_identityModelStore");
        kotlin.jvm.internal.q.g(_subscriptionManager, "_subscriptionManager");
        kotlin.jvm.internal.q.g(_outcomeEventsController, "_outcomeEventsController");
        kotlin.jvm.internal.q.g(_state, "_state");
        kotlin.jvm.internal.q.g(_prefs, "_prefs");
        kotlin.jvm.internal.q.g(_repository, "_repository");
        kotlin.jvm.internal.q.g(_backend, "_backend");
        kotlin.jvm.internal.q.g(_triggerController, "_triggerController");
        kotlin.jvm.internal.q.g(_triggerModelStore, "_triggerModelStore");
        kotlin.jvm.internal.q.g(_displayer, "_displayer");
        kotlin.jvm.internal.q.g(_lifecycle, "_lifecycle");
        kotlin.jvm.internal.q.g(_languageContext, "_languageContext");
        kotlin.jvm.internal.q.g(_time, "_time");
        kotlin.jvm.internal.q.g(_consistencyManager, "_consistencyManager");
        kotlin.jvm.internal.q.g(_jwtTokenStore, "_jwtTokenStore");
        kotlin.jvm.internal.q.g(_identityVerificationService, "_identityVerificationService");
        this.f24563a = _applicationService;
        this.f24564b = _sessionService;
        this.f24565c = _influenceManager;
        this.f24566d = _configModelStore;
        this.f24567e = _userManager;
        this.f24568f = _identityModelStore;
        this.f24569g = _subscriptionManager;
        this.f24570h = _outcomeEventsController;
        this.f24571i = _state;
        this.f24572j = _prefs;
        this.f24573k = _repository;
        this.f24574l = _backend;
        this.f24575m = _triggerController;
        this.f24576n = _triggerModelStore;
        this.f24577o = _displayer;
        this.f24578p = _lifecycle;
        this.f24579q = _languageContext;
        this.f24580r = _time;
        this.f24581s = _consistencyManager;
        this.f24582t = _jwtTokenStore;
        this.f24583u = _identityVerificationService;
        this.f24584v = new com.onesignal.common.events.b();
        this.f24585w = new com.onesignal.common.events.b();
        this.f24586x = new ArrayList();
        this.f24587y = new LinkedHashSet();
        this.f24588z = new LinkedHashSet();
        this.f24551A = new LinkedHashSet();
        this.f24552B = new LinkedHashSet();
        this.f24553C = new ArrayList();
        this.f24554D = p041cc.c.b(false, 1, null);
        this.f24555E = new ArrayList();
        this.f24556F = p041cc.c.b(false, 1, null);
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        kotlin.jvm.internal.q.f(setSynchronizedSet, "synchronizedSet(...)");
        this.f24561R = setSynchronizedSet;
        this.f24562S = new C0427k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object A0(a aVar, c cVar, Ab.d dVar) {
        if (!this.f24585w.i()) {
            return H.f36859a;
        }
        this.f24565c.b(aVar.a());
        Object objS = this.f24585w.s(new h(new b(aVar, cVar), null), dVar);
        return objS == Bb.b.e() ? objS : H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object B0(a aVar, c cVar, Ab.d dVar) {
        i iVar;
        String strD;
        k kVar;
        a aVar2;
        String str;
        if (dVar instanceof i) {
            iVar = (i) dVar;
            int i10 = iVar.f24655f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                iVar.f24655f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                iVar = new i(dVar);
            }
        } else {
            iVar = new i(dVar);
        }
        i iVar2 = iVar;
        Object obj = iVar2.f24653d;
        Object objE = Bb.b.e();
        int i11 = iVar2.f24655f;
        if (i11 == 0) {
            p293vb.s.b(obj);
            String strA = p051d8.a.f27503a.a(aVar, this.f24579q);
            if (strA == null) {
                return H.f36859a;
            }
            strD = cVar.d();
            if (!(aVar.e().e() && strD != null && aVar.h(strD)) && AbstractC2399p.V(this.f24552B, strD)) {
                return H.f36859a;
            }
            if (strD != null) {
                this.f24552B.add(strD);
                aVar.b(strD);
            }
            try {
                p037c8.b bVar = this.f24574l;
                String appId = ((com.onesignal.core.internal.config.a) this.f24566d.a()).getAppId();
                String id = this.f24569g.J().c().getId();
                String strA2 = aVar.a();
                boolean zH = cVar.h();
                iVar2.f24650a = this;
                iVar2.f24651b = aVar;
                iVar2.f24652c = strD;
                iVar2.f24655f = 1;
                if (bVar.b(appId, id, strA, strA2, strD, zH, iVar2) == objE) {
                    return objE;
                }
                kVar = this;
            } catch (I7.a unused) {
                kVar = this;
                aVar2 = aVar;
                str = strD;
                O.a(kVar.f24552B).remove(str);
                if (str != null) {
                    aVar2.p(str);
                }
                return H.f36859a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) iVar2.f24652c;
            aVar2 = (a) iVar2.f24651b;
            kVar = (k) iVar2.f24650a;
            try {
                p293vb.s.b(obj);
                strD = str;
                aVar = aVar2;
            } catch (I7.a unused2) {
                O.a(kVar.f24552B).remove(str);
                if (str != null) {
                    aVar2.p(str);
                }
            }
        }
        try {
            kVar.f24572j.f(kVar.f24552B);
        } catch (I7.a unused3) {
            aVar2 = aVar;
            str = strD;
            O.a(kVar.f24552B).remove(str);
            if (str != null) {
                aVar2.p(str);
            }
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object C0(a aVar, com.onesignal.inAppMessages.internal.g gVar, Ab.d dVar) {
        j jVar;
        String str;
        k kVar;
        if (dVar instanceof j) {
            jVar = (j) dVar;
            int i10 = jVar.f24660e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                jVar.f24660e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                jVar = new j(dVar);
            }
        } else {
            jVar = new j(dVar);
        }
        j jVar2 = jVar;
        Object obj = jVar2.f24658c;
        Object objE = Bb.b.e();
        int i11 = jVar2.f24660e;
        if (i11 == 0) {
            p293vb.s.b(obj);
            String strA = p051d8.a.f27503a.a(aVar, this.f24579q);
            if (strA == null) {
                return H.f36859a;
            }
            String strA2 = gVar.a();
            String str2 = aVar.a() + strA2;
            if (this.f24551A.contains(str2)) {
                com.onesignal.debug.internal.logging.a.v("InAppMessagesManager: Already sent page impression for id: " + strA2, null, 2, null);
                return H.f36859a;
            }
            this.f24551A.add(str2);
            try {
                p037c8.b bVar = this.f24574l;
                String appId = ((com.onesignal.core.internal.config.a) this.f24566d.a()).getAppId();
                String id = this.f24569g.J().c().getId();
                String strA3 = aVar.a();
                jVar2.f24656a = this;
                jVar2.f24657b = str2;
                jVar2.f24660e = 1;
                if (bVar.f(appId, id, strA, strA3, strA2, jVar2) == objE) {
                    return objE;
                }
                str = str2;
                kVar = this;
            } catch (I7.a unused) {
                str = str2;
                kVar = this;
                kVar.f24551A.remove(str);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) jVar2.f24657b;
            kVar = (k) jVar2.f24656a;
            try {
                p293vb.s.b(obj);
            } catch (I7.a unused2) {
                kVar.f24551A.remove(str);
            }
        }
        kVar.f24572j.d(kVar.f24551A);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(c cVar) {
        if (cVar.g() != null) {
            com.onesignal.inAppMessages.internal.i iVarG = cVar.g();
            if ((iVarG != null ? iVarG.a() : null) != null) {
                com.onesignal.common.e eVar = com.onesignal.common.e.f23667a;
                JSONObject jSONObjectA = iVarG.a();
                kotlin.jvm.internal.q.d(jSONObjectA);
                this.f24567e.c(eVar.f(jSONObjectA));
            }
            if ((iVarG != null ? iVarG.b() : null) != null) {
                com.onesignal.common.e eVar2 = com.onesignal.common.e.f23667a;
                JSONArray jSONArrayB = iVarG != null ? iVarG.b() : null;
                kotlin.jvm.internal.q.d(jSONArrayB);
                this.f24567e.l(eVar2.g(jSONArrayB));
            }
        }
    }

    private final boolean E0(a aVar) {
        if (this.f24575m.t(aVar)) {
            return !aVar.i();
        }
        return aVar.l() || (!aVar.i() && aVar.f().isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(c cVar) {
        if (cVar.g() != null) {
            com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.logInAppMessagePreviewActions: Tags detected inside of the action click payload, ignoring because action came from IAM preview:: " + cVar.g(), null, 2, null);
        }
        if (cVar.e().size() > 0) {
            com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.logInAppMessagePreviewActions: Outcomes detected inside of the action click payload, ignoring because action came from IAM preview: " + cVar.e(), null, 2, null);
        }
    }

    private final void G0(Collection collection, boolean z10) {
        synchronized (this.f24586x) {
            try {
                for (a aVar : this.f24586x) {
                    boolean zContains = this.f24555E.contains(aVar);
                    boolean zK = this.f24575m.K(aVar, collection);
                    boolean zT = this.f24575m.t(aVar);
                    if (!aVar.l() && zContains && (zK || (z10 && zT))) {
                        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.makeRedisplayMessagesAvailableWithTriggers: Trigger changed for message: " + aVar, null, 2, null);
                        aVar.s(true);
                    }
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        if (K0(r10, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00de, code lost:
    
        if (r11.s0(r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f3, code lost:
    
        if (r11.u0(r0) == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H0(com.onesignal.inAppMessages.internal.a r10, boolean r11, Ab.d r12) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.H0(com.onesignal.inAppMessages.internal.a, boolean, Ab.d):java.lang.Object");
    }

    static /* synthetic */ Object I0(k kVar, a aVar, boolean z10, Ab.d dVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return kVar.H0(aVar, z10, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K0(a aVar, Ab.d dVar) {
        A a10;
        k kVar;
        if (dVar instanceof A) {
            a10 = (A) dVar;
            int i10 = a10.f24593e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                a10.f24593e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                a10 = new A(dVar);
            }
        } else {
            a10 = new A(dVar);
        }
        Object obj = a10.f24591c;
        Object objE = Bb.b.e();
        int i11 = a10.f24593e;
        if (i11 == 0) {
            p293vb.s.b(obj);
            aVar.e().g(this.f24580r.getCurrentTimeMillis() / ((long) 1000));
            aVar.e().c();
            aVar.s(false);
            aVar.r(true);
            p147k8.a aVar2 = this.f24573k;
            a10.f24589a = this;
            a10.f24590b = aVar;
            a10.f24593e = 1;
            if (aVar2.b(aVar, a10) == objE) {
                return objE;
            }
            kVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) a10.f24590b;
            kVar = (k) a10.f24589a;
            p293vb.s.b(obj);
        }
        kVar.f24572j.a(kVar.f24571i.c());
        int iIndexOf = kVar.f24555E.indexOf(aVar);
        if (iIndexOf != -1) {
            kVar.f24555E.set(iIndexOf, aVar);
        } else {
            kVar.f24555E.add(aVar);
        }
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.persistInAppMessage: " + aVar + " with msg array data: " + kVar.f24555E, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ab, code lost:
    
        if (r3.s0(r0) == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L0(com.onesignal.inAppMessages.internal.a r8, Ab.d r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.onesignal.inAppMessages.internal.k.B
            if (r0 == 0) goto L13
            r0 = r9
            com.onesignal.inAppMessages.internal.k$B r0 = (com.onesignal.inAppMessages.internal.k.B) r0
            int r1 = r0.f24599f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24599f = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.k$B r0 = new com.onesignal.inAppMessages.internal.k$B
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f24597d
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f24599f
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r3) goto L36
            if (r2 != r4) goto L2e
            p293vb.s.b(r9)
            goto Lae
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r0.f24596c
            cc.a r8 = (p041cc.a) r8
            java.lang.Object r2 = r0.f24595b
            com.onesignal.inAppMessages.internal.a r2 = (com.onesignal.inAppMessages.internal.a) r2
            java.lang.Object r3 = r0.f24594a
            com.onesignal.inAppMessages.internal.k r3 = (com.onesignal.inAppMessages.internal.k) r3
            p293vb.s.b(r9)
            r9 = r8
            r8 = r2
            goto L5d
        L48:
            p293vb.s.b(r9)
            cc.a r9 = r7.f24554D
            r0.f24594a = r7
            r0.f24595b = r8
            r0.f24596c = r9
            r0.f24599f = r3
            java.lang.Object r2 = r9.a(r5, r0)
            if (r2 != r1) goto L5c
            goto Lad
        L5c:
            r3 = r7
        L5d:
            java.util.List r2 = r3.f24553C     // Catch: java.lang.Throwable -> L98
            boolean r2 = r2.contains(r8)     // Catch: java.lang.Throwable -> L98
            if (r2 != 0) goto L9a
            l8.a r2 = r3.f24571i     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = r2.b()     // Catch: java.lang.Throwable -> L98
            java.lang.String r6 = r8.a()     // Catch: java.lang.Throwable -> L98
            boolean r2 = kotlin.jvm.internal.q.b(r2, r6)     // Catch: java.lang.Throwable -> L98
            if (r2 != 0) goto L9a
            java.util.List r2 = r3.f24553C     // Catch: java.lang.Throwable -> L98
            r2.add(r8)     // Catch: java.lang.Throwable -> L98
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L98
            r2.<init>()     // Catch: java.lang.Throwable -> L98
            java.lang.String r6 = "InAppMessagesManager.queueMessageForDisplay: In app message with id: "
            r2.append(r6)     // Catch: java.lang.Throwable -> L98
            java.lang.String r8 = r8.a()     // Catch: java.lang.Throwable -> L98
            r2.append(r8)     // Catch: java.lang.Throwable -> L98
            java.lang.String r8 = ", added to the queue"
            r2.append(r8)     // Catch: java.lang.Throwable -> L98
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Throwable -> L98
            com.onesignal.debug.internal.logging.a.d(r8, r5, r4, r5)     // Catch: java.lang.Throwable -> L98
            goto L9a
        L98:
            r8 = move-exception
            goto Lb1
        L9a:
            vb.H r8 = p293vb.H.f36859a     // Catch: java.lang.Throwable -> L98
            r9.c(r5)
            r0.f24594a = r5
            r0.f24595b = r5
            r0.f24596c = r5
            r0.f24599f = r4
            java.lang.Object r8 = r3.s0(r0)
            if (r8 != r1) goto Lae
        Lad:
            return r1
        Lae:
            vb.H r8 = p293vb.H.f36859a
            return r8
        Lb1:
            r9.c(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.L0(com.onesignal.inAppMessages.internal.a, Ab.d):java.lang.Object");
    }

    private final void M0(a aVar) {
        boolean zContains = this.f24587y.contains(aVar.a());
        int iIndexOf = this.f24555E.indexOf(aVar);
        if (!zContains || iIndexOf == -1) {
            return;
        }
        a aVar2 = (a) this.f24555E.get(iIndexOf);
        aVar.e().f(aVar2.e());
        aVar.r(aVar2.i());
        boolean zE0 = E0(aVar);
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.setDataForRedisplay: " + aVar + " triggerHasChanged: " + zE0, null, 2, null);
        if (zE0 && aVar.e().d() && aVar.e().h()) {
            com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.setDataForRedisplay message available for redisplay: " + aVar.a(), null, 2, null);
            this.f24587y.remove(aVar.a());
            this.f24588z.remove(aVar.a());
            this.f24551A.clear();
            this.f24572j.d(this.f24551A);
            aVar.c();
        }
    }

    private final void N0(final a aVar, final List list) {
        String string = this.f24563a.g().getString(p023b8.l.f16947b);
        kotlin.jvm.internal.q.f(string, "getString(...)");
        String string2 = this.f24563a.g().getString(p023b8.l.f16946a);
        kotlin.jvm.internal.q.f(string2, "getString(...)");
        new AlertDialog.Builder(this.f24563a.b()).setTitle(string).setMessage(string2).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.onesignal.inAppMessages.internal.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                k.O0(this.f24548a, aVar, list, dialogInterface, i10);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(k this$0, a inAppMessage, List prompts, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(inAppMessage, "$inAppMessage");
        kotlin.jvm.internal.q.g(prompts, "$prompts");
        com.onesignal.common.threading.c.d(this$0.new C(inAppMessage, prompts, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:17:0x0064->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00bc -> B:25:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object P0(com.onesignal.inAppMessages.internal.a r20, java.util.List r21, Ab.d r22) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.P0(com.onesignal.inAppMessages.internal.a, java.util.List, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4 A[Catch: all -> 0x00ca, TryCatch #0 {all -> 0x00ca, blocks: (B:34:0x00a8, B:36:0x00c4, B:46:0x0104, B:39:0x00cd, B:41:0x00d5, B:42:0x00db, B:44:0x00e3, B:45:0x00e9), top: B:71:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd A[Catch: all -> 0x00ca, TryCatch #0 {all -> 0x00ca, blocks: (B:34:0x00a8, B:36:0x00c4, B:46:0x0104, B:39:0x00cd, B:41:0x00d5, B:42:0x00db, B:44:0x00e3, B:45:0x00e9), top: B:71:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5 A[Catch: all -> 0x00ca, TryCatch #0 {all -> 0x00ca, blocks: (B:34:0x00a8, B:36:0x00c4, B:46:0x0104, B:39:0x00cd, B:41:0x00d5, B:42:0x00db, B:44:0x00e3, B:45:0x00e9), top: B:71:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00db A[Catch: all -> 0x00ca, TryCatch #0 {all -> 0x00ca, blocks: (B:34:0x00a8, B:36:0x00c4, B:46:0x0104, B:39:0x00cd, B:41:0x00d5, B:42:0x00db, B:44:0x00e3, B:45:0x00e9), top: B:71:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3 A[Catch: all -> 0x00ca, TryCatch #0 {all -> 0x00ca, blocks: (B:34:0x00a8, B:36:0x00c4, B:46:0x0104, B:39:0x00cd, B:41:0x00d5, B:42:0x00db, B:44:0x00e3, B:45:0x00e9), top: B:71:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9 A[Catch: all -> 0x00ca, TryCatch #0 {all -> 0x00ca, blocks: (B:34:0x00a8, B:36:0x00c4, B:46:0x0104, B:39:0x00cd, B:41:0x00d5, B:42:0x00db, B:44:0x00e3, B:45:0x00e9), top: B:71:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013e, code lost:
    
        if (r6.L0((com.onesignal.inAppMessages.internal.a) r15, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x016f, code lost:
    
        if (r6.H0((com.onesignal.inAppMessages.internal.a) r15, true, r0) == r1) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(Ab.d r15) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.s0(Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object t0(a aVar, List list, Ab.d dVar) {
        if (list.isEmpty()) {
            return H.f36859a;
        }
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.beginProcessingPrompts: IAM showing prompts from IAM: " + aVar, null, 2, null);
        this.f24577o.a();
        Object objP0 = P0(aVar, list, dVar);
        return objP0 == Bb.b.e() ? objP0 : H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u0(Ab.d dVar) {
        C1804b c1804b;
        k kVar;
        Iterator it;
        if (dVar instanceof C1804b) {
            c1804b = (C1804b) dVar;
            int i10 = c1804b.f24624e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c1804b.f24624e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c1804b = new C1804b(dVar);
            }
        } else {
            c1804b = new C1804b(dVar);
        }
        Object obj = c1804b.f24622c;
        Object objE = Bb.b.e();
        int i11 = c1804b.f24624e;
        if (i11 == 0) {
            p293vb.s.b(obj);
            com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.evaluateInAppMessages()", null, 2, null);
            ArrayList arrayList = new ArrayList();
            synchronized (this.f24586x) {
                try {
                    for (a aVar : this.f24586x) {
                        if (this.f24575m.q(aVar)) {
                            M0(aVar);
                            if (!this.f24587y.contains(aVar.a()) && !aVar.j()) {
                                arrayList.add(aVar);
                            }
                        }
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            kVar = this;
            it = arrayList.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c1804b.f24621b;
            kVar = (k) c1804b.f24620a;
            p293vb.s.b(obj);
        }
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            c1804b.f24620a = kVar;
            c1804b.f24621b = it;
            c1804b.f24624e = 1;
            if (kVar.L0(aVar2, c1804b) == objE) {
                return objE;
            }
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00ed, please report this as an issue */
    public final Object v0(String str, String str2, F7.b bVar, Function0 function0, Ab.d dVar) {
        C1805c c1805c;
        F7.b bVar2;
        k kVar;
        boolean z10;
        String str3;
        if (dVar instanceof C1805c) {
            c1805c = (C1805c) dVar;
            int i10 = c1805c.f24630f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c1805c.f24630f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c1805c = new C1805c(dVar);
            }
        } else {
            c1805c = new C1805c(dVar);
        }
        C1805c c1805c2 = c1805c;
        Object objG = c1805c2.f24628d;
        Object objE = Bb.b.e();
        int i11 = c1805c2.f24630f;
        if (i11 == 0) {
            p293vb.s.b(objG);
            boolean zA = this.f24583u.a();
            String externalId = ((com.onesignal.user.internal.identity.a) this.f24568f.a()).getExternalId();
            p293vb.v vVar = (!zA || externalId == null) ? new p293vb.v("onesignal_id", ((com.onesignal.user.internal.identity.a) this.f24568f.a()).getOnesignalId(), null) : new p293vb.v("external_id", externalId, this.f24582t.d(externalId));
            String str4 = (String) vVar.a();
            String str5 = (String) vVar.b();
            String str6 = (String) vVar.c();
            if (!zA || externalId == null) {
                bVar2 = bVar;
            } else {
                this.f24558H = externalId;
                bVar2 = bVar;
                this.f24559I = bVar2;
            }
            try {
                p037c8.b bVar3 = this.f24574l;
                c1805c2.f24625a = this;
                c1805c2.f24626b = externalId;
                c1805c2.f24627c = zA;
                c1805c2.f24630f = 1;
                objG = bVar3.g(str, str4, str5, str2, bVar2, function0, str6, c1805c2);
                if (objG == objE) {
                    return objE;
                }
                kVar = this;
                z10 = zA;
                str3 = externalId;
            } catch (I7.a e10) {
                e = e10;
                kVar = this;
                z10 = zA;
                str3 = externalId;
                if (z10) {
                    com.onesignal.debug.internal.logging.a.x("InAppMessagesManager: IAM fetch returned " + e.c() + ": " + e.a(), null, 2, null);
                } else {
                    com.onesignal.debug.internal.logging.a.x("InAppMessagesManager: IAM fetch returned " + e.c() + ": " + e.a(), null, 2, null);
                }
                return null;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c1805c2.f24627c;
            str3 = (String) c1805c2.f24626b;
            kVar = (k) c1805c2.f24625a;
            try {
                p293vb.s.b(objG);
            } catch (I7.a e11) {
                e = e11;
                if (z10 || str3 == null) {
                    com.onesignal.debug.internal.logging.a.x("InAppMessagesManager: IAM fetch returned " + e.c() + ": " + e.a(), null, 2, null);
                } else {
                    com.onesignal.debug.internal.logging.a.k("InAppMessagesManager: IAM fetch returned " + e.c() + ", awaiting JWT refresh for " + str3, null, 2, null);
                    kVar.f24557G = null;
                }
                return null;
            }
        }
        List list = (List) objG;
        kVar.f24558H = null;
        kVar.f24559I = null;
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:60:0x0146  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157 A[Catch: all -> 0x01ad, TryCatch #1 {all -> 0x01ad, blocks: (B:62:0x014f, B:64:0x0157, B:65:0x0173, B:67:0x0179, B:70:0x0191, B:73:0x01af, B:74:0x01b4), top: B:90:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0179 A[Catch: all -> 0x01ad, TryCatch #1 {all -> 0x01ad, blocks: (B:62:0x014f, B:64:0x0157, B:65:0x0173, B:67:0x0179, B:70:0x0191, B:73:0x01af, B:74:0x01b4), top: B:90:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0173 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01c1, code lost:
    
        if (r3.u0(r8) == r2) goto L78;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0157, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w0(F7.b r21, Ab.d r22) {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.k.w0(F7.b, Ab.d):java.lang.Object");
    }

    private final void x0() {
        com.onesignal.common.threading.c.d(new f(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0(c cVar) {
        if (cVar.getUrl() == null || cVar.getUrl().length() <= 0) {
            return;
        }
        if (cVar.b() == p023b8.k.BROWSER) {
            AndroidUtils.f23642a.v(this.f24563a.g(), cVar.getUrl());
        } else if (cVar.b() == p023b8.k.IN_APP_WEBVIEW) {
            p051d8.b.f27505a.b(cVar.getUrl(), true, this.f24563a.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z0(String str, List list, Ab.d dVar) {
        g gVar;
        Iterator it;
        k kVar;
        if (dVar instanceof g) {
            gVar = (g) dVar;
            int i10 = gVar.f24646e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                gVar.f24646e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                gVar = new g(dVar);
            }
        } else {
            gVar = new g(dVar);
        }
        Object obj = gVar.f24644c;
        Object objE = Bb.b.e();
        int i11 = gVar.f24646e;
        if (i11 == 0) {
            p293vb.s.b(obj);
            this.f24565c.b(str);
            it = list.iterator();
            kVar = this;
        } else {
            if (i11 != 1 && i11 != 2 && i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) gVar.f24643b;
            kVar = (k) gVar.f24642a;
            p293vb.s.b(obj);
        }
        while (it.hasNext()) {
            com.onesignal.inAppMessages.internal.f fVar = (com.onesignal.inAppMessages.internal.f) it.next();
            String strA = fVar.a();
            if (fVar.c()) {
                T8.a aVar = kVar.f24570h;
                gVar.f24642a = kVar;
                gVar.f24643b = it;
                gVar.f24646e = 1;
                if (aVar.a(strA, gVar) == objE) {
                    return objE;
                }
            } else if (fVar.b() > 0.0f) {
                T8.a aVar2 = kVar.f24570h;
                float fB = fVar.b();
                gVar.f24642a = kVar;
                gVar.f24643b = it;
                gVar.f24646e = 2;
                if (aVar2.d(strA, fB, gVar) == objE) {
                    return objE;
                }
            } else {
                T8.a aVar3 = kVar.f24570h;
                gVar.f24642a = kVar;
                gVar.f24643b = it;
                gVar.f24646e = 3;
                if (aVar3.c(strA, gVar) == objE) {
                    return objE;
                }
            }
        }
        return H.f36859a;
    }

    @Override // p093g8.a
    public void A(a message, com.onesignal.inAppMessages.internal.g page) {
        kotlin.jvm.internal.q.g(message, "message");
        kotlin.jvm.internal.q.g(page, "page");
        if (message.k()) {
            return;
        }
        com.onesignal.common.threading.c.d(new q(message, page, null));
    }

    @Override // p023b8.j
    public void B(p023b8.c listener) {
        kotlin.jvm.internal.q.g(listener, "listener");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.removeClickListener(listener: " + listener + ')', null, 2, null);
        this.f24585w.k(listener);
    }

    @Override // p023b8.j
    public void C(p023b8.c listener) {
        kotlin.jvm.internal.q.g(listener, "listener");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.addClickListener(listener: " + listener + ')', null, 2, null);
        this.f24585w.B(listener);
    }

    @Override // com.onesignal.user.internal.subscriptions.a
    public void D(p080f9.e subscription) {
        kotlin.jvm.internal.q.g(subscription, "subscription");
    }

    @Override // com.onesignal.user.internal.subscriptions.a
    public void E(p080f9.e subscription, com.onesignal.common.modeling.h args) {
        kotlin.jvm.internal.q.g(subscription, "subscription");
        kotlin.jvm.internal.q.g(args, "args");
        if ((subscription instanceof p080f9.b) && kotlin.jvm.internal.q.b(args.d(), "id")) {
            x0();
        }
    }

    @Override // p023b8.j
    public boolean G() {
        return this.f24571i.d();
    }

    @Override // com.onesignal.common.modeling.e
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public void M(com.onesignal.core.internal.config.a model, String tag) {
        kotlin.jvm.internal.q.g(model, "model");
        kotlin.jvm.internal.q.g(tag, "tag");
        x0();
    }

    @Override // p023b8.j
    public void a(Map triggers) {
        kotlin.jvm.internal.q.g(triggers, "triggers");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.addTriggers(triggers: " + triggers + ')', null, 2, null);
        for (Map.Entry entry : triggers.entrySet()) {
            g((String) entry.getKey(), (String) entry.getValue());
        }
    }

    @Override // p023b8.j
    public void b(p023b8.g listener) {
        kotlin.jvm.internal.q.g(listener, "listener");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.addLifecycleListener(listener: " + listener + ')', null, 2, null);
        this.f24584v.B(listener);
    }

    @Override // p093g8.a
    public void c(a message) {
        kotlin.jvm.internal.q.g(message, "message");
        if (this.f24584v.i()) {
            this.f24584v.h(new s(message));
        } else {
            com.onesignal.debug.internal.logging.a.v("InAppMessagesManager.onMessageWasDisplayed: inAppMessageLifecycleHandler is null", null, 2, null);
        }
        if (message.k() || this.f24588z.contains(message.a())) {
            return;
        }
        this.f24588z.add(message.a());
        String strA = p051d8.a.f27503a.a(message, this.f24579q);
        if (strA == null) {
            return;
        }
        com.onesignal.common.threading.c.d(new t(strA, message, null));
    }

    @Override // com.onesignal.common.modeling.e
    public void d(com.onesignal.common.modeling.h args, String tag) {
        kotlin.jvm.internal.q.g(args, "args");
        kotlin.jvm.internal.q.g(tag, "tag");
        if (kotlin.jvm.internal.q.b(args.e(), "appId")) {
            x0();
        }
    }

    @Override // p093g8.a
    public void e(a message, c action) {
        kotlin.jvm.internal.q.g(message, "message");
        kotlin.jvm.internal.q.g(action, "action");
        com.onesignal.common.threading.c.d(new o(action, message, this, null));
    }

    @Override // com.onesignal.inAppMessages.internal.triggers.b
    public void f(String triggerId) {
        kotlin.jvm.internal.q.g(triggerId, "triggerId");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.onTriggerCompleted: called with triggerId: " + triggerId, null, 2, null);
        new HashSet().add(triggerId);
    }

    @Override // p023b8.j
    public void g(String key, String value) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(value, "value");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.addTrigger(key: " + key + ", value: " + value + ')', null, 2, null);
        synchronized (this.f24561R) {
            try {
                if (!this.f24560Q) {
                    com.onesignal.debug.internal.logging.a.v("InAppMessagesManager: Tracking trigger added early on cold start: " + key, null, 2, null);
                    this.f24561R.add(key);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.onesignal.inAppMessages.internal.triggers.c cVar = (com.onesignal.inAppMessages.internal.triggers.c) this.f24576n.i(key);
        if (cVar != null) {
            cVar.Y0(value);
            return;
        }
        com.onesignal.inAppMessages.internal.triggers.c cVar2 = new com.onesignal.inAppMessages.internal.triggers.c();
        cVar2.v0(key);
        cVar2.X0(key);
        cVar2.Y0(value);
        com.onesignal.common.modeling.b.a.b(this.f24576n, cVar2, null, 2, null);
    }

    @Override // com.onesignal.session.internal.session.a
    public void h(long j10) {
    }

    @Override // com.onesignal.session.internal.session.a
    public void i() {
    }

    @Override // L7.e
    public void j() {
    }

    @Override // com.onesignal.inAppMessages.internal.triggers.b
    public void k(String triggerId) {
        kotlin.jvm.internal.q.g(triggerId, "triggerId");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.onTriggerConditionChanged()", null, 2, null);
        G0(AbstractC2399p.e(triggerId), false);
        com.onesignal.common.threading.c.c(new x(null));
    }

    @Override // p023b8.j
    public void l(boolean z10) {
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.setPaused(value: " + z10 + ')', null, 2, null);
        boolean zD = this.f24571i.d();
        this.f24571i.h(z10);
        if (z10 && this.f24571i.b() != null) {
            com.onesignal.common.threading.c.e(new y(null));
        }
        if (!zD || z10) {
            return;
        }
        com.onesignal.common.threading.c.c(new z(null));
    }

    @Override // com.onesignal.user.internal.jwt.a
    public void m(String externalId) {
        kotlin.jvm.internal.q.g(externalId, "externalId");
        String str = this.f24558H;
        F7.b bVar = this.f24559I;
        if (str == null || !kotlin.jvm.internal.q.b(str, externalId) || bVar == null) {
            return;
        }
        this.f24558H = null;
        this.f24559I = null;
        com.onesignal.debug.internal.logging.a.k("InAppMessagesManager: JWT refreshed for " + externalId + ", retrying IAM fetch", null, 2, null);
        com.onesignal.common.threading.c.d(new n(bVar, null));
    }

    @Override // p023b8.j
    public void n(p023b8.g listener) {
        kotlin.jvm.internal.q.g(listener, "listener");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.removeLifecycleListener(listener: " + listener + ')', null, 2, null);
        this.f24584v.k(listener);
    }

    @Override // p023b8.j
    public void o() {
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.clearTriggers()", null, 2, null);
        synchronized (this.f24561R) {
            try {
                if (!this.f24560Q) {
                    this.f24561R.clear();
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.onesignal.common.modeling.b.a.c(this.f24576n, null, 1, null);
    }

    @Override // p093g8.a
    public void p(a message) {
        kotlin.jvm.internal.q.g(message, "message");
        if (this.f24584v.i()) {
            this.f24584v.h(new u(message));
        } else {
            com.onesignal.debug.internal.logging.a.v("InAppMessagesManager.onMessageWillDismiss: inAppMessageLifecycleHandler is null", null, 2, null);
        }
    }

    @Override // p093g8.a
    public void q(a message) {
        kotlin.jvm.internal.q.g(message, "message");
        if (this.f24584v.i()) {
            this.f24584v.h(new v(message));
        } else {
            com.onesignal.debug.internal.logging.a.v("InAppMessagesManager.onMessageWillDisplay: inAppMessageLifecycleHandler is null", null, 2, null);
        }
    }

    @Override // p023b8.j
    public void r(Collection keys) {
        kotlin.jvm.internal.q.g(keys, "keys");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.removeTriggers(keys: " + keys + ')', null, 2, null);
        Iterator it = keys.iterator();
        while (it.hasNext()) {
            x((String) it.next());
        }
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        Set setB = this.f24572j.b();
        if (setB != null) {
            this.f24587y.addAll(setB);
        }
        Long lI = this.f24572j.i();
        if (lI != null) {
            this.f24571i.g(lI);
        }
        this.f24569g.B(this);
        this.f24566d.B(this);
        this.f24578p.B(this);
        this.f24575m.B(this);
        this.f24564b.B(this);
        this.f24563a.j(this);
        this.f24568f.B(this.f24562S);
        this.f24582t.b(this);
        com.onesignal.common.threading.c.d(new E(null));
    }

    @Override // p093g8.a
    public void t(a message, c action) {
        kotlin.jvm.internal.q.g(message, "message");
        kotlin.jvm.internal.q.g(action, "action");
        com.onesignal.common.threading.c.d(new p(action, message, this, null));
    }

    @Override // com.onesignal.user.internal.subscriptions.a
    public void u(p080f9.e subscription) {
        kotlin.jvm.internal.q.g(subscription, "subscription");
    }

    @Override // L7.e
    public void v(boolean z10) {
    }

    @Override // p093g8.a
    public void w(a message) {
        kotlin.jvm.internal.q.g(message, "message");
        com.onesignal.common.threading.c.d(new r(message, null));
    }

    @Override // p023b8.j
    public void x(String key) {
        kotlin.jvm.internal.q.g(key, "key");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.removeTrigger(key: " + key + ')', null, 2, null);
        synchronized (this.f24561R) {
            try {
                if (!this.f24560Q) {
                    this.f24561R.remove(key);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.onesignal.common.modeling.b.a.e(this.f24576n, key, null, 2, null);
    }

    @Override // com.onesignal.session.internal.session.a
    public void y() {
        Iterator it = this.f24555E.iterator();
        while (it.hasNext()) {
            ((a) it.next()).r(false);
        }
        x0();
    }

    @Override // com.onesignal.inAppMessages.internal.triggers.b
    public void z(String newTriggerKey) {
        kotlin.jvm.internal.q.g(newTriggerKey, "newTriggerKey");
        com.onesignal.debug.internal.logging.a.d("InAppMessagesManager.onTriggerChanged(newTriggerKey: " + newTriggerKey + ')', null, 2, null);
        G0(AbstractC2399p.e(newTriggerKey), true);
        com.onesignal.common.threading.c.c(new w(null));
    }
}
