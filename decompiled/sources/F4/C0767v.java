package F4;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import app.notifee.core.event.LogEvent;
import com.facebook.C1378a;
import com.facebook.C1422n;
import com.facebook.C1512z;
import com.facebook.CustomTabMainActivity;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2302e;
import p286v4.Y;
import p286v4.Z;

/* JADX INFO: renamed from: F4.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0767v implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private F[] f2548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Fragment f2550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f2551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f2552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f2554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f2555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f2556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private B f2557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f2546m = new c(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f2547n = C0767v.class.getSimpleName();
    public static final Parcelable.Creator<C0767v> CREATOR = new b();

    /* JADX INFO: renamed from: F4.v$a */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: F4.v$b */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0767v createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C0767v(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0767v[] newArray(int i10) {
            return new C0767v[i10];
        }
    }

    /* JADX INFO: renamed from: F4.v$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Session.JsonKeys.INIT, System.currentTimeMillis());
            } catch (JSONException e10) {
                Y.m0(C0767v.f2547n, "Failed to create e2e JSON", e10);
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.q.f(string, "e2e.toString()");
            return string;
        }

        public final int b() {
            return C2302e.c.Login.b();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: F4.v$d */
    public interface d {
        void a(f fVar);
    }

    /* JADX INFO: renamed from: F4.v$e */
    public static final class e implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EnumC0766u f2561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set f2562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final EnumC0751e f2563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f2564d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f2565e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f2566f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f2567g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f2568h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f2569i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f2570j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f2571k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f2572l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f2573m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final H f2574n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f2575o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f2576p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f2577q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private String f2578r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final String f2579s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final String f2580t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final String f2581u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final EnumC0747a f2582v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final b f2560w = new b(null);
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: F4.v$e$a */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel source) {
                kotlin.jvm.internal.q.g(source, "source");
                return new e(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        /* JADX INFO: renamed from: F4.v$e$b */
        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ e(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        public final String A() {
            return this.f2571k;
        }

        public final String B() {
            return this.f2569i;
        }

        public final boolean C() {
            return this.f2577q;
        }

        public final String D() {
            return this.f2566f;
        }

        public final EnumC0766u E() {
            return this.f2561a;
        }

        public final H F() {
            return this.f2574n;
        }

        public final String G() {
            return this.f2572l;
        }

        public final String H() {
            return this.f2579s;
        }

        public final Set I() {
            return this.f2562b;
        }

        public final String J() {
            return this.f2565e;
        }

        public final boolean K() {
            return this.f2573m;
        }

        public final boolean L() {
            Iterator it = this.f2562b.iterator();
            while (it.hasNext()) {
                if (E.f2312j.e((String) it.next())) {
                    return true;
                }
            }
            return false;
        }

        public final boolean M() {
            return this.f2575o;
        }

        public final boolean N() {
            return this.f2574n == H.INSTAGRAM;
        }

        public final boolean O() {
            return this.f2568h;
        }

        public final void P(String str) {
            this.f2578r = str;
        }

        public final void Q(String str) {
            kotlin.jvm.internal.q.g(str, "<set-?>");
            this.f2567g = str;
        }

        public final void R(boolean z10) {
            this.f2575o = z10;
        }

        public final void S(String str) {
            this.f2572l = str;
        }

        public final void T(Set set) {
            kotlin.jvm.internal.q.g(set, "<set-?>");
            this.f2562b = set;
        }

        public final void U(boolean z10) {
            this.f2568h = z10;
        }

        public final void V(boolean z10) {
            this.f2573m = z10;
        }

        public final void W(boolean z10) {
            this.f2576p = z10;
        }

        public final boolean X() {
            return this.f2576p;
        }

        public final String d() {
            return this.f2578r;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final String j() {
            return this.f2564d;
        }

        public final String o() {
            return this.f2567g;
        }

        public final String v() {
            return this.f2570j;
        }

        public final String w() {
            return this.f2581u;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            kotlin.jvm.internal.q.g(dest, "dest");
            dest.writeString(this.f2561a.name());
            dest.writeStringList(new ArrayList(this.f2562b));
            dest.writeString(this.f2563c.name());
            dest.writeString(this.f2564d);
            dest.writeString(this.f2565e);
            dest.writeString(this.f2566f);
            dest.writeString(this.f2567g);
            dest.writeByte(this.f2568h ? (byte) 1 : (byte) 0);
            dest.writeString(this.f2569i);
            dest.writeString(this.f2570j);
            dest.writeString(this.f2571k);
            dest.writeString(this.f2572l);
            dest.writeByte(this.f2573m ? (byte) 1 : (byte) 0);
            dest.writeString(this.f2574n.name());
            dest.writeByte(this.f2575o ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f2576p ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f2577q ? (byte) 1 : (byte) 0);
            dest.writeString(this.f2578r);
            dest.writeString(this.f2579s);
            dest.writeString(this.f2580t);
            dest.writeString(this.f2581u);
            EnumC0747a enumC0747a = this.f2582v;
            dest.writeString(enumC0747a != null ? enumC0747a.name() : null);
        }

        public final EnumC0747a x() {
            return this.f2582v;
        }

        public final String y() {
            return this.f2580t;
        }

        public final EnumC0751e z() {
            return this.f2563c;
        }

        public /* synthetic */ e(EnumC0766u enumC0766u, Set set, EnumC0751e enumC0751e, String str, String str2, String str3, H h10, String str4, String str5, String str6, EnumC0747a enumC0747a, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(enumC0766u, set, enumC0751e, str, str2, str3, (i10 & 64) != 0 ? H.FACEBOOK : h10, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? null : str6, (i10 & 1024) != 0 ? null : enumC0747a, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? null : str7, (i10 & 4096) != 0 ? null : str8);
        }

        public e(EnumC0766u loginBehavior, Set set, EnumC0751e defaultAudience, String authType, String applicationId, String authId, H h10, String str, String str2, String str3, EnumC0747a enumC0747a, String str4, String str5) {
            kotlin.jvm.internal.q.g(loginBehavior, "loginBehavior");
            kotlin.jvm.internal.q.g(defaultAudience, "defaultAudience");
            kotlin.jvm.internal.q.g(authType, "authType");
            kotlin.jvm.internal.q.g(applicationId, "applicationId");
            kotlin.jvm.internal.q.g(authId, "authId");
            this.f2561a = loginBehavior;
            this.f2562b = set == null ? new HashSet() : set;
            this.f2563c = defaultAudience;
            this.f2570j = authType;
            this.f2564d = applicationId;
            this.f2565e = str4;
            this.f2566f = str5;
            this.f2567g = authId;
            this.f2574n = h10 == null ? H.FACEBOOK : h10;
            if (str != null && str.length() != 0) {
                this.f2579s = str;
            } else {
                String string = UUID.randomUUID().toString();
                kotlin.jvm.internal.q.f(string, "randomUUID().toString()");
                this.f2579s = string;
            }
            this.f2580t = str2;
            this.f2581u = str3;
            this.f2582v = enumC0747a;
        }

        private e(Parcel parcel) {
            EnumC0751e enumC0751eValueOf;
            H hValueOf;
            this.f2561a = EnumC0766u.valueOf(Z.n(parcel.readString(), "loginBehavior"));
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.f2562b = new HashSet(arrayList);
            String string = parcel.readString();
            if (string != null) {
                enumC0751eValueOf = EnumC0751e.valueOf(string);
            } else {
                enumC0751eValueOf = EnumC0751e.NONE;
            }
            this.f2563c = enumC0751eValueOf;
            this.f2564d = Z.n(parcel.readString(), "applicationId");
            this.f2565e = parcel.readString();
            this.f2566f = parcel.readString();
            this.f2567g = Z.n(parcel.readString(), "authId");
            this.f2568h = parcel.readByte() != 0;
            this.f2569i = parcel.readString();
            this.f2570j = Z.n(parcel.readString(), "authType");
            this.f2571k = parcel.readString();
            this.f2572l = parcel.readString();
            this.f2573m = parcel.readByte() != 0;
            String string2 = parcel.readString();
            if (string2 != null) {
                hValueOf = H.valueOf(string2);
            } else {
                hValueOf = H.FACEBOOK;
            }
            this.f2574n = hValueOf;
            this.f2575o = parcel.readByte() != 0;
            this.f2576p = parcel.readByte() != 0;
            this.f2577q = parcel.readByte() != 0;
            this.f2578r = parcel.readString();
            this.f2579s = Z.n(parcel.readString(), "nonce");
            this.f2580t = parcel.readString();
            this.f2581u = parcel.readString();
            String string3 = parcel.readString();
            this.f2582v = string3 != null ? EnumC0747a.valueOf(string3) : null;
        }
    }

    /* JADX INFO: renamed from: F4.v$f */
    public static final class f implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f2584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1378a f2585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1422n f2586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f2587d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f2588e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f2589f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Map f2590g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Map f2591h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final c f2583i = new c(null);
        public static final Parcelable.Creator<f> CREATOR = new b();

        /* JADX INFO: renamed from: F4.v$f$a */
        public enum a {
            SUCCESS(com.amazon.device.simplesignin.a.a.a.f18389s),
            CANCEL("cancel"),
            ERROR(LogEvent.LEVEL_ERROR);


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f2596a;

            a(String str) {
                this.f2596a = str;
            }

            public final String b() {
                return this.f2596a;
            }
        }

        /* JADX INFO: renamed from: F4.v$f$b */
        public static final class b implements Parcelable.Creator {
            b() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel source) {
                kotlin.jvm.internal.q.g(source, "source");
                return new f(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i10) {
                return new f[i10];
            }
        }

        /* JADX INFO: renamed from: F4.v$f$c */
        public static final class c {
            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ f d(c cVar, e eVar, String str, String str2, String str3, int i10, Object obj) {
                if ((i10 & 8) != 0) {
                    str3 = null;
                }
                return cVar.c(eVar, str, str2, str3);
            }

            public final f a(e eVar, String str) {
                return new f(eVar, a.CANCEL, null, str, null);
            }

            public final f b(e eVar, C1378a c1378a, C1422n c1422n) {
                return new f(eVar, a.SUCCESS, c1378a, c1422n, null, null);
            }

            public final f c(e eVar, String str, String str2, String str3) {
                ArrayList arrayList = new ArrayList();
                if (str != null) {
                    arrayList.add(str);
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
                return new f(eVar, a.ERROR, null, TextUtils.join(": ", arrayList), str3);
            }

            public final f e(e eVar, C1378a token) {
                kotlin.jvm.internal.q.g(token, "token");
                return new f(eVar, a.SUCCESS, token, null, null);
            }

            private c() {
            }
        }

        public /* synthetic */ f(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            kotlin.jvm.internal.q.g(dest, "dest");
            dest.writeString(this.f2584a.name());
            dest.writeParcelable(this.f2585b, i10);
            dest.writeParcelable(this.f2586c, i10);
            dest.writeString(this.f2587d);
            dest.writeString(this.f2588e);
            dest.writeParcelable(this.f2589f, i10);
            Y.L0(dest, this.f2590g);
            Y.L0(dest, this.f2591h);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public f(e eVar, a code, C1378a c1378a, String str, String str2) {
            this(eVar, code, c1378a, null, str, str2);
            kotlin.jvm.internal.q.g(code, "code");
        }

        public f(e eVar, a code, C1378a c1378a, C1422n c1422n, String str, String str2) {
            kotlin.jvm.internal.q.g(code, "code");
            this.f2589f = eVar;
            this.f2585b = c1378a;
            this.f2586c = c1422n;
            this.f2587d = str;
            this.f2584a = code;
            this.f2588e = str2;
        }

        private f(Parcel parcel) {
            String string = parcel.readString();
            this.f2584a = a.valueOf(string == null ? LogEvent.LEVEL_ERROR : string);
            this.f2585b = (C1378a) parcel.readParcelable(C1378a.class.getClassLoader());
            this.f2586c = (C1422n) parcel.readParcelable(C1422n.class.getClassLoader());
            this.f2587d = parcel.readString();
            this.f2588e = parcel.readString();
            this.f2589f = (e) parcel.readParcelable(e.class.getClassLoader());
            this.f2590g = Y.v0(parcel);
            this.f2591h = Y.v0(parcel);
        }
    }

    public C0767v(Fragment fragment) {
        kotlin.jvm.internal.q.g(fragment, "fragment");
        this.f2549b = -1;
        P(fragment);
    }

    private final void A() {
        y(f.c.d(f.f2583i, this.f2554g, "Login attempt failed.", null, null, 8, null));
    }

    private final B G() {
        String strN;
        B b10 = this.f2557j;
        if (b10 != null) {
            String strB = b10.b();
            e eVar = this.f2554g;
            if (kotlin.jvm.internal.q.b(strB, eVar != null ? eVar.j() : null)) {
                return b10;
            }
        }
        Context contextB = B();
        if (contextB == null) {
            contextB = com.facebook.M.m();
        }
        e eVar2 = this.f2554g;
        if (eVar2 == null || (strN = eVar2.j()) == null) {
            strN = com.facebook.M.n();
        }
        B b11 = new B(contextB, strN);
        this.f2557j = b11;
        return b11;
    }

    private final void I(String str, f fVar, Map map) {
        J(str, fVar.f2584a.b(), fVar.f2587d, fVar.f2588e, map);
    }

    private final void J(String str, String str2, String str3, String str4, Map map) {
        e eVar = this.f2554g;
        if (eVar == null) {
            G().k("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", str);
        } else {
            G().d(eVar.o(), str, str2, str3, str4, map, eVar.M() ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete");
        }
    }

    private final void M(f fVar) {
        d dVar = this.f2551d;
        if (dVar != null) {
            dVar.a(fVar);
        }
    }

    private final void j(String str, String str2, boolean z10) {
        Map map = this.f2555h;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f2555h == null) {
            this.f2555h = map;
        }
        if (map.containsKey(str) && z10) {
            str2 = ((String) map.get(str)) + ',' + str2;
        }
        map.put(str, str2);
    }

    public final AbstractActivityC1191u B() {
        Fragment fragment = this.f2550c;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    public final F C() {
        F[] fArr;
        int i10 = this.f2549b;
        if (i10 < 0 || (fArr = this.f2548a) == null) {
            return null;
        }
        return fArr[i10];
    }

    public final Fragment D() {
        return this.f2550c;
    }

    public F[] E(e request) {
        kotlin.jvm.internal.q.g(request, "request");
        ArrayList arrayList = new ArrayList();
        EnumC0766u enumC0766uE = request.E();
        if (!request.N()) {
            if (enumC0766uE.e()) {
                arrayList.add(new r(this));
            }
            if (!com.facebook.M.f19270u && enumC0766uE.g()) {
                arrayList.add(new C0765t(this));
            }
        } else if (!com.facebook.M.f19270u && enumC0766uE.f()) {
            arrayList.add(new C0764s(this));
        }
        if (enumC0766uE.b()) {
            arrayList.add(new C0749c(this));
        }
        if (enumC0766uE.h()) {
            arrayList.add(new V(this));
        }
        if (!request.N() && enumC0766uE.c()) {
            arrayList.add(new C0760n(this));
        }
        return (F[]) arrayList.toArray(new F[0]);
    }

    public final boolean F() {
        return this.f2554g != null && this.f2549b >= 0;
    }

    public final e H() {
        return this.f2554g;
    }

    public final void K() {
        a aVar = this.f2552e;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void L() {
        a aVar = this.f2552e;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final boolean N(int i10, int i11, Intent intent) {
        this.f2558k++;
        if (this.f2554g != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f19240j, false)) {
                T();
                return false;
            }
            F fC = C();
            if (fC != null && (!fC.F() || intent != null || this.f2558k >= this.f2559l)) {
                return fC.B(i10, i11, intent);
            }
        }
        return false;
    }

    public final void O(a aVar) {
        this.f2552e = aVar;
    }

    public final void P(Fragment fragment) {
        if (this.f2550c != null) {
            throw new C1512z("Can't set fragment once it is already set.");
        }
        this.f2550c = fragment;
    }

    public final void Q(d dVar) {
        this.f2551d = dVar;
    }

    public final void R(e eVar) {
        if (F()) {
            return;
        }
        o(eVar);
    }

    public final boolean S() {
        F fC = C();
        if (fC == null) {
            return false;
        }
        if (fC.A() && !w()) {
            j("no_internet_permission", "1", false);
            return false;
        }
        e eVar = this.f2554g;
        if (eVar == null) {
            return false;
        }
        int iG = fC.G(eVar);
        this.f2558k = 0;
        if (iG > 0) {
            G().f(eVar.o(), fC.x(), eVar.M() ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start");
            this.f2559l = iG;
        } else {
            G().e(eVar.o(), fC.x(), eVar.M() ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried");
            j("not_tried", fC.x(), true);
        }
        return iG > 0;
    }

    public final void T() {
        C0767v c0767v;
        F fC = C();
        if (fC != null) {
            c0767v = this;
            c0767v.J(fC.x(), "skipped", null, null, fC.w());
        } else {
            c0767v = this;
        }
        F[] fArr = c0767v.f2548a;
        while (fArr != null) {
            int i10 = c0767v.f2549b;
            if (i10 >= fArr.length - 1) {
                break;
            }
            c0767v.f2549b = i10 + 1;
            if (S()) {
                return;
            }
        }
        if (c0767v.f2554g != null) {
            A();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:6:0x0013, B:8:0x0021, B:12:0x0040, B:11:0x0031), top: B:18:0x0013 }] */
    public final void U(f pendingResult) {
        f fVarB;
        kotlin.jvm.internal.q.g(pendingResult, "pendingResult");
        if (pendingResult.f2585b == null) {
            throw new C1512z("Can't validate without a token");
        }
        C1378a c1378aE = C1378a.f19351l.e();
        C1378a c1378a = pendingResult.f2585b;
        if (c1378aE != null) {
            try {
                if (kotlin.jvm.internal.q.b(c1378aE.F(), c1378a.F())) {
                    fVarB = f.f2583i.b(this.f2554g, pendingResult.f2585b, pendingResult.f2586c);
                } else {
                    fVarB = f.c.d(f.f2583i, this.f2554g, "User logged in as different Facebook user.", null, null, 8, null);
                }
            } catch (Exception e10) {
                y(f.c.d(f.f2583i, this.f2554g, "Caught exception", e10.getMessage(), null, 8, null));
                return;
            }
        } else {
            fVarB = f.c.d(f.f2583i, this.f2554g, "User logged in as different Facebook user.", null, null, 8, null);
        }
        y(fVarB);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void o(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f2554g != null) {
            throw new C1512z("Attempted to authorize while a request is pending.");
        }
        if (!C1378a.f19351l.g() || w()) {
            this.f2554g = eVar;
            this.f2548a = E(eVar);
            T();
        }
    }

    public final void v() {
        F fC = C();
        if (fC != null) {
            fC.j();
        }
    }

    public final boolean w() {
        if (this.f2553f) {
            return true;
        }
        if (x("android.permission.INTERNET") == 0) {
            this.f2553f = true;
            return true;
        }
        AbstractActivityC1191u abstractActivityC1191uB = B();
        y(f.c.d(f.f2583i, this.f2554g, abstractActivityC1191uB != null ? abstractActivityC1191uB.getString(p233r3.e.f35106c) : null, abstractActivityC1191uB != null ? abstractActivityC1191uB.getString(p233r3.e.f35105b) : null, null, 8, null));
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        dest.writeParcelableArray(this.f2548a, i10);
        dest.writeInt(this.f2549b);
        dest.writeParcelable(this.f2554g, i10);
        Y.L0(dest, this.f2555h);
        Y.L0(dest, this.f2556i);
    }

    public final int x(String permission) {
        kotlin.jvm.internal.q.g(permission, "permission");
        AbstractActivityC1191u abstractActivityC1191uB = B();
        if (abstractActivityC1191uB != null) {
            return abstractActivityC1191uB.checkCallingOrSelfPermission(permission);
        }
        return -1;
    }

    public final void y(f outcome) {
        kotlin.jvm.internal.q.g(outcome, "outcome");
        F fC = C();
        if (fC != null) {
            I(fC.x(), outcome, fC.w());
        }
        Map map = this.f2555h;
        if (map != null) {
            outcome.f2590g = map;
        }
        Map map2 = this.f2556i;
        if (map2 != null) {
            outcome.f2591h = map2;
        }
        this.f2548a = null;
        this.f2549b = -1;
        this.f2554g = null;
        this.f2555h = null;
        this.f2558k = 0;
        this.f2559l = 0;
        M(outcome);
    }

    public final void z(f outcome) {
        kotlin.jvm.internal.q.g(outcome, "outcome");
        if (outcome.f2585b == null || !C1378a.f19351l.g()) {
            y(outcome);
        } else {
            U(outcome);
        }
    }

    public C0767v(Parcel source) {
        kotlin.jvm.internal.q.g(source, "source");
        this.f2549b = -1;
        Parcelable[] parcelableArray = source.readParcelableArray(F.class.getClassLoader());
        parcelableArray = parcelableArray == null ? new Parcelable[0] : parcelableArray;
        ArrayList arrayList = new ArrayList();
        int length = parcelableArray.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Parcelable parcelable = parcelableArray[i10];
            F f10 = parcelable instanceof F ? (F) parcelable : null;
            if (f10 != null) {
                f10.E(this);
            }
            if (f10 != null) {
                arrayList.add(f10);
            }
            i10++;
        }
        this.f2548a = (F[]) arrayList.toArray(new F[0]);
        this.f2549b = source.readInt();
        this.f2554g = (e) source.readParcelable(e.class.getClassLoader());
        Map mapV0 = Y.v0(source);
        this.f2555h = mapV0 != null ? p306wb.L.z(mapV0) : null;
        Map mapV1 = Y.v0(source);
        this.f2556i = mapV1 != null ? p306wb.L.z(mapV1) : null;
    }
}
