package p030c1;

import android.os.Parcel;
import android.os.Parcelable;
import p152l0.A;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A.b {
    public static final Parcelable.Creator<a> CREATOR = new C0313a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17099b;

    /* JADX INFO: renamed from: c1.a$a, reason: collision with other inner class name */
    class C0313a implements Parcelable.Creator {
        C0313a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel.readInt(), (String) AbstractC2240a.e(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str) {
        this.f17098a = i10;
        this.f17099b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "Ait(controlCode=" + this.f17098a + ",url=" + this.f17099b + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17099b);
        parcel.writeInt(this.f17098a);
    }
}
