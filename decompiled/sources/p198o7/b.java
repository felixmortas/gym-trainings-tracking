package p198o7;

import U6.C0994c;
import U6.InterfaceC0995d;
import U6.g;
import U6.i;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b implements i {
    public static /* synthetic */ Object b(String str, C0994c c0994c, InterfaceC0995d interfaceC0995d) {
        try {
            c.b(str);
            return c0994c.h().a(interfaceC0995d);
        } finally {
            c.a();
        }
    }

    @Override // U6.i
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C0994c c0994cR : componentRegistrar.getComponents()) {
            final String strI = c0994cR.i();
            if (strI != null) {
                c0994cR = c0994cR.r(new g() { // from class: o7.a
                    @Override // U6.g
                    public final Object a(InterfaceC0995d interfaceC0995d) {
                        return b.b(strI, c0994cR, interfaceC0995d);
                    }
                });
            }
            arrayList.add(c0994cR);
        }
        return arrayList;
    }
}
