package U6;

import java.util.Set;

/* JADX INFO: renamed from: U6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0995d {
    default Object a(Class cls) {
        return f(D.b(cls));
    }

    default Set b(Class cls) {
        return e(D.b(cls));
    }

    p078f7.b c(D d10);

    p078f7.b d(D d10);

    default Set e(D d10) {
        return (Set) d(d10).get();
    }

    default Object f(D d10) {
        p078f7.b bVarC = c(d10);
        if (bVarC == null) {
            return null;
        }
        return bVarC.get();
    }

    default p078f7.b g(Class cls) {
        return c(D.b(cls));
    }
}
