package p035c6;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SecureRandom f17180a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[16];
        f17180a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
