package p070f;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f27755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f27753c = new b(null);
    public static final Parcelable.Creator<a> CREATOR = new C0531a();

    /* JADX INFO: renamed from: f.a$a, reason: collision with other inner class name */
    public static final class C0531a implements Parcelable.Creator {
        C0531a() {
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

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(int i10) {
            if (i10 != -1) {
                return i10 != 0 ? String.valueOf(i10) : "RESULT_CANCELED";
            }
            return "RESULT_OK";
        }

        private b() {
        }
    }

    public a(int i10, Intent intent) {
        this.f27754a = i10;
        this.f27755b = intent;
    }

    public final Intent d() {
        return this.f27755b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int j() {
        return this.f27754a;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + f27753c.a(this.f27754a) + ", data=" + this.f27755b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        q.g(dest, "dest");
        dest.writeInt(this.f27754a);
        dest.writeInt(this.f27755b == null ? 0 : 1);
        Intent intent = this.f27755b;
        if (intent != null) {
            intent.writeToParcel(dest, i10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
        q.g(parcel, "parcel");
    }
}
