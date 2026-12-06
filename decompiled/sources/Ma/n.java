package Ma;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f4927a = AbstractC0816d.j(p095ga.m.b() / 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f4928b = AbstractC0816d.j(p095ga.k.b() / 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f4929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f4930d;

    static {
        boolean z10;
        try {
            Class.forName("com.fasterxml.jackson.core.JsonFactory");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f4929c = z10;
        f4930d = new byte[0];
    }

    public static /* synthetic */ List a(Ya.f fVar) {
        return new ArrayList();
    }

    public static /* synthetic */ Map b(p228qb.c cVar) {
        return new IdentityHashMap(8);
    }

    public static Map c(Collection collection, Function function, Function function2, Function function3) {
        IdentityHashMap identityHashMap = new IdentityHashMap(8);
        for (Object obj : collection) {
            ((List) ((Map) identityHashMap.computeIfAbsent((p228qb.c) function.apply(obj), new Function() { // from class: Ma.l
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return n.b((p228qb.c) obj2);
                }
            })).computeIfAbsent((Ya.f) function2.apply(obj), new Function() { // from class: Ma.m
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return n.a((Ya.f) obj2);
                }
            })).add(function3.apply(obj));
        }
        return identityHashMap;
    }

    public static String d(AbstractC0818f abstractC0818f) {
        if (!f4929c) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            abstractC0818f.c(byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            return new String(byteArray, 1, byteArray.length - 2, StandardCharsets.UTF_8);
        } catch (IOException e10) {
            throw new UncheckedIOException("Serialization error, this is likely a bug in OpenTelemetry.", e10);
        }
    }

    public static int e(q qVar, byte b10) {
        return h(qVar, b10 & 255);
    }

    public static int f(q qVar, byte[] bArr) {
        if (bArr.length == 0) {
            return 0;
        }
        return qVar.e() + AbstractC0816d.c(bArr);
    }

    public static int g(q qVar, p pVar) {
        int iB = pVar.b();
        if (iB == 0) {
            return 0;
        }
        return qVar.e() + AbstractC0816d.e(iB);
    }

    public static int h(q qVar, int i10) {
        if (i10 == 0) {
            return 0;
        }
        return qVar.e() + AbstractC0816d.f(i10);
    }

    public static int i(q qVar, long j10) {
        if (j10 == 0) {
            return 0;
        }
        return j(qVar, j10);
    }

    public static int j(q qVar, long j10) {
        return qVar.e() + AbstractC0816d.g(j10);
    }

    public static int k(q qVar, AbstractC0818f abstractC0818f) {
        int iA = abstractC0818f.a();
        return qVar.e() + AbstractC0816d.l(iA) + iA;
    }

    public static int l(q qVar, List list) {
        int iE = qVar.e();
        Iterator it = list.iterator();
        int iL = 0;
        while (it.hasNext()) {
            int iA = ((AbstractC0818f) it.next()).a();
            iL += AbstractC0816d.l(iA) + iE + iA;
        }
        return iL;
    }

    public static int m(q qVar, AbstractC0818f[] abstractC0818fArr) {
        int iE = qVar.e();
        int iL = 0;
        for (AbstractC0818f abstractC0818f : abstractC0818fArr) {
            int iA = abstractC0818f.a();
            iL += AbstractC0816d.l(iA) + iE + iA;
        }
        return iL;
    }

    public static int n(q qVar, String str) {
        if (str == null) {
            return 0;
        }
        return qVar.e() + f4928b;
    }

    public static int o(q qVar, String str) {
        if (str == null) {
            return 0;
        }
        return qVar.e() + f4927a;
    }

    public static int p(q qVar, int i10) {
        if (i10 == 0) {
            return 0;
        }
        return qVar.e() + AbstractC0816d.l(i10);
    }

    public static byte[] q(String str) {
        return (str == null || str.isEmpty()) ? f4930d : str.getBytes(StandardCharsets.UTF_8);
    }
}
