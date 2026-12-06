package p247s4;

import android.graphics.Bitmap;
import kotlin.jvm.internal.q;
import p337z3.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f35574a = new b();

    private b() {
    }

    public static final boolean a(a aVar, a aVar2) {
        if (aVar == null || aVar2 == null) {
            return false;
        }
        Object objV = aVar2.v();
        q.f(objV, "get(...)");
        Bitmap bitmap = (Bitmap) objV;
        if (aVar.a()) {
            bitmap.setHasAlpha(true);
        }
        aVar.b(bitmap);
        return true;
    }
}
