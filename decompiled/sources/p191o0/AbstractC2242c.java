package p191o0;

import K6.f;
import android.os.Bundle;
import com.google.common.collect.AbstractC1768x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: o0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2242c {
    public static AbstractC1768x a(f fVar, List list) {
        AbstractC1768x.a aVarN = AbstractC1768x.n();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarN.a(fVar.apply((Bundle) AbstractC2240a.e((Bundle) list.get(i10))));
        }
        return aVarN.k();
    }

    public static ArrayList b(Collection collection, f fVar) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) fVar.apply(it.next()));
        }
        return arrayList;
    }
}
