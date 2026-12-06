package A0;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: A0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0681m {

    /* JADX INFO: renamed from: A0.m$a */
    public static class a extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f209a;

        public a(Throwable th, int i10) {
            super(th);
            this.f209a = i10;
        }
    }

    static void d(InterfaceC0681m interfaceC0681m, InterfaceC0681m interfaceC0681m2) {
        if (interfaceC0681m == interfaceC0681m2) {
            return;
        }
        if (interfaceC0681m2 != null) {
            interfaceC0681m2.g(null);
        }
        if (interfaceC0681m != null) {
            interfaceC0681m.e(null);
        }
    }

    UUID a();

    boolean b();

    p269u0.b c();

    void e(t.a aVar);

    Map f();

    void g(t.a aVar);

    a getError();

    int getState();

    boolean h(String str);
}
