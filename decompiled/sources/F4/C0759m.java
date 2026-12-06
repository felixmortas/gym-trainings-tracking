package F4;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import com.facebook.C1378a;
import com.facebook.C1512z;
import com.facebook.EnumC1420l;
import com.facebook.FacebookActivity;
import com.facebook.W;
import com.facebook.X;
import io.sentry.protocol.App;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2319w;
import p286v4.Y;
import p286v4.Z;

/* JADX INFO: renamed from: F4.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0759m extends DialogInterfaceOnCancelListenerC1186o {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f2489l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f2490m = "device/login";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f2491n = "device/login_status";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f2492o = 1349174;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f2493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f2494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f2495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0760n f2496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f2497e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile com.facebook.U f2498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile ScheduledFuture f2499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile c f2500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0767v.e f2503k;

    /* JADX INFO: renamed from: F4.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final b b(JSONObject jSONObject) throws JSONException {
            String strOptString;
            JSONArray jSONArray = jSONObject.getJSONObject(App.JsonKeys.APP_PERMISSIONS).getJSONArray("data");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                String permission = jSONObjectOptJSONObject.optString("permission");
                kotlin.jvm.internal.q.f(permission, "permission");
                if (permission.length() != 0 && !kotlin.jvm.internal.q.b(permission, "installed") && (strOptString = jSONObjectOptJSONObject.optString("status")) != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && strOptString.equals("declined")) {
                                arrayList2.add(permission);
                            }
                        } else if (strOptString.equals("granted")) {
                            arrayList.add(permission);
                        }
                    } else if (strOptString.equals("expired")) {
                        arrayList3.add(permission);
                    }
                }
            }
            return new b(arrayList, arrayList2, arrayList3);
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F4.m$b */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f2504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f2505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f2506c;

        public b(List grantedPermissions, List declinedPermissions, List expiredPermissions) {
            kotlin.jvm.internal.q.g(grantedPermissions, "grantedPermissions");
            kotlin.jvm.internal.q.g(declinedPermissions, "declinedPermissions");
            kotlin.jvm.internal.q.g(expiredPermissions, "expiredPermissions");
            this.f2504a = grantedPermissions;
            this.f2505b = declinedPermissions;
            this.f2506c = expiredPermissions;
        }

        public final List a() {
            return this.f2505b;
        }

        public final List b() {
            return this.f2506c;
        }

        public final List c() {
            return this.f2504a;
        }
    }

    /* JADX INFO: renamed from: F4.m$c */
    private static final class c implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f2510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f2511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f2512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f2507f = new b(null);
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: F4.m$c$a */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                kotlin.jvm.internal.q.g(parcel, "parcel");
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        /* JADX INFO: renamed from: F4.m$c$b */
        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public c() {
        }

        public final boolean A() {
            return this.f2512e != 0 && (new Date().getTime() - this.f2512e) - (this.f2511d * 1000) < 0;
        }

        public final String d() {
            return this.f2508a;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final long j() {
            return this.f2511d;
        }

        public final String o() {
            return this.f2510c;
        }

        public final String v() {
            return this.f2509b;
        }

        public final void w(long j10) {
            this.f2511d = j10;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            kotlin.jvm.internal.q.g(dest, "dest");
            dest.writeString(this.f2508a);
            dest.writeString(this.f2509b);
            dest.writeString(this.f2510c);
            dest.writeLong(this.f2511d);
            dest.writeLong(this.f2512e);
        }

        public final void x(long j10) {
            this.f2512e = j10;
        }

        public final void y(String str) {
            this.f2510c = str;
        }

        public final void z(String str) {
            this.f2509b = str;
            kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
            String str2 = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{str}, 1));
            kotlin.jvm.internal.q.f(str2, "format(locale, format, *args)");
            this.f2508a = str2;
        }

        protected c(Parcel parcel) {
            kotlin.jvm.internal.q.g(parcel, "parcel");
            this.f2508a = parcel.readString();
            this.f2509b = parcel.readString();
            this.f2510c = parcel.readString();
            this.f2511d = parcel.readLong();
            this.f2512e = parcel.readLong();
        }
    }

    /* JADX INFO: renamed from: F4.m$d */
    public static final class d extends Dialog {
        d(AbstractActivityC1191u abstractActivityC1191u, int i10) {
            super(abstractActivityC1191u, i10);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (C0759m.this.M()) {
                super.onBackPressed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(C0759m this$0, W response) {
        C1512z c1512z;
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(response, "response");
        if (this$0.f2497e.get()) {
            return;
        }
        com.facebook.C cB = response.b();
        if (cB == null) {
            try {
                JSONObject jSONObjectC = response.c();
                if (jSONObjectC == null) {
                    jSONObjectC = new JSONObject();
                }
                String string = jSONObjectC.getString("access_token");
                kotlin.jvm.internal.q.f(string, "resultObject.getString(\"access_token\")");
                this$0.P(string, jSONObjectC.getLong("expires_in"), Long.valueOf(jSONObjectC.optLong("data_access_expiration_time")));
                return;
            } catch (JSONException e10) {
                this$0.O(new C1512z(e10));
                return;
            }
        }
        int iD = cB.D();
        if (iD == f2492o || iD == 1349172) {
            this$0.V();
            return;
        }
        if (iD == 1349152) {
            c cVar = this$0.f2500h;
            if (cVar != null) {
                J3.a.a(cVar.v());
            }
            C0767v.e eVar = this$0.f2503k;
            if (eVar != null) {
                this$0.Y(eVar);
                return;
            } else {
                this$0.N();
                return;
            }
        }
        if (iD == 1349173) {
            this$0.N();
            return;
        }
        com.facebook.C cB2 = response.b();
        if (cB2 == null || (c1512z = cB2.z()) == null) {
            c1512z = new C1512z();
        }
        this$0.O(c1512z);
    }

    private final void G(String str, b bVar, String str2, Date date, Date date2) {
        C0760n c0760n = this.f2496d;
        if (c0760n != null) {
            c0760n.M(str2, com.facebook.M.n(), str, bVar.c(), bVar.a(), bVar.b(), EnumC1420l.DEVICE_AUTH, date, null, date2);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    private final com.facebook.Q J() {
        Bundle bundle = new Bundle();
        c cVar = this.f2500h;
        bundle.putString("code", cVar != null ? cVar.o() : null);
        bundle.putString("access_token", H());
        return com.facebook.Q.f19280n.B(null, f2491n, bundle, new com.facebook.Q.b() { // from class: F4.h
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                C0759m.E(this.f2476a, w10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(C0759m this$0, View view) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        this$0.N();
    }

    private final void P(final String str, long j10, Long l10) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date = null;
        Date date2 = j10 != 0 ? new Date(new Date().getTime() + (j10 * 1000)) : null;
        if ((l10 == null || l10.longValue() != 0) && l10 != null) {
            date = new Date(l10.longValue() * 1000);
        }
        final Date date3 = date;
        final Date date4 = date2;
        com.facebook.Q qX = com.facebook.Q.f19280n.x(new C1378a(str, com.facebook.M.n(), "0", null, null, null, null, date2, null, date3, null, 1024, null), "me", new com.facebook.Q.b() { // from class: F4.j
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                C0759m.Q(this.f2478a, str, date4, date3, w10);
            }
        });
        qX.I(X.GET);
        qX.J(bundle);
        qX.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(C0759m this$0, String accessToken, Date date, Date date2, W response) {
        JSONException jSONException;
        EnumSet enumSetX;
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(accessToken, "$accessToken");
        kotlin.jvm.internal.q.g(response, "response");
        if (this$0.f2497e.get()) {
            return;
        }
        com.facebook.C cB = response.b();
        if (cB != null) {
            C1512z c1512zZ = cB.z();
            if (c1512zZ == null) {
                c1512zZ = new C1512z();
            }
            this$0.O(c1512zZ);
            return;
        }
        try {
            JSONObject jSONObjectC = response.c();
            if (jSONObjectC == null) {
                try {
                    jSONObjectC = new JSONObject();
                } catch (JSONException e10) {
                    jSONException = e10;
                    this$0.O(new C1512z(jSONException));
                    return;
                }
            }
            String string = jSONObjectC.getString("id");
            kotlin.jvm.internal.q.f(string, "jsonObject.getString(\"id\")");
            b bVarB = f2489l.b(jSONObjectC);
            String string2 = jSONObjectC.getString("name");
            kotlin.jvm.internal.q.f(string2, "jsonObject.getString(\"name\")");
            c cVar = this$0.f2500h;
            if (cVar != null) {
                J3.a.a(cVar.v());
            }
            C2319w c2319wF = p286v4.A.f(com.facebook.M.n());
            if (!kotlin.jvm.internal.q.b((c2319wF == null || (enumSetX = c2319wF.x()) == null) ? null : Boolean.valueOf(enumSetX.contains(p286v4.Q.RequireConfirm)), Boolean.TRUE) || this$0.f2502j) {
                this$0.G(string, bVarB, accessToken, date, date2);
            } else {
                this$0.f2502j = true;
                this$0.S(string, bVarB, accessToken, string2, date, date2);
            }
        } catch (JSONException e11) {
            jSONException = e11;
        }
    }

    private final void R() {
        c cVar = this.f2500h;
        if (cVar != null) {
            cVar.x(new Date().getTime());
        }
        this.f2498f = J().l();
    }

    private final void S(final String str, final b bVar, final String str2, String str3, final Date date, final Date date2) {
        String string = getResources().getString(p233r3.e.f35110g);
        kotlin.jvm.internal.q.f(string, "resources.getString(R.st…login_confirmation_title)");
        String string2 = getResources().getString(p233r3.e.f35109f);
        kotlin.jvm.internal.q.f(string2, "resources.getString(R.st…confirmation_continue_as)");
        String string3 = getResources().getString(p233r3.e.f35108e);
        kotlin.jvm.internal.q.f(string3, "resources.getString(R.st…ogin_confirmation_cancel)");
        kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
        String str4 = String.format(string2, Arrays.copyOf(new Object[]{str3}, 1));
        kotlin.jvm.internal.q.f(str4, "format(format, *args)");
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setMessage(string).setCancelable(true).setNegativeButton(str4, new DialogInterface.OnClickListener() { // from class: F4.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                C0759m.T(this.f2482a, str, bVar, str2, date, date2, dialogInterface, i10);
            }
        }).setPositiveButton(string3, new DialogInterface.OnClickListener() { // from class: F4.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                C0759m.U(this.f2488a, dialogInterface, i10);
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(C0759m this$0, String userId, b permissions, String accessToken, Date date, Date date2, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(userId, "$userId");
        kotlin.jvm.internal.q.g(permissions, "$permissions");
        kotlin.jvm.internal.q.g(accessToken, "$accessToken");
        this$0.G(userId, permissions, accessToken, date, date2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(C0759m this$0, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        View viewK = this$0.K(false);
        Dialog dialog = this$0.getDialog();
        if (dialog != null) {
            dialog.setContentView(viewK);
        }
        C0767v.e eVar = this$0.f2503k;
        if (eVar != null) {
            this$0.Y(eVar);
        }
    }

    private final void V() {
        c cVar = this.f2500h;
        Long lValueOf = cVar != null ? Long.valueOf(cVar.j()) : null;
        if (lValueOf != null) {
            this.f2499g = C0760n.f2514e.a().schedule(new Runnable() { // from class: F4.g
                @Override // java.lang.Runnable
                public final void run() {
                    C0759m.W(this.f2475a);
                }
            }, lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(C0759m this$0) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        this$0.R();
    }

    private final void X(c cVar) {
        this.f2500h = cVar;
        TextView textView = this.f2494b;
        View view = null;
        if (textView == null) {
            kotlin.jvm.internal.q.v("confirmationCode");
            textView = null;
        }
        textView.setText(cVar.v());
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), J3.a.c(cVar.d()));
        TextView textView2 = this.f2495c;
        if (textView2 == null) {
            kotlin.jvm.internal.q.v("instructions");
            textView2 = null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.f2494b;
        if (textView3 == null) {
            kotlin.jvm.internal.q.v("confirmationCode");
            textView3 = null;
        }
        textView3.setVisibility(0);
        View view2 = this.f2493a;
        if (view2 == null) {
            kotlin.jvm.internal.q.v("progressBar");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        if (!this.f2502j && J3.a.f(cVar.v())) {
            new V2.P(getContext()).f("fb_smart_login_service");
        }
        if (cVar.A()) {
            V();
        } else {
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(C0759m this$0, W response) {
        C1512z c1512z;
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(response, "response");
        if (this$0.f2501i) {
            return;
        }
        if (response.b() != null) {
            com.facebook.C cB = response.b();
            if (cB == null || (c1512z = cB.z()) == null) {
                c1512z = new C1512z();
            }
            this$0.O(c1512z);
            return;
        }
        JSONObject jSONObjectC = response.c();
        if (jSONObjectC == null) {
            jSONObjectC = new JSONObject();
        }
        c cVar = new c();
        try {
            cVar.z(jSONObjectC.getString("user_code"));
            cVar.y(jSONObjectC.getString("code"));
            cVar.w(jSONObjectC.getLong("interval"));
            this$0.X(cVar);
        } catch (JSONException e10) {
            this$0.O(new C1512z(e10));
        }
    }

    public Map F() {
        return null;
    }

    public String H() {
        return Z.b() + '|' + Z.c();
    }

    protected int I(boolean z10) {
        return z10 ? p233r3.d.f35103d : p233r3.d.f35101b;
    }

    protected View K(boolean z10) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        kotlin.jvm.internal.q.f(layoutInflater, "requireActivity().layoutInflater");
        TextView textView = null;
        View viewInflate = layoutInflater.inflate(I(z10), (ViewGroup) null);
        kotlin.jvm.internal.q.f(viewInflate, "inflater.inflate(getLayo…esId(isSmartLogin), null)");
        View viewFindViewById = viewInflate.findViewById(p233r3.c.f35099f);
        kotlin.jvm.internal.q.f(viewFindViewById, "view.findViewById(R.id.progress_bar)");
        this.f2493a = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(p233r3.c.f35098e);
        kotlin.jvm.internal.q.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f2494b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(p233r3.c.f35094a);
        kotlin.jvm.internal.q.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.Button");
        ((Button) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: F4.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0759m.L(this.f2474a, view);
            }
        });
        View viewFindViewById4 = viewInflate.findViewById(p233r3.c.f35095b);
        kotlin.jvm.internal.q.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById4;
        this.f2495c = textView2;
        if (textView2 == null) {
            kotlin.jvm.internal.q.v("instructions");
        } else {
            textView = textView2;
        }
        textView.setText(Html.fromHtml(getString(p233r3.e.f35104a)));
        return viewInflate;
    }

    protected boolean M() {
        return true;
    }

    protected void N() {
        if (this.f2497e.compareAndSet(false, true)) {
            c cVar = this.f2500h;
            if (cVar != null) {
                J3.a.a(cVar.v());
            }
            C0760n c0760n = this.f2496d;
            if (c0760n != null) {
                c0760n.K();
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    protected void O(C1512z ex) {
        kotlin.jvm.internal.q.g(ex, "ex");
        if (this.f2497e.compareAndSet(false, true)) {
            c cVar = this.f2500h;
            if (cVar != null) {
                J3.a.a(cVar.v());
            }
            C0760n c0760n = this.f2496d;
            if (c0760n != null) {
                c0760n.L(ex);
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public void Y(C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        this.f2503k = request;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(com.amazon.a.a.o.b.f.f17904a, request.I()));
        Y.t0(bundle, "redirect_uri", request.B());
        Y.t0(bundle, "target_user_id", request.A());
        bundle.putString("access_token", H());
        Map mapF = F();
        bundle.putString("device_info", J3.a.d(mapF != null ? p306wb.L.z(mapF) : null));
        com.facebook.Q.f19280n.B(null, f2490m, bundle, new com.facebook.Q.b() { // from class: F4.i
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                C0759m.Z(this.f2477a, w10);
            }
        }).l();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public Dialog onCreateDialog(Bundle bundle) {
        d dVar = new d(requireActivity(), p233r3.f.f35112b);
        dVar.setContentView(K(J3.a.e() && !this.f2502j));
        return dVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        c cVar;
        C0767v c0767vC;
        kotlin.jvm.internal.q.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        AbstractActivityC1191u abstractActivityC1191uRequireActivity = requireActivity();
        kotlin.jvm.internal.q.e(abstractActivityC1191uRequireActivity, "null cannot be cast to non-null type com.facebook.FacebookActivity");
        z zVar = (z) ((FacebookActivity) abstractActivityC1191uRequireActivity).w();
        this.f2496d = (C0760n) ((zVar == null || (c0767vC = zVar.C()) == null) ? null : c0767vC.C());
        if (bundle != null && (cVar = (c) bundle.getParcelable("request_state")) != null) {
            X(cVar);
        }
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f2501i = true;
        this.f2497e.set(true);
        super.onDestroyView();
        com.facebook.U u10 = this.f2498f;
        if (u10 != null) {
            u10.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.f2499g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.q.g(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.f2501i) {
            return;
        }
        N();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.q.g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f2500h != null) {
            outState.putParcelable("request_state", this.f2500h);
        }
    }
}
