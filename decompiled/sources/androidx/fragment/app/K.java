package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class K implements Parcelable {
    public static final Parcelable.Creator<K> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f13750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList f13751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C1173b[] f13752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f13753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f13754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList f13755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList f13756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList f13757h;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public K createFromParcel(Parcel parcel) {
            return new K(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K[] newArray(int i10) {
            return new K[i10];
        }
    }

    public K() {
        this.f13754e = null;
        this.f13755f = new ArrayList();
        this.f13756g = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f13750a);
        parcel.writeStringList(this.f13751b);
        parcel.writeTypedArray(this.f13752c, i10);
        parcel.writeInt(this.f13753d);
        parcel.writeString(this.f13754e);
        parcel.writeStringList(this.f13755f);
        parcel.writeTypedList(this.f13756g);
        parcel.writeTypedList(this.f13757h);
    }

    public K(Parcel parcel) {
        this.f13754e = null;
        this.f13755f = new ArrayList();
        this.f13756g = new ArrayList();
        this.f13750a = parcel.createStringArrayList();
        this.f13751b = parcel.createStringArrayList();
        this.f13752c = (C1173b[]) parcel.createTypedArray(C1173b.CREATOR);
        this.f13753d = parcel.readInt();
        this.f13754e = parcel.readString();
        this.f13755f = parcel.createStringArrayList();
        this.f13756g = parcel.createTypedArrayList(C1174c.CREATOR);
        this.f13757h = parcel.createTypedArrayList(I.l.CREATOR);
    }
}
