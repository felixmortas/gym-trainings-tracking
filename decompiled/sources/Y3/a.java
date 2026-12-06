package Y3;

import R4.m;
import R4.o;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.C1378a;
import com.facebook.C1512z;
import com.facebook.InterfaceC1508v;
import com.facebook.M;
import com.facebook.W;
import com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity;
import io.sentry.SentryBaseEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.AbstractC2308k;
import p286v4.C2298a;
import p286v4.C2302e;
import p286v4.C2304g;
import p286v4.C2307j;
import p286v4.Z;

/* JADX INFO: loaded from: classes.dex */
public class a extends AbstractC2308k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f9821i = C2302e.c.GameRequest.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC1508v f9822h;

    /* JADX INFO: renamed from: Y3.a$a, reason: collision with other inner class name */
    class C0201a extends R4.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1508v f9823b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0201a(InterfaceC1508v interfaceC1508v, InterfaceC1508v interfaceC1508v2) {
            super(interfaceC1508v);
            this.f9823b = interfaceC1508v2;
        }

        @Override // R4.g
        public void c(C2298a c2298a, Bundle bundle) {
            if (bundle != null) {
                this.f9823b.onSuccess(new f(bundle, (C0201a) null));
            } else {
                a(c2298a);
            }
        }
    }

    class b implements C2302e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ R4.g f9825a;

        b(R4.g gVar) {
            this.f9825a = gVar;
        }

        @Override // p286v4.C2302e.a
        public boolean a(int i10, Intent intent) {
            return m.p(a.this.h(), i10, intent, this.f9825a);
        }
    }

    class c implements Z3.c.InterfaceC0205c {
        c() {
        }

        @Override // Z3.c.InterfaceC0205c
        public void a(W w10) {
            if (a.this.f9822h != null) {
                if (w10.b() != null) {
                    a.this.f9822h.b(new C1512z(w10.b().v()));
                } else {
                    a.this.f9822h.onSuccess(new f(w10, (C0201a) null));
                }
            }
        }
    }

    private class d extends AbstractC2308k.b {
        private d() {
            super();
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.c cVar, boolean z10) {
            return C2304g.a() != null && Z.e(a.this.f(), C2304g.b());
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.c cVar) {
            R4.c.a(cVar);
            C2298a c2298aE = a.this.e();
            Bundle bundleA = o.a(cVar);
            C1378a c1378aV = C1378a.v();
            if (c1378aV != null) {
                bundleA.putString("app_id", c1378aV.o());
            } else {
                bundleA.putString("app_id", M.n());
            }
            bundleA.putString("redirect_uri", C2304g.b());
            C2307j.i(c2298aE, "apprequests", bundleA);
            return c2298aE;
        }

        /* synthetic */ d(a aVar, C0201a c0201a) {
            this();
        }
    }

    private class e extends AbstractC2308k.b {
        private e() {
            super();
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.c cVar, boolean z10) {
            PackageManager packageManager = a.this.f().getPackageManager();
            Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
            intent.setType("text/plain");
            boolean z11 = intent.resolveActivity(packageManager) != null;
            C1378a c1378aV = C1378a.v();
            return z11 && (c1378aV != null && c1378aV.A() != null && "gaming".equals(c1378aV.A()));
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.c cVar) {
            C2298a c2298aE = a.this.e();
            Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
            intent.setType("text/plain");
            C1378a c1378aV = C1378a.v();
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", "GAME_REQUESTS");
            if (c1378aV != null) {
                bundle.putString("app_id", c1378aV.o());
            } else {
                bundle.putString("app_id", M.n());
            }
            bundle.putString("actionType", cVar.d() != null ? cVar.d().name() : null);
            bundle.putString("message", cVar.w());
            bundle.putString("title", cVar.A());
            bundle.putString("data", cVar.o());
            bundle.putString("cta", cVar.j());
            cVar.y();
            JSONArray jSONArray = new JSONArray();
            if (cVar.y() != null) {
                Iterator it = cVar.y().iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            bundle.putString("to", jSONArray.toString());
            p286v4.M.F(intent, c2298aE.c().toString(), "", p286v4.M.z(), bundle);
            c2298aE.g(intent);
            return c2298aE;
        }

        /* synthetic */ e(a aVar, C0201a c0201a) {
            this();
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f9830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List f9831b;

        /* synthetic */ f(Bundle bundle, C0201a c0201a) {
            this(bundle);
        }

        public String a() {
            return this.f9830a;
        }

        public List b() {
            return this.f9831b;
        }

        /* synthetic */ f(W w10, C0201a c0201a) {
            this(w10);
        }

        private f(Bundle bundle) {
            this.f9830a = bundle.getString(SentryBaseEvent.JsonKeys.REQUEST);
            this.f9831b = new ArrayList();
            while (bundle.containsKey(String.format("to[%d]", Integer.valueOf(this.f9831b.size())))) {
                List list = this.f9831b;
                list.add(bundle.getString(String.format("to[%d]", Integer.valueOf(list.size()))));
            }
        }

        private f(W w10) {
            try {
                JSONObject jSONObjectC = w10.c();
                JSONObject jSONObjectOptJSONObject = jSONObjectC.optJSONObject("data");
                jSONObjectC = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObjectC;
                this.f9830a = jSONObjectC.getString(ProxyAmazonBillingActivity.EXTRAS_REQUEST_ID);
                this.f9831b = new ArrayList();
                JSONArray jSONArray = jSONObjectC.getJSONArray("to");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    this.f9831b.add(jSONArray.getString(i10));
                }
            } catch (JSONException unused) {
                this.f9830a = null;
                this.f9831b = new ArrayList();
            }
        }
    }

    private class g extends AbstractC2308k.b {
        private g() {
            super();
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.c cVar, boolean z10) {
            return true;
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.c cVar) {
            R4.c.a(cVar);
            C2298a c2298aE = a.this.e();
            C2307j.m(c2298aE, "apprequests", o.a(cVar));
            return c2298aE;
        }

        /* synthetic */ g(a aVar, C0201a c0201a) {
            this();
        }
    }

    public a(Activity activity) {
        super(activity, f9821i);
    }

    public static boolean r() {
        return true;
    }

    private void s(S4.c cVar, Object obj) {
        Activity activityF = f();
        C1378a c1378aV = C1378a.v();
        if (c1378aV == null || c1378aV.G()) {
            throw new C1512z("Attempted to open GameRequestDialog with an invalid access token");
        }
        c cVar2 = new c();
        String strO = c1378aV.o();
        String strName = cVar.d() != null ? cVar.d().name() : null;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("appID", strO);
            jSONObject.put("actionType", strName);
            jSONObject.put("message", cVar.w());
            jSONObject.put("cta", cVar.j());
            jSONObject.put("title", cVar.A());
            jSONObject.put("data", cVar.o());
            jSONObject.put(RRWebOptionsEvent.EVENT_TAG, cVar.v());
            if (cVar.y() != null) {
                Iterator it = cVar.y().iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            jSONObject.put("to", jSONArray);
            Z3.c.h(activityF, jSONObject, cVar2, p005a4.b.OPEN_GAME_REQUESTS_DIALOG);
        } catch (JSONException unused) {
            InterfaceC1508v interfaceC1508v = this.f9822h;
            if (interfaceC1508v != null) {
                interfaceC1508v.b(new C1512z("Couldn't prepare Game Request Dialog"));
            }
        }
    }

    @Override // p286v4.AbstractC2308k
    protected C2298a e() {
        return new C2298a(h());
    }

    @Override // p286v4.AbstractC2308k
    protected List g() {
        ArrayList arrayList = new ArrayList();
        C0201a c0201a = null;
        arrayList.add(new e(this, c0201a));
        arrayList.add(new d(this, c0201a));
        arrayList.add(new g(this, c0201a));
        return arrayList;
    }

    @Override // p286v4.AbstractC2308k
    protected void k(C2302e c2302e, InterfaceC1508v interfaceC1508v) {
        this.f9822h = interfaceC1508v;
        c2302e.c(h(), new b(interfaceC1508v == null ? null : new C0201a(interfaceC1508v, interfaceC1508v)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p286v4.AbstractC2308k
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void n(S4.c cVar, Object obj) {
        if (Z3.a.a()) {
            s(cVar, obj);
        } else {
            super.n(cVar, obj);
        }
    }
}
