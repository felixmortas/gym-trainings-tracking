package p339z5;

import A5.InterfaceC0687d;
import B5.b;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p248s5.o;

/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f39198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0687d f39199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f39200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f39201d;

    v(Executor executor, InterfaceC0687d interfaceC0687d, x xVar, b bVar) {
        this.f39198a = executor;
        this.f39199b = interfaceC0687d;
        this.f39200c = xVar;
        this.f39201d = bVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator it = vVar.f39199b.E().iterator();
        while (it.hasNext()) {
            vVar.f39200c.a((o) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f39198a.execute(new Runnable() { // from class: z5.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f39196a;
                vVar.f39201d.d(new b.a() { // from class: z5.u
                    @Override // B5.b.a
                    public final Object execute() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
