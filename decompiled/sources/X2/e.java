package X2;

import com.facebook.Z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.J;
import p286v4.Y;
import p293vb.AbstractC2327e;
import p293vb.H;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f9354a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f9355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f9356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f9357d;

    public enum a {
        OPTIONS("data_processing_options"),
        COUNTRY("data_processing_options_country"),
        STATE("data_processing_options_state");


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0195a f9358b = new C0195a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9363a;

        /* JADX INFO: renamed from: X2.e$a$a, reason: collision with other inner class name */
        public static final class C0195a {
            public /* synthetic */ C0195a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String rawValue) {
                q.g(rawValue, "rawValue");
                for (a aVar : a.values()) {
                    if (q.b(aVar.b(), rawValue)) {
                        return aVar;
                    }
                }
                return null;
            }

            private C0195a() {
            }
        }

        a(String str) {
            this.f9363a = str;
        }

        public final String b() {
            return this.f9363a;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k f9364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i f9365b;

        public b(k kVar, i field) {
            q.g(field, "field");
            this.f9364a = kVar;
            this.f9365b = field;
        }

        public final i a() {
            return this.f9365b;
        }

        public final k b() {
            return this.f9364a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f9364a == bVar.f9364a && this.f9365b == bVar.f9365b;
        }

        public int hashCode() {
            k kVar = this.f9364a;
            return ((kVar == null ? 0 : kVar.hashCode()) * 31) + this.f9365b.hashCode();
        }

        public String toString() {
            return "SectionCustomEventFieldMapping(section=" + this.f9364a + ", field=" + this.f9365b + ')';
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k f9366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l f9367b;

        public c(k section, l lVar) {
            q.g(section, "section");
            this.f9366a = section;
            this.f9367b = lVar;
        }

        public final l a() {
            return this.f9367b;
        }

        public final k b() {
            return this.f9366a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f9366a == cVar.f9366a && this.f9367b == cVar.f9367b;
        }

        public int hashCode() {
            int iHashCode = this.f9366a.hashCode() * 31;
            l lVar = this.f9367b;
            return iHashCode + (lVar == null ? 0 : lVar.hashCode());
        }

        public String toString() {
            return "SectionFieldMapping(section=" + this.f9366a + ", field=" + this.f9367b + ')';
        }
    }

    public enum d {
        ARRAY,
        BOOL,
        INT;


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9368a = new a(null);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d a(String rawValue) {
                q.g(rawValue, "rawValue");
                if (q.b(rawValue, X2.b.EXT_INFO.b())) {
                    return d.ARRAY;
                }
                if (q.b(rawValue, X2.b.URL_SCHEMES.b())) {
                    return d.ARRAY;
                }
                if (q.b(rawValue, m.CONTENT_IDS.b())) {
                    return d.ARRAY;
                }
                if (q.b(rawValue, m.CONTENTS.b())) {
                    return d.ARRAY;
                }
                if (q.b(rawValue, a.OPTIONS.b())) {
                    return d.ARRAY;
                }
                if (q.b(rawValue, X2.b.ADV_TE.b())) {
                    return d.BOOL;
                }
                if (q.b(rawValue, X2.b.APP_TE.b())) {
                    return d.BOOL;
                }
                if (q.b(rawValue, m.EVENT_TIME.b())) {
                    return d.INT;
                }
                return null;
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: X2.e$e, reason: collision with other inner class name */
    public /* synthetic */ class C0196e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f9374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f9375c;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BOOL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9373a = iArr;
            int[] iArr2 = new int[k.values().length];
            try {
                iArr2[k.APP_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[k.USER_DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f9374b = iArr2;
            int[] iArr3 = new int[X2.a.values().length];
            try {
                iArr3[X2.a.MOBILE_APP_INSTALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[X2.a.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f9375c = iArr3;
        }
    }

    static {
        X2.b bVar = X2.b.ANON_ID;
        k kVar = k.USER_DATA;
        p293vb.q qVarA = w.a(bVar, new c(kVar, l.ANON_ID));
        p293vb.q qVarA2 = w.a(X2.b.APP_USER_ID, new c(kVar, l.FB_LOGIN_ID));
        p293vb.q qVarA3 = w.a(X2.b.ADVERTISER_ID, new c(kVar, l.MAD_ID));
        p293vb.q qVarA4 = w.a(X2.b.PAGE_ID, new c(kVar, l.PAGE_ID));
        p293vb.q qVarA5 = w.a(X2.b.PAGE_SCOPED_USER_ID, new c(kVar, l.PAGE_SCOPED_USER_ID));
        X2.b bVar2 = X2.b.ADV_TE;
        k kVar2 = k.APP_DATA;
        f9355b = L.k(qVarA, qVarA2, qVarA3, qVarA4, qVarA5, w.a(bVar2, new c(kVar2, l.ADV_TE)), w.a(X2.b.APP_TE, new c(kVar2, l.APP_TE)), w.a(X2.b.CONSIDER_VIEWS, new c(kVar2, l.CONSIDER_VIEWS)), w.a(X2.b.DEVICE_TOKEN, new c(kVar2, l.DEVICE_TOKEN)), w.a(X2.b.EXT_INFO, new c(kVar2, l.EXT_INFO)), w.a(X2.b.INCLUDE_DWELL_DATA, new c(kVar2, l.INCLUDE_DWELL_DATA)), w.a(X2.b.INCLUDE_VIDEO_DATA, new c(kVar2, l.INCLUDE_VIDEO_DATA)), w.a(X2.b.INSTALL_REFERRER, new c(kVar2, l.INSTALL_REFERRER)), w.a(X2.b.INSTALLER_PACKAGE, new c(kVar2, l.INSTALLER_PACKAGE)), w.a(X2.b.RECEIPT_DATA, new c(kVar2, l.RECEIPT_DATA)), w.a(X2.b.URL_SCHEMES, new c(kVar2, l.URL_SCHEMES)), w.a(X2.b.ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP, new c(kVar2, l.ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP)), w.a(X2.b.USER_DATA, new c(kVar, null)));
        p293vb.q qVarA6 = w.a(m.EVENT_TIME, new b(null, i.EVENT_TIME));
        p293vb.q qVarA7 = w.a(m.EVENT_NAME, new b(null, i.EVENT_NAME));
        m mVar = m.VALUE_TO_SUM;
        k kVar3 = k.CUSTOM_DATA;
        f9356c = L.k(qVarA6, qVarA7, w.a(mVar, new b(kVar3, i.VALUE_TO_SUM)), w.a(m.CONTENT_IDS, new b(kVar3, i.CONTENT_IDS)), w.a(m.CONTENTS, new b(kVar3, i.CONTENTS)), w.a(m.CONTENT_TYPE, new b(kVar3, i.CONTENT_TYPE)), w.a(m.CURRENCY, new b(kVar3, i.CURRENCY)), w.a(m.DESCRIPTION, new b(kVar3, i.DESCRIPTION)), w.a(m.LEVEL, new b(kVar3, i.LEVEL)), w.a(m.MAX_RATING_VALUE, new b(kVar3, i.MAX_RATING_VALUE)), w.a(m.NUM_ITEMS, new b(kVar3, i.NUM_ITEMS)), w.a(m.PAYMENT_INFO_AVAILABLE, new b(kVar3, i.PAYMENT_INFO_AVAILABLE)), w.a(m.REGISTRATION_METHOD, new b(kVar3, i.REGISTRATION_METHOD)), w.a(m.SEARCH_STRING, new b(kVar3, i.SEARCH_STRING)), w.a(m.SUCCESS, new b(kVar3, i.SUCCESS)), w.a(m.ORDER_ID, new b(kVar3, i.ORDER_ID)), w.a(m.AD_TYPE, new b(kVar3, i.AD_TYPE)));
        f9357d = L.k(w.a("fb_mobile_achievement_unlocked", j.UNLOCKED_ACHIEVEMENT), w.a("fb_mobile_activate_app", j.ACTIVATED_APP), w.a("fb_mobile_add_payment_info", j.ADDED_PAYMENT_INFO), w.a("fb_mobile_add_to_cart", j.ADDED_TO_CART), w.a("fb_mobile_add_to_wishlist", j.ADDED_TO_WISHLIST), w.a("fb_mobile_complete_registration", j.COMPLETED_REGISTRATION), w.a("fb_mobile_content_view", j.VIEWED_CONTENT), w.a("fb_mobile_initiated_checkout", j.INITIATED_CHECKOUT), w.a("fb_mobile_level_achieved", j.ACHIEVED_LEVEL), w.a("fb_mobile_purchase", j.PURCHASED), w.a("fb_mobile_rate", j.RATED), w.a("fb_mobile_search", j.SEARCHED), w.a("fb_mobile_spent_credits", j.SPENT_CREDITS), w.a("fb_mobile_tutorial_completion", j.COMPLETED_TUTORIAL));
    }

    private e() {
    }

    private final List b(Map map, List list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map2 = (Map) it.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            linkedHashMap.putAll(map2);
            arrayList.add(linkedHashMap);
        }
        return arrayList;
    }

    private final List c(Map map, Object obj) {
        if (obj == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put(i.EVENT_NAME.b(), n.MOBILE_APP_INSTALL.b());
        linkedHashMap.put(i.EVENT_TIME.b(), obj);
        return AbstractC2399p.e(linkedHashMap);
    }

    private final X2.a f(Map map, Map map2, Map map3, ArrayList arrayList, Map map4) {
        Object obj = map.get(n.EVENT.b());
        X2.a.C0194a c0194a = X2.a.f9325a;
        q.e(obj, "null cannot be cast to non-null type kotlin.String");
        X2.a aVarA = c0194a.a((String) obj);
        if (aVarA != X2.a.OTHER) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                X2.b bVarA = X2.b.f9330b.a(str);
                if (bVarA != null) {
                    f9354a.g(map2, map3, bVarA, value);
                } else {
                    boolean zB = q.b(str, k.CUSTOM_EVENTS.b());
                    boolean z10 = value instanceof String;
                    if (aVarA == X2.a.CUSTOM && zB && z10) {
                        q.e(value, "null cannot be cast to non-null type kotlin.String");
                        ArrayList arrayListK = k((String) value);
                        if (arrayListK != null) {
                            arrayList.addAll(arrayListK);
                        }
                    } else if (a.f9358b.a(str) != null) {
                        map4.put(str, value);
                    }
                }
            }
        }
        return aVarA;
    }

    private final void h(Map map, X2.b bVar, Object obj) {
        l lVarA;
        String strB;
        c cVar = (c) f9355b.get(bVar);
        if (cVar == null || (lVarA = cVar.a()) == null || (strB = lVarA.b()) == null) {
            return;
        }
        map.put(strB, obj);
    }

    private final void i(Map map, X2.b bVar, Object obj) {
        l lVarA;
        String strB;
        if (bVar == X2.b.USER_DATA) {
            try {
                q.e(obj, "null cannot be cast to non-null type kotlin.String");
                map.putAll(Y.o(new JSONObject((String) obj)));
                return;
            } catch (JSONException e10) {
                J.f36463e.c(Z.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e10);
                return;
            }
        }
        c cVar = (c) f9355b.get(bVar);
        if (cVar == null || (lVarA = cVar.a()) == null || (strB = lVarA.b()) == null) {
            return;
        }
        map.put(strB, obj);
    }

    private final String j(String str) {
        String strB;
        Map map = f9357d;
        if (!map.containsKey(str)) {
            return str;
        }
        j jVar = (j) map.get(str);
        return (jVar == null || (strB = jVar.b()) == null) ? "" : strB;
    }

    public static final ArrayList k(String appEvents) {
        q.g(appEvents, "appEvents");
        ArrayList<Map> arrayList = new ArrayList();
        try {
            Iterator it = Y.n(new JSONArray(appEvents)).iterator();
            while (it.hasNext()) {
                arrayList.add(Y.o(new JSONObject((String) it.next())));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Map map : arrayList) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str : map.keySet()) {
                    m mVarA = m.f9450b.a(str);
                    b bVar = (b) f9356c.get(mVarA);
                    if (mVarA != null && bVar != null) {
                        k kVarB = bVar.b();
                        if (kVarB == null) {
                            try {
                                String strB = bVar.a().b();
                                if (mVarA == m.EVENT_NAME && ((String) map.get(str)) != null) {
                                    e eVar = f9354a;
                                    Object obj = map.get(str);
                                    q.e(obj, "null cannot be cast to non-null type kotlin.String");
                                    linkedHashMap2.put(strB, eVar.j((String) obj));
                                } else if (mVarA == m.EVENT_TIME && ((Integer) map.get(str)) != null) {
                                    Object obj2 = map.get(str);
                                    q.e(obj2, "null cannot be cast to non-null type kotlin.Any");
                                    Object objL = l(str, obj2);
                                    q.e(objL, "null cannot be cast to non-null type kotlin.Any");
                                    linkedHashMap2.put(strB, objL);
                                }
                            } catch (ClassCastException e10) {
                                J.f36463e.c(Z.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", AbstractC2327e.b(e10));
                            }
                        } else if (kVarB == k.CUSTOM_DATA) {
                            String strB2 = bVar.a().b();
                            Object obj3 = map.get(str);
                            q.e(obj3, "null cannot be cast to non-null type kotlin.Any");
                            Object objL2 = l(str, obj3);
                            q.e(objL2, "null cannot be cast to non-null type kotlin.Any");
                            linkedHashMap.put(strB2, objL2);
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    linkedHashMap2.put(k.CUSTOM_DATA.b(), linkedHashMap);
                }
                arrayList2.add(linkedHashMap2);
            }
            return arrayList2;
        } catch (JSONException e11) {
            J.f36463e.c(Z.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", appEvents, e11);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Map] */
    public static final Object l(String field, Object value) {
        q.g(field, "field");
        q.g(value, "value");
        d dVarA = d.f9368a.a(field);
        String str = value instanceof String ? (String) value : null;
        if (dVarA == null || str == null) {
            return value;
        }
        int i10 = C0196e.f9373a[dVarA.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return Rb.m.l(value.toString());
                }
                throw new p293vb.o();
            }
            Integer numL = Rb.m.l(str.toString());
            if (numL != null) {
                return Boolean.valueOf(numL.intValue() != 0);
            }
            return null;
        }
        try {
            List<??> listN = Y.n(new JSONArray(str));
            ArrayList arrayList = new ArrayList();
            for (?? N10 : listN) {
                try {
                    try {
                        N10 = Y.o(new JSONObject((String) N10));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    N10 = Y.n(new JSONArray((String) N10));
                }
                arrayList.add(N10);
            }
            return arrayList;
        } catch (JSONException e10) {
            J.f36463e.c(Z.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e10);
            return H.f36859a;
        }
    }

    public final List a(X2.a eventType, Map userData, Map appData, Map restOfData, List customEvents, Object obj) {
        q.g(eventType, "eventType");
        q.g(userData, "userData");
        q.g(appData, "appData");
        q.g(restOfData, "restOfData");
        q.g(customEvents, "customEvents");
        Map mapD = d(userData, appData, restOfData);
        int i10 = C0196e.f9375c[eventType.ordinal()];
        if (i10 == 1) {
            return c(mapD, obj);
        }
        if (i10 != 2) {
            return null;
        }
        return b(mapD, customEvents);
    }

    public final Map d(Map userData, Map appData, Map restOfData) {
        q.g(userData, "userData");
        q.g(appData, "appData");
        q.g(restOfData, "restOfData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(n.ACTION_SOURCE.b(), n.APP.b());
        linkedHashMap.put(k.USER_DATA.b(), userData);
        linkedHashMap.put(k.APP_DATA.b(), appData);
        linkedHashMap.putAll(restOfData);
        return linkedHashMap;
    }

    public final List e(Map parameters) {
        q.g(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        X2.a aVarF = f(parameters, linkedHashMap, linkedHashMap2, arrayList, linkedHashMap3);
        if (aVarF == X2.a.OTHER) {
            return null;
        }
        return a(aVarF, linkedHashMap, linkedHashMap2, linkedHashMap3, arrayList, parameters.get(n.INSTALL_EVENT_TIME.b()));
    }

    public final void g(Map userData, Map appData, X2.b field, Object value) {
        k kVarB;
        q.g(userData, "userData");
        q.g(appData, "appData");
        q.g(field, "field");
        q.g(value, "value");
        c cVar = (c) f9355b.get(field);
        if (cVar == null || (kVarB = cVar.b()) == null) {
            return;
        }
        int i10 = C0196e.f9374b[kVarB.ordinal()];
        if (i10 == 1) {
            h(appData, field, value);
        } else {
            if (i10 != 2) {
                return;
            }
            i(userData, field, value);
        }
    }
}
