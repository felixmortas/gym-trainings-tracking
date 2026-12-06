package S4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f7037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f7038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f7039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f7040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f7036k = new b(null);
    public static final Parcelable.Creator<l> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i10) {
            return new l[i10];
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
    public l(Parcel parcel) {
        super(parcel);
        q.g(parcel, "parcel");
        this.f7037g = (h) parcel.readParcelable(h.class.getClassLoader());
        this.f7038h = (j) parcel.readParcelable(j.class.getClassLoader());
        this.f7039i = y(parcel);
        this.f7040j = parcel.readString();
    }

    private final List y(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return AbstractC2399p.F0(arrayList);
    }

    public final h A() {
        return this.f7037g;
    }

    public final List B() {
        List list = this.f7039i;
        if (list != null) {
            return AbstractC2399p.F0(list);
        }
        return null;
    }

    public final j C() {
        return this.f7038h;
    }

    @Override // S4.e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // S4.e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f7037g, 0);
        out.writeParcelable(this.f7038h, 0);
        out.writeStringList(B());
        out.writeString(this.f7040j);
    }

    public final String z() {
        return this.f7040j;
    }
}
