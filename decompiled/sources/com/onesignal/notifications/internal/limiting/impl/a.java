package com.onesignal.notifications.internal.limiting.impl;

import L7.f;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements I8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E8.b f25409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f25410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O8.a f25411c;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.limiting.impl.a$a, reason: collision with other inner class name */
    static final class C0455a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25414c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25416e;

        C0455a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25414c = obj;
            this.f25416e |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(0, this);
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f25421e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25423g;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25421e = obj;
            this.f25423g |= androidx.customview.widget.a.INVALID_ID;
            return a.this.c(0, this);
        }
    }

    public a(E8.b _dataController, f _applicationService, O8.a _notificationSummaryManager) {
        q.g(_dataController, "_dataController");
        q.g(_applicationService, "_applicationService");
        q.g(_notificationSummaryManager, "_notificationSummaryManager");
        this.f25409a = _dataController;
        this.f25410b = _applicationService;
        this.f25411c = _notificationSummaryManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f9 -> B:39:0x00fb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00fd -> B:41:0x00ff). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(int r12, Ab.d r13) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.limiting.impl.a.c(int, Ab.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (c(r6, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r7.e(r6, r2, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0065, code lost:
    
        return r1;
     */
    @Override // I8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(int r6, Ab.d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.onesignal.notifications.internal.limiting.impl.a.C0455a
            if (r0 == 0) goto L13
            r0 = r7
            com.onesignal.notifications.internal.limiting.impl.a$a r0 = (com.onesignal.notifications.internal.limiting.impl.a.C0455a) r0
            int r1 = r0.f25416e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25416e = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.limiting.impl.a$a r0 = new com.onesignal.notifications.internal.limiting.impl.a$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f25414c
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f25416e
            r3 = 3
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L37
            r6 = 2
            if (r2 == r6) goto L37
            if (r2 != r3) goto L2f
            p293vb.s.b(r7)
            goto L66
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            int r6 = r0.f25413b
            java.lang.Object r2 = r0.f25412a
            com.onesignal.notifications.internal.limiting.impl.a r2 = (com.onesignal.notifications.internal.limiting.impl.a) r2
            p293vb.s.b(r7)     // Catch: java.lang.Throwable -> L52
            goto L66
        L41:
            p293vb.s.b(r7)
            r0.f25412a = r5     // Catch: java.lang.Throwable -> L51
            r0.f25413b = r6     // Catch: java.lang.Throwable -> L51
            r0.f25416e = r4     // Catch: java.lang.Throwable -> L51
            java.lang.Object r6 = r5.c(r6, r0)     // Catch: java.lang.Throwable -> L51
            if (r6 != r1) goto L66
            goto L65
        L51:
            r2 = r5
        L52:
            E8.b r7 = r2.f25409a
            I8.a$a r2 = I8.a.C0079a.f3603a
            int r2 = r2.a()
            r4 = 0
            r0.f25412a = r4
            r0.f25416e = r3
            java.lang.Object r6 = r7.e(r6, r2, r0)
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            vb.H r6 = p293vb.H.f36859a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.limiting.impl.a.a(int, Ab.d):java.lang.Object");
    }
}
