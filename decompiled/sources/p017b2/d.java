package p017b2;

import T1.k;
import Y1.i;
import Y1.j;
import Y1.o;
import Y1.u;
import Y1.x;
import Y1.z;
import com.amazon.a.a.o.b.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f16826a;

    static {
        String strI = k.i("DiagnosticsWrkr");
        q.f(strI, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f16826a = strI;
    }

    private static final String c(u uVar, String str, Integer num, String str2) {
        return '\n' + uVar.f9708a + "\t " + uVar.f9710c + "\t " + num + "\t " + uVar.f9709b.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(o oVar, z zVar, j jVar, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            i iVarB = jVar.b(x.a(uVar));
            sb2.append(c(uVar, AbstractC2399p.k0(oVar.a(uVar.f9708a), f.f17904a, null, null, 0, null, null, 62, null), iVarB != null ? Integer.valueOf(iVarB.f9683c) : null, AbstractC2399p.k0(zVar.a(uVar.f9708a), f.f17904a, null, null, 0, null, null, 62, null)));
        }
        String string = sb2.toString();
        q.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
