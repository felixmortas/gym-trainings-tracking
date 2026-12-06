package P8;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f5841a = new f();

    private f() {
    }

    public final p026bb.i a() {
        p026bb.i iVarA = p026bb.i.a().c(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH).b(32000).a();
        q.f(iVarA, "build(...)");
        return iVarA;
    }
}
