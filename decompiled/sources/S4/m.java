package S4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f7042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h.b f7043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f7041d = new c(null);
    public static final Parcelable.Creator<m> CREATOR = new b();

    public static final class a extends h.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Uri f7044c;

        public m d() {
            return new m(this, null);
        }

        public final Uri e() {
            return this.f7044c;
        }

        public a f(m mVar) {
            return mVar == null ? this : h(mVar.o());
        }

        public final a g(Parcel parcel) {
            q.g(parcel, "parcel");
            return f((m) parcel.readParcelable(m.class.getClassLoader()));
        }

        public final a h(Uri uri) {
            this.f7044c = uri;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel source) {
            q.g(source, "source");
            return new m(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ m(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // S4.h
    public h.b j() {
        return this.f7043c;
    }

    public final Uri o() {
        return this.f7042b;
    }

    @Override // S4.h, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f7042b, 0);
    }

    private m(a aVar) {
        super(aVar);
        this.f7043c = h.b.VIDEO;
        this.f7042b = aVar.e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Parcel parcel) {
        super(parcel);
        q.g(parcel, "parcel");
        this.f7043c = h.b.VIDEO;
        this.f7042b = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}
