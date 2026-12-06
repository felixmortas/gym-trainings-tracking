package F4;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.C1512z;
import com.facebook.EnumC1420l;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class r extends F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0762p f2522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f2521f = new b(null);
    public static final Parcelable.Creator<r> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public r createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new r(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public r[] newArray(int i10) {
            return new r[i10];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c implements Y.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f2524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f2525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C0767v.e f2526c;

        c(Bundle bundle, r rVar, C0767v.e eVar) {
            this.f2524a = bundle;
            this.f2525b = rVar;
            this.f2526c = eVar;
        }

        @Override // v4.Y.a
        public void a(JSONObject jSONObject) {
            try {
                this.f2524a.putString("com.facebook.platform.extra.USER_ID", jSONObject != null ? jSONObject.getString("id") : null);
                this.f2525b.K(this.f2526c, this.f2524a);
            } catch (JSONException e10) {
                this.f2525b.v().y(C0767v.f.c.d(C0767v.f.f2583i, this.f2525b.v().H(), "Caught exception", e10.getMessage(), null, 8, null));
            }
        }

        @Override // v4.Y.a
        public void b(C1512z c1512z) {
            this.f2525b.v().y(C0767v.f.c.d(C0767v.f.f2583i, this.f2525b.v().H(), "Caught exception", c1512z != null ? c1512z.getMessage() : null, null, 8, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C0767v loginClient) {
        super(loginClient);
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
        this.f2523e = "get_token";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(r this$0, C0767v.e request, Bundle bundle) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(request, "$request");
        this$0.J(request, bundle);
    }

    @Override // F4.F
    public int G(final C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        Context contextB = v().B();
        if (contextB == null) {
            contextB = com.facebook.M.m();
        }
        C0762p c0762p = new C0762p(contextB, request);
        this.f2522d = c0762p;
        if (!c0762p.g()) {
            return 0;
        }
        v().K();
        v4.N.b bVar = new v4.N.b() { // from class: F4.q
            @Override // v4.N.b
            public final void a(Bundle bundle) {
                r.L(this.f2519a, request, bundle);
            }
        };
        C0762p c0762p2 = this.f2522d;
        if (c0762p2 == null) {
            return 1;
        }
        c0762p2.f(bVar);
        return 1;
    }

    public final void I(C0767v.e request, Bundle result) {
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(result, "result");
        String string = result.getString("com.facebook.platform.extra.USER_ID");
        if (string != null && string.length() != 0) {
            K(request, result);
            return;
        }
        v().K();
        String string2 = result.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (string2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        kotlin.jvm.internal.q.f(string2, "checkNotNull(result.getS…ocol.EXTRA_ACCESS_TOKEN))");
        Y.H(string2, new c(result, this, request));
    }

    public final void J(C0767v.e request, Bundle bundle) {
        kotlin.jvm.internal.q.g(request, "request");
        C0762p c0762p = this.f2522d;
        if (c0762p != null) {
            c0762p.f(null);
        }
        this.f2522d = null;
        v().L();
        if (bundle != null) {
            List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = AbstractC2399p.k();
            }
            Set<String> setI = request.I();
            if (setI == null) {
                setI = p306wb.U.e();
            }
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (setI.contains("openid") && (string == null || string.length() == 0)) {
                v().T();
                return;
            }
            if (stringArrayList.containsAll(setI)) {
                I(request, bundle);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : setI) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                d("new_permissions", TextUtils.join(com.amazon.a.a.o.b.f.f17904a, hashSet));
            }
            request.T(hashSet);
        }
        v().T();
    }

    public final void K(C0767v.e request, Bundle result) {
        C0767v.f fVarD;
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(result, "result");
        try {
            F.a aVar = F.f2333c;
            fVarD = C0767v.f.f2583i.b(request, aVar.a(result, EnumC1420l.FACEBOOK_APPLICATION_SERVICE, request.j()), aVar.c(result, request.H()));
        } catch (C1512z e10) {
            fVarD = C0767v.f.c.d(C0767v.f.f2583i, v().H(), null, e10.getMessage(), null, 8, null);
        }
        v().z(fVarD);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // F4.F
    public void j() {
        C0762p c0762p = this.f2522d;
        if (c0762p != null) {
            c0762p.b();
            c0762p.f(null);
            this.f2522d = null;
        }
    }

    @Override // F4.F
    public String x() {
        return this.f2523e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Parcel source) {
        super(source);
        kotlin.jvm.internal.q.g(source, "source");
        this.f2523e = "get_token";
    }
}
