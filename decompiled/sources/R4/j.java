package R4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends S4.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f6402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f6403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f6404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f6405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f6406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f6407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f6408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f6401n = new b(null);
    public static final Parcelable.Creator<j> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j[] newArray(int i10) {
            return new j[i10];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Parcel parcel) {
        super(parcel);
        q.g(parcel, "parcel");
        this.f6402g = parcel.readString();
        this.f6403h = parcel.readString();
        this.f6404i = parcel.readString();
        this.f6405j = parcel.readString();
        this.f6406k = parcel.readString();
        this.f6407l = parcel.readString();
        this.f6408m = parcel.readString();
    }

    public final String A() {
        return this.f6405j;
    }

    public final String B() {
        return this.f6406k;
    }

    public final String C() {
        return this.f6404i;
    }

    public final String D() {
        return this.f6408m;
    }

    public final String E() {
        return this.f6407l;
    }

    public final String F() {
        return this.f6402g;
    }

    @Override // S4.e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // S4.e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f6402g);
        out.writeString(this.f6403h);
        out.writeString(this.f6404i);
        out.writeString(this.f6405j);
        out.writeString(this.f6406k);
        out.writeString(this.f6407l);
        out.writeString(this.f6408m);
    }

    public final String z() {
        return this.f6403h;
    }
}
