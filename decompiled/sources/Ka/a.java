package Ka;

import Ma.C0815c;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static String a(byte[] bArr) throws IOException {
        C0815c c0815cB = C0815c.b(bArr);
        boolean z10 = false;
        while (!z10) {
            int iJ = c0815cB.j();
            if (iJ == 0) {
                z10 = true;
            } else {
                if (iJ == 18) {
                    return c0815cB.i();
                }
                c0815cB.k(iJ);
            }
        }
        return "";
    }
}
