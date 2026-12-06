package R1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c[] f6356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f6358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6359d;

    public b(String str, c[] cVarArr) {
        this.f6357b = str;
        this.f6358c = null;
        this.f6356a = cVarArr;
        this.f6359d = 0;
    }

    private void a(int i10) {
        if (i10 == this.f6359d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + c(this.f6359d) + " expected, but got " + c(i10));
    }

    private String c(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "Unknown" : "ArrayBuffer";
        }
        return "String";
    }

    public String b() {
        a(0);
        return this.f6357b;
    }

    public b(byte[] bArr, c[] cVarArr) {
        Objects.requireNonNull(bArr);
        this.f6358c = bArr;
        this.f6357b = null;
        this.f6356a = cVarArr;
        this.f6359d = 1;
    }
}
