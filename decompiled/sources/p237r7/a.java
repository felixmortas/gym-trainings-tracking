package p237r7;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import p224q7.g;
import p250s7.c;
import p263t7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements g {
    private static b b(String str, p224q7.a aVar, int i10, int i11, Charset charset, int i12, int i13) {
        if (aVar == p224q7.a.AZTEC) {
            return c(c.d(str.getBytes(charset), i12, i13), i10, i11);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(aVar)));
    }

    private static b c(p250s7.a aVar, int i10, int i11) {
        b bVarA = aVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iG = bVarA.g();
        int iF = bVarA.f();
        int iMax = Math.max(i10, iG);
        int iMax2 = Math.max(i11, iF);
        int iMin = Math.min(iMax / iG, iMax2 / iF);
        int i12 = (iMax - (iG * iMin)) / 2;
        int i13 = (iMax2 - (iF * iMin)) / 2;
        b bVar = new b(iMax, iMax2);
        int i14 = 0;
        while (i14 < iF) {
            int i15 = 0;
            int i16 = i12;
            while (i15 < iG) {
                if (bVarA.e(i15, i14)) {
                    bVar.j(i16, i13, iMin, iMin);
                }
                i15++;
                i16 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return bVar;
    }

    @Override // p224q7.g
    public b a(String str, p224q7.a aVar, int i10, int i11, Map map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i12 = 33;
        int i13 = 0;
        if (map != null) {
            p224q7.c cVar = p224q7.c.CHARACTER_SET;
            if (map.containsKey(cVar)) {
                charsetForName = Charset.forName(map.get(cVar).toString());
            }
            p224q7.c cVar2 = p224q7.c.ERROR_CORRECTION;
            i12 = map.containsKey(cVar2) ? Integer.parseInt(map.get(cVar2).toString()) : 33;
            p224q7.c cVar3 = p224q7.c.AZTEC_LAYERS;
            if (map.containsKey(cVar3)) {
                i13 = Integer.parseInt(map.get(cVar3).toString());
            }
        }
        return b(str, aVar, i10, i11, charsetForName, i12, i13);
    }
}
