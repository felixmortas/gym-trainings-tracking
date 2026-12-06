package S4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f7014a;

    public static abstract class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0148a f7015b = new C0148a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bundle f7016a = new Bundle();

        /* JADX INFO: renamed from: S4.h$a$a, reason: collision with other inner class name */
        public static final class C0148a {
            public /* synthetic */ C0148a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final List a(Parcel parcel) {
                q.g(parcel, "parcel");
                Parcelable[] parcelableArray = parcel.readParcelableArray(h.class.getClassLoader());
                if (parcelableArray == null) {
                    return AbstractC2399p.k();
                }
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : parcelableArray) {
                    if (parcelable instanceof h) {
                        arrayList.add(parcelable);
                    }
                }
                return arrayList;
            }

            private C0148a() {
            }
        }

        public final Bundle a() {
            return this.f7016a;
        }

        public a b(h hVar) {
            if (hVar != null) {
                return c(hVar.f7014a);
            }
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareMedia.Builder");
            return this;
        }

        public final a c(Bundle parameters) {
            q.g(parameters, "parameters");
            this.f7016a.putAll(parameters);
            q.e(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareMedia.Builder");
            return this;
        }
    }

    public enum b {
        PHOTO,
        VIDEO
    }

    protected h(a builder) {
        q.g(builder, "builder");
        this.f7014a = new Bundle(builder.a());
    }

    public abstract b j();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        q.g(dest, "dest");
        dest.writeBundle(this.f7014a);
    }

    public h(Parcel parcel) {
        q.g(parcel, "parcel");
        Bundle bundle = parcel.readBundle(getClass().getClassLoader());
        this.f7014a = bundle == null ? new Bundle() : bundle;
    }
}
