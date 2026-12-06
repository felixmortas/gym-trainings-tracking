package Aa;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.squareup.wire.m;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static int a(int i10, InputStream inputStream) throws IOException {
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw new IllegalStateException();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw new IllegalStateException();
            }
            if ((i14 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw new IllegalStateException();
    }

    public static void b(int i10, OutputStream outputStream) {
        m.f26617k.h(outputStream, Integer.valueOf(i10));
    }
}
