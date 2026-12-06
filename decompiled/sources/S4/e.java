package S4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f6996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f6997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f7001f;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f7002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f7003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f7005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f7006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f f7007f;

        public final Uri a() {
            return this.f7002a;
        }

        public final f b() {
            return this.f7007f;
        }

        public final String c() {
            return this.f7005d;
        }

        public final List d() {
            return this.f7003b;
        }

        public final String e() {
            return this.f7004c;
        }

        public final String f() {
            return this.f7006e;
        }

        public a g(e eVar) {
            if (eVar != null) {
                return h(eVar.d()).j(eVar.o()).k(eVar.v()).i(eVar.j()).l(eVar.w()).m(eVar.x());
            }
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a h(Uri uri) {
            this.f7002a = uri;
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a i(String str) {
            this.f7005d = str;
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a j(List list) {
            this.f7003b = list == null ? null : Collections.unmodifiableList(list);
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a k(String str) {
            this.f7004c = str;
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a l(String str) {
            this.f7006e = str;
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a m(f fVar) {
            this.f7007f = fVar;
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }
    }

    protected e(a builder) {
        q.g(builder, "builder");
        this.f6996a = builder.a();
        this.f6997b = builder.d();
        this.f6998c = builder.e();
        this.f6999d = builder.c();
        this.f7000e = builder.f();
        this.f7001f = builder.b();
    }

    private final List y(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final Uri d() {
        return this.f6996a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String j() {
        return this.f6999d;
    }

    public final List o() {
        return this.f6997b;
    }

    public final String v() {
        return this.f6998c;
    }

    public final String w() {
        return this.f7000e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        out.writeParcelable(this.f6996a, 0);
        out.writeStringList(this.f6997b);
        out.writeString(this.f6998c);
        out.writeString(this.f6999d);
        out.writeString(this.f7000e);
        out.writeParcelable(this.f7001f, 0);
    }

    public final f x() {
        return this.f7001f;
    }

    protected e(Parcel parcel) {
        q.g(parcel, "parcel");
        this.f6996a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f6997b = y(parcel);
        this.f6998c = parcel.readString();
        this.f6999d = parcel.readString();
        this.f7000e = parcel.readString();
        this.f7001f = new f.a().d(parcel).a();
    }
}
