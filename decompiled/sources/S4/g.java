package S4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f7011h = new c(null);
    public static final Parcelable.Creator<g> CREATOR = new b();

    public static final class a extends e.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f7013g;

        public g n() {
            return new g(this, null);
        }

        public final String o() {
            return this.f7013g;
        }

        public final a p(String str) {
            this.f7013g = str;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel source) {
            q.g(source, "source");
            return new g(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ g(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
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
        out.writeString(this.f7012g);
    }

    public final String z() {
        return this.f7012g;
    }

    private g(a aVar) {
        super(aVar);
        this.f7012g = aVar.o();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Parcel source) {
        super(source);
        q.g(source, "source");
        this.f7012g = source.readString();
    }
}
