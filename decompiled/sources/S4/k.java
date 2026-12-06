package S4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f7034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f7033h = new c(null);
    public static final Parcelable.Creator<k> CREATOR = new b();

    public static final class a extends e.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f7035g = new ArrayList();

        public final a n(j jVar) {
            if (jVar != null) {
                this.f7035g.add(new j.a().i(jVar).d());
            }
            return this;
        }

        public final a o(List list) {
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    n((j) it.next());
                }
            }
            return this;
        }

        public k p() {
            return new k(this, null);
        }

        public final List q() {
            return this.f7035g;
        }

        public a r(k kVar) {
            return kVar == null ? this : ((a) super.g(kVar)).o(kVar.z());
        }

        public final a s(List list) {
            this.f7035g.clear();
            o(list);
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i10) {
            return new k[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ k(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // S4.e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // S4.e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        super.writeToParcel(out, i10);
        j.a.f7028g.b(out, i10, this.f7034g);
    }

    public final List z() {
        return this.f7034g;
    }

    private k(a aVar) {
        super(aVar);
        this.f7034g = AbstractC2399p.F0(aVar.q());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Parcel parcel) {
        super(parcel);
        q.g(parcel, "parcel");
        this.f7034g = AbstractC2399p.F0(j.a.f7028g.a(parcel));
    }
}
