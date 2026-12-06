package S4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f7021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f7020h = new b(null);
    public static final Parcelable.Creator<i> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i createFromParcel(Parcel source) {
            q.g(source, "source");
            return new i(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i[] newArray(int i10) {
            return new i[i10];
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
    public i(Parcel source) {
        List listK;
        super(source);
        q.g(source, "source");
        Parcelable[] parcelableArray = source.readParcelableArray(h.class.getClassLoader());
        if (parcelableArray != null) {
            listK = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                h hVar = (h) parcelable;
                if (hVar != null) {
                    listK.add(hVar);
                }
            }
        } else {
            listK = AbstractC2399p.k();
        }
        this.f7021g = listK;
    }

    @Override // S4.e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // S4.e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelableArray((Parcelable[]) this.f7021g.toArray(new h[0]), i10);
    }

    public final List z() {
        return this.f7021g;
    }
}
