package p111hc;

import kotlin.jvm.internal.q;
import lc.e;
import p069ec.h;

/* JADX INFO: loaded from: classes3.dex */
public interface f {
    void D(int i10);

    void F(String str);

    e a();

    d b(p097gc.e eVar);

    void g(double d10);

    void h(byte b10);

    d m(p097gc.e eVar, int i10);

    f n(p097gc.e eVar);

    void p(long j10);

    void q(p097gc.e eVar, int i10);

    void r(h hVar, Object obj);

    void t();

    void u(short s10);

    void v(boolean z10);

    void x(float f10);

    void y(char c10);

    void z();

    public static final class a {
        public static d a(f fVar, p097gc.e descriptor, int i10) {
            q.g(descriptor, "descriptor");
            return fVar.b(descriptor);
        }

        public static void c(f fVar, h serializer, Object obj) {
            q.g(serializer, "serializer");
            if (serializer.getDescriptor().b()) {
                fVar.r(serializer, obj);
            } else if (obj == null) {
                fVar.t();
            } else {
                fVar.z();
                fVar.r(serializer, obj);
            }
        }

        public static void d(f fVar, h serializer, Object obj) {
            q.g(serializer, "serializer");
            serializer.serialize(fVar, obj);
        }

        public static void b(f fVar) {
        }
    }
}
