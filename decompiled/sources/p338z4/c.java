package p338z4;

import android.util.Log;
import com.facebook.M;
import com.facebook.Q;
import com.facebook.W;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;
import p306wb.AbstractC2399p;
import p306wb.I;
import p312x4.b;
import p312x4.c;
import p312x4.k;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f39130b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f39131c = c.class.getCanonicalName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static c f39132d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f39133a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void d() {
            if (Y.b0()) {
                return;
            }
            File[] fileArrP = k.p();
            ArrayList arrayList = new ArrayList(fileArrP.length);
            for (File file : fileArrP) {
                arrayList.add(x4.c.a.d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((p312x4.c) obj).f()) {
                    arrayList2.add(obj);
                }
            }
            final List listY0 = AbstractC2399p.y0(arrayList2, new Comparator() { // from class: z4.a
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return c.a.e((c) obj2, (c) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator it = Ob.k.q(0, Math.min(listY0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listY0.get(((I) it).b()));
            }
            k.s("crash_reports", jSONArray, new Q.b() { // from class: z4.b
                @Override // com.facebook.Q.b
                public final void a(W w10) {
                    c.a.f(listY0, w10);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int e(p312x4.c cVar, p312x4.c o10) {
            q.f(o10, "o2");
            return cVar.b(o10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(List validReports, W response) {
            JSONObject jSONObjectD;
            q.g(validReports, "$validReports");
            q.g(response, "response");
            try {
                if (response.b() == null && (jSONObjectD = response.d()) != null && jSONObjectD.getBoolean(com.amazon.device.simplesignin.a.a.a.f18389s)) {
                    Iterator it = validReports.iterator();
                    while (it.hasNext()) {
                        ((p312x4.c) it.next()).a();
                    }
                }
            } catch (JSONException unused) {
            }
        }

        public final synchronized void c() {
            try {
                if (M.q()) {
                    d();
                }
                if (c.f39132d != null) {
                    Log.w(c.f39131c, "Already enabled!");
                } else {
                    c.f39132d = new c(Thread.getDefaultUncaughtExceptionHandler(), null);
                    Thread.setDefaultUncaughtExceptionHandler(c.f39132d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, DefaultConstructorMarker defaultConstructorMarker) {
        this(uncaughtExceptionHandler);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t10, Throwable e10) {
        q.g(t10, "t");
        q.g(e10, "e");
        if (k.j(e10)) {
            b.c(e10);
            x4.c.a.b(e10, p312x4.c.EnumC0657c.CrashReport).g();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f39133a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t10, e10);
        }
    }

    private c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f39133a = uncaughtExceptionHandler;
    }
}
