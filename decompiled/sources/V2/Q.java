package V2;

import android.os.Bundle;
import com.facebook.C1512z;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8613b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f8614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f8615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f8616e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f8617a = new LinkedHashMap();

    public static final class a {

        /* JADX INFO: renamed from: V2.Q$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0174a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f8618a;

            static {
                int[] iArr = new int[T.values().length];
                try {
                    iArr[T.CustomData.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[T.OperationalData.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[T.CustomAndOperationalData.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f8618a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(S typeOfParameter, String key, String value, Bundle customEventsParams, Q operationalData) {
            kotlin.jvm.internal.q.g(typeOfParameter, "typeOfParameter");
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(value, "value");
            kotlin.jvm.internal.q.g(customEventsParams, "customEventsParams");
            kotlin.jvm.internal.q.g(operationalData, "operationalData");
            int i10 = C0174a.f8618a[d(typeOfParameter, key).ordinal()];
            if (i10 == 1) {
                customEventsParams.putCharSequence(key, value);
                return;
            }
            if (i10 == 2) {
                operationalData.b(typeOfParameter, key, value);
            } else {
                if (i10 != 3) {
                    return;
                }
                operationalData.b(typeOfParameter, key, value);
                customEventsParams.putCharSequence(key, value);
            }
        }

        public final p293vb.q b(S typeOfParameter, String key, String value, Bundle bundle, Q q10) {
            kotlin.jvm.internal.q.g(typeOfParameter, "typeOfParameter");
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(value, "value");
            int i10 = C0174a.f8618a[d(typeOfParameter, key).ordinal()];
            if (i10 == 1) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putCharSequence(key, value);
            } else if (i10 == 2) {
                if (q10 == null) {
                    q10 = new Q();
                }
                q10.b(typeOfParameter, key, value);
            } else if (i10 == 3) {
                if (q10 == null) {
                    q10 = new Q();
                }
                if (bundle == null) {
                    bundle = new Bundle();
                }
                q10.b(typeOfParameter, key, value);
                bundle.putCharSequence(key, value);
            }
            return new p293vb.q(bundle, q10);
        }

        public final Object c(S typeOfParameter, String key, Bundle bundle, Q q10) {
            kotlin.jvm.internal.q.g(typeOfParameter, "typeOfParameter");
            kotlin.jvm.internal.q.g(key, "key");
            Object objD = q10 != null ? q10.d(typeOfParameter, key) : null;
            return objD == null ? bundle != null ? bundle.getCharSequence(key) : null : objD;
        }

        public final T d(S typeOfParameter, String parameter) {
            kotlin.jvm.internal.q.g(typeOfParameter, "typeOfParameter");
            kotlin.jvm.internal.q.g(parameter, "parameter");
            p293vb.q qVar = (p293vb.q) Q.f8616e.get(typeOfParameter);
            Set set = qVar != null ? (Set) qVar.c() : null;
            p293vb.q qVar2 = (p293vb.q) Q.f8616e.get(typeOfParameter);
            Set set2 = qVar2 != null ? (Set) qVar2.d() : null;
            if (set == null || !set.contains(parameter)) {
                return (set2 == null || !set2.contains(parameter)) ? T.CustomData : T.CustomAndOperationalData;
            }
            return T.OperationalData;
        }

        private a() {
        }
    }

    static {
        Set setI = p306wb.U.i("fb_iap_package_name", "fb_iap_subs_auto_renewing", "fb_free_trial_period", "fb_intro_price_amount_micros", "fb_intro_price_cycles", "fb_iap_base_plan", "is_implicit_purchase_logging_enabled", "fb_iap_sdk_supported_library_versions", "is_autolog_app_events_enabled", "fb_iap_client_library_version", "fb_iap_subs_period", "fb_iap_purchase_token", "fb_iap_non_deduped_event_time", "fb_iap_actual_dedup_result", "fb_iap_actual_dedup_key_used", "fb_iap_test_dedup_result", "fb_iap_test_dedup_key_used");
        f8614c = setI;
        Set setI2 = p306wb.U.i("fb_iap_product_id", "fb_iap_product_type", "fb_iap_purchase_time");
        f8615d = setI2;
        f8616e = p306wb.L.f(p293vb.w.a(S.IAPParameters, new p293vb.q(setI, setI2)));
    }

    public final void b(S type, String key, Object value) {
        kotlin.jvm.internal.q.g(type, "type");
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(value, "value");
        try {
            C1001e.f8660f.a(key);
            if (!(value instanceof String) && !(value instanceof Number)) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{value, key}, 2));
                kotlin.jvm.internal.q.f(str, "format(format, *args)");
                throw new C1512z(str);
            }
            if (!this.f8617a.containsKey(type)) {
                this.f8617a.put(type, new LinkedHashMap());
            }
            Map map = (Map) this.f8617a.get(type);
            if (map != null) {
                map.put(key, value);
            }
        } catch (Exception unused) {
        }
    }

    public final Q c() {
        Q q10 = new Q();
        for (S s10 : this.f8617a.keySet()) {
            Map map = (Map) this.f8617a.get(s10);
            if (map != null) {
                for (String str : map.keySet()) {
                    Object obj = map.get(str);
                    if (obj != null) {
                        q10.b(s10, str, obj);
                    }
                }
            }
        }
        return q10;
    }

    public final Object d(S type, String key) {
        Map map;
        kotlin.jvm.internal.q.g(type, "type");
        kotlin.jvm.internal.q.g(key, "key");
        if (this.f8617a.containsKey(type) && (map = (Map) this.f8617a.get(type)) != null) {
            return map.get(key);
        }
        return null;
    }

    public final JSONObject e() {
        JSONObject jSONObject;
        try {
            Map map = this.f8617a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(p306wb.L.e(map.size()));
            for (Object obj : map.entrySet()) {
                linkedHashMap.put(((S) ((Map.Entry) obj).getKey()).b(), ((Map.Entry) obj).getValue());
            }
            jSONObject = new JSONObject(p306wb.L.x(linkedHashMap));
        } catch (Exception unused) {
            jSONObject = null;
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }
}
