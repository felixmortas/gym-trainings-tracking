package p248s5;

import java.util.Arrays;
import p222q5.c;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f35639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f35640b;

    public h(c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f35639a = cVar;
        this.f35640b = bArr;
    }

    public byte[] a() {
        return this.f35640b;
    }

    public c b() {
        return this.f35639a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f35639a.equals(hVar.f35639a)) {
            return Arrays.equals(this.f35640b, hVar.f35640b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f35639a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f35640b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f35639a + ", bytes=[...]}";
    }
}
