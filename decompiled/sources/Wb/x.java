package Wb;

import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Yb.F f9248a = new Yb.F("NO_VALUE");

    public static final q a(int i10, int i11, Vb.a aVar) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i10).toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i11).toString());
        }
        if (i10 > 0 || i11 > 0 || aVar == Vb.a.SUSPEND) {
            int i12 = i11 + i10;
            if (i12 < 0) {
                i12 = ViewDefaults.NUMBER_OF_LINES;
            }
            return new w(i10, i12, aVar);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
    }

    public static final InterfaceC1024d d(v vVar, Ab.g gVar, int i10, Vb.a aVar) {
        return ((i10 == 0 || i10 == -3) && aVar == Vb.a.SUSPEND) ? vVar : new Xb.h(vVar, gVar, i10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(Object[] objArr, long j10) {
        return objArr[((int) j10) & (objArr.length - 1)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }
}
