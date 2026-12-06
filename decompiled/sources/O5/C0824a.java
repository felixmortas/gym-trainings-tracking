package O5;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: O5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0824a extends T5.a {
    public static final Parcelable.Creator<C0824a> CREATOR = new C0827d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Intent f5452a;

    public C0824a(Intent intent) {
        this.f5452a = intent;
    }

    public Intent d() {
        return this.f5452a;
    }

    public String j() {
        String stringExtra = this.f5452a.getStringExtra("google.message_id");
        return stringExtra == null ? this.f5452a.getStringExtra("message_id") : stringExtra;
    }

    final Integer o() {
        if (this.f5452a.hasExtra("google.product_id")) {
            return Integer.valueOf(this.f5452a.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.l(parcel, 1, this.f5452a, i10, false);
        T5.c.b(parcel, iA);
    }
}
