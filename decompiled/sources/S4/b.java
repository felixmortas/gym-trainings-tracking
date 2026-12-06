package S4;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.U;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f6962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f6961b = new c(null);
    public static final Parcelable.Creator<b> CREATOR = new C0146b();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f6963a = new Bundle();

        public b a() {
            return new b(this, null);
        }

        public final Bundle b() {
            return this.f6963a;
        }

        public a c(b bVar) {
            if (bVar != null) {
                this.f6963a.putAll(bVar.f6962a);
            }
            return this;
        }

        public final a d(Parcel parcel) {
            q.g(parcel, "parcel");
            return c((b) parcel.readParcelable(b.class.getClassLoader()));
        }
    }

    /* JADX INFO: renamed from: S4.b$b, reason: collision with other inner class name */
    public static final class C0146b implements Parcelable.Creator {
        C0146b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ b(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Bitmap j(String str) {
        Bundle bundle = this.f6962a;
        Object obj = bundle != null ? bundle.get(str) : null;
        if (obj instanceof Bitmap) {
            return (Bitmap) obj;
        }
        return null;
    }

    public final Uri o(String str) {
        Bundle bundle = this.f6962a;
        Object obj = bundle != null ? bundle.get(str) : null;
        if (obj instanceof Uri) {
            return (Uri) obj;
        }
        return null;
    }

    public final Set v() {
        Bundle bundle = this.f6962a;
        Set<String> setKeySet = bundle != null ? bundle.keySet() : null;
        return setKeySet == null ? U.e() : setKeySet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        out.writeBundle(this.f6962a);
    }

    private b(a aVar) {
        this.f6962a = aVar.b();
    }

    public b(Parcel parcel) {
        q.g(parcel, "parcel");
        this.f6962a = parcel.readBundle(b.class.getClassLoader());
    }
}
