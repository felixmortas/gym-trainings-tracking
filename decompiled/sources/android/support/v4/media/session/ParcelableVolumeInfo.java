package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10508e;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f10504a = parcel.readInt();
        this.f10506c = parcel.readInt();
        this.f10507d = parcel.readInt();
        this.f10508e = parcel.readInt();
        this.f10505b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10504a);
        parcel.writeInt(this.f10506c);
        parcel.writeInt(this.f10507d);
        parcel.writeInt(this.f10508e);
        parcel.writeInt(this.f10505b);
    }
}
