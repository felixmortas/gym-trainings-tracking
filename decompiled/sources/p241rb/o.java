package p241rb;

import com.facebook.react.uimanager.ViewDefaults;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f35363a = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35364b = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35365c = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35366d = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35367e = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35368f = ViewDefaults.NUMBER_OF_LINES;

    o() {
    }

    public n a() {
        return n.a(this.f35363a, this.f35364b, this.f35365c, this.f35366d, this.f35367e, this.f35368f);
    }
}
