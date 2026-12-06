package p325y4;

import A4.a;
import com.facebook.M;
import com.facebook.Q;
import com.facebook.W;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;
import p306wb.AbstractC2399p;
import p306wb.I;
import p312x4.c;
import p312x4.k;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f38883a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f38884b = new AtomicBoolean(false);

    private e() {
    }

    public static final synchronized void c() {
        if (a.c(e.class)) {
            return;
        }
        try {
            if (f38884b.getAndSet(true)) {
                return;
            }
            if (M.q()) {
                d();
            }
            b.d();
        } catch (Throwable th) {
            a.b(th, e.class);
        }
    }

    public static final void d() {
        if (a.c(e.class)) {
            return;
        }
        try {
            if (Y.b0()) {
                return;
            }
            File[] fileArrL = k.l();
            ArrayList arrayList = new ArrayList(fileArrL.length);
            for (File file : fileArrL) {
                arrayList.add(c.a.d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((c) obj).f()) {
                    arrayList2.add(obj);
                }
            }
            final List listY0 = AbstractC2399p.y0(arrayList2, new Comparator() { // from class: y4.c
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return e.e((p312x4.c) obj2, (p312x4.c) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator it = Ob.k.q(0, Math.min(listY0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listY0.get(((I) it).b()));
            }
            k.s("anr_reports", jSONArray, new Q.b() { // from class: y4.d
                @Override // com.facebook.Q.b
                public final void a(W w10) {
                    e.f(listY0, w10);
                }
            });
        } catch (Throwable th) {
            a.b(th, e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(c cVar, c o10) {
        if (a.c(e.class)) {
            return 0;
        }
        try {
            q.f(o10, "o2");
            return cVar.b(o10);
        } catch (Throwable th) {
            a.b(th, e.class);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(List validReports, W response) {
        JSONObject jSONObjectD;
        if (a.c(e.class)) {
            return;
        }
        try {
            q.g(validReports, "$validReports");
            q.g(response, "response");
            try {
                if (response.b() == null && (jSONObjectD = response.d()) != null && jSONObjectD.getBoolean(com.amazon.device.simplesignin.a.a.a.f18389s)) {
                    Iterator it = validReports.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).a();
                    }
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            a.b(th, e.class);
        }
    }
}
