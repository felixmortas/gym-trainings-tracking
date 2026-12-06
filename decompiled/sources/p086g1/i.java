package p086g1;

import p152l0.A;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28279a;

    public i(String str) {
        this.f28279a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f28279a;
    }
}
