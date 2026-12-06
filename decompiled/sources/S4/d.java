package S4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private S4.a f6994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private S4.b f6995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f6992j = new b(null);
    public static final Parcelable.Creator<d> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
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
    public d(Parcel parcel) {
        super(parcel);
        q.g(parcel, "parcel");
        this.f6993g = parcel.readString();
        this.f6994h = new S4.a.C0145a().d(parcel).a();
        this.f6995i = new S4.b.a().d(parcel).a();
    }

    public final String A() {
        return this.f6993g;
    }

    public final S4.b B() {
        return this.f6995i;
    }

    @Override // S4.e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f6993g);
        out.writeParcelable(this.f6994h, 0);
        out.writeParcelable(this.f6995i, 0);
    }

    public final S4.a z() {
        return this.f6994h;
    }
}
