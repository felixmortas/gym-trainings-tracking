package S4;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bitmap f7023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f7024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h.b f7027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f7022g = new c(null);
    public static final Parcelable.Creator<j> CREATOR = new b();

    public static final class a extends h.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final C0149a f7028g = new C0149a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f7029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Uri f7030d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7031e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f7032f;

        /* JADX INFO: renamed from: S4.j$a$a, reason: collision with other inner class name */
        public static final class C0149a {
            public /* synthetic */ C0149a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final List a(Parcel parcel) {
                q.g(parcel, "parcel");
                List listA = h.a.f7015b.a(parcel);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA) {
                    if (obj instanceof j) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            public final void b(Parcel out, int i10, List photos) {
                q.g(out, "out");
                q.g(photos, "photos");
                out.writeParcelableArray((j[]) photos.toArray(new j[0]), i10);
            }

            private C0149a() {
            }
        }

        public j d() {
            return new j(this, null);
        }

        public final Bitmap e() {
            return this.f7029c;
        }

        public final String f() {
            return this.f7032f;
        }

        public final Uri g() {
            return this.f7030d;
        }

        public final boolean h() {
            return this.f7031e;
        }

        public a i(j jVar) {
            return jVar == null ? this : ((a) super.b(jVar)).k(jVar.o()).m(jVar.w()).n(jVar.x()).l(jVar.v());
        }

        public final a j(Parcel parcel) {
            q.g(parcel, "parcel");
            return i((j) parcel.readParcelable(j.class.getClassLoader()));
        }

        public final a k(Bitmap bitmap) {
            this.f7029c = bitmap;
            return this;
        }

        public final a l(String str) {
            this.f7032f = str;
            return this;
        }

        public final a m(Uri uri) {
            this.f7030d = uri;
            return this;
        }

        public final a n(boolean z10) {
            this.f7031e = z10;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j createFromParcel(Parcel source) {
            q.g(source, "source");
            return new j(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j[] newArray(int i10) {
            return new j[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ j(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // S4.h
    public h.b j() {
        return this.f7027f;
    }

    public final Bitmap o() {
        return this.f7023b;
    }

    public final String v() {
        return this.f7026e;
    }

    public final Uri w() {
        return this.f7024c;
    }

    @Override // S4.h, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f7023b, 0);
        out.writeParcelable(this.f7024c, 0);
        out.writeByte(this.f7025d ? (byte) 1 : (byte) 0);
        out.writeString(this.f7026e);
    }

    public final boolean x() {
        return this.f7025d;
    }

    private j(a aVar) {
        super(aVar);
        this.f7027f = h.b.PHOTO;
        this.f7023b = aVar.e();
        this.f7024c = aVar.g();
        this.f7025d = aVar.h();
        this.f7026e = aVar.f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Parcel parcel) {
        super(parcel);
        q.g(parcel, "parcel");
        this.f7027f = h.b.PHOTO;
        this.f7023b = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.f7024c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f7025d = parcel.readByte() != 0;
        this.f7026e = parcel.readString();
    }
}
