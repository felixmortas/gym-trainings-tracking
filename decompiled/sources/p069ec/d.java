package p069ec;

import ic.AbstractC2037b;
import ic.AbstractC2039c;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import p111hc.c;
import p111hc.f;
import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final a a(AbstractC2037b abstractC2037b, c decoder, String str) {
        q.g(abstractC2037b, "<this>");
        q.g(decoder, "decoder");
        a aVarC = abstractC2037b.c(decoder, str);
        if (aVarC != null) {
            return aVarC;
        }
        AbstractC2039c.b(str, abstractC2037b.e());
        throw new C2330h();
    }

    public static final h b(AbstractC2037b abstractC2037b, f encoder, Object value) {
        q.g(abstractC2037b, "<this>");
        q.g(encoder, "encoder");
        q.g(value, "value");
        h hVarD = abstractC2037b.d(encoder, value);
        if (hVarD != null) {
            return hVarD;
        }
        AbstractC2039c.a(K.b(value.getClass()), abstractC2037b.e());
        throw new C2330h();
    }
}
