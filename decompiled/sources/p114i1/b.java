package p114i1;

import p152l0.A;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements A.b {
    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SCTE-35 splice command: type=" + getClass().getSimpleName();
    }
}
