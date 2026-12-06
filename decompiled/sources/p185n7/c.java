package p185n7;

import U6.C0994c;
import U6.InterfaceC0995d;
import U6.g;
import U6.q;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f32616b;

    c(Set set, d dVar) {
        this.f32615a = d(set);
        this.f32616b = dVar;
    }

    public static /* synthetic */ i b(InterfaceC0995d interfaceC0995d) {
        return new c(interfaceC0995d.b(f.class), d.a());
    }

    public static C0994c c() {
        return C0994c.e(i.class).b(q.m(f.class)).e(new g() { // from class: n7.b
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return c.b(interfaceC0995d);
            }
        }).d();
    }

    private static String d(Set set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            sb2.append(fVar.b());
            sb2.append('/');
            sb2.append(fVar.c());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // p185n7.i
    public String a() {
        if (this.f32616b.b().isEmpty()) {
            return this.f32615a;
        }
        return this.f32615a + ' ' + d(this.f32616b.b());
    }
}
