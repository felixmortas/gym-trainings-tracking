package p155l3;

import Rb.m;
import V2.P;
import android.os.Bundle;
import android.view.View;
import com.amazon.a.a.o.b.f;
import com.facebook.M;
import com.facebook.Q;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f31808e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f31809f = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.OnClickListener f31810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f31811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f31812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f31813d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str, String str2, float[] fArr) {
            if (e.f(str)) {
                new P(M.m()).e(str, str2);
            } else if (e.e(str)) {
                h(str, str2, fArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean f(String str, final String str2) {
            final String strD = b.d(str);
            if (strD == null) {
                return false;
            }
            if (q.b(strD, Request.JsonKeys.OTHER)) {
                return true;
            }
            Y.F0(new Runnable() { // from class: l3.i
                @Override // java.lang.Runnable
                public final void run() {
                    j.a.g(strD, str2);
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(String queriedEvent, String buttonText) {
            q.g(queriedEvent, "$queriedEvent");
            q.g(buttonText, "$buttonText");
            j.f31808e.e(queriedEvent, buttonText, new float[0]);
        }

        private final void h(String str, String str2, float[] fArr) {
            Bundle bundle = new Bundle();
            try {
                bundle.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb2 = new StringBuilder();
                for (float f10 : fArr) {
                    sb2.append(f10);
                    sb2.append(f.f17904a);
                }
                jSONObject.put("dense", sb2.toString());
                jSONObject.put("button_text", str2);
                bundle.putString("metadata", jSONObject.toString());
                Q.c cVar = Q.f19280n;
                N n10 = N.f30998a;
                String str3 = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{M.n()}, 1));
                q.f(str3, "format(locale, format, *args)");
                Q qA = cVar.A(null, str3, null, null);
                qA.J(bundle);
                qA.k();
            } catch (JSONException unused) {
            }
        }

        public final void d(View hostView, View rootView, String activityName) {
            q.g(hostView, "hostView");
            q.g(rootView, "rootView");
            q.g(activityName, "activityName");
            int iHashCode = hostView.hashCode();
            if (j.b().contains(Integer.valueOf(iHashCode))) {
                return;
            }
            Z2.f.r(hostView, new j(hostView, rootView, activityName, null));
            j.b().add(Integer.valueOf(iHashCode));
        }

        private a() {
        }
    }

    public /* synthetic */ j(View view, View view2, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, view2, str);
    }

    public static final /* synthetic */ Set b() {
        if (A4.a.c(j.class)) {
            return null;
        }
        try {
            return f31809f;
        } catch (Throwable th) {
            A4.a.b(th, j.class);
            return null;
        }
    }

    private final void c(final String str, final String str2, final JSONObject jSONObject) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Y.F0(new Runnable() { // from class: l3.h
                @Override // java.lang.Runnable
                public final void run() {
                    j.d(jSONObject, str2, this, str);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(JSONObject viewData, String buttonText, j this$0, String pathID) {
        String[] strArrQ;
        if (A4.a.c(j.class)) {
            return;
        }
        try {
            q.g(viewData, "$viewData");
            q.g(buttonText, "$buttonText");
            q.g(this$0, "this$0");
            q.g(pathID, "$pathID");
            try {
                String lowerCase = Y.v(M.m()).toLowerCase();
                q.f(lowerCase, "this as java.lang.String).toLowerCase()");
                float[] fArrA = p155l3.a.a(viewData, lowerCase);
                String strC = p155l3.a.c(buttonText, this$0.f31813d, lowerCase);
                if (fArrA != null && (strArrQ = p116i3.f.q(i3.f.a.MTML_APP_EVENT_PREDICTION, new float[][]{fArrA}, new String[]{strC})) != null) {
                    String str = strArrQ[0];
                    b.a(pathID, str);
                    if (q.b(str, Request.JsonKeys.OTHER)) {
                        return;
                    }
                    f31808e.e(str, buttonText, fArrA);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            A4.a.b(th, j.class);
        }
    }

    private final void e() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            View view = (View) this.f31811b.get();
            View view2 = (View) this.f31812c.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String strD = c.d(view2);
                String strB = b.b(view2, strD);
                if (strB != null && !f31808e.f(strB, strD)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("view", c.b(view, view2));
                    jSONObject.put("screenname", this.f31813d);
                    c(strB, strD, jSONObject);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (A4.a.c(this)) {
                return;
            }
            try {
                q.g(view, "view");
                View.OnClickListener onClickListener = this.f31810a;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                e();
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        } catch (Throwable th2) {
            A4.a.b(th2, this);
        }
    }

    private j(View view, View view2, String str) {
        this.f31810a = Z2.f.g(view);
        this.f31811b = new WeakReference(view2);
        this.f31812c = new WeakReference(view);
        String lowerCase = str.toLowerCase();
        q.f(lowerCase, "this as java.lang.String).toLowerCase()");
        this.f31813d = m.E(lowerCase, "activity", "", false, 4, null);
    }
}
