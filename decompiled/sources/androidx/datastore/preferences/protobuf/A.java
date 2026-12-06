package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final A f13179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final A f13180b;

    private static final class b extends A {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class f13181c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        static List f(Object obj, long j10) {
            return (List) j0.C(obj, j10);
        }

        private static List g(Object obj, long j10, int i10) {
            List listF = f(obj, j10);
            if (listF.isEmpty()) {
                List c1170y = listF instanceof InterfaceC1171z ? new C1170y(i10) : new ArrayList(i10);
                j0.R(obj, j10, c1170y);
                return c1170y;
            }
            if (f13181c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i10);
                arrayList.addAll(listF);
                j0.R(obj, j10, arrayList);
                return arrayList;
            }
            if (!(listF instanceof i0)) {
                return listF;
            }
            C1170y c1170y2 = new C1170y(listF.size() + i10);
            c1170y2.addAll((i0) listF);
            j0.R(obj, j10, c1170y2);
            return c1170y2;
        }

        @Override // androidx.datastore.preferences.protobuf.A
        void c(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) j0.C(obj, j10);
            if (list instanceof InterfaceC1171z) {
                objUnmodifiableList = ((InterfaceC1171z) list).i0();
            } else if (f13181c.isAssignableFrom(list.getClass())) {
                return;
            } else {
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            j0.R(obj, j10, objUnmodifiableList);
        }

        @Override // androidx.datastore.preferences.protobuf.A
        void d(Object obj, Object obj2, long j10) {
            List listF = f(obj2, j10);
            List listG = g(obj, j10, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            j0.R(obj, j10, listF);
        }

        @Override // androidx.datastore.preferences.protobuf.A
        List e(Object obj, long j10) {
            return g(obj, j10, 10);
        }
    }

    private static final class c extends A {
        private c() {
            super();
        }

        static AbstractC1166u.b f(Object obj, long j10) {
            return (AbstractC1166u.b) j0.C(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.A
        void c(Object obj, long j10) {
            f(obj, j10).v();
        }

        @Override // androidx.datastore.preferences.protobuf.A
        void d(Object obj, Object obj2, long j10) {
            AbstractC1166u.b bVarF = f(obj, j10);
            AbstractC1166u.b bVarF2 = f(obj2, j10);
            int size = bVarF.size();
            int size2 = bVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!bVarF.X()) {
                    bVarF = bVarF.b0(size2 + size);
                }
                bVarF.addAll(bVarF2);
            }
            if (size > 0) {
                bVarF2 = bVarF;
            }
            j0.R(obj, j10, bVarF2);
        }

        @Override // androidx.datastore.preferences.protobuf.A
        List e(Object obj, long j10) {
            AbstractC1166u.b bVarF = f(obj, j10);
            if (bVarF.X()) {
                return bVarF;
            }
            int size = bVarF.size();
            AbstractC1166u.b bVarB0 = bVarF.b0(size == 0 ? 10 : size * 2);
            j0.R(obj, j10, bVarB0);
            return bVarB0;
        }
    }

    static {
        f13179a = new b();
        f13180b = new c();
    }

    static A a() {
        return f13179a;
    }

    static A b() {
        return f13180b;
    }

    abstract void c(Object obj, long j10);

    abstract void d(Object obj, Object obj2, long j10);

    abstract List e(Object obj, long j10);

    private A() {
    }
}
