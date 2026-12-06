package p310x2;

import A2.v;
import S2.a;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import p323y2.c;
import p323y2.i;
import p323y2.l;

/* JADX INFO: loaded from: classes.dex */
public class m implements l {
    @Override // p323y2.l
    public c b(i iVar) {
        return c.SOURCE;
    }

    @Override // p323y2.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(v vVar, File file, i iVar) throws Throwable {
        try {
            a.f(((l) vVar.get()).c(), file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("WebpEncoder", 5)) {
                return false;
            }
            Log.w("WebpEncoder", "Failed to encode WebP drawable data", e10);
            return false;
        }
    }
}
