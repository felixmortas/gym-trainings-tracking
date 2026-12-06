package R8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f6501d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f6502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f6503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONArray f6504c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(String jsonString) throws JSONException {
        q.g(jsonString, "jsonString");
        JSONObject jSONObject = new JSONObject(jsonString);
        String string = jSONObject.getString("influence_channel");
        String string2 = jSONObject.getString("influence_type");
        String string3 = jSONObject.getString("influence_ids");
        this.f6503b = c.Companion.a(string);
        this.f6502a = d.Companion.a(string2);
        q.d(string3);
        this.f6504c = string3.length() == 0 ? null : new JSONArray(string3);
    }

    public final b a() {
        return new b(this.f6503b, this.f6502a, this.f6504c);
    }

    public final JSONArray b() {
        return this.f6504c;
    }

    public final c c() {
        return this.f6503b;
    }

    public final d d() {
        return this.f6502a;
    }

    public final void e(JSONArray jSONArray) {
        this.f6504c = jSONArray;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.b(b.class, obj.getClass())) {
            b bVar = (b) obj;
            if (this.f6503b == bVar.f6503b && this.f6502a == bVar.f6502a) {
                return true;
            }
        }
        return false;
    }

    public final void f(d dVar) {
        q.g(dVar, "<set-?>");
        this.f6502a = dVar;
    }

    public int hashCode() {
        return (this.f6503b.hashCode() * 31) + this.f6502a.hashCode();
    }

    public String toString() {
        return "SessionInfluence{influenceChannel=" + this.f6503b + ", influenceType=" + this.f6502a + ", ids=" + this.f6504c + '}';
    }

    public b(c influenceChannel, d influenceType, JSONArray jSONArray) {
        q.g(influenceChannel, "influenceChannel");
        q.g(influenceType, "influenceType");
        this.f6503b = influenceChannel;
        this.f6502a = influenceType;
        this.f6504c = jSONArray;
    }
}
