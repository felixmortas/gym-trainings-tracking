package X9;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Base64;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class v implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9524a;

    private v(byte[] bArr) {
        this.f9524a = bArr;
    }

    static p h(byte[] bArr) {
        Objects.requireNonNull(bArr, "value must not be null");
        return new v(Arrays.copyOf(bArr, bArr.length));
    }

    @Override // X9.p
    public String asString() {
        return Base64.getEncoder().encodeToString(this.f9524a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Arrays.equals(this.f9524a, ((v) obj).f9524a);
    }

    @Override // X9.p
    public z getType() {
        return z.BYTES;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9524a);
    }

    @Override // X9.p
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ByteBuffer getValue() {
        return ByteBuffer.wrap(this.f9524a).asReadOnlyBuffer();
    }

    public String toString() {
        return "ValueBytes{" + asString() + "}";
    }
}
