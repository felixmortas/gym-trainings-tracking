package S4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.U;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f6959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f6958b = new c(null);
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: S4.a$a, reason: collision with other inner class name */
    public static final class C0145a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f6960a = new Bundle();

        public a a() {
            return new a(this, null);
        }

        public final Bundle b() {
            return this.f6960a;
        }

        public C0145a c(a aVar) {
            if (aVar != null) {
                this.f6960a.putAll(aVar.f6959a);
            }
            return this;
        }

        public final C0145a d(Parcel parcel) {
            q.g(parcel, "parcel");
            return c((a) parcel.readParcelable(a.class.getClassLoader()));
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ a(C0145a c0145a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0145a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Object j(String str) {
        Bundle bundle = this.f6959a;
        if (bundle != null) {
            return bundle.get(str);
        }
        return null;
    }

    public final Set o() {
        Bundle bundle = this.f6959a;
        Set<String> setKeySet = bundle != null ? bundle.keySet() : null;
        return setKeySet == null ? U.e() : setKeySet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        out.writeBundle(this.f6959a);
    }

    private a(C0145a c0145a) {
        this.f6959a = c0145a.b();
    }

    public a(Parcel parcel) {
        q.g(parcel, "parcel");
        this.f6959a = parcel.readBundle(a.class.getClassLoader());
    }
}
