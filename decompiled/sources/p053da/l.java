package p053da;

import X9.e;
import X9.f;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f27527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f27530d;

    private l(f fVar, String str) {
        if (fVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f27527a = fVar;
        if (str == null) {
            throw new NullPointerException("Null key");
        }
        this.f27528b = str;
        this.f27529c = i(fVar, str);
    }

    private static int i(f fVar, String str) {
        return ((fVar.hashCode() ^ 1000003) * 1000003) ^ str.hashCode();
    }

    public static e j(String str, f fVar) {
        if (str == null) {
            str = "";
        }
        return new l(fVar, str);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f27527a.equals(lVar.getType()) && this.f27528b.equals(lVar.getKey())) {
                return true;
            }
        }
        return false;
    }

    @Override // X9.e
    public String getKey() {
        return this.f27528b;
    }

    @Override // X9.e
    public f getType() {
        return this.f27527a;
    }

    public int hashCode() {
        return this.f27529c;
    }

    public byte[] k() {
        byte[] bArr = this.f27530d;
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f27528b.getBytes(StandardCharsets.UTF_8);
        this.f27530d = bytes;
        return bytes;
    }

    public String toString() {
        return this.f27528b;
    }
}
