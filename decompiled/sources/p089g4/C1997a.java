package p089g4;

import android.util.Log;
import java.io.Closeable;
import p337z3.a;
import p337z3.g;
import p337z3.h;

/* JADX INFO: renamed from: g4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1997a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.c f28432a;

    /* JADX INFO: renamed from: g4.a$a, reason: collision with other inner class name */
    class C0546a implements a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p117i4.a f28433a;

        C0546a(p117i4.a aVar) {
            this.f28433a = aVar;
        }

        @Override // z3.a.c
        public void a(h hVar, Throwable th) {
            this.f28433a.b(hVar, th);
            Object objF = hVar.f();
            p298w3.a.K("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(hVar)), objF != null ? objF.getClass().getName() : "<value is null>", C1997a.d(th));
        }

        @Override // z3.a.c
        public boolean b() {
            return this.f28433a.a();
        }
    }

    public C1997a(p117i4.a aVar) {
        this.f28432a = new C0546a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(Throwable th) {
        return th == null ? "" : Log.getStackTraceString(th);
    }

    public a b(Closeable closeable) {
        return a.i0(closeable, this.f28432a);
    }

    public a c(Object obj, g gVar) {
        return a.q0(obj, gVar, this.f28432a);
    }
}
