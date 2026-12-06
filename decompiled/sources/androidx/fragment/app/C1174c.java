package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1174c implements Parcelable {
    public static final Parcelable.Creator<C1174c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f13911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List f13912b;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1174c createFromParcel(Parcel parcel) {
            return new C1174c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1174c[] newArray(int i10) {
            return new C1174c[i10];
        }
    }

    C1174c(Parcel parcel) {
        this.f13911a = parcel.createStringArrayList();
        this.f13912b = parcel.createTypedArrayList(C1173b.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f13911a);
        parcel.writeTypedList(this.f13912b);
    }
}
