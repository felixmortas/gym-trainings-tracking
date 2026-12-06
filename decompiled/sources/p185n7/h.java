package p185n7;

import U6.C0994c;
import U6.InterfaceC0995d;
import U6.g;
import U6.q;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    public interface a {
        String extract(Object obj);
    }

    public static C0994c b(String str, String str2) {
        return C0994c.l(f.a(str, str2), f.class);
    }

    public static C0994c c(final String str, final a aVar) {
        return C0994c.m(f.class).b(q.k(Context.class)).e(new g() { // from class: n7.g
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return f.a(str, aVar.extract((Context) interfaceC0995d.a(Context.class)));
            }
        }).d();
    }
}
