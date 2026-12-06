package p230r0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static void a(g gVar) {
        if (gVar != null) {
            try {
                gVar.close();
            } catch (IOException unused) {
            }
        }
    }
}
