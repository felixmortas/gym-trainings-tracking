package p326y5;

import A5.InterfaceC0687d;
import B5.b;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p222q5.j;
import p248s5.i;
import p248s5.o;
import p248s5.t;
import p261t5.e;
import p261t5.m;
import p339z5.x;

/* JADX INFO: loaded from: classes2.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f38892f = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f38893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f38894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f38895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0687d f38896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f38897e;

    public c(Executor executor, e eVar, x xVar, InterfaceC0687d interfaceC0687d, b bVar) {
        this.f38894b = executor;
        this.f38895c = eVar;
        this.f38893a = xVar;
        this.f38896d = interfaceC0687d;
        this.f38897e = bVar;
    }

    public static /* synthetic */ Object b(c cVar, o oVar, i iVar) {
        cVar.f38896d.C0(oVar, iVar);
        cVar.f38893a.a(oVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final o oVar, j jVar, i iVar) {
        cVar.getClass();
        try {
            m mVarB = cVar.f38895c.b(oVar.b());
            if (mVarB == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f38892f.warning(str);
                jVar.a(new IllegalArgumentException(str));
            } else {
                final i iVarA = mVarB.a(iVar);
                cVar.f38897e.d(new b.a() { // from class: y5.b
                    @Override // B5.b.a
                    public final Object execute() {
                        return c.b(this.f38889a, oVar, iVarA);
                    }
                });
                jVar.a(null);
            }
        } catch (Exception e10) {
            f38892f.warning("Error scheduling event " + e10.getMessage());
            jVar.a(e10);
        }
    }

    @Override // p326y5.e
    public void a(final o oVar, final i iVar, final j jVar) {
        this.f38894b.execute(new Runnable() { // from class: y5.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.f38885a, oVar, jVar, iVar);
            }
        });
    }
}
