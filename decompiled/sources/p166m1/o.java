package p166m1;

import java.nio.ByteBuffer;
import java.util.UUID;
import p191o0.B;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f32151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f32153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final UUID[] f32154d;

        a(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
            this.f32151a = uuid;
            this.f32152b = i10;
            this.f32153c = bArr;
            this.f32154d = uuidArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    public static a d(byte[] bArr) {
        UUID[] uuidArr;
        B b10 = new B(bArr);
        if (b10.g() < 32) {
            return null;
        }
        b10.U(0);
        int iA = b10.a();
        int iQ = b10.q();
        if (iQ != iA) {
            q.h("PsshAtomUtil", "Advertised atom size (" + iQ + ") does not match buffer size: " + iA);
            return null;
        }
        int iQ2 = b10.q();
        if (iQ2 != 1886614376) {
            q.h("PsshAtomUtil", "Atom type is not pssh: " + iQ2);
            return null;
        }
        int iC = p166m1.a.c(b10.q());
        if (iC > 1) {
            q.h("PsshAtomUtil", "Unsupported pssh version: " + iC);
            return null;
        }
        UUID uuid = new UUID(b10.A(), b10.A());
        if (iC == 1) {
            int iL = b10.L();
            uuidArr = new UUID[iL];
            for (int i10 = 0; i10 < iL; i10++) {
                uuidArr[i10] = new UUID(b10.A(), b10.A());
            }
        } else {
            uuidArr = null;
        }
        int iL2 = b10.L();
        int iA2 = b10.a();
        if (iL2 == iA2) {
            byte[] bArr2 = new byte[iL2];
            b10.l(bArr2, 0, iL2);
            return new a(uuid, iC, bArr2, uuidArr);
        }
        q.h("PsshAtomUtil", "Atom data size (" + iL2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.f32151a)) {
            return aVarD.f32153c;
        }
        q.h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.f32151a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f32151a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f32152b;
    }
}
