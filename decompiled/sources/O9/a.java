package O9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0114a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f5506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f5507c;

    /* JADX INFO: renamed from: O9.a$a, reason: collision with other inner class name */
    class C0114a implements Parcelable.Creator {
        C0114a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str, float f10, float f11) {
        this.f5505a = str;
        this.f5506b = f10;
        this.f5507c = f11;
    }

    public String d() {
        return this.f5505a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float j() {
        return this.f5506b;
    }

    public float o() {
        return this.f5507c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f5505a);
        parcel.writeFloat(this.f5506b);
        parcel.writeFloat(this.f5507c);
    }

    protected a(Parcel parcel) {
        this.f5505a = parcel.readString();
        this.f5506b = parcel.readFloat();
        this.f5507c = parcel.readFloat();
    }
}
