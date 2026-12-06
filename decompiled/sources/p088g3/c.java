package p088g3;

import A4.a;
import com.facebook.M;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p116i3.f;
import p286v4.C2318v;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f28314a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f28315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f28316c;

    private c() {
    }

    public static final void a() {
        if (a.c(c.class)) {
            return;
        }
        try {
            f28315b = true;
            f28316c = C2318v.d("FBSDKFeatureIntegritySample", M.n(), false);
        } catch (Throwable th) {
            a.b(th, c.class);
        }
    }

    private final String b(String str) {
        String str2;
        if (a.c(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            String[] strArrQ = f.q(f.a.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
            return (strArrQ == null || (str2 = strArrQ[0]) == null) ? "none" : str2;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    public static final void c(Map parameters) {
        if (a.c(c.class)) {
            return;
        }
        try {
            q.g(parameters, "parameters");
            if (!f28315b || parameters.isEmpty()) {
                return;
            }
            try {
                List<String> listF0 = AbstractC2399p.F0(parameters.keySet());
                JSONObject jSONObject = new JSONObject();
                for (String str : listF0) {
                    Object obj = parameters.get(str);
                    if (obj == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String str2 = (String) obj;
                    c cVar = f28314a;
                    if (cVar.d(str) || cVar.d(str2)) {
                        parameters.remove(str);
                        if (!f28316c) {
                            str2 = "";
                        }
                        jSONObject.put(str, str2);
                    }
                }
                if (jSONObject.length() != 0) {
                    String string = jSONObject.toString();
                    q.f(string, "restrictiveParamJson.toString()");
                    parameters.put("_onDeviceParams", string);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.b(th, c.class);
        }
    }

    private final boolean d(String str) {
        if (a.c(this)) {
            return false;
        }
        try {
            return !q.b("none", b(str));
        } catch (Throwable th) {
            a.b(th, this);
            return false;
        }
    }
}
