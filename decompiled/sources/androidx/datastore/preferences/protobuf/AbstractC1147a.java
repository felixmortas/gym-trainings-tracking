package androidx.datastore.preferences.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1147a implements J {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0246a implements J.a {
        protected static void f(Iterable iterable, List list) {
            AbstractC1166u.a(iterable);
            if (!(iterable instanceof InterfaceC1171z)) {
                g(iterable, list);
                return;
            }
            List listM = ((InterfaceC1171z) iterable).M();
            InterfaceC1171z interfaceC1171z = (InterfaceC1171z) list;
            int size = list.size();
            for (Object obj : listM) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC1171z.size() - size) + " is null.";
                    for (int size2 = interfaceC1171z.size() - 1; size2 >= size; size2--) {
                        interfaceC1171z.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC1152f) {
                    interfaceC1171z.d0((AbstractC1152f) obj);
                } else {
                    interfaceC1171z.add((String) obj);
                }
            }
        }

        private static void g(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        protected static e0 h(J j10) {
            return new e0(j10);
        }
    }

    protected static void d(Iterable iterable, List list) {
        AbstractC0246a.f(iterable, list);
    }

    abstract int f(Y y10);

    e0 g() {
        return new e0(this);
    }

    public void h(OutputStream outputStream) {
        AbstractC1155i abstractC1155iY = AbstractC1155i.Y(outputStream, AbstractC1155i.C(a()));
        e(abstractC1155iY);
        abstractC1155iY.V();
    }
}
