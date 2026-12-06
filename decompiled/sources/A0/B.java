package A0;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class B implements p269u0.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f103d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f106c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(p191o0.N.f33111c)) {
            String str = p191o0.N.f33112d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        f103d = z10;
    }

    public B(UUID uuid, byte[] bArr, boolean z10) {
        this.f104a = uuid;
        this.f105b = bArr;
        this.f106c = z10;
    }
}
