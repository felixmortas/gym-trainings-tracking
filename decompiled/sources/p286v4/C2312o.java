package p286v4;

import Rb.m;
import com.facebook.C;
import io.sentry.protocol.Request;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p293vb.w;
import p306wb.L;

/* JADX INFO: renamed from: v4.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2312o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f36627g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static C2312o f36628h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f36629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f36630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f36631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f36632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f36633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f36634f;

    /* JADX INFO: renamed from: v4.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final C2312o c() {
            return new C2312o(null, L.j(w.a(2, null), w.a(4, null), w.a(9, null), w.a(17, null), w.a(341, null)), L.j(w.a(102, null), w.a(190, null), w.a(412, null)), null, null, null);
        }

        private final Map d(JSONObject jSONObject) {
            int iOptInt;
            HashSet hashSet;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return null;
            }
            HashMap map = new HashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i11 = 0; i11 < length2; i11++) {
                            int iOptInt2 = jSONArrayOptJSONArray2.optInt(i11);
                            if (iOptInt2 != 0) {
                                hashSet.add(Integer.valueOf(iOptInt2));
                            }
                        }
                    }
                    map.put(Integer.valueOf(iOptInt), hashSet);
                }
            }
            return map;
        }

        public final C2312o a(JSONArray jSONArray) {
            String strOptString;
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            Map mapD = null;
            Map mapD2 = null;
            Map mapD3 = null;
            String strOptString2 = null;
            String strOptString3 = null;
            String strOptString4 = null;
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null) {
                    if (m.x(strOptString, Request.JsonKeys.OTHER, true)) {
                        strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapD = d(jSONObjectOptJSONObject);
                    } else if (m.x(strOptString, "transient", true)) {
                        strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapD2 = d(jSONObjectOptJSONObject);
                    } else if (m.x(strOptString, "login_recoverable", true)) {
                        strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapD3 = d(jSONObjectOptJSONObject);
                    }
                }
            }
            return new C2312o(mapD, mapD2, mapD3, strOptString2, strOptString3, strOptString4);
        }

        public final synchronized C2312o b() {
            C2312o c2312o;
            try {
                if (C2312o.f36628h == null) {
                    C2312o.f36628h = c();
                }
                c2312o = C2312o.f36628h;
                q.e(c2312o, "null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
            } catch (Throwable th) {
                throw th;
            }
            return c2312o;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: v4.o$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36635a;

        static {
            int[] iArr = new int[C.a.values().length];
            try {
                iArr[C.a.OTHER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C.a.LOGIN_RECOVERABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C.a.TRANSIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36635a = iArr;
        }
    }

    public C2312o(Map map, Map map2, Map map3, String str, String str2, String str3) {
        this.f36629a = map;
        this.f36630b = map2;
        this.f36631c = map3;
        this.f36632d = str;
        this.f36633e = str2;
        this.f36634f = str3;
    }

    public final C.a c(int i10, int i11, boolean z10) {
        Set set;
        Set set2;
        Set set3;
        if (z10) {
            return C.a.TRANSIENT;
        }
        Map map = this.f36629a;
        if (map != null && map.containsKey(Integer.valueOf(i10)) && ((set3 = (Set) this.f36629a.get(Integer.valueOf(i10))) == null || set3.contains(Integer.valueOf(i11)))) {
            return C.a.OTHER;
        }
        Map map2 = this.f36631c;
        if (map2 != null && map2.containsKey(Integer.valueOf(i10)) && ((set2 = (Set) this.f36631c.get(Integer.valueOf(i10))) == null || set2.contains(Integer.valueOf(i11)))) {
            return C.a.LOGIN_RECOVERABLE;
        }
        Map map3 = this.f36630b;
        return (map3 != null && map3.containsKey(Integer.valueOf(i10)) && ((set = (Set) this.f36630b.get(Integer.valueOf(i10))) == null || set.contains(Integer.valueOf(i11)))) ? C.a.TRANSIENT : C.a.OTHER;
    }

    public final String d(C.a aVar) {
        int i10 = aVar == null ? -1 : b.f36635a[aVar.ordinal()];
        if (i10 == 1) {
            return this.f36632d;
        }
        if (i10 == 2) {
            return this.f36634f;
        }
        if (i10 != 3) {
            return null;
        }
        return this.f36633e;
    }
}
