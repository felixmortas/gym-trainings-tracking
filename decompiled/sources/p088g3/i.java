package p088g3;

import android.os.Bundle;
import com.facebook.M;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.A;
import p286v4.C2319w;
import p306wb.AbstractC2399p;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f28337a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f28338b = U.i("fb_content_ids", "fb_content_id");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f28339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile b f28340d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f28341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Pattern f28342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Pattern f28343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Pattern f28344d;

        public a(int i10, Pattern pattern, Pattern pattern2, Pattern pattern3) {
            this.f28341a = i10;
            this.f28342b = pattern;
            this.f28343c = pattern2;
            this.f28344d = pattern3;
        }

        public final Pattern a() {
            return this.f28343c;
        }

        public final Pattern b() {
            return this.f28342b;
        }

        public final int c() {
            return this.f28341a;
        }

        public final Pattern d() {
            return this.f28344d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f28341a == aVar.f28341a && q.b(this.f28342b, aVar.f28342b) && q.b(this.f28343c, aVar.f28343c) && q.b(this.f28344d, aVar.f28344d);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.f28341a) * 31;
            Pattern pattern = this.f28342b;
            int iHashCode2 = (iHashCode + (pattern == null ? 0 : pattern.hashCode())) * 31;
            Pattern pattern2 = this.f28343c;
            int iHashCode3 = (iHashCode2 + (pattern2 == null ? 0 : pattern2.hashCode())) * 31;
            Pattern pattern3 = this.f28344d;
            return iHashCode3 + (pattern3 != null ? pattern3.hashCode() : 0);
        }

        public String toString() {
            return "CompiledRule(place=" + this.f28341a + ", keyRegex=" + this.f28342b + ", keyNegativeRegex=" + this.f28343c + ", valueRegex=" + this.f28344d + ')';
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f28345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f28346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f28347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f28348d;

        public b(List rules, Set standardParams, Set set, boolean z10) {
            q.g(rules, "rules");
            q.g(standardParams, "standardParams");
            this.f28345a = rules;
            this.f28346b = standardParams;
            this.f28347c = set;
            this.f28348d = z10;
        }

        public final Set a() {
            return this.f28347c;
        }

        public final List b() {
            return this.f28345a;
        }

        public final Set c() {
            return this.f28346b;
        }

        public final boolean d() {
            return this.f28348d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return q.b(this.f28345a, bVar.f28345a) && q.b(this.f28346b, bVar.f28346b) && q.b(this.f28347c, bVar.f28347c) && this.f28348d == bVar.f28348d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v9 */
        public int hashCode() {
            int iHashCode = ((this.f28345a.hashCode() * 31) + this.f28346b.hashCode()) * 31;
            Set set = this.f28347c;
            int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
            boolean z10 = this.f28348d;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            return iHashCode2 + r10;
        }

        public String toString() {
            return "VVPConfig(rules=" + this.f28345a + ", standardParams=" + this.f28346b + ", inScopeEventNames=" + this.f28347c + ", isShadowEnabled=" + this.f28348d + ')';
        }
    }

    private i() {
    }

    public static final void b() {
        if (A4.a.c(i.class)) {
            return;
        }
        try {
            f28339c = true;
            f28337a.c();
        } catch (Throwable th) {
            A4.a.b(th, i.class);
        }
    }

    private final Pattern d(JSONObject jSONObject, String str) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            if (jSONObject.has(str) && !jSONObject.isNull(str)) {
                String raw = jSONObject.optString(str, "");
                q.f(raw, "raw");
                if (raw.length() == 0) {
                    return null;
                }
                try {
                    return Pattern.compile(raw, 2);
                } catch (Exception unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final Set f(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (A4.a.c(this)) {
            return null;
        }
        try {
            if (!jSONObject.has("inScopeEventNames") || jSONObject.isNull("inScopeEventNames") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("inScopeEventNames")) == null) {
                return null;
            }
            HashSet hashSet = new HashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String s10 = jSONArrayOptJSONArray.optString(i10, "");
                q.f(s10, "s");
                if (s10.length() > 0) {
                    hashSet.add(s10);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final List g(JSONObject jSONObject) {
        a aVarA;
        if (A4.a.c(this)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
            if (jSONArrayOptJSONArray == null) {
                return AbstractC2399p.k();
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (aVarA = a(jSONObjectOptJSONObject)) != null) {
                    arrayList.add(aVarA);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final Set h(JSONObject jSONObject) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("standardParams");
            if (jSONObjectOptJSONObject == null) {
                return U.e();
            }
            HashSet hashSet = new HashSet();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optBoolean(next, false)) {
                    hashSet.add(next);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final void i(String eventName, Bundle bundle) {
        b bVar;
        Matcher matcher;
        String string;
        Matcher matcher2;
        Matcher matcher3;
        Matcher matcher4;
        if (A4.a.c(i.class)) {
            return;
        }
        try {
            q.g(eventName, "eventName");
            if (f28339c && bundle != null && !bundle.isEmpty() && (bVar = f28340d) != null) {
                Set setA = bVar.a();
                if (setA == null || setA.isEmpty() || setA.contains(eventName)) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    boolean z10 = false;
                    for (a aVar : bVar.b()) {
                        int iC = aVar.c();
                        if (iC == 1) {
                            Set<String> setKeySet = bundle.keySet();
                            q.f(setKeySet, "parameters.keySet()");
                            for (String str : AbstractC2399p.F0(setKeySet)) {
                                Object obj = bundle.get(str);
                                if (obj != null && (string = obj.toString()) != null) {
                                    Pattern patternB = aVar.b();
                                    boolean zFind = (patternB == null || (matcher4 = patternB.matcher(str)) == null) ? true : matcher4.find();
                                    Pattern patternA = aVar.a();
                                    boolean z11 = zFind && !((patternA == null || (matcher3 = patternA.matcher(str)) == null) ? false : matcher3.find());
                                    Pattern patternD = aVar.d();
                                    boolean zFind2 = (patternD == null || (matcher2 = patternD.matcher(string)) == null) ? true : matcher2.find();
                                    if (z11 && zFind2) {
                                        linkedHashSet.add(str);
                                        z10 = true;
                                    }
                                }
                            }
                        } else if (iC == 3 && aVar.b() != null && aVar.b().matcher(eventName).find()) {
                            Pattern patternA2 = aVar.a();
                            if (!((patternA2 == null || (matcher = patternA2.matcher(eventName)) == null) ? false : matcher.find())) {
                                linkedHashSet2.add("1");
                                z10 = true;
                            }
                        }
                    }
                    if (z10) {
                        if (!bVar.d() && !bVar.c().isEmpty()) {
                            Set<String> setKeySet2 = bundle.keySet();
                            q.f(setKeySet2, "parameters.keySet()");
                            for (String str2 : AbstractC2399p.F0(setKeySet2)) {
                                if (!bVar.c().contains(str2)) {
                                    if (f28338b.contains(str2)) {
                                        bundle.putString(str2, "_removed_");
                                    } else {
                                        bundle.remove(str2);
                                    }
                                }
                            }
                            f28337a.j(bundle);
                        }
                        bundle.putString("vvp", "1");
                        if (linkedHashSet.isEmpty() && linkedHashSet2.isEmpty()) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (!linkedHashSet.isEmpty()) {
                            jSONObject.put("vp_rp", new JSONArray((Collection) AbstractC2399p.F0(linkedHashSet)));
                        }
                        if (!linkedHashSet2.isEmpty()) {
                            jSONObject.put("vp_rp_ev", new JSONArray((Collection) AbstractC2399p.F0(linkedHashSet2)));
                        }
                        bundle.putString("vvp_md", jSONObject.toString());
                    }
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, i.class);
        }
    }

    public final a a(JSONObject ruleObj) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            q.g(ruleObj, "ruleObj");
            int iOptInt = ruleObj.optInt("place", -1);
            if (iOptInt != 1 && iOptInt != 3) {
                return null;
            }
            Pattern patternD = d(ruleObj, "keyRegex");
            Pattern patternD2 = d(ruleObj, "keyNegativeRegex");
            Pattern patternD3 = d(ruleObj, "valueRegex");
            if (patternD == null && patternD3 == null) {
                return null;
            }
            return new a(iOptInt, patternD, patternD2, patternD3);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final void c() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            b bVarE = null;
            String strA = c2319wV != null ? c2319wV.A() : null;
            if (strA != null && strA.length() != 0) {
                bVarE = e(strA);
            }
            f28340d = bVarE;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final b e(String jsonStr) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            q.g(jsonStr, "jsonStr");
            try {
                JSONObject jSONObject = new JSONObject(jsonStr);
                if (!jSONObject.optBoolean(ViewProps.ENABLED, false)) {
                    return null;
                }
                List listG = g(jSONObject);
                if (listG.isEmpty()) {
                    return null;
                }
                return new b(listG, h(jSONObject), f(jSONObject), jSONObject.optBoolean("isShadowEnabled", true));
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final void j(Bundle parameters) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(parameters, "parameters");
            String string = parameters.getString("fb_content");
            if (string == null) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                boolean z10 = false;
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("id")) {
                        jSONObjectOptJSONObject.put("id", "_removed_");
                        z10 = true;
                    }
                }
                if (z10) {
                    parameters.putString("fb_content", jSONArray.toString());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
