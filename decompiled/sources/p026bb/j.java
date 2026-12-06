package p026bb;

import com.facebook.react.uimanager.ViewDefaults;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import p053da.o;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17011a = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17012b = ViewDefaults.NUMBER_OF_LINES;

    j() {
    }

    public i a() {
        return i.b(this.f17011a, this.f17012b);
    }

    public j b(int i10) {
        o.a(i10 >= 0, "maxAttributeValueLength must be non-negative");
        this.f17012b = i10;
        return this;
    }

    public j c(int i10) {
        o.a(i10 >= 0, "maxNumberOfAttributes must be non-negative");
        this.f17011a = i10;
        return this;
    }
}
