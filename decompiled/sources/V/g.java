package V;

import Cc.AbstractC0719j;
import Cc.AbstractC0721l;
import Cc.InterfaceC0715f;
import Cc.N;
import T.B;
import java.io.Closeable;
import kotlin.jvm.internal.q;
import p293vb.AbstractC2327e;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b implements B {

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f8582c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8583d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8585f;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8583d = obj;
            this.f8585f |= androidx.customview.widget.a.INVALID_ID;
            return g.this.e(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AbstractC0721l fileSystem, N path, c serializer) {
        super(fileSystem, path, serializer);
        q.g(fileSystem, "fileSystem");
        q.g(path, "path");
        q.g(serializer, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [Ab.d, V.g$a] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v6, types: [Cc.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [Cc.j] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [V.c] */
    @Override // T.B
    public Object e(Object obj, Ab.d dVar) throws Throwable {
        ?? aVar;
        ?? J10;
        H h10;
        Throwable th;
        Closeable closeable;
        ?? r10;
        Throwable th2;
        H h11;
        if (dVar instanceof a) {
            a aVar2 = (a) dVar;
            int i10 = aVar2.f8585f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar2.f8585f = i10 - androidx.customview.widget.a.INVALID_ID;
                aVar = aVar2;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj2 = aVar.f8583d;
        Object objE = Bb.b.e();
        int i11 = aVar.f8585f;
        Throwable th3 = null;
        try {
            if (i11 == 0) {
                s.b(obj2);
                f();
                J10 = g().j(h());
                try {
                    InterfaceC0715f interfaceC0715fC = Cc.H.c(AbstractC0719j.b0(J10, 0L, 1, null));
                    try {
                        ?? I10 = i();
                        aVar.f8580a = J10;
                        aVar.f8581b = J10;
                        aVar.f8582c = interfaceC0715fC;
                        aVar.f8585f = 1;
                        if (I10.c(obj, interfaceC0715fC, aVar) == objE) {
                            return objE;
                        }
                        ?? r11 = J10;
                        r10 = r11;
                        closeable = interfaceC0715fC;
                        aVar = r11;
                    } catch (Throwable th4) {
                        aVar = J10;
                        th = th4;
                        closeable = interfaceC0715fC;
                        if (closeable != null) {
                            closeable.close();
                        }
                        th2 = th;
                        h11 = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (J10 != 0) {
                        try {
                            J10.close();
                        } catch (Throwable th6) {
                            AbstractC2327e.a(th, th6);
                        }
                    }
                    th3 = th;
                    h10 = null;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.f8582c;
                AbstractC0719j abstractC0719j = (AbstractC0719j) aVar.f8581b;
                aVar = (Closeable) aVar.f8580a;
                try {
                    s.b(obj2);
                    aVar = aVar;
                    r10 = abstractC0719j;
                } catch (Throwable th7) {
                    th = th7;
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (Throwable th8) {
                            AbstractC2327e.a(th, th8);
                        }
                    }
                    th2 = th;
                    h11 = null;
                }
            }
            r10.flush();
            h11 = H.f36859a;
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th9) {
                    th2 = th9;
                }
            }
            th2 = null;
            if (th2 != null) {
                throw th2;
            }
            q.d(h11);
            h10 = H.f36859a;
            if (aVar != 0) {
                try {
                    aVar.close();
                } catch (Throwable th10) {
                    th3 = th10;
                }
            }
            if (th3 != null) {
                throw th3;
            }
            q.d(h10);
            return H.f36859a;
        } catch (Throwable th11) {
            th = th11;
            J10 = aVar;
        }
    }
}
