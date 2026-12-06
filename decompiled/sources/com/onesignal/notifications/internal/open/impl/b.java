package com.onesignal.notifications.internal.open.impl;

import D8.e;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.p;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements J8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O8.a f25435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E8.b f25436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H8.b f25438d;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25440b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25442d;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25440b = obj;
            this.f25442d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.open.impl.b$b, reason: collision with other inner class name */
    static final class C0457b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f25446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f25447e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25449g;

        C0457b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25447e = obj;
            this.f25449g |= androidx.customview.widget.a.INVALID_ID;
            return b.this.j(null, null, false, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f25454e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f25455f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f25456g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f25458i;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25456g = obj;
            this.f25458i |= androidx.customview.widget.a.INVALID_ID;
            return b.this.k(null, null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f25463e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25465g;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25463e = obj;
            this.f25465g |= androidx.customview.widget.a.INVALID_ID;
            return b.this.l(null, null, null, this);
        }
    }

    public b(O8.a _summaryManager, E8.b _dataController, com.onesignal.core.internal.config.b _configModelStore, H8.b _lifecycleService) {
        q.g(_summaryManager, "_summaryManager");
        q.g(_dataController, "_dataController");
        q.g(_configModelStore, "_configModelStore");
        q.g(_lifecycleService, "_lifecycleService");
        this.f25435a = _summaryManager;
        this.f25436b = _dataController;
        this.f25437c = _configModelStore;
        this.f25438d = _lifecycleService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(JSONArray jSONArray, String str, Ab.d dVar) {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f25442d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f25442d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objG = aVar.f25440b;
        Object objE = Bb.b.e();
        int i11 = aVar.f25442d;
        if (i11 == 0) {
            s.b(objG);
            E8.b bVar = this.f25436b;
            aVar.f25439a = jSONArray;
            aVar.f25442d = 1;
            objG = bVar.g(str, aVar);
            if (objG == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONArray = (JSONArray) aVar.f25439a;
            s.b(objG);
        }
        Iterator it = ((List) objG).iterator();
        while (it.hasNext()) {
            jSONArray.put(new JSONObject(((E8.b.C0043b) it.next()).c()));
        }
        return H.f36859a;
    }

    private final Object g(Context context, String str, Ab.d dVar) {
        if (str != null) {
            Object objA = this.f25435a.a(str, dVar);
            return objA == Bb.b.e() ? objA : H.f36859a;
        }
        e eVar = e.f1614a;
        if (eVar.i(context) < 1) {
            eVar.k(context).cancel(-718463522);
        }
        return H.f36859a;
    }

    private final void h(Context context, Intent intent) {
        if (intent.getBooleanExtra("action_button", false)) {
            q.d(context);
            p.i(context).b(intent.getIntExtra("androidNotificationId", 0));
            if (Build.VERSION.SDK_INT < 31) {
                context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            }
        }
    }

    private final boolean i(Intent intent) {
        return intent.hasExtra("onesignalData") || intent.hasExtra("summary") || intent.hasExtra("androidNotificationId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        if (r8.h(r9, r3, r4, r5, r6) == r0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(android.content.Context r8, android.content.Intent r9, boolean r10, Ab.d r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.onesignal.notifications.internal.open.impl.b.C0457b
            if (r0 == 0) goto L14
            r0 = r11
            com.onesignal.notifications.internal.open.impl.b$b r0 = (com.onesignal.notifications.internal.open.impl.b.C0457b) r0
            int r1 = r0.f25449g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f25449g = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.onesignal.notifications.internal.open.impl.b$b r0 = new com.onesignal.notifications.internal.open.impl.b$b
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.f25447e
            java.lang.Object r0 = Bb.b.e()
            int r1 = r6.f25449g
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L4a
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            p293vb.s.b(r11)
            goto L8e
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            boolean r10 = r6.f25446d
            java.lang.Object r8 = r6.f25445c
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r6.f25444b
            android.content.Intent r9 = (android.content.Intent) r9
            java.lang.Object r1 = r6.f25443a
            com.onesignal.notifications.internal.open.impl.b r1 = (com.onesignal.notifications.internal.open.impl.b) r1
            p293vb.s.b(r11)
            r4 = r8
        L48:
            r3 = r10
            goto L67
        L4a:
            p293vb.s.b(r11)
            java.lang.String r11 = "summary"
            java.lang.String r11 = r9.getStringExtra(r11)
            r6.f25443a = r7
            r6.f25444b = r9
            r6.f25445c = r11
            r6.f25446d = r10
            r6.f25449g = r3
            java.lang.Object r8 = r7.g(r8, r11, r6)
            if (r8 != r0) goto L64
            goto L8d
        L64:
            r1 = r7
            r4 = r11
            goto L48
        L67:
            E8.b r8 = r1.f25436b
            java.lang.String r10 = "androidNotificationId"
            r11 = 0
            int r9 = r9.getIntExtra(r10, r11)
            com.onesignal.core.internal.config.b r10 = r1.f25437c
            com.onesignal.common.modeling.g r10 = r10.a()
            com.onesignal.core.internal.config.a r10 = (com.onesignal.core.internal.config.a) r10
            boolean r5 = r10.getClearGroupOnSummaryClick()
            r10 = 0
            r6.f25443a = r10
            r6.f25444b = r10
            r6.f25445c = r10
            r6.f25449g = r2
            r1 = r8
            r2 = r9
            java.lang.Object r8 = r1.h(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L8e
        L8d:
            return r0
        L8e:
            vb.H r8 = p293vb.H.f36859a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.open.impl.b.j(android.content.Context, android.content.Intent, boolean, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ff A[PHI: r5 r8 r9 r12 r13
      0x00ff: PHI (r5v9 android.content.Intent) = (r5v7 android.content.Intent), (r5v7 android.content.Intent), (r5v11 android.content.Intent) binds: [B:35:0x00d7, B:37:0x00df, B:42:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r8v7 android.content.Context) = (r8v6 android.content.Context), (r8v6 android.content.Context), (r8v9 android.content.Context) binds: [B:35:0x00d7, B:37:0x00df, B:42:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r9v4 com.onesignal.notifications.internal.open.impl.b) = 
      (r9v3 com.onesignal.notifications.internal.open.impl.b)
      (r9v3 com.onesignal.notifications.internal.open.impl.b)
      (r9v5 com.onesignal.notifications.internal.open.impl.b)
     binds: [B:35:0x00d7, B:37:0x00df, B:42:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r12v6 boolean) = (r12v5 boolean), (r12v5 boolean), (r12v13 boolean) binds: [B:35:0x00d7, B:37:0x00df, B:42:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r13v5 com.onesignal.notifications.internal.open.impl.a) = 
      (r13v4 com.onesignal.notifications.internal.open.impl.a)
      (r13v4 com.onesignal.notifications.internal.open.impl.a)
      (r13v8 com.onesignal.notifications.internal.open.impl.a)
     binds: [B:35:0x00d7, B:37:0x00df, B:42:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x0121  */
    /* JADX WARN: Code duplicated, block: B:47:0x013b  */
    /* JADX WARN: Code duplicated, block: B:49:0x013f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0154  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016f, code lost:
    
        if (r9.f25438d.j((android.app.Activity) r8, r13, r0) == r1) goto L52;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00ff, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0121, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x013f, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(android.content.Context r12, android.content.Intent r13, Ab.d r14) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.open.impl.b.k(android.content.Context, android.content.Intent, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e0, code lost:
    
        if (r3.f(r10, r11, r1) == r2) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(android.content.Context r9, android.content.Intent r10, java.lang.String r11, Ab.d r12) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.open.impl.b.l(android.content.Context, android.content.Intent, java.lang.String, Ab.d):java.lang.Object");
    }

    @Override // J8.a
    public Object a(Context context, Intent intent, Ab.d dVar) {
        if (!i(intent)) {
            return H.f36859a;
        }
        h(context, intent);
        Object objK = k(context, intent, dVar);
        return objK == Bb.b.e() ? objK : H.f36859a;
    }
}
