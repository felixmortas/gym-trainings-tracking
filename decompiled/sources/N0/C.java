package N0;

import J0.l0;
import android.os.SystemClock;
import com.google.common.collect.AbstractC1768x;
import java.util.Arrays;
import java.util.List;
import p152l0.L;
import p152l0.O;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    public static O a(z.a aVar, A[] aArr) {
        List[] listArr = new List[aArr.length];
        for (int i10 = 0; i10 < aArr.length; i10++) {
            A a10 = aArr[i10];
            listArr[i10] = a10 != null ? AbstractC1768x.x(a10) : AbstractC1768x.w();
        }
        return b(aVar, listArr);
    }

    public static O b(z.a aVar, List[] listArr) {
        boolean z10;
        AbstractC1768x.a aVar2 = new AbstractC1768x.a();
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            l0 l0VarF = aVar.f(i10);
            List list = listArr[i10];
            for (int i11 = 0; i11 < l0VarF.f4046a; i11++) {
                L lB = l0VarF.b(i11);
                boolean z11 = aVar.a(i10, i11, false) != 0;
                int i12 = lB.f31122a;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                for (int i13 = 0; i13 < lB.f31122a; i13++) {
                    iArr[i13] = aVar.g(i10, i11, i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 >= list.size()) {
                            z10 = false;
                            break;
                        }
                        A a10 = (A) list.get(i14);
                        if (a10.m().equals(lB) && a10.l(i13) != -1) {
                            z10 = true;
                            break;
                        }
                        i14++;
                    }
                    zArr[i13] = z10;
                }
                aVar2.a(new O.a(lB, z11, iArr, zArr));
            }
        }
        l0 l0VarH = aVar.h();
        for (int i15 = 0; i15 < l0VarH.f4046a; i15++) {
            L lB2 = l0VarH.b(i15);
            int[] iArr2 = new int[lB2.f31122a];
            Arrays.fill(iArr2, 0);
            aVar2.a(new O.a(lB2, false, iArr2, new boolean[lB2.f31122a]));
        }
        return new O(aVar2.k());
    }

    public static O0.k.a c(x xVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = xVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (xVar.b(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        return new O0.k.a(1, 0, length, i10);
    }
}
