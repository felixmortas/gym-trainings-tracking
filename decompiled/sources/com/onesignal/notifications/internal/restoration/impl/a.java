package com.onesignal.notifications.internal.restoration.impl;

import D8.e;
import L7.f;
import Tb.U;
import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements N8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0463a f25602e = new C0463a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G8.b f25604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E8.b f25605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p303w8.a f25606d;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.restoration.impl.a$a, reason: collision with other inner class name */
    public static final class C0463a {
        public /* synthetic */ C0463a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0463a() {
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25609c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25611e;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25609c = obj;
            this.f25611e |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(this);
        }
    }

    public a(f _applicationService, G8.b _workManager, E8.b _dataController, p303w8.a _badgeCountUpdater) {
        q.g(_applicationService, "_applicationService");
        q.g(_workManager, "_workManager");
        q.g(_dataController, "_dataController");
        q.g(_badgeCountUpdater, "_badgeCountUpdater");
        this.f25603a = _applicationService;
        this.f25604b = _workManager;
        this.f25605c = _dataController;
        this.f25606d = _badgeCountUpdater;
    }

    private final List c() {
        StatusBarNotification[] statusBarNotificationArrF = e.f1614a.f(this.f25603a.g());
        if (statusBarNotificationArrF.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : statusBarNotificationArrF) {
            arrayList.add(Integer.valueOf(statusBarNotification.getId()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:28:0x0069, B:30:0x006f, B:33:0x0084, B:20:0x0042, B:27:0x0061, B:23:0x004f), top: B:38:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:0: B:28:0x0069->B:43:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // N8.a
    public Object a(Ab.d dVar) {
        b bVar;
        a aVar;
        a aVar2;
        Iterator it;
        E8.b.C0043b c0043b;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25611e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25611e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objD = bVar.f25609c;
        Object objE = Bb.b.e();
        int i11 = bVar.f25611e;
        try {
            if (i11 == 0) {
                s.b(objD);
                com.onesignal.debug.internal.logging.a.k("Restoring notifications", null, 2, null);
                List listC = c();
                E8.b bVar2 = this.f25605c;
                bVar.f25607a = this;
                bVar.f25611e = 1;
                objD = bVar2.d(listC, bVar);
                if (objD != objE) {
                    aVar = this;
                }
                return objE;
            }
            if (i11 == 1) {
                aVar = (a) bVar.f25607a;
                s.b(objD);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f25608b;
                aVar2 = (a) bVar.f25607a;
                s.b(objD);
            }
            while (it.hasNext()) {
                c0043b = (E8.b.C0043b) it.next();
                bVar.f25607a = aVar2;
                bVar.f25608b = it;
                bVar.f25611e = 2;
                if (aVar2.b(c0043b, 200, bVar) == objE) {
                    return objE;
                }
            }
            aVar2.f25606d.update();
            return H.f36859a;
            aVar2 = aVar;
            it = ((List) objD).iterator();
            while (it.hasNext()) {
                c0043b = (E8.b.C0043b) it.next();
                bVar.f25607a = aVar2;
                bVar.f25608b = it;
                bVar.f25611e = 2;
                if (aVar2.b(c0043b, 200, bVar) == objE) {
                    return objE;
                }
            }
            aVar2.f25606d.update();
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("Error restoring notification records! ", th);
        }
        return H.f36859a;
    }

    @Override // N8.a
    public Object b(E8.b.C0043b c0043b, int i10, Ab.d dVar) {
        this.f25604b.a(this.f25603a.g(), c0043b.d(), c0043b.a(), new JSONObject(c0043b.c()), c0043b.b(), true, false);
        if (i10 <= 0) {
            return H.f36859a;
        }
        Object objA = U.a(i10, dVar);
        return objA == Bb.b.e() ? objA : H.f36859a;
    }
}
