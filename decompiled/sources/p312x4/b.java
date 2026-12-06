package p312x4;

import com.amazon.device.simplesignin.a.a.a;
import com.facebook.M;
import com.facebook.Q;
import com.facebook.V;
import com.facebook.W;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2315s;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38191a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f38192b;

    private b() {
    }

    public static final void b() {
        f38192b = true;
        if (M.q()) {
            f38191a.e();
        }
    }

    public static final void c(Throwable th) {
        if (!f38192b || d() || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        q.f(stackTrace, "e.stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            q.f(className, "it.className");
            C2315s.b bVarD = C2315s.d(className);
            if (bVarD != C2315s.b.Unknown) {
                C2315s.c(bVarD);
                hashSet.add(bVarD.toString());
            }
        }
        if (!M.q() || hashSet.isEmpty()) {
            return;
        }
        c.a.c(new JSONArray((Collection) hashSet)).g();
    }

    public static final boolean d() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(c instrumentData, W response) {
        JSONObject jSONObjectD;
        q.g(instrumentData, "$instrumentData");
        q.g(response, "response");
        try {
            if (response.b() == null && (jSONObjectD = response.d()) != null && jSONObjectD.getBoolean(a.f18389s)) {
                instrumentData.a();
            }
        } catch (JSONException unused) {
        }
    }

    public final void e() {
        if (Y.b0()) {
            return;
        }
        File[] fileArrN = k.n();
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrN) {
            final c cVarD = c.a.d(file);
            if (cVarD.f()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crash_shield", cVarD.toString());
                    Q.c cVar = Q.f19280n;
                    N n10 = N.f30998a;
                    String str = String.format("%s/instruments", Arrays.copyOf(new Object[]{M.n()}, 1));
                    q.f(str, "format(format, *args)");
                    arrayList.add(cVar.A(null, str, jSONObject, new Q.b() { // from class: x4.a
                        @Override // com.facebook.Q.b
                        public final void a(W w10) {
                            b.f(cVarD, w10);
                        }
                    }));
                } catch (JSONException unused) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new V(arrayList).i();
    }
}
