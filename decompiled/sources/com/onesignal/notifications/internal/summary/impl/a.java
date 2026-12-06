package com.onesignal.notifications.internal.summary.impl;

import L7.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements O8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E8.b f25613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F8.c f25614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N8.a f25616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final X7.a f25617f;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.summary.impl.a$a, reason: collision with other inner class name */
    static final class C0464a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f25621d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25623f;

        C0464a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25621d = obj;
            this.f25623f |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f25627d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25628e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f25629f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f25631h;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25629f = obj;
            this.f25631h |= androidx.customview.widget.a.INVALID_ID;
            return a.this.f(null, false, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25634c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25636e;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25634c = obj;
            this.f25636e |= androidx.customview.widget.a.INVALID_ID;
            return a.this.g(null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25638b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25640d;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25638b = obj;
            this.f25640d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.c(0, this);
        }
    }

    public a(f _applicationService, E8.b _dataController, F8.c _summaryNotificationDisplayer, com.onesignal.core.internal.config.b _configModelStore, N8.a _notificationRestoreProcessor, X7.a _time) {
        q.g(_applicationService, "_applicationService");
        q.g(_dataController, "_dataController");
        q.g(_summaryNotificationDisplayer, "_summaryNotificationDisplayer");
        q.g(_configModelStore, "_configModelStore");
        q.g(_notificationRestoreProcessor, "_notificationRestoreProcessor");
        q.g(_time, "_time");
        this.f25612a = _applicationService;
        this.f25613b = _dataController;
        this.f25614c = _summaryNotificationDisplayer;
        this.f25615d = _configModelStore;
        this.f25616e = _notificationRestoreProcessor;
        this.f25617f = _time;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1 A[Catch: JSONException -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0038, blocks: (B:16:0x0033, B:49:0x00f1), top: B:58:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x012c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d7, code lost:
    
        if (E8.b.a.a(r1, r14, r13, null, false, r6, 12, null) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00eb, code lost:
    
        if (r8.g(r5, r6) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0123, code lost:
    
        if (r12.b(r14, r6) == r0) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r12, boolean r13, Ab.d r14) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.summary.impl.a.f(java.lang.String, boolean, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:? A[LOOP:0: B:22:0x005e->B:31:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, Ab.d dVar) {
        c cVar;
        a aVar;
        a aVar2;
        Iterator it;
        c cVar2;
        E8.b.C0043b c0043b;
        N8.a aVar3;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f25636e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f25636e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object objG = cVar.f25634c;
        Object objE = Bb.b.e();
        int i11 = cVar.f25636e;
        if (i11 == 0) {
            s.b(objG);
            E8.b bVar = this.f25613b;
            cVar.f25632a = this;
            cVar.f25636e = 1;
            objG = bVar.g(str, cVar);
            if (objG != objE) {
                aVar = this;
            }
            return objE;
        }
        if (i11 == 1) {
            aVar = (a) cVar.f25632a;
            s.b(objG);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) cVar.f25633b;
            aVar2 = (a) cVar.f25632a;
            s.b(objG);
        }
        cVar2 = cVar;
        while (it.hasNext()) {
            c0043b = (E8.b.C0043b) it.next();
            aVar3 = aVar2.f25616e;
            cVar2.f25632a = aVar2;
            cVar2.f25633b = it;
            cVar2.f25636e = 2;
            if (N8.a.C0105a.a(aVar3, c0043b, 0, cVar2, 2, null) == objE) {
                return objE;
            }
        }
        return H.f36859a;
        aVar2 = aVar;
        it = ((List) objG).iterator();
        cVar2 = cVar;
        while (it.hasNext()) {
            c0043b = (E8.b.C0043b) it.next();
            aVar3 = aVar2.f25616e;
            cVar2.f25632a = aVar2;
            cVar2.f25633b = it;
            cVar2.f25636e = 2;
            if (N8.a.C0105a.a(aVar3, c0043b, 0, cVar2, 2, null) == objE) {
                return objE;
            }
        }
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cf, code lost:
    
        if (r11.k(r12, r0) == r1) goto L38;
     */
    @Override // O8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.lang.String r11, Ab.d r12) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.summary.impl.a.a(java.lang.String, Ab.d):java.lang.Object");
    }

    @Override // O8.a
    public Object b(String str, boolean z10, Ab.d dVar) {
        Object objF = f(str, z10, dVar);
        return objF == Bb.b.e() ? objF : H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if (r6.f(r7, true, r0) == r1) goto L24;
     */
    @Override // O8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(int r6, Ab.d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.onesignal.notifications.internal.summary.impl.a.d
            if (r0 == 0) goto L13
            r0 = r7
            com.onesignal.notifications.internal.summary.impl.a$d r0 = (com.onesignal.notifications.internal.summary.impl.a.d) r0
            int r1 = r0.f25640d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25640d = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.summary.impl.a$d r0 = new com.onesignal.notifications.internal.summary.impl.a$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f25638b
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f25640d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            p293vb.s.b(r7)
            goto L5d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f25637a
            com.onesignal.notifications.internal.summary.impl.a r6 = (com.onesignal.notifications.internal.summary.impl.a) r6
            p293vb.s.b(r7)
            goto L4d
        L3c:
            p293vb.s.b(r7)
            E8.b r7 = r5.f25613b
            r0.f25637a = r5
            r0.f25640d = r4
            java.lang.Object r7 = r7.f(r6, r0)
            if (r7 != r1) goto L4c
            goto L5c
        L4c:
            r6 = r5
        L4d:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L60
            r2 = 0
            r0.f25637a = r2
            r0.f25640d = r3
            java.lang.Object r6 = r6.f(r7, r4, r0)
            if (r6 != r1) goto L5d
        L5c:
            return r1
        L5d:
            vb.H r6 = p293vb.H.f36859a
            return r6
        L60:
            vb.H r6 = p293vb.H.f36859a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.summary.impl.a.c(int, Ab.d):java.lang.Object");
    }
}
