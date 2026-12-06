package S8;

import Rb.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements R8.a, com.onesignal.session.internal.session.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.session.internal.session.b f7258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L7.f f7259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f7260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentHashMap f7261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f7262e;

    public f(com.onesignal.session.internal.session.b _sessionService, L7.f _applicationService, com.onesignal.core.internal.config.b _configModelStore, W7.a preferences, X7.a timeProvider) {
        q.g(_sessionService, "_sessionService");
        q.g(_applicationService, "_applicationService");
        q.g(_configModelStore, "_configModelStore");
        q.g(preferences, "preferences");
        q.g(timeProvider, "timeProvider");
        this.f7258a = _sessionService;
        this.f7259b = _applicationService;
        this.f7260c = _configModelStore;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f7261d = concurrentHashMap;
        e eVar = new e(preferences, _configModelStore);
        this.f7262e = eVar;
        d dVar = d.f7253a;
        concurrentHashMap.put(dVar.a(), new c(eVar, timeProvider));
        concurrentHashMap.put(dVar.b(), new g(eVar, timeProvider));
        _sessionService.B(this);
        Collection collectionValues = concurrentHashMap.values();
        q.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a) it.next()).s();
        }
    }

    private final void g(L7.b bVar, String str) {
        boolean zQ;
        R8.b bVarM;
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.attemptSessionUpgrade(entryAction: " + bVar + ", directId: " + str + ')', null, 2, null);
        b bVarK = k(bVar);
        List<b> listM = m(bVar);
        ArrayList arrayList = new ArrayList();
        if (bVarK != null) {
            bVarM = bVarK.m();
            R8.d dVar = R8.d.DIRECT;
            if (str == null) {
                str = bVarK.h();
            }
            zQ = q(bVarK, dVar, str, null);
        } else {
            zQ = false;
            bVarM = null;
        }
        if (zQ) {
            com.onesignal.debug.internal.logging.a.d("InfluenceManager.attemptSessionUpgrade: channel updated, search for ending direct influences on channels: " + listM, null, 2, null);
            q.d(bVarM);
            arrayList.add(bVarM);
            for (b bVar2 : listM) {
                R8.d dVarD = bVar2.d();
                if (dVarD != null && dVarD.c()) {
                    arrayList.add(bVar2.m());
                    bVar2.l();
                }
            }
        }
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.attemptSessionUpgrade: try UNATTRIBUTED to INDIRECT upgrade", null, 2, null);
        for (b bVar3 : listM) {
            R8.d dVarD2 = bVar3.d();
            if (dVarD2 != null && dVarD2.g()) {
                JSONArray jSONArrayK = bVar3.k();
                if (jSONArrayK.length() > 0 && !bVar.b()) {
                    R8.b bVarM2 = bVar3.m();
                    if (q(bVar3, R8.d.INDIRECT, null, jSONArrayK)) {
                        arrayList.add(bVarM2);
                    }
                }
            }
        }
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.attemptSessionUpgrade: Trackers after update attempt: " + l(), null, 2, null);
    }

    static /* synthetic */ void j(f fVar, L7.b bVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        fVar.g(bVar, str);
    }

    private final b k(L7.b bVar) {
        if (bVar.e()) {
            return o();
        }
        return null;
    }

    private final List l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(o());
        arrayList.add(n());
        return arrayList;
    }

    private final List m(L7.b bVar) {
        ArrayList arrayList = new ArrayList();
        if (bVar.b()) {
            return arrayList;
        }
        b bVarO = bVar.c() ? o() : null;
        if (bVarO != null) {
            arrayList.add(bVarO);
        }
        arrayList.add(n());
        return arrayList;
    }

    private final b n() {
        Object obj = this.f7261d.get(d.f7253a.a());
        q.d(obj);
        return (b) obj;
    }

    private final b o() {
        Object obj = this.f7261d.get(d.f7253a.b());
        q.d(obj);
        return (b) obj;
    }

    private final void p(L7.b bVar) {
        List<b> listM = m(bVar);
        ArrayList arrayList = new ArrayList();
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.restartSessionIfNeeded(entryAction: " + bVar + "):\n channelTrackers: " + listM, null, 2, null);
        for (b bVar2 : listM) {
            JSONArray jSONArrayK = bVar2.k();
            com.onesignal.debug.internal.logging.a.d("InfluenceManager.restartSessionIfNeeded: lastIds: " + jSONArrayK, null, 2, null);
            R8.b bVarM = bVar2.m();
            if (jSONArrayK.length() > 0 ? q(bVar2, R8.d.INDIRECT, null, jSONArrayK) : q(bVar2, R8.d.UNATTRIBUTED, null, null)) {
                arrayList.add(bVarM);
            }
        }
    }

    private final boolean q(b bVar, R8.d dVar, String str, JSONArray jSONArray) {
        if (!r(bVar, dVar, str, jSONArray)) {
            return false;
        }
        com.onesignal.debug.internal.logging.a.d(m.f("\n            ChannelTracker changed: " + bVar.b() + "\n            from:\n            influenceType: " + bVar.d() + ", directNotificationId: " + bVar.h() + ", indirectNotificationIds: " + bVar.g() + "\n            to:\n            influenceType: " + dVar + ", directNotificationId: " + str + ", indirectNotificationIds: " + jSONArray + "\n            "), null, 2, null);
        bVar.e(dVar);
        bVar.f(str);
        bVar.j(jSONArray);
        bVar.i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("InfluenceManager.setSessionTracker: Trackers changed to: ");
        sb2.append(l());
        com.onesignal.debug.internal.logging.a.d(sb2.toString(), null, 2, null);
        return true;
    }

    private final boolean r(b bVar, R8.d dVar, String str, JSONArray jSONArray) {
        if (dVar != bVar.d()) {
            return true;
        }
        R8.d dVarD = bVar.d();
        if (dVarD != null && dVarD.c() && bVar.h() != null && !q.b(bVar.h(), str)) {
            return true;
        }
        if (dVarD == null || !dVarD.f() || bVar.g() == null) {
            return false;
        }
        JSONArray jSONArrayG = bVar.g();
        q.d(jSONArrayG);
        return jSONArrayG.length() > 0 && !com.onesignal.common.e.f23667a.b(bVar.g(), jSONArray);
    }

    @Override // R8.a
    public void a(String messageId) {
        q.g(messageId, "messageId");
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.onInAppMessageReceived(messageId: " + messageId + ')', null, 2, null);
        b bVarN = n();
        bVarN.a(messageId);
        bVarN.l();
    }

    @Override // R8.a
    public void b(String messageId) {
        q.g(messageId, "messageId");
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.onDirectInfluenceFromIAM(messageId: " + messageId + ')', null, 2, null);
        q(n(), R8.d.DIRECT, messageId, null);
    }

    @Override // R8.a
    public List c() {
        Collection collectionValues = this.f7261d.values();
        q.f(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).m());
        }
        return arrayList;
    }

    @Override // R8.a
    public void d(String notificationId) {
        q.g(notificationId, "notificationId");
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.onDirectInfluenceFromNotification(notificationId: " + notificationId + ')', null, 2, null);
        if (notificationId.length() == 0) {
            return;
        }
        g(L7.b.NOTIFICATION_CLICK, notificationId);
    }

    @Override // R8.a
    public void e(String notificationId) {
        q.g(notificationId, "notificationId");
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.onNotificationReceived(notificationId: " + notificationId + ')', null, 2, null);
        if (notificationId.length() == 0) {
            return;
        }
        o().a(notificationId);
    }

    @Override // R8.a
    public void f() {
        com.onesignal.debug.internal.logging.a.d("InfluenceManager.onInAppMessageDismissed()", null, 2, null);
        n().l();
    }

    @Override // com.onesignal.session.internal.session.a
    public void i() {
        j(this, this.f7259b.f(), null, 2, null);
    }

    @Override // com.onesignal.session.internal.session.a
    public void y() {
        p(this.f7259b.f());
    }

    @Override // com.onesignal.session.internal.session.a
    public void h(long j10) {
    }
}
