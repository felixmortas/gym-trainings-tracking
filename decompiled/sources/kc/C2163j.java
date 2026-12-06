package kc;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;

/* JADX INFO: renamed from: kc.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2163j extends AbstractC2164k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2163j f30970c = new C2163j();

    private C2163j() {
    }

    public final void c(char[] array) {
        kotlin.jvm.internal.q.g(array, "array");
        a(array);
    }

    public final char[] d() {
        return super.b(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
    }
}
