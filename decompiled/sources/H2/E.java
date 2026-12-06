package H2;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class E implements p323y2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f3370a;

    public E(v vVar) {
        this.f3370a = vVar;
    }

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public A2.v b(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, p323y2.i iVar) {
        return this.f3370a.e(parcelFileDescriptor, i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, p323y2.i iVar) {
        return e(parcelFileDescriptor) && this.f3370a.o(parcelFileDescriptor);
    }
}
