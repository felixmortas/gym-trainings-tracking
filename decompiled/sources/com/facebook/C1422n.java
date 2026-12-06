package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1422n implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1425q f20135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1424p f20136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f20137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f20132f = new b(null);
    public static final Parcelable.Creator<C1422n> CREATOR = new a();

    /* JADX INFO: renamed from: com.facebook.n$a */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1422n createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C1422n(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1422n[] newArray(int i10) {
            return new C1422n[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.n$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(C1422n c1422n) {
            AuthenticationTokenManager.f19200d.a().e(c1422n);
        }

        private b() {
        }
    }

    public C1422n(String token, String expectedNonce) {
        kotlin.jvm.internal.q.g(token, "token");
        kotlin.jvm.internal.q.g(expectedNonce, "expectedNonce");
        p286v4.Z.j(token, "token");
        p286v4.Z.j(expectedNonce, "expectedNonce");
        List listZ0 = Rb.m.z0(token, new String[]{"."}, false, 0, 6, null);
        if (listZ0.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str = (String) listZ0.get(0);
        String str2 = (String) listZ0.get(1);
        String str3 = (String) listZ0.get(2);
        this.f20133a = token;
        this.f20134b = expectedNonce;
        C1425q c1425q = new C1425q(str);
        this.f20135c = c1425q;
        this.f20136d = new C1424p(str2, expectedNonce);
        if (!d(str, str2, str3, c1425q.d())) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f20137e = str3;
    }

    private final boolean d(String str, String str2, String str3, String str4) {
        try {
            String strC = E4.b.c(str4);
            if (strC == null) {
                return false;
            }
            return E4.b.e(E4.b.b(strC), str + com.amazon.a.a.o.c.a.b.f17916a + str2, str3);
        } catch (IOException | InvalidKeySpecException unused) {
            return false;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1422n)) {
            return false;
        }
        C1422n c1422n = (C1422n) obj;
        return kotlin.jvm.internal.q.b(this.f20133a, c1422n.f20133a) && kotlin.jvm.internal.q.b(this.f20134b, c1422n.f20134b) && kotlin.jvm.internal.q.b(this.f20135c, c1422n.f20135c) && kotlin.jvm.internal.q.b(this.f20136d, c1422n.f20136d) && kotlin.jvm.internal.q.b(this.f20137e, c1422n.f20137e);
    }

    public int hashCode() {
        return ((((((((527 + this.f20133a.hashCode()) * 31) + this.f20134b.hashCode()) * 31) + this.f20135c.hashCode()) * 31) + this.f20136d.hashCode()) * 31) + this.f20137e.hashCode();
    }

    public final JSONObject j() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token_string", this.f20133a);
        jSONObject.put("expected_nonce", this.f20134b);
        jSONObject.put("header", this.f20135c.o());
        jSONObject.put("claims", this.f20136d.j());
        jSONObject.put("signature", this.f20137e);
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        dest.writeString(this.f20133a);
        dest.writeString(this.f20134b);
        dest.writeParcelable(this.f20135c, i10);
        dest.writeParcelable(this.f20136d, i10);
        dest.writeString(this.f20137e);
    }

    public C1422n(Parcel parcel) {
        kotlin.jvm.internal.q.g(parcel, "parcel");
        this.f20133a = p286v4.Z.n(parcel.readString(), "token");
        this.f20134b = p286v4.Z.n(parcel.readString(), "expectedNonce");
        Parcelable parcelable = parcel.readParcelable(C1425q.class.getClassLoader());
        if (parcelable != null) {
            this.f20135c = (C1425q) parcelable;
            Parcelable parcelable2 = parcel.readParcelable(C1424p.class.getClassLoader());
            if (parcelable2 != null) {
                this.f20136d = (C1424p) parcelable2;
                this.f20137e = p286v4.Z.n(parcel.readString(), "signature");
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
