package p315x7;

import java.util.Map;
import p224q7.a;
import p224q7.g;
import p263t7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f38238a = new j();

    @Override // p224q7.g
    public b a(String str, a aVar, int i10, int i11, Map map) {
        if (aVar == a.UPC_A) {
            return this.f38238a.a("0".concat(String.valueOf(str)), a.EAN_13, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(aVar)));
    }
}
