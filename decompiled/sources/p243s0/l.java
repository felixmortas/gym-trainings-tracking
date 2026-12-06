package p243s0;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    static long b(l lVar) {
        return lVar.a("exo_len", -1L);
    }

    static Uri c(l lVar) {
        String strD = lVar.d("exo_redir", null);
        if (strD == null) {
            return null;
        }
        return Uri.parse(strD);
    }

    long a(String str, long j10);

    String d(String str, String str2);
}
