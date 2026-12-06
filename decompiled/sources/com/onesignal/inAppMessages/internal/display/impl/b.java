package com.onesignal.inAppMessages.internal.display.impl;

import Rb.m;
import Tb.AbstractC0928g;
import Tb.G0;
import Tb.J;
import Tb.Y;
import android.app.Activity;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements p065e8.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f24384j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f24385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p093g8.b f24386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p134j8.a f24387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p037c8.b f24388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final R8.a f24389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f24390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final S7.a f24391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final X7.a f24392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f24393i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.b$b, reason: collision with other inner class name */
    static final class C0424b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24396c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24398e;

        C0424b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24396c = obj;
            this.f24398e |= androidx.customview.widget.a.INVALID_ID;
            return b.this.b(null, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24401c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24403e;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24401c = obj;
            this.f24403e |= androidx.customview.widget.a.INVALID_ID;
            return b.this.c(null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f24404a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24406c;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24404a = obj;
            this.f24406c |= androidx.customview.widget.a.INVALID_ID;
            return b.this.f(null, null, null, this);
        }
    }

    static final class e extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f24408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f24409c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f24410d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.onesignal.inAppMessages.internal.d f24411e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(j jVar, Activity activity, String str, com.onesignal.inAppMessages.internal.d dVar, Ab.d dVar2) {
            super(2, dVar2);
            this.f24408b = jVar;
            this.f24409c = activity;
            this.f24410d = str;
            this.f24411e = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new e(this.f24408b, this.f24409c, this.f24410d, this.f24411e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((e) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objE = Bb.b.e();
            int i10 = this.f24407a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    j jVar = this.f24408b;
                    Activity activity = this.f24409c;
                    String base64Str = this.f24410d;
                    q.f(base64Str, "$base64Str");
                    boolean zG = this.f24411e.g();
                    this.f24407a = 1;
                    if (jVar.F(activity, base64Str, zG, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            } catch (Exception e10) {
                if (e10.getMessage() != null) {
                    String message = e10.getMessage();
                    q.d(message);
                    if (m.N(message, "No WebView installed", false, 2, null)) {
                        com.onesignal.debug.internal.logging.a.j("Error setting up WebView: ", e10);
                    }
                }
                throw e10;
            }
            return H.f36859a;
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f24416e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f24418g;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24416e = obj;
            this.f24418g |= androidx.customview.widget.a.INVALID_ID;
            return b.this.g(null, null, this);
        }
    }

    public b(L7.f _applicationService, p093g8.b _lifecycle, p134j8.a _promptFactory, p037c8.b _backend, R8.a _influenceManager, com.onesignal.core.internal.config.b _configModelStore, S7.a _languageContext, X7.a _time) {
        q.g(_applicationService, "_applicationService");
        q.g(_lifecycle, "_lifecycle");
        q.g(_promptFactory, "_promptFactory");
        q.g(_backend, "_backend");
        q.g(_influenceManager, "_influenceManager");
        q.g(_configModelStore, "_configModelStore");
        q.g(_languageContext, "_languageContext");
        q.g(_time, "_time");
        this.f24385a = _applicationService;
        this.f24386b = _lifecycle;
        this.f24387c = _promptFactory;
        this.f24388d = _backend;
        this.f24389e = _influenceManager;
        this.f24390f = _configModelStore;
        this.f24391g = _languageContext;
        this.f24392h = _time;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(Activity activity, com.onesignal.inAppMessages.internal.a aVar, com.onesignal.inAppMessages.internal.d dVar, Ab.d dVar2) {
        d dVar3;
        Activity activity2;
        com.onesignal.inAppMessages.internal.d dVar4;
        if (dVar2 instanceof d) {
            dVar3 = (d) dVar2;
            int i10 = dVar3.f24406c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar3.f24406c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar3 = new d(dVar2);
            }
        } else {
            dVar3 = new d(dVar2);
        }
        Object obj = dVar3.f24404a;
        Object objE = Bb.b.e();
        int i11 = dVar3.f24406c;
        try {
            if (i11 == 0) {
                s.b(obj);
                String strA = dVar.a();
                q.d(strA);
                Charset charsetForName = Charset.forName("UTF-8");
                q.f(charsetForName, "forName(...)");
                byte[] bytes = strA.getBytes(charsetForName);
                q.f(bytes, "getBytes(...)");
                String strEncodeToString = Base64.encodeToString(bytes, 2);
                j jVar = new j(aVar, activity, dVar, this.f24386b, this.f24385a, this.f24387c);
                this.f24393i = jVar;
                if (dVar.g()) {
                    activity2 = activity;
                    dVar4 = dVar;
                    jVar.C(dVar4, activity2);
                } else {
                    activity2 = activity;
                    dVar4 = dVar;
                }
                G0 g0C = Y.c();
                e eVar = new e(jVar, activity2, strEncodeToString, dVar4, null);
                dVar3.f24406c = 1;
                if (AbstractC0928g.g(g0C, eVar, dVar3) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
        } catch (UnsupportedEncodingException e10) {
            com.onesignal.debug.internal.logging.a.e("Catch on initInAppMessage: ", e10);
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bc, code lost:
    
        if (r3.f(r11, r2, r12, r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c5, code lost:
    
        if (f(r13, r11, r12, r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e9, code lost:
    
        if (r2.g(r11, r12, r0) == r1) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(com.onesignal.inAppMessages.internal.a r11, com.onesignal.inAppMessages.internal.d r12, Ab.d r13) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.b.g(com.onesignal.inAppMessages.internal.a, com.onesignal.inAppMessages.internal.d, Ab.d):java.lang.Object");
    }

    @Override // p065e8.a
    public void a() {
        com.onesignal.debug.internal.logging.a.d("WebViewManager IAM dismissAndAwaitNextMessage lastInstance: " + this.f24393i, null, 2, null);
        j jVar = this.f24393i;
        if (jVar != null) {
            q.d(jVar);
            jVar.r();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a4, code lost:
    
        if (r2.g(r10, r11, r0) == r1) goto L24;
     */
    @Override // p065e8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(com.onesignal.inAppMessages.internal.a r10, Ab.d r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.onesignal.inAppMessages.internal.display.impl.b.C0424b
            if (r0 == 0) goto L13
            r0 = r11
            com.onesignal.inAppMessages.internal.display.impl.b$b r0 = (com.onesignal.inAppMessages.internal.display.impl.b.C0424b) r0
            int r1 = r0.f24398e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24398e = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.b$b r0 = new com.onesignal.inAppMessages.internal.display.impl.b$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f24396c
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f24398e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p293vb.s.b(r11)
            goto La7
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            java.lang.Object r10 = r0.f24395b
            com.onesignal.inAppMessages.internal.a r10 = (com.onesignal.inAppMessages.internal.a) r10
            java.lang.Object r2 = r0.f24394a
            com.onesignal.inAppMessages.internal.display.impl.b r2 = (com.onesignal.inAppMessages.internal.display.impl.b) r2
            p293vb.s.b(r11)
            goto L6c
        L41:
            p293vb.s.b(r11)
            c8.b r11 = r9.f24388d
            com.onesignal.core.internal.config.b r2 = r9.f24390f
            com.onesignal.common.modeling.g r2 = r2.a()
            com.onesignal.core.internal.config.a r2 = (com.onesignal.core.internal.config.a) r2
            java.lang.String r2 = r2.getAppId()
            java.lang.String r5 = r10.a()
            d8.a r6 = p051d8.a.f27503a
            S7.a r7 = r9.f24391g
            java.lang.String r6 = r6.a(r10, r7)
            r0.f24394a = r9
            r0.f24395b = r10
            r0.f24398e = r4
            java.lang.Object r11 = r11.d(r2, r5, r6, r0)
            if (r11 != r1) goto L6b
            goto La6
        L6b:
            r2 = r9
        L6c:
            c8.a r11 = (p037c8.a) r11
            com.onesignal.inAppMessages.internal.d r5 = r11.a()
            r6 = 0
            if (r5 == 0) goto Lac
            com.onesignal.inAppMessages.internal.d r5 = r11.a()
            kotlin.jvm.internal.q.d(r5)
            java.lang.Double r5 = r5.b()
            kotlin.jvm.internal.q.d(r5)
            double r7 = r5.doubleValue()
            r10.q(r7)
            R8.a r5 = r2.f24389e
            java.lang.String r7 = r10.a()
            r5.a(r7)
            com.onesignal.inAppMessages.internal.d r11 = r11.a()
            kotlin.jvm.internal.q.d(r11)
            r0.f24394a = r6
            r0.f24395b = r6
            r0.f24398e = r3
            java.lang.Object r10 = r2.g(r10, r11, r0)
            if (r10 != r1) goto La7
        La6:
            return r1
        La7:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r10
        Lac:
            boolean r10 = r11.b()
            if (r10 == 0) goto Lb3
            return r6
        Lb3:
            r10 = 0
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.b.b(com.onesignal.inAppMessages.internal.a, Ab.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
    
        if (r2.g(r8, r9, r0) == r1) goto L25;
     */
    @Override // p065e8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.String r8, Ab.d r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.onesignal.inAppMessages.internal.display.impl.b.c
            if (r0 == 0) goto L13
            r0 = r9
            com.onesignal.inAppMessages.internal.display.impl.b$c r0 = (com.onesignal.inAppMessages.internal.display.impl.b.c) r0
            int r1 = r0.f24403e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24403e = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.b$c r0 = new com.onesignal.inAppMessages.internal.display.impl.b$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f24401c
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f24403e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            p293vb.s.b(r9)
            goto L8b
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            java.lang.Object r8 = r0.f24400b
            com.onesignal.inAppMessages.internal.a r8 = (com.onesignal.inAppMessages.internal.a) r8
            java.lang.Object r2 = r0.f24399a
            com.onesignal.inAppMessages.internal.display.impl.b r2 = (com.onesignal.inAppMessages.internal.display.impl.b) r2
            p293vb.s.b(r9)
            goto L69
        L40:
            p293vb.s.b(r9)
            com.onesignal.inAppMessages.internal.a r9 = new com.onesignal.inAppMessages.internal.a
            X7.a r2 = r7.f24392h
            r9.<init>(r4, r2)
            c8.b r2 = r7.f24388d
            com.onesignal.core.internal.config.b r5 = r7.f24390f
            com.onesignal.common.modeling.g r5 = r5.a()
            com.onesignal.core.internal.config.a r5 = (com.onesignal.core.internal.config.a) r5
            java.lang.String r5 = r5.getAppId()
            r0.f24399a = r7
            r0.f24400b = r9
            r0.f24403e = r4
            java.lang.Object r8 = r2.e(r5, r8, r0)
            if (r8 != r1) goto L65
            goto L8a
        L65:
            r2 = r9
            r9 = r8
            r8 = r2
            r2 = r7
        L69:
            com.onesignal.inAppMessages.internal.d r9 = (com.onesignal.inAppMessages.internal.d) r9
            if (r9 != 0) goto L6f
            r4 = 0
            goto L8b
        L6f:
            java.lang.Double r5 = r9.b()
            kotlin.jvm.internal.q.d(r5)
            double r5 = r5.doubleValue()
            r8.q(r5)
            r5 = 0
            r0.f24399a = r5
            r0.f24400b = r5
            r0.f24403e = r3
            java.lang.Object r8 = r2.g(r8, r9, r0)
            if (r8 != r1) goto L8b
        L8a:
            return r1
        L8b:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.b.c(java.lang.String, Ab.d):java.lang.Object");
    }
}
