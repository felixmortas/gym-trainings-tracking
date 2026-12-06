package p286v4;

import Rb.m;
import android.net.Uri;
import com.amazon.a.a.o.b.f;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: v4.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2319w {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final a f36709H = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final JSONArray f36710A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final String f36711B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final List f36712C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final List f36713D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final List f36714E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final List f36715F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Long f36716G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f36717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f36718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f36719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EnumSet f36721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f36722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f36723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2312o f36724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f36725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f36726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f36727k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f36728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final JSONArray f36729m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f36730n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f36731o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f36732p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f36733q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f36734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f36735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final JSONArray f36736t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final JSONArray f36737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map f36738v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final JSONArray f36739w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final JSONArray f36740x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final JSONArray f36741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final JSONArray f36742z;

    /* JADX INFO: renamed from: v4.w$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(String applicationId, String actionName, String featureName) {
            Map mapG;
            q.g(applicationId, "applicationId");
            q.g(actionName, "actionName");
            q.g(featureName, "featureName");
            if (actionName.length() == 0 || featureName.length() == 0) {
                return null;
            }
            C2319w c2319wF = A.f(applicationId);
            Map map = (c2319wF == null || (mapG = c2319wF.g()) == null) ? null : (Map) mapG.get(actionName);
            if (map != null) {
                return (b) map.get(featureName);
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: v4.w$b */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f36743e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f36744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f36745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f36746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f36747d;

        /* JADX INFO: renamed from: v4.w$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final int[] b(JSONArray jSONArray) {
                if (jSONArray == null) {
                    return null;
                }
                int length = jSONArray.length();
                int[] iArr = new int[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = -1;
                    int iOptInt = jSONArray.optInt(i10, -1);
                    if (iOptInt == -1) {
                        String versionString = jSONArray.optString(i10);
                        if (!Y.e0(versionString)) {
                            try {
                                q.f(versionString, "versionString");
                                i11 = Integer.parseInt(versionString);
                            } catch (NumberFormatException e10) {
                                Y.k0("FacebookSDK", e10);
                            }
                            iOptInt = i11;
                        }
                    }
                    iArr[i10] = iOptInt;
                }
                return iArr;
            }

            public final b a(JSONObject dialogConfigJSON) {
                q.g(dialogConfigJSON, "dialogConfigJSON");
                String dialogNameWithFeature = dialogConfigJSON.optString("name");
                if (Y.e0(dialogNameWithFeature)) {
                    return null;
                }
                q.f(dialogNameWithFeature, "dialogNameWithFeature");
                List listZ0 = m.z0(dialogNameWithFeature, new String[]{f.f17906c}, false, 0, 6, null);
                if (listZ0.size() != 2) {
                    return null;
                }
                String str = (String) AbstractC2399p.c0(listZ0);
                String str2 = (String) AbstractC2399p.m0(listZ0);
                if (Y.e0(str) || Y.e0(str2)) {
                    return null;
                }
                String strOptString = dialogConfigJSON.optString("url");
                return new b(str, str2, Y.e0(strOptString) ? null : Uri.parse(strOptString), b(dialogConfigJSON.optJSONArray("versions")), null);
            }

            private a() {
            }
        }

        public /* synthetic */ b(String str, String str2, Uri uri, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, uri, iArr);
        }

        public final String a() {
            return this.f36744a;
        }

        public final String b() {
            return this.f36745b;
        }

        public final int[] c() {
            return this.f36747d;
        }

        private b(String str, String str2, Uri uri, int[] iArr) {
            this.f36744a = str;
            this.f36745b = str2;
            this.f36746c = uri;
            this.f36747d = iArr;
        }
    }

    public C2319w(boolean z10, String nuxContent, boolean z11, int i10, EnumSet smartLoginOptions, Map dialogConfigurations, boolean z12, C2312o errorClassification, String smartLoginBookmarkIconURL, String smartLoginMenuIconURL, boolean z13, boolean z14, JSONArray jSONArray, String sdkUpdateMessage, boolean z15, boolean z16, String str, String str2, String str3, JSONArray jSONArray2, JSONArray jSONArray3, Map map, JSONArray jSONArray4, JSONArray jSONArray5, JSONArray jSONArray6, JSONArray jSONArray7, JSONArray jSONArray8, String str4, List list, List list2, List list3, List list4, Long l10) {
        q.g(nuxContent, "nuxContent");
        q.g(smartLoginOptions, "smartLoginOptions");
        q.g(dialogConfigurations, "dialogConfigurations");
        q.g(errorClassification, "errorClassification");
        q.g(smartLoginBookmarkIconURL, "smartLoginBookmarkIconURL");
        q.g(smartLoginMenuIconURL, "smartLoginMenuIconURL");
        q.g(sdkUpdateMessage, "sdkUpdateMessage");
        this.f36717a = z10;
        this.f36718b = nuxContent;
        this.f36719c = z11;
        this.f36720d = i10;
        this.f36721e = smartLoginOptions;
        this.f36722f = dialogConfigurations;
        this.f36723g = z12;
        this.f36724h = errorClassification;
        this.f36725i = smartLoginBookmarkIconURL;
        this.f36726j = smartLoginMenuIconURL;
        this.f36727k = z13;
        this.f36728l = z14;
        this.f36729m = jSONArray;
        this.f36730n = sdkUpdateMessage;
        this.f36731o = z15;
        this.f36732p = z16;
        this.f36733q = str;
        this.f36734r = str2;
        this.f36735s = str3;
        this.f36736t = jSONArray2;
        this.f36737u = jSONArray3;
        this.f36738v = map;
        this.f36739w = jSONArray4;
        this.f36740x = jSONArray5;
        this.f36741y = jSONArray6;
        this.f36742z = jSONArray7;
        this.f36710A = jSONArray8;
        this.f36711B = str4;
        this.f36712C = list;
        this.f36713D = list2;
        this.f36714E = list3;
        this.f36715F = list4;
        this.f36716G = l10;
    }

    public final String A() {
        return this.f36711B;
    }

    public final boolean B() {
        return this.f36717a;
    }

    public final boolean a() {
        return this.f36723g;
    }

    public final JSONArray b() {
        return this.f36710A;
    }

    public final JSONArray c() {
        return this.f36739w;
    }

    public final boolean d() {
        return this.f36728l;
    }

    public final List e() {
        return this.f36712C;
    }

    public final Long f() {
        return this.f36716G;
    }

    public final Map g() {
        return this.f36722f;
    }

    public final C2312o h() {
        return this.f36724h;
    }

    public final JSONArray i() {
        return this.f36729m;
    }

    public final boolean j() {
        return this.f36727k;
    }

    public final JSONArray k() {
        return this.f36737u;
    }

    public final String l() {
        return this.f36718b;
    }

    public final boolean m() {
        return this.f36719c;
    }

    public final List n() {
        return this.f36714E;
    }

    public final JSONArray o() {
        return this.f36736t;
    }

    public final List p() {
        return this.f36713D;
    }

    public final String q() {
        return this.f36733q;
    }

    public final JSONArray r() {
        return this.f36740x;
    }

    public final String s() {
        return this.f36735s;
    }

    public final JSONArray t() {
        return this.f36742z;
    }

    public final String u() {
        return this.f36730n;
    }

    public final JSONArray v() {
        return this.f36741y;
    }

    public final int w() {
        return this.f36720d;
    }

    public final EnumSet x() {
        return this.f36721e;
    }

    public final String y() {
        return this.f36734r;
    }

    public final List z() {
        return this.f36715F;
    }
}
