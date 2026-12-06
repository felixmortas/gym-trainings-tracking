package S4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends e implements Parcelable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j f7048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m f7049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f7045k = new c(null);
    public static final Parcelable.Creator<n> CREATOR = new b();

    public static final class a extends e.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f7050g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f7051h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private j f7052i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private m f7053j;

        public n n() {
            return new n(this, null);
        }

        public final String o() {
            return this.f7050g;
        }

        public final String p() {
            return this.f7051h;
        }

        public final j q() {
            return this.f7052i;
        }

        public final m r() {
            return this.f7053j;
        }

        public final a s(String str) {
            this.f7050g = str;
            return this;
        }

        public final a t(String str) {
            this.f7051h = str;
            return this;
        }

        public final a u(j jVar) {
            this.f7052i = jVar != null ? new j.a().i(jVar).d() : null;
            return this;
        }

        public final a v(m mVar) {
            if (mVar == null) {
                return this;
            }
            this.f7053j = new m.a().f(mVar).d();
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return new n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n[] newArray(int i10) {
            return new n[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ n(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public final String A() {
        return this.f7047h;
    }

    public final j B() {
        return this.f7048i;
    }

    public final m C() {
        return this.f7049j;
    }

    @Override // S4.e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // S4.e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f7046g);
        out.writeString(this.f7047h);
        out.writeParcelable(this.f7048i, 0);
        out.writeParcelable(this.f7049j, 0);
    }

    public final String z() {
        return this.f7046g;
    }

    private n(a aVar) {
        super(aVar);
        this.f7046g = aVar.o();
        this.f7047h = aVar.p();
        this.f7048i = aVar.q();
        this.f7049j = aVar.r();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Parcel parcel) {
        super(parcel);
        q.g(parcel, "parcel");
        this.f7046g = parcel.readString();
        this.f7047h = parcel.readString();
        j.a aVarJ = new j.a().j(parcel);
        this.f7048i = (aVarJ.g() == null && aVarJ.e() == null) ? null : aVarJ.d();
        this.f7049j = new m.a().g(parcel).d();
    }
}
