package R5;

import S5.AbstractC0890b;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: R5.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0862o {
    public static void a(Status status, Object obj, p197o6.j jVar) {
        if (status.x()) {
            jVar.c(obj);
        } else {
            jVar.b(AbstractC0890b.a(status));
        }
    }

    public static boolean b(Status status, Object obj, p197o6.j jVar) {
        return status.x() ? jVar.e(obj) : jVar.d(AbstractC0890b.a(status));
    }
}
