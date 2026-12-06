package O7;

import android.content.ContentValues;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b bVar, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
            }
            if ((i10 & 2) != 0) {
                strArr = null;
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            if ((i10 & 8) != 0) {
                strArr2 = null;
            }
            if ((i10 & 16) != 0) {
                str3 = null;
            }
            if ((i10 & 32) != 0) {
                str4 = null;
            }
            if ((i10 & 64) != 0) {
                str5 = null;
            }
            if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
                str6 = null;
            }
            bVar.a(str, strArr, str2, strArr2, str3, str4, str5, str6, function1);
        }
    }

    void a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, Function1 function1);

    int b(String str, ContentValues contentValues, String str2, String[] strArr);

    void d(String str, String str2, ContentValues contentValues);

    void i(String str, String str2, String[] strArr);

    void j(String str, String str2, ContentValues contentValues);
}
