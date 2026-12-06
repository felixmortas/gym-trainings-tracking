package S4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f6970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f6971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f6972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f6973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f6964j = new d(null);
    public static final Parcelable.Creator<c> CREATOR = new C0147c();

    public enum a {
        SEND,
        ASKFOR,
        TURN,
        INVITE
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f6981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f6982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f6983e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private a f6984f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f6985g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private e f6986h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List f6987i;

        public c a() {
            return new c(this, null);
        }

        public final a b() {
            return this.f6984f;
        }

        public final String c() {
            return this.f6980b;
        }

        public final String d() {
            return this.f6982d;
        }

        public final e e() {
            return this.f6986h;
        }

        public final String f() {
            return this.f6979a;
        }

        public final String g() {
            return this.f6985g;
        }

        public final List h() {
            return this.f6981c;
        }

        public final List i() {
            return this.f6987i;
        }

        public final String j() {
            return this.f6983e;
        }

        public final b k(a aVar) {
            this.f6984f = aVar;
            return this;
        }

        public final b l(String str) {
            this.f6982d = str;
            return this;
        }

        public final b m(e eVar) {
            this.f6986h = eVar;
            return this;
        }

        public final b n(String str) {
            this.f6979a = str;
            return this;
        }

        public final b o(String str) {
            this.f6985g = str;
            return this;
        }

        public final b p(List list) {
            this.f6981c = list;
            return this;
        }

        public final b q(List list) {
            this.f6987i = list;
            return this;
        }

        public final b r(String str) {
            this.f6983e = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: S4.c$c, reason: collision with other inner class name */
    public static final class C0147c implements Parcelable.Creator {
        C0147c() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    public enum e {
        APP_USERS,
        APP_NON_USERS,
        EVERYBODY
    }

    public /* synthetic */ c(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    public final String A() {
        return this.f6968d;
    }

    public final a d() {
        return this.f6970f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String j() {
        return this.f6966b;
    }

    public final String o() {
        return this.f6969e;
    }

    public final e v() {
        return this.f6972h;
    }

    public final String w() {
        return this.f6965a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        out.writeString(this.f6965a);
        out.writeString(this.f6966b);
        out.writeStringList(this.f6967c);
        out.writeString(this.f6968d);
        out.writeString(this.f6969e);
        out.writeSerializable(this.f6970f);
        out.writeString(this.f6971g);
        out.writeSerializable(this.f6972h);
        out.writeStringList(this.f6973i);
    }

    public final String x() {
        return this.f6971g;
    }

    public final List y() {
        return this.f6967c;
    }

    public final List z() {
        return this.f6973i;
    }

    private c(b bVar) {
        this.f6965a = bVar.f();
        this.f6966b = bVar.c();
        this.f6967c = bVar.h();
        this.f6968d = bVar.j();
        this.f6969e = bVar.d();
        this.f6970f = bVar.b();
        this.f6971g = bVar.g();
        this.f6972h = bVar.e();
        this.f6973i = bVar.i();
    }

    public c(Parcel parcel) {
        q.g(parcel, "parcel");
        this.f6965a = parcel.readString();
        this.f6966b = parcel.readString();
        this.f6967c = parcel.createStringArrayList();
        this.f6968d = parcel.readString();
        this.f6969e = parcel.readString();
        this.f6970f = (a) parcel.readSerializable();
        this.f6971g = parcel.readString();
        this.f6972h = (e) parcel.readSerializable();
        this.f6973i = parcel.createStringArrayList();
    }
}
