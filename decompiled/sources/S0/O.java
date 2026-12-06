package S0;

import java.util.Arrays;
import p152l0.C2212t;
import p152l0.InterfaceC2204k;

/* JADX INFO: loaded from: classes.dex */
public interface O {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f6619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6621d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f6618a = i10;
            this.f6619b = bArr;
            this.f6620c = i11;
            this.f6621d = i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f6618a == aVar.f6618a && this.f6620c == aVar.f6620c && this.f6621d == aVar.f6621d && Arrays.equals(this.f6619b, aVar.f6619b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f6618a * 31) + Arrays.hashCode(this.f6619b)) * 31) + this.f6620c) * 31) + this.f6621d;
        }
    }

    void a(long j10, int i10, int i11, int i12, a aVar);

    int b(InterfaceC2204k interfaceC2204k, int i10, boolean z10, int i11);

    default void c(p191o0.B b10, int i10) {
        e(b10, i10, 0);
    }

    void d(C2212t c2212t);

    void e(p191o0.B b10, int i10, int i11);

    default int f(InterfaceC2204k interfaceC2204k, int i10, boolean z10) {
        return b(interfaceC2204k, i10, z10, 0);
    }
}
