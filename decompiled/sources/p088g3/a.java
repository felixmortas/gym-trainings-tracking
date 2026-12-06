package p088g3;

import android.os.Bundle;
import com.facebook.M;
import java.util.HashSet;
import org.json.JSONArray;
import p286v4.A;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f28309b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28308a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HashSet f28310c = new HashSet();

    private a() {
    }

    public static final void a() {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            if (f28309b) {
                return;
            }
            f28308a.b();
            f28309b = !f28310c.isEmpty();
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }

    private final void b() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV == null) {
                return;
            }
            f28310c = c(c2319wV.b());
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final HashSet c(JSONArray jSONArray) {
        try {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                HashSet hashSetM = Y.m(jSONArray);
                return hashSetM == null ? new HashSet() : hashSetM;
            } catch (Exception unused) {
                return new HashSet();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final void d(Bundle bundle) {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            if (f28309b && bundle != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : f28310c) {
                    if (bundle.containsKey(str)) {
                        bundle.remove(str);
                        jSONArray.put(str);
                    }
                }
                if (jSONArray.length() > 0) {
                    bundle.putString("_bannedParams", jSONArray.toString());
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }
}
