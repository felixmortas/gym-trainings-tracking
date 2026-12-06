package com.google.android.gms.auth.api.signin;

import S5.AbstractC0905q;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class GoogleSignInOptions extends T5.a implements Q5.a.d, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final GoogleSignInOptions f20798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final GoogleSignInOptions f20799m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Scope f20800n = new Scope("profile");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Scope f20801o = new Scope("email");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Scope f20802p = new Scope("openid");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Scope f20803q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Scope f20804r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Comparator f20805s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f20806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f20807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Account f20808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f20810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f20812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f20813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f20814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f20815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map f20816k;

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f20803q = scope;
        f20804r = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.b();
        aVar.d();
        f20798l = aVar.a();
        a aVar2 = new a();
        aVar2.e(scope, new Scope[0]);
        f20799m = aVar2.a();
        CREATOR = new e();
        f20805s = new d();
    }

    public static GoogleSignInOptions B(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map M(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                L5.a aVar = (L5.a) it.next();
                map.put(Integer.valueOf(aVar.d()), aVar);
            }
        }
        return map;
    }

    public final String F() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f20807b, f20805s);
            Iterator it = this.f20807b.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Scope) it.next()).d());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.f20808c;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.f20809d);
            jSONObject.put("forceCodeForRefreshToken", this.f20811f);
            jSONObject.put("serverAuthRequested", this.f20810e);
            if (!TextUtils.isEmpty(this.f20812g)) {
                jSONObject.put("serverClientId", this.f20812g);
            }
            if (!TextUtils.isEmpty(this.f20813h)) {
                jSONObject.put("hostedDomain", this.f20813h);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Account d() {
        return this.f20808c;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.f20814i.isEmpty() && googleSignInOptions.f20814i.isEmpty() && this.f20807b.size() == googleSignInOptions.v().size() && this.f20807b.containsAll(googleSignInOptions.v())) {
                Account account = this.f20808c;
                if (account == null) {
                    if (googleSignInOptions.d() == null) {
                        if (TextUtils.isEmpty(this.f20812g)) {
                            if (TextUtils.isEmpty(googleSignInOptions.w())) {
                                if (this.f20811f != googleSignInOptions.x() && this.f20809d == googleSignInOptions.y() && this.f20810e == googleSignInOptions.z() && TextUtils.equals(this.f20815j, googleSignInOptions.o())) {
                                    return true;
                                }
                            }
                        } else if (!this.f20812g.equals(googleSignInOptions.w())) {
                            if (this.f20811f != googleSignInOptions.x()) {
                            }
                        }
                    }
                } else if (account.equals(googleSignInOptions.d())) {
                    if (TextUtils.isEmpty(this.f20812g)) {
                        if (TextUtils.isEmpty(googleSignInOptions.w())) {
                            if (this.f20811f != googleSignInOptions.x()) {
                            }
                        }
                    } else if (!this.f20812g.equals(googleSignInOptions.w())) {
                        if (this.f20811f != googleSignInOptions.x()) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f20807b;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((Scope) arrayList2.get(i10)).d());
        }
        Collections.sort(arrayList);
        L5.b bVar = new L5.b();
        bVar.a(arrayList);
        bVar.a(this.f20808c);
        bVar.a(this.f20812g);
        bVar.c(this.f20811f);
        bVar.c(this.f20809d);
        bVar.c(this.f20810e);
        bVar.a(this.f20815j);
        return bVar.b();
    }

    public ArrayList j() {
        return this.f20814i;
    }

    public String o() {
        return this.f20815j;
    }

    public ArrayList v() {
        return new ArrayList(this.f20807b);
    }

    public String w() {
        return this.f20812g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f20806a;
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, i11);
        T5.c.p(parcel, 2, v(), false);
        T5.c.l(parcel, 3, d(), i10, false);
        T5.c.c(parcel, 4, y());
        T5.c.c(parcel, 5, z());
        T5.c.c(parcel, 6, x());
        T5.c.m(parcel, 7, w(), false);
        T5.c.m(parcel, 8, this.f20813h, false);
        T5.c.p(parcel, 9, j(), false);
        T5.c.m(parcel, 10, o(), false);
        T5.c.b(parcel, iA);
    }

    public boolean x() {
        return this.f20811f;
    }

    public boolean y() {
        return this.f20809d;
    }

    public boolean z() {
        return this.f20810e;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Set f20817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f20820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f20821e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Account f20822f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f20823g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Map f20824h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f20825i;

        public a() {
            this.f20817a = new HashSet();
            this.f20824h = new HashMap();
        }

        private final String j(String str) {
            AbstractC0905q.f(str);
            String str2 = this.f20821e;
            boolean z10 = true;
            if (str2 != null && !str2.equals(str)) {
                z10 = false;
            }
            AbstractC0905q.b(z10, "two different server client ids provided");
            return str;
        }

        public GoogleSignInOptions a() {
            if (this.f20817a.contains(GoogleSignInOptions.f20804r)) {
                Set set = this.f20817a;
                Scope scope = GoogleSignInOptions.f20803q;
                if (set.contains(scope)) {
                    this.f20817a.remove(scope);
                }
            }
            if (this.f20820d && (this.f20822f == null || !this.f20817a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(new ArrayList(this.f20817a), this.f20822f, this.f20820d, this.f20818b, this.f20819c, this.f20821e, this.f20823g, this.f20824h, this.f20825i);
        }

        public a b() {
            this.f20817a.add(GoogleSignInOptions.f20802p);
            return this;
        }

        public a c(String str) {
            this.f20820d = true;
            j(str);
            this.f20821e = str;
            return this;
        }

        public a d() {
            this.f20817a.add(GoogleSignInOptions.f20800n);
            return this;
        }

        public a e(Scope scope, Scope... scopeArr) {
            this.f20817a.add(scope);
            this.f20817a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public a f(String str, boolean z10) {
            this.f20818b = true;
            j(str);
            this.f20821e = str;
            this.f20819c = z10;
            return this;
        }

        public a g(String str) {
            this.f20822f = new Account(AbstractC0905q.f(str), "com.google");
            return this;
        }

        public a h(String str) {
            this.f20823g = AbstractC0905q.f(str);
            return this;
        }

        public a i(String str) {
            this.f20825i = str;
            return this;
        }

        public a(GoogleSignInOptions googleSignInOptions) {
            this.f20817a = new HashSet();
            this.f20824h = new HashMap();
            AbstractC0905q.l(googleSignInOptions);
            this.f20817a = new HashSet(googleSignInOptions.f20807b);
            this.f20818b = googleSignInOptions.f20810e;
            this.f20819c = googleSignInOptions.f20811f;
            this.f20820d = googleSignInOptions.f20809d;
            this.f20821e = googleSignInOptions.f20812g;
            this.f20822f = googleSignInOptions.f20808c;
            this.f20823g = googleSignInOptions.f20813h;
            this.f20824h = GoogleSignInOptions.M(googleSignInOptions.f20814i);
            this.f20825i = googleSignInOptions.f20815j;
        }
    }

    GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, ArrayList arrayList2, String str3) {
        this(i10, arrayList, account, z10, z11, z12, str, str2, M(arrayList2), str3);
    }

    private GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, Map map, String str3) {
        this.f20806a = i10;
        this.f20807b = arrayList;
        this.f20808c = account;
        this.f20809d = z10;
        this.f20810e = z11;
        this.f20811f = z12;
        this.f20812g = str;
        this.f20813h = str2;
        this.f20814i = new ArrayList(map.values());
        this.f20816k = map;
        this.f20815j = str3;
    }
}
