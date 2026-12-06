package S8;

import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f7248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private X7.a f7249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private R8.d f7250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONArray f7251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7252e;

    public a(e dataRepository, X7.a timeProvider) {
        q.g(dataRepository, "dataRepository");
        q.g(timeProvider, "timeProvider");
        this.f7248a = dataRepository;
        this.f7249b = timeProvider;
    }

    private final boolean t() {
        return this.f7248a.m();
    }

    private final boolean u() {
        return this.f7248a.n();
    }

    private final boolean v() {
        return this.f7248a.o();
    }

    @Override // S8.b
    public void a(String str) {
        com.onesignal.debug.internal.logging.a.d("ChannelTracker.saveLastId(id: " + str + "): idTag=" + b(), null, 2, null);
        if (str == null || str.length() == 0) {
            return;
        }
        JSONArray jSONArrayR = r(str);
        com.onesignal.debug.internal.logging.a.d("ChannelTracker.saveLastId: for " + b() + " saveLastId with lastChannelObjectsReceived: " + jSONArrayR, null, 2, null);
        try {
            jSONArrayR.put(new JSONObject().put(b(), str).put(com.amazon.a.a.h.a.f17560b, this.f7249b.getCurrentTimeMillis()));
            if (jSONArrayR.length() > n()) {
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayR.length();
                for (int length2 = jSONArrayR.length() - n(); length2 < length; length2++) {
                    try {
                        jSONArray.put(jSONArrayR.get(length2));
                    } catch (JSONException e10) {
                        com.onesignal.debug.internal.logging.a.e("ChannelTracker.saveLastId: Generating tracker lastChannelObjectsReceived get JSONObject ", e10);
                    }
                }
                jSONArrayR = jSONArray;
            }
            com.onesignal.debug.internal.logging.a.d("ChannelTracker.saveLastId: for " + b() + " with channelObjectToSave: " + jSONArrayR, null, 2, null);
            w(jSONArrayR);
        } catch (JSONException e11) {
            com.onesignal.debug.internal.logging.a.e("ChannelTracker.saveLastId: Generating tracker newInfluenceId JSONObject ", e11);
        }
    }

    @Override // S8.b
    public R8.d d() {
        return this.f7250c;
    }

    @Override // S8.b
    public void e(R8.d dVar) {
        this.f7250c = dVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.b(getClass(), obj.getClass())) {
            a aVar = (a) obj;
            if (d() == aVar.d() && q.b(aVar.b(), b())) {
                return true;
            }
        }
        return false;
    }

    @Override // S8.b
    public void f(String str) {
        this.f7252e = str;
    }

    @Override // S8.b
    public JSONArray g() {
        return this.f7251d;
    }

    @Override // S8.b
    public String h() {
        return this.f7252e;
    }

    public int hashCode() {
        R8.d dVarD = d();
        return ((dVarD != null ? dVarD.hashCode() : 0) * 31) + b().hashCode();
    }

    @Override // S8.b
    public void j(JSONArray jSONArray) {
        this.f7251d = jSONArray;
    }

    @Override // S8.b
    public JSONArray k() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONArray jSONArrayQ = q();
            com.onesignal.debug.internal.logging.a.d("ChannelTracker.getLastReceivedIds: lastChannelObjectReceived: " + jSONArrayQ, null, 2, null);
            long jP = ((long) (p() * 60)) * 1000;
            long currentTimeMillis = this.f7249b.getCurrentTimeMillis();
            int length = jSONArrayQ.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayQ.getJSONObject(i10);
                if (currentTimeMillis - jSONObject.getLong(com.amazon.a.a.h.a.f17560b) <= jP) {
                    jSONArray.put(jSONObject.getString(b()));
                }
            }
        } catch (JSONException e10) {
            com.onesignal.debug.internal.logging.a.e("ChannelTracker.getLastReceivedIds: Generating tracker getLastReceivedIds JSONObject ", e10);
        }
        return jSONArray;
    }

    @Override // S8.b
    public void l() {
        f(null);
        j(k());
        JSONArray jSONArrayG = g();
        e((jSONArrayG != null ? jSONArrayG.length() : 0) > 0 ? R8.d.INDIRECT : R8.d.UNATTRIBUTED);
        i();
        com.onesignal.debug.internal.logging.a.d("ChannelTracker.resetAndInitInfluence: " + b() + " finish with influenceType: " + d(), null, 2, null);
    }

    @Override // S8.b
    public R8.b m() {
        R8.c cVarC = c();
        R8.d dVar = R8.d.DISABLED;
        R8.b bVar = new R8.b(cVarC, dVar, null);
        if (d() == null) {
            s();
        }
        R8.d dVarD = d();
        if (dVarD != null) {
            dVar = dVarD;
        }
        if (dVar.c()) {
            if (t()) {
                bVar.e(new JSONArray().put(h()));
                bVar.f(R8.d.DIRECT);
                return bVar;
            }
        } else if (dVar.f()) {
            if (u()) {
                bVar.e(g());
                bVar.f(R8.d.INDIRECT);
                return bVar;
            }
        } else if (v()) {
            bVar.f(R8.d.UNATTRIBUTED);
        }
        return bVar;
    }

    public abstract int n();

    protected final e o() {
        return this.f7248a;
    }

    public abstract int p();

    public abstract JSONArray q();

    public abstract JSONArray r(String str);

    public abstract void s();

    public String toString() {
        return "ChannelTracker{tag=" + b() + ", influenceType=" + d() + ", indirectIds=" + g() + ", directId=" + h() + '}';
    }

    public abstract void w(JSONArray jSONArray);
}
