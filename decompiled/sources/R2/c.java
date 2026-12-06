package R2;

import java.security.MessageDigest;
import p323y2.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f6367b = new c();

    private c() {
    }

    public static c a() {
        return f6367b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }
}
