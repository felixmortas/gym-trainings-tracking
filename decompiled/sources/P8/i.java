package P8;

import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static final p228qb.d a(p228qb.d dVar, Map attributes) {
        q.g(dVar, "<this>");
        q.g(attributes, "attributes");
        for (Map.Entry entry : attributes.entrySet()) {
            dVar.c((String) entry.getKey(), (String) entry.getValue());
        }
        return dVar;
    }
}
