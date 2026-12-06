package S4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f7008b = new c(null);
    public static final Parcelable.Creator<f> CREATOR = new b();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7010a;

        public f a() {
            return new f(this, null);
        }

        public final String b() {
            return this.f7010a;
        }

        public a c(f fVar) {
            return fVar == null ? this : e(fVar.d());
        }

        public final a d(Parcel parcel) {
            q.g(parcel, "parcel");
            return c((f) parcel.readParcelable(f.class.getClassLoader()));
        }

        public final a e(String str) {
            this.f7010a = str;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel source) {
            q.g(source, "source");
            return new f(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ f(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public final String d() {
        return this.f7009a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        q.g(dest, "dest");
        dest.writeString(this.f7009a);
    }

    private f(a aVar) {
        this.f7009a = aVar.b();
    }

    public f(Parcel parcel) {
        q.g(parcel, "parcel");
        this.f7009a = parcel.readString();
    }
}
