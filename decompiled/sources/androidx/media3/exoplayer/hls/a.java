package androidx.media3.exoplayer.hls;

import android.net.Uri;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesCbc;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p191o0.AbstractC2240a;
import p230r0.C;

/* JADX INFO: loaded from: classes.dex */
class a implements p230r0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p230r0.g f14752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f14753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f14754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CipherInputStream f14755d;

    public a(p230r0.g gVar, byte[] bArr, byte[] bArr2) {
        this.f14752a = gVar;
        this.f14753b = bArr;
        this.f14754c = bArr2;
    }

    @Override // p230r0.g
    public final long a(p230r0.k kVar) {
        try {
            Cipher cipherO = o();
            try {
                cipherO.init(2, new SecretKeySpec(this.f14753b, "AES"), new IvParameterSpec(this.f14754c));
                p230r0.i iVar = new p230r0.i(this.f14752a, kVar);
                this.f14755d = new CipherInputStream(iVar, cipherO);
                iVar.b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                throw new RuntimeException(e10);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // p230r0.g
    public void close() {
        if (this.f14755d != null) {
            this.f14755d = null;
            this.f14752a.close();
        }
    }

    @Override // p230r0.g
    public final Map d() {
        return this.f14752a.d();
    }

    @Override // p230r0.g
    public final Uri l() {
        return this.f14752a.l();
    }

    @Override // p230r0.g
    public final void m(C c10) {
        AbstractC2240a.e(c10);
        this.f14752a.m(c10);
    }

    protected Cipher o() {
        return Cipher.getInstance(CipherStorageKeystoreAesCbc.ENCRYPTION_TRANSFORMATION);
    }

    @Override // p152l0.InterfaceC2204k
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        AbstractC2240a.e(this.f14755d);
        int i12 = this.f14755d.read(bArr, i10, i11);
        if (i12 < 0) {
            return -1;
        }
        return i12;
    }
}
