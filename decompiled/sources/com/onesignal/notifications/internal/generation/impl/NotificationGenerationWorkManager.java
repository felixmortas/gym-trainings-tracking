package com.onesignal.notifications.internal.generation.impl;

import D8.i;
import G8.b;
import T1.e;
import T1.m;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.onesignal.common.AndroidUtils;
import com.onesignal.f;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationGenerationWorkManager implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25253a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f25254b = new ConcurrentHashMap();

    public static final class NotificationGenerationWorker extends CoroutineWorker {

        static final class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f25255a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f25256b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f25258d;

            a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f25256b = obj;
                this.f25258d |= androidx.customview.widget.a.INVALID_ID;
                return NotificationGenerationWorker.this.s(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationGenerationWorker(Context context, WorkerParameters workerParams) {
            super(context, workerParams);
            q.g(context, "context");
            q.g(workerParams, "workerParams");
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0018  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.work.CoroutineWorker
        public Object s(Ab.d dVar) throws Throwable {
            a aVar;
            NotificationGenerationWorker notificationGenerationWorker;
            String str;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i10 = aVar.f25258d;
                if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    aVar.f25258d = i10 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    aVar = new a(dVar);
                }
            } else {
                aVar = new a(dVar);
            }
            a aVar2 = aVar;
            Object objI = aVar2.f25256b;
            String strE = Bb.b.e();
            int i11 = aVar2.f25258d;
            try {
                if (i11 == 0) {
                    s.b(objI);
                    Context contextB = b();
                    q.f(contextB, "getApplicationContext(...)");
                    aVar2.f25255a = this;
                    aVar2.f25258d = 1;
                    objI = f.i(contextB, aVar2);
                    if (objI != strE) {
                        notificationGenerationWorker = this;
                    }
                    return strE;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) aVar2.f25255a;
                    try {
                        s.b(objI);
                        c.a aVarC = c.a.c();
                        q.d(aVarC);
                        a aVar3 = NotificationGenerationWorkManager.f25253a;
                        q.d(str);
                        aVar3.b(str);
                        return aVarC;
                    } catch (JSONException e10) {
                        e = e10;
                        com.onesignal.debug.internal.logging.a.e("Error occurred doing work for job with id: " + str, e);
                        c.a aVarA = c.a.a();
                        q.d(aVarA);
                        a aVar4 = NotificationGenerationWorkManager.f25253a;
                        q.d(str);
                        aVar4.b(str);
                        return aVarA;
                    }
                }
                notificationGenerationWorker = (NotificationGenerationWorker) aVar2.f25255a;
                s.b(objI);
                if (!((Boolean) objI).booleanValue()) {
                    com.onesignal.debug.internal.logging.a.x("NotificationWorker skipped due to failed OneSignal initialization", null, 2, null);
                    c.a aVarC2 = c.a.c();
                    q.f(aVarC2, "success(...)");
                    return aVarC2;
                }
                G8.a aVar5 = (G8.a) f.f24271a.f().l(G8.a.class);
                androidx.work.b bVarG = notificationGenerationWorker.g();
                q.f(bVarG, "getInputData(...)");
                String strN = bVarG.n("os_notif_id");
                if (strN == null) {
                    c.a aVarA2 = c.a.a();
                    q.f(aVarA2, "failure(...)");
                    return aVarA2;
                }
                try {
                    com.onesignal.debug.internal.logging.a.d("NotificationWorker running doWork with data: " + bVarG, null, 2, null);
                    int iK = bVarG.k("android_notif_id", 0);
                    JSONObject jSONObject = new JSONObject(bVarG.n("json_payload"));
                    long jM = bVarG.m("timestamp", System.currentTimeMillis() / 1000);
                    boolean zI = bVarG.i("is_restoring", false);
                    Context contextB2 = notificationGenerationWorker.b();
                    q.f(contextB2, "getApplicationContext(...)");
                    aVar2.f25255a = strN;
                    aVar2.f25258d = 2;
                    if (aVar5.a(contextB2, iK, jSONObject, zI, jM, aVar2) != strE) {
                        str = strN;
                        c.a aVarC3 = c.a.c();
                        q.d(aVarC3);
                        a aVar6 = NotificationGenerationWorkManager.f25253a;
                        q.d(str);
                        aVar6.b(str);
                        return aVarC3;
                    }
                    return strE;
                } catch (JSONException e11) {
                    e = e11;
                    str = strN;
                    com.onesignal.debug.internal.logging.a.e("Error occurred doing work for job with id: " + str, e);
                    c.a aVarA3 = c.a.a();
                    q.d(aVarA3);
                    a aVar7 = NotificationGenerationWorkManager.f25253a;
                    q.d(str);
                    aVar7.b(str);
                    return aVarA3;
                } catch (Throwable th) {
                    th = th;
                    strE = strN;
                    a aVar8 = NotificationGenerationWorkManager.f25253a;
                    q.d(strE);
                    aVar8.b(strE);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(String osNotificationId) {
            q.g(osNotificationId, "osNotificationId");
            if (!AndroidUtils.f23642a.s(osNotificationId)) {
                return true;
            }
            if (!NotificationGenerationWorkManager.f25254b.contains(osNotificationId)) {
                NotificationGenerationWorkManager.f25254b.put(osNotificationId, Boolean.TRUE);
                return true;
            }
            com.onesignal.debug.internal.logging.a.d("OSNotificationWorkManager notification with notificationId: " + osNotificationId + " already queued", null, 2, null);
            return false;
        }

        public final void b(String osNotificationId) {
            q.g(osNotificationId, "osNotificationId");
            if (AndroidUtils.f23642a.s(osNotificationId)) {
                NotificationGenerationWorkManager.f25254b.remove(osNotificationId);
            }
        }

        private a() {
        }
    }

    @Override // G8.b
    public boolean a(Context context, String osNotificationId, int i10, JSONObject jSONObject, long j10, boolean z10, boolean z11) throws Throwable {
        q.g(context, "context");
        q.g(osNotificationId, "osNotificationId");
        String strB = D8.c.f1602a.b(jSONObject);
        if (strB == null) {
            com.onesignal.debug.internal.logging.a.d("Notification beginEnqueueingWork with id null", null, 2, null);
            return false;
        }
        if (!f25253a.a(strB)) {
            com.onesignal.debug.internal.logging.a.d("Notification beginEnqueueingWork with id duplicated", null, 2, null);
            return true;
        }
        androidx.work.b bVarA = new androidx.work.b.a().h("os_notif_id", strB).f("android_notif_id", i10).h("json_payload", String.valueOf(jSONObject)).g("timestamp", j10).e("is_restoring", z10).a();
        q.f(bVarA, "build(...)");
        m mVar = (m) ((m.a) new m.a(NotificationGenerationWorker.class).m(bVarA)).b();
        com.onesignal.debug.internal.logging.a.d("NotificationWorkManager enqueueing notification work with notificationId: " + osNotificationId + " and jsonPayload: " + jSONObject, null, 2, null);
        i.f1619a.a(context).f(osNotificationId, e.KEEP, mVar);
        return true;
    }
}
