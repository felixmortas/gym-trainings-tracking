package com.onesignal.core.internal.operations.impl;

import Tb.AbstractC0932i;
import Tb.AbstractC0961x;
import Tb.InterfaceC0957v;
import Tb.J;
import Tb.K;
import Tb.U;
import Tb.U0;
import Tb.a1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements U7.e, com.onesignal.core.internal.startup.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.core.internal.operations.impl.a f24022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f24023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X7.a f24024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p038c9.a f24025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f24026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f24027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Lazy f24028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f24029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f24030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.onesignal.common.threading.e f24031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.onesignal.common.threading.e f24032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24033l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC0957v f24034m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f24035n;

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24042a;

        static {
            int[] iArr = new int[U7.b.values().length];
            try {
                iArr[U7.b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U7.b.FAIL_UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U7.b.FAIL_NORETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U7.b.FAIL_CONFLICT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[U7.b.SUCCESS_STARTING_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[U7.b.FAIL_RETRY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[U7.b.FAIL_PAUSE_OPREPO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f24042a = iArr;
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24043a;

        d(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new d(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((d) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24043a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            com.onesignal.common.threading.e eVar = b.this.f24032k;
            this.f24043a = 1;
            Object objA = eVar.a(this);
            return objA == objE ? objE : objA;
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f24046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24047c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24049e;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24047c = obj;
            this.f24049e |= androidx.customview.widget.a.INVALID_ID;
            return b.this.l(0L, this);
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24050a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ U7.f f24052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f24053d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(U7.f fVar, boolean z10, Ab.d dVar) {
            super(2, dVar);
            this.f24052c = fVar;
            this.f24053d = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new f(this.f24052c, this.f24053d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((f) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24050a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            b bVar = b.this;
            b.v(bVar, new C0411b(this.f24052c, null, bVar.f24035n, 0, 10, null), this.f24053d, true, null, 8, null);
            return H.f36859a;
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24054a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ U7.f f24056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.onesignal.common.threading.e f24057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f24058e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(U7.f fVar, com.onesignal.common.threading.e eVar, boolean z10, Ab.d dVar) {
            super(2, dVar);
            this.f24056c = fVar;
            this.f24057d = eVar;
            this.f24058e = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new g(this.f24056c, this.f24057d, this.f24058e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((g) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24054a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            b bVar = b.this;
            b.v(bVar, new C0411b(this.f24056c, this.f24057d, bVar.f24035n, 0, 8, null), this.f24058e, true, null, 8, null);
            return H.f36859a;
        }
    }

    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f24063e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f24065g;

        h(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24063e = obj;
            this.f24065g |= androidx.customview.widget.a.INVALID_ID;
            return b.this.n(null, this);
        }
    }

    static final class i extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24066a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f24068c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(boolean z10, Ab.d dVar) {
            super(1, dVar);
            this.f24068c = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return b.this.new i(this.f24068c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((i) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24066a;
            if (i10 == 0) {
                s.b(obj);
                b bVar = b.this;
                this.f24066a = 1;
                if (bVar.d(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            if (this.f24068c) {
                b.this.z();
            }
            b.this.a();
            return H.f36859a;
        }
    }

    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24070b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24072d;

        j(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24070b = obj;
            this.f24072d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.y(this);
        }
    }

    static final class k extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f24073a = new k();

        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final J invoke() {
            return K.a(U0.b("OSOperationRepoScope"));
        }
    }

    static final class l extends r implements Function1 {
        l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return H.f36859a;
        }

        public final void invoke(boolean z10) {
            b.this.x(z10);
        }
    }

    static final class m extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24075a;

        m(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new m(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((m) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24075a;
            if (i10 == 0) {
                s.b(obj);
                b.this.w();
                b bVar = b.this;
                this.f24075a = 1;
                if (bVar.y(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24080d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24082f;

        n(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24080d = obj;
            this.f24082f |= androidx.customview.widget.a.INVALID_ID;
            return b.this.B(this);
        }
    }

    static final class o extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f24085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f24086d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(kotlin.jvm.internal.J j10, b bVar, Ab.d dVar) {
            super(2, dVar);
            this.f24085c = j10;
            this.f24086d = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new o(this.f24085c, this.f24086d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((o) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            kotlin.jvm.internal.J j10;
            Object objE = Bb.b.e();
            int i10 = this.f24084b;
            if (i10 == 0) {
                s.b(obj);
                kotlin.jvm.internal.J j11 = this.f24085c;
                com.onesignal.common.threading.e eVar = this.f24086d.f24031j;
                this.f24083a = j11;
                this.f24084b = 1;
                Object objA = eVar.a(this);
                if (objA == objE) {
                    return objE;
                }
                j10 = j11;
                obj = objA;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = (kotlin.jvm.internal.J) this.f24083a;
                s.b(obj);
            }
            j10.f30994a = obj;
            return H.f36859a;
        }
    }

    public b(List<? extends U7.d> executors, com.onesignal.core.internal.operations.impl.a _operationModelStore, com.onesignal.core.internal.config.b _configModelStore, X7.a _time, p038c9.a _newRecordState, com.onesignal.user.internal.jwt.c _jwtTokenStore, com.onesignal.core.internal.config.impl.c _identityVerificationService) {
        q.g(executors, "executors");
        q.g(_operationModelStore, "_operationModelStore");
        q.g(_configModelStore, "_configModelStore");
        q.g(_time, "_time");
        q.g(_newRecordState, "_newRecordState");
        q.g(_jwtTokenStore, "_jwtTokenStore");
        q.g(_identityVerificationService, "_identityVerificationService");
        this.f24022a = _operationModelStore;
        this.f24023b = _configModelStore;
        this.f24024c = _time;
        this.f24025d = _newRecordState;
        this.f24026e = _jwtTokenStore;
        this.f24027f = _identityVerificationService;
        this.f24028g = p293vb.k.a(k.f24073a);
        this.f24030i = new ArrayList();
        this.f24031j = new com.onesignal.common.threading.e();
        this.f24032k = new com.onesignal.common.threading.e();
        this.f24034m = AbstractC0961x.b(null, 1, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (U7.d dVar : executors) {
            Iterator it = dVar.b().iterator();
            while (it.hasNext()) {
                linkedHashMap.put((String) it.next(), dVar);
            }
        }
        this.f24029h = linkedHashMap;
    }

    private final boolean A(U7.f fVar) {
        boolean z10 = false;
        if (!this.f24027f.b() || (fVar instanceof p010a9.f)) {
            return false;
        }
        if (((com.onesignal.core.internal.config.a) this.f24023b.a()).getUseIdentityVerification$com_onesignal_core() == com.onesignal.user.internal.jwt.b.REQUIRED && fVar.getExternalId() == null) {
            z10 = true;
        }
        if (z10) {
            com.onesignal.debug.internal.logging.a.d("OperationRepo: suppressing anonymous op under IV-required: " + fVar, null, 2, null);
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
    
        if (r11 == r1) goto L25;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009c -> B:26:0x009f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(Ab.d r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.onesignal.core.internal.operations.impl.b.n
            if (r0 == 0) goto L13
            r0 = r11
            com.onesignal.core.internal.operations.impl.b$n r0 = (com.onesignal.core.internal.operations.impl.b.n) r0
            int r1 = r0.f24082f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24082f = r1
            goto L18
        L13:
            com.onesignal.core.internal.operations.impl.b$n r0 = new com.onesignal.core.internal.operations.impl.b$n
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f24080d
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f24082f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r2 = r0.f24078b
            kotlin.jvm.internal.J r2 = (kotlin.jvm.internal.J) r2
            java.lang.Object r4 = r0.f24077a
            com.onesignal.core.internal.operations.impl.b r4 = (com.onesignal.core.internal.operations.impl.b) r4
            p293vb.s.b(r11)
            goto L9f
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3c:
            java.lang.Object r2 = r0.f24079c
            kotlin.jvm.internal.J r2 = (kotlin.jvm.internal.J) r2
            java.lang.Object r4 = r0.f24078b
            kotlin.jvm.internal.J r4 = (kotlin.jvm.internal.J) r4
            java.lang.Object r5 = r0.f24077a
            com.onesignal.core.internal.operations.impl.b r5 = (com.onesignal.core.internal.operations.impl.b) r5
            p293vb.s.b(r11)
            goto L67
        L4c:
            p293vb.s.b(r11)
            kotlin.jvm.internal.J r2 = new kotlin.jvm.internal.J
            r2.<init>()
            com.onesignal.common.threading.e r11 = r10.f24031j
            r0.f24077a = r10
            r0.f24078b = r2
            r0.f24079c = r2
            r0.f24082f = r4
            java.lang.Object r11 = r11.a(r0)
            if (r11 != r1) goto L65
            goto L9e
        L65:
            r5 = r10
            r4 = r2
        L67:
            r2.f30994a = r11
            com.onesignal.core.internal.config.b r11 = r5.f24023b
            com.onesignal.common.modeling.g r11 = r11.a()
            com.onesignal.core.internal.config.a r11 = (com.onesignal.core.internal.config.a) r11
            long r6 = r11.getOpRepoExecutionInterval()
            java.lang.Object r11 = r4.f30994a
            com.onesignal.core.internal.operations.impl.b$a r11 = (com.onesignal.core.internal.operations.impl.b.a) r11
            long r8 = r11.b()
            long r6 = r6 - r8
            r2 = r4
            r4 = r5
        L80:
            java.lang.Object r11 = r2.f30994a
            com.onesignal.core.internal.operations.impl.b$a r11 = (com.onesignal.core.internal.operations.impl.b.a) r11
            boolean r11 = r11.a()
            if (r11 != 0) goto Laf
            com.onesignal.core.internal.operations.impl.b$o r11 = new com.onesignal.core.internal.operations.impl.b$o
            r5 = 0
            r11.<init>(r2, r4, r5)
            r0.f24077a = r4
            r0.f24078b = r2
            r0.f24079c = r5
            r0.f24082f = r3
            java.lang.Object r11 = Tb.a1.d(r6, r11, r0)
            if (r11 != r1) goto L9f
        L9e:
            return r1
        L9f:
            if (r11 != 0) goto La2
            goto Laf
        La2:
            com.onesignal.core.internal.config.b r11 = r4.f24023b
            com.onesignal.common.modeling.g r11 = r11.a()
            com.onesignal.core.internal.config.a r11 = (com.onesignal.core.internal.config.a) r11
            long r6 = r11.getOpRepoExecutionInterval()
            goto L80
        Laf:
            vb.H r11 = p293vb.H.f36859a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.operations.impl.b.B(Ab.d):java.lang.Object");
    }

    private final void m(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.onesignal.common.modeling.b.a.e(this.f24022a, ((C0411b) it.next()).b().getId(), null, 2, null);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.onesignal.common.threading.e eVarD = ((C0411b) it2.next()).d();
            if (eVarD != null) {
                eVarD.b(Boolean.FALSE);
            }
        }
    }

    private final int o() {
        int i10 = this.f24035n;
        if (i10 == 0) {
            return 0;
        }
        return i10 - 1;
    }

    private final List p(C0411b c0411b) throws Exception {
        List listP = AbstractC2399p.p(c0411b);
        if (c0411b.b().getGroupComparisonType() != U7.c.NONE) {
            String createComparisonKey = c0411b.b().getGroupComparisonType() == U7.c.CREATE ? c0411b.b().getCreateComparisonKey() : c0411b.b().getModifyComparisonKey();
            for (C0411b c0411b2 : AbstractC2399p.F0(this.f24030i)) {
                String createComparisonKey2 = c0411b.b().getGroupComparisonType() == U7.c.CREATE ? c0411b2.b().getCreateComparisonKey() : c0411b2.b().getModifyComparisonKey();
                if (q.b(createComparisonKey2, "") && q.b(createComparisonKey, "")) {
                    throw new Exception("Both comparison keys can not be blank!");
                }
                if (this.f24025d.b(c0411b2.b().getApplyToRecordId()) && q.b(createComparisonKey2, createComparisonKey)) {
                    this.f24030i.remove(c0411b2);
                    listP.add(c0411b2);
                }
            }
        }
        return listP;
    }

    private final J t() {
        return (J) this.f24028g.getValue();
    }

    private final void u(C0411b c0411b, boolean z10, boolean z11, Integer num) {
        Object next;
        synchronized (this.f24030i) {
            try {
                List list = this.f24030i;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (q.b(((C0411b) it.next()).b().getId(), c0411b.b().getId())) {
                            com.onesignal.debug.internal.logging.a.d("OperationRepo: internalEnqueue - operation.id: " + c0411b.b().getId() + " already exists in the queue.", null, 2, null);
                            return;
                        }
                    }
                }
                U7.f fVarB = c0411b.b();
                if (fVarB instanceof p010a9.f) {
                    Iterator it2 = this.f24030i.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        C0411b c0411b2 = (C0411b) next;
                        if ((c0411b2.b() instanceof p010a9.f) && q.b(((p010a9.f) c0411b2.b()).getOnesignalId(), ((p010a9.f) fVarB).getOnesignalId())) {
                            break;
                        }
                    }
                    C0411b c0411b3 = (C0411b) next;
                    if (c0411b3 != null) {
                        U7.f fVarB2 = c0411b3.b();
                        q.e(fVarB2, "null cannot be cast to non-null type com.onesignal.user.internal.operations.LoginUserOperation");
                        p010a9.f fVar = (p010a9.f) fVarB2;
                        String existingOnesignalId = ((p010a9.f) fVarB).getExistingOnesignalId();
                        if (existingOnesignalId == null || com.onesignal.common.c.f23648a.b(existingOnesignalId) || fVar.getExistingOnesignalId() != null) {
                            com.onesignal.debug.internal.logging.a.d("OperationRepo: internalEnqueue - LoginUserOperation for onesignalId: " + ((p010a9.f) fVarB).getOnesignalId() + " already exists in the queue.", null, 2, null);
                        } else {
                            com.onesignal.debug.internal.logging.a.d("OperationRepo: internalEnqueue - merging existingOnesignalId=" + existingOnesignalId + " into queued LoginUserOperation for onesignalId: " + ((p010a9.f) fVarB).getOnesignalId() + com.amazon.a.a.o.c.a.b.f17916a, null, 2, null);
                            fVar.b1(existingOnesignalId);
                        }
                        if (c0411b.d() == null || c0411b3.d() != null) {
                            com.onesignal.common.threading.e eVarD = c0411b.d();
                            if (eVarD != null) {
                                eVarD.b(Boolean.TRUE);
                            }
                        } else {
                            c0411b3.f(c0411b.d());
                        }
                        if (!z11) {
                            com.onesignal.common.modeling.b.a.e(this.f24022a, c0411b.b().getId(), null, 2, null);
                        }
                        return;
                    }
                }
                if (num != null) {
                    this.f24030i.add(num.intValue(), c0411b);
                } else {
                    this.f24030i.add(c0411b);
                }
                if (z11) {
                    com.onesignal.common.modeling.b.a.b(this.f24022a, c0411b.b(), null, 2, null);
                }
                H h10 = H.f36859a;
                this.f24031j.b(new a(z10, 0L));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* synthetic */ void v(b bVar, C0411b c0411b, boolean z10, boolean z11, Integer num, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            num = null;
        }
        bVar.u(c0411b, z10, z11, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x006d A[PHI: r2
      0x006d: PHI (r2v4 com.onesignal.core.internal.operations.impl.b) = 
      (r2v2 com.onesignal.core.internal.operations.impl.b)
      (r2v3 com.onesignal.core.internal.operations.impl.b)
      (r2v5 com.onesignal.core.internal.operations.impl.b)
      (r2v11 com.onesignal.core.internal.operations.impl.b)
     binds: [B:24:0x0068, B:44:0x00e1, B:49:0x00ef, B:17:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd A[PHI: r2
      0x00cd: PHI (r2v3 com.onesignal.core.internal.operations.impl.b) = (r2v4 com.onesignal.core.internal.operations.impl.b), (r2v9 com.onesignal.core.internal.operations.impl.b) binds: [B:41:0x00ca, B:18:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e1 -> B:25:0x006d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ec -> B:49:0x00ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object y(Ab.d r12) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.operations.impl.b.y(Ab.d):java.lang.Object");
    }

    @Override // U7.e
    public void a() {
        int i10 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        long j10 = 0;
        this.f24032k.b(new a(true, j10, i10, defaultConstructorMarker));
        this.f24031j.b(new a(false, j10, i10, defaultConstructorMarker));
    }

    @Override // U7.e
    public Object b(U7.f fVar, boolean z10, Ab.d dVar) {
        if (A(fVar)) {
            return kotlin.coroutines.jvm.internal.b.a(false);
        }
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "OperationRepo.enqueueAndWait(operation: " + fVar + ", force: " + z10 + ')');
        String string = UUID.randomUUID().toString();
        q.f(string, "toString(...)");
        fVar.v0(string);
        com.onesignal.common.threading.e eVar = new com.onesignal.common.threading.e();
        AbstractC0932i.d(t(), null, null, new g(fVar, eVar, z10, null), 3, null);
        return eVar.a(dVar);
    }

    @Override // U7.e
    public boolean c(Pb.c type) {
        boolean z10;
        q.g(type, "type");
        synchronized (this.f24030i) {
            try {
                List list = this.f24030i;
                z10 = false;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (type.a(((C0411b) it.next()).b())) {
                            z10 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // U7.e
    public Object d(Ab.d dVar) {
        Object objV = this.f24034m.v(dVar);
        return objV == Bb.b.e() ? objV : H.f36859a;
    }

    @Override // U7.e
    public void e(U7.f operation, boolean z10) {
        q.g(operation, "operation");
        if (A(operation)) {
            return;
        }
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "OperationRepo.enqueue(operation: " + operation + ", flush: " + z10 + ')');
        String string = UUID.randomUUID().toString();
        q.f(string, "toString(...)");
        operation.v0(string);
        AbstractC0932i.d(t(), null, null, new f(operation, z10, null), 3, null);
    }

    public final Object k(int i10, Integer num, Ab.d dVar) {
        com.onesignal.debug.internal.logging.a.d("retryAfterSeconds: " + num, null, 2, null);
        long jMax = Math.max(((long) i10) * ((com.onesignal.core.internal.config.a) this.f24023b.a()).getOpRepoDefaultFailRetryBackoff(), (num != null ? num.intValue() : 0L) * ((long) 1000));
        if (jMax < 1) {
            return H.f36859a;
        }
        com.onesignal.debug.internal.logging.a.d("Operations being delay for: " + jMax + " ms", null, 2, null);
        Object objD = a1.d(jMax, new d(null), dVar);
        return objD == Bb.b.e() ? objD : H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(long j10, Ab.d dVar) {
        e eVar;
        b bVar;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i10 = eVar.f24049e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f24049e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        Object obj = eVar.f24047c;
        Object objE = Bb.b.e();
        int i11 = eVar.f24049e;
        if (i11 == 0) {
            s.b(obj);
            eVar.f24045a = this;
            eVar.f24046b = j10;
            eVar.f24049e = 1;
            if (U.a(j10, eVar) == objE) {
                return objE;
            }
            bVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = eVar.f24046b;
            bVar = (b) eVar.f24045a;
            s.b(obj);
        }
        synchronized (bVar.f24030i) {
            if (!bVar.f24030i.isEmpty()) {
                bVar.f24031j.b(new a(false, j10));
            }
        }
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0231 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0245 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x025e A[Catch: all -> 0x026f, TryCatch #9 {all -> 0x026f, blocks: (B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:193:0x024f, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x027f A[Catch: all -> 0x026f, LOOP:8: B:121:0x0279->B:123:0x027f, LOOP_END, TryCatch #9 {all -> 0x026f, blocks: (B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:193:0x024f, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0292 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ab A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x02c2 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02db A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02e5 A[Catch: all -> 0x0112, LOOP:9: B:137:0x02df->B:139:0x02e5, LOOP_END, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0304 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x031e A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0333 A[Catch: all -> 0x0375, LOOP:3: B:151:0x032d->B:153:0x0333, LOOP_END, TryCatch #2 {all -> 0x0375, blocks: (B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377), top: B:180:0x0321, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0395  */
    /* JADX WARN: Code duplicated, block: B:167:0x039c A[Catch: all -> 0x03b8, TRY_LEAVE, TryCatch #5 {all -> 0x03b8, blocks: (B:165:0x0396, B:167:0x039c), top: B:186:0x0396 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0321 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x01a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x024f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0100 A[Catch: all -> 0x0112, LOOP:0: B:48:0x00fa->B:50:0x0100, LOOP_END, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0124 A[Catch: all -> 0x0136, LOOP:1: B:56:0x011e->B:58:0x0124, LOOP_END, TryCatch #4 {all -> 0x0136, blocks: (B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138), top: B:184:0x0118, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x014d A[Catch: all -> 0x0112, LOOP:2: B:64:0x0147->B:66:0x014d, LOOP_END, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    /* JADX WARN: Code duplicated, block: B:72:0x0172 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0192 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b7 A[Catch: all -> 0x01d6, LOOP:5: B:81:0x01b1->B:83:0x01b7, LOOP_END, TryCatch #3 {all -> 0x01d6, blocks: (B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8), top: B:182:0x01a9, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01df A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:45:0x00d6, B:47:0x00f6, B:48:0x00fa, B:50:0x0100, B:53:0x0115, B:54:0x0117, B:62:0x013a, B:63:0x013b, B:64:0x0147, B:66:0x014d, B:67:0x0159, B:68:0x015a, B:69:0x015b, B:70:0x016d, B:146:0x0318, B:148:0x031e, B:149:0x0320, B:157:0x0379, B:159:0x037b, B:160:0x037c, B:161:0x037d, B:72:0x0172, B:73:0x018c, B:75:0x0192, B:77:0x019e, B:78:0x01a6, B:79:0x01a8, B:87:0x01da, B:89:0x01dd, B:90:0x01de, B:91:0x01df, B:92:0x01f6, B:103:0x022c, B:105:0x022f, B:106:0x0230, B:107:0x0231, B:109:0x0245, B:110:0x024c, B:111:0x024e, B:125:0x028d, B:127:0x0290, B:128:0x0291, B:129:0x0292, B:130:0x02ab, B:132:0x02b3, B:135:0x02c2, B:136:0x02db, B:137:0x02df, B:139:0x02e5, B:140:0x02fa, B:141:0x02fe, B:143:0x0304, B:145:0x0310, B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a, B:150:0x0321, B:151:0x032d, B:153:0x0333, B:156:0x0377, B:80:0x01a9, B:81:0x01b1, B:83:0x01b7, B:86:0x01d8, B:55:0x0118, B:56:0x011e, B:58:0x0124, B:61:0x0138, B:112:0x024f, B:113:0x0258, B:115:0x025e, B:117:0x026b, B:120:0x0271, B:121:0x0279, B:123:0x027f, B:124:0x028b), top: B:179:0x00d6, inners: #0, #2, #3, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0205 A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a), top: B:177:0x01f7, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x021b A[Catch: all -> 0x0222, TryCatch #0 {all -> 0x0222, blocks: (B:93:0x01f7, B:94:0x01ff, B:96:0x0205, B:98:0x021b, B:101:0x0224, B:102:0x022a), top: B:177:0x01f7, outer: #1 }] */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03b5, code lost:
    
        if (r7.l(r5, r3) == r4) goto L169;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x0292, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:135:0x02c2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0172, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x01df, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(java.util.List r25, Ab.d r26) {
        /*
            Method dump skipped, instruction units count: 1032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.operations.impl.b.n(java.util.List, Ab.d):java.lang.Object");
    }

    public final List q(int i10) {
        Object next;
        List listP = null;
        if (((com.onesignal.core.internal.config.a) this.f24023b.a()).getUseIdentityVerification$com_onesignal_core() == com.onesignal.user.internal.jwt.b.UNKNOWN) {
            return null;
        }
        boolean zB = this.f24027f.b();
        boolean zA = this.f24027f.a();
        synchronized (this.f24030i) {
            try {
                Iterator it = this.f24030i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    C0411b c0411b = (C0411b) next;
                    if (c0411b.b().getCanStartExecute() && this.f24025d.b(c0411b.b().getApplyToRecordId()) && c0411b.a() <= i10 && (!zB || com.onesignal.core.internal.operations.impl.c.b(this, this.f24026e, c0411b.b(), zA))) {
                        break;
                        break;
                    }
                }
                C0411b c0411b2 = (C0411b) next;
                if (c0411b2 != null) {
                    this.f24030i.remove(c0411b2);
                    listP = p(c0411b2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listP;
    }

    public final List r() {
        return this.f24030i;
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f24033l = false;
        this.f24027f.e(new l());
        AbstractC0932i.d(t(), null, null, new m(null), 3, null);
    }

    public final void w() {
        this.f24022a.R();
        Iterator it = AbstractC2399p.s0(this.f24022a.j()).iterator();
        while (it.hasNext()) {
            u(new C0411b((U7.f) it.next(), null, this.f24035n, 0, 10, null), false, false, 0);
        }
        this.f24034m.b0(H.f36859a);
    }

    public final void x(boolean z10) {
        com.onesignal.common.threading.c.d(new i(z10, null));
    }

    public final void z() {
        ArrayList arrayList;
        synchronized (this.f24030i) {
            try {
                List list = this.f24030i;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((C0411b) obj).b().getExternalId() == null) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    com.onesignal.common.threading.e eVarD = ((C0411b) it.next()).d();
                    if (eVarD != null) {
                        eVarD.b(Boolean.FALSE);
                    }
                }
                this.f24030i.removeAll(arrayList2);
                Iterator it2 = this.f24030i.iterator();
                while (it2.hasNext()) {
                    U7.f fVarB = ((C0411b) it2.next()).b();
                    if ((fVarB instanceof p010a9.f) && ((p010a9.f) fVarB).getExistingOnesignalId() != null) {
                        com.onesignal.debug.internal.logging.a.d("OperationRepo: cleared existingOnesignalId on LoginUserOperation (was " + ((p010a9.f) fVarB).getExistingOnesignalId() + ')', null, 2, null);
                        ((p010a9.f) fVarB).b1(null);
                    }
                }
                com.onesignal.debug.internal.logging.a.d("OperationRepo: removeOperationsWithoutExternalId removed " + arrayList2.size() + " of " + (arrayList2.size() + this.f24030i.size()) + " operations", null, 2, null);
                arrayList = new ArrayList(AbstractC2399p.u(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((C0411b) it3.next()).b().getId());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            com.onesignal.common.modeling.b.a.e(this.f24022a, (String) it4.next(), null, 2, null);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f24036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f24037b;

        public a(boolean z10, long j10) {
            this.f24036a = z10;
            this.f24037b = j10;
        }

        public final boolean a() {
            return this.f24036a;
        }

        public final long b() {
            return this.f24037b;
        }

        public /* synthetic */ a(boolean z10, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, (i10 & 2) != 0 ? 0L : j10);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.operations.impl.b$b, reason: collision with other inner class name */
    public static final class C0411b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final U7.f f24038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.onesignal.common.threading.e f24039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f24040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24041d;

        public C0411b(U7.f operation, com.onesignal.common.threading.e eVar, int i10, int i11) {
            q.g(operation, "operation");
            this.f24038a = operation;
            this.f24039b = eVar;
            this.f24040c = i10;
            this.f24041d = i11;
        }

        public final int a() {
            return this.f24040c;
        }

        public final U7.f b() {
            return this.f24038a;
        }

        public final int c() {
            return this.f24041d;
        }

        public final com.onesignal.common.threading.e d() {
            return this.f24039b;
        }

        public final void e(int i10) {
            this.f24041d = i10;
        }

        public final void f(com.onesignal.common.threading.e eVar) {
            this.f24039b = eVar;
        }

        public String toString() {
            return "bucket:" + this.f24040c + ", retries:" + this.f24041d + ", operation:" + this.f24038a + '\n';
        }

        public /* synthetic */ C0411b(U7.f fVar, com.onesignal.common.threading.e eVar, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(fVar, (i12 & 2) != 0 ? null : eVar, i10, (i12 & 8) != 0 ? 0 : i11);
        }
    }
}
