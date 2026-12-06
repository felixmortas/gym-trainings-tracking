package L2;

import A2.v;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import p323y2.l;

/* JADX INFO: loaded from: classes.dex */
public class d implements l {
    @Override // p323y2.l
    public p323y2.c b(p323y2.i iVar) {
        return p323y2.c.SOURCE;
    }

    @Override // p323y2.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(v vVar, File file, p323y2.i iVar) throws Throwable {
        try {
            S2.a.f(((c) vVar.get()).c(), file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            return false;
        }
    }
}
