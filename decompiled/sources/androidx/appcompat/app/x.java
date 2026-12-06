package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
abstract class x {
    private static I.h a(I.h hVar, I.h hVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < hVar.g() + hVar2.g()) {
            Locale localeC = i10 < hVar.g() ? hVar.c(i10) : hVar2.c(i10 - hVar.g());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i10++;
        }
        return I.h.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static I.h b(I.h hVar, I.h hVar2) {
        return (hVar == null || hVar.f()) ? I.h.e() : a(hVar, hVar2);
    }
}
