package P5;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class B extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakReference f5731c = new WeakReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference f5732b;

    B(byte[] bArr) {
        super(bArr);
        this.f5732b = f5731c;
    }

    @Override // P5.z
    final byte[] i0() {
        byte[] bArrL0;
        synchronized (this) {
            try {
                bArrL0 = (byte[]) this.f5732b.get();
                if (bArrL0 == null) {
                    bArrL0 = l0();
                    this.f5732b = new WeakReference(bArrL0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrL0;
    }

    protected abstract byte[] l0();
}
