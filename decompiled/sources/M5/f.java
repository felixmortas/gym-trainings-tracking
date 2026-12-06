package M5;

import S5.AbstractC0905q;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class f extends T5.a {
    public static final Parcelable.Creator<f> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f4726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4728c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f4729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4731c = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";

        public f a() {
            return new f(this.f4729a, this.f4730b, this.f4731c);
        }

        public a b(byte[] bArr) {
            this.f4729a = bArr;
            return this;
        }

        public a c(String str) {
            AbstractC0905q.g(str, "key cannot be null or empty");
            this.f4731c = str;
            return this;
        }

        public a d(boolean z10) {
            this.f4730b = z10;
            return this;
        }
    }

    f(byte[] bArr, boolean z10, String str) {
        this.f4726a = bArr;
        this.f4727b = z10;
        this.f4728c = str;
    }

    public byte[] d() {
        return this.f4726a;
    }

    public String j() {
        return this.f4728c;
    }

    public boolean o() {
        return this.f4727b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.e(parcel, 1, d(), false);
        T5.c.c(parcel, 2, o());
        T5.c.m(parcel, 3, j(), false);
        T5.c.b(parcel, iA);
    }
}
