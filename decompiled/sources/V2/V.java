package V2;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2299b;
import p286v4.C2315s;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f8631f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f8632g = V.class.getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f8633h = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2299b f8634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f8636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f8637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8638e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public V(C2299b attributionIdentifiers, String anonymousAppDeviceGUID) {
        kotlin.jvm.internal.q.g(attributionIdentifiers, "attributionIdentifiers");
        kotlin.jvm.internal.q.g(anonymousAppDeviceGUID, "anonymousAppDeviceGUID");
        this.f8634a = attributionIdentifiers;
        this.f8635b = anonymousAppDeviceGUID;
        this.f8636c = new ArrayList();
        this.f8637d = new ArrayList();
    }

    private final void f(com.facebook.Q q10, Context context, int i10, JSONArray jSONArray, JSONArray jSONArray2, boolean z10) {
        JSONObject jSONObject;
        try {
            if (A4.a.c(this)) {
                return;
            }
            try {
                jSONObject = p102h3.i.a(h3.i.a.CUSTOM_APP_EVENTS, this.f8634a, this.f8635b, z10, context);
                if (this.f8638e > 0) {
                    jSONObject.put("num_skipped_events", i10);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            q10.G(jSONObject);
            Bundle bundleU = q10.u();
            String string = jSONArray.toString();
            kotlin.jvm.internal.q.f(string, "events.toString()");
            bundleU.putString("custom_events", string);
            if (C2315s.g(C2315s.b.IapLoggingLib5To7)) {
                bundleU.putString("operational_parameters", jSONArray2.toString());
            }
            q10.K(string);
            q10.J(bundleU);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final synchronized void a(C1001e event) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(event, "event");
            if (this.f8636c.size() + this.f8637d.size() >= f8633h) {
                this.f8638e++;
            } else {
                this.f8636c.add(event);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final synchronized void b(boolean z10) {
        if (A4.a.c(this)) {
            return;
        }
        if (z10) {
            try {
                this.f8636c.addAll(this.f8637d);
            } catch (Throwable th) {
                A4.a.b(th, this);
                return;
            }
        }
        this.f8637d.clear();
        this.f8638e = 0;
    }

    public final synchronized int c() {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            return this.f8636c.size();
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    public final synchronized List d() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            List list = this.f8636c;
            this.f8636c = new ArrayList();
            return list;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final int e(com.facebook.Q request, Context applicationContext, boolean z10, boolean z11) {
        Throwable th;
        Throwable th2;
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            kotlin.jvm.internal.q.g(request, "request");
            kotlin.jvm.internal.q.g(applicationContext, "applicationContext");
            try {
                synchronized (this) {
                    try {
                        int i10 = this.f8638e;
                        p004a3.a.d(this.f8636c);
                        this.f8637d.addAll(this.f8636c);
                        this.f8636c.clear();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        for (C1001e c1001e : this.f8637d) {
                            try {
                                if (z10 || !c1001e.h()) {
                                    jSONArray.put(c1001e.e());
                                    jSONArray2.put(c1001e.g());
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            p293vb.H h10 = p293vb.H.f36859a;
                            f(request, applicationContext, i10, jSONArray, jSONArray2, z11);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th4) {
                            th = th4;
                            A4.a.b(th, this);
                            return 0;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                A4.a.b(th, this);
                return 0;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
