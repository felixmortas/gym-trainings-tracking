package Oa;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: Oa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0832a {

    /* JADX INFO: renamed from: Oa.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0115a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5537a;

        static {
            int[] iArr = new int[X9.z.values().length];
            f5537a = iArr;
            try {
                iArr[X9.z.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5537a[X9.z.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5537a[X9.z.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5537a[X9.z.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5537a[X9.z.ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5537a[X9.z.KEY_VALUE_LIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5537a[X9.z.BYTES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static Ma.o a(X9.p pVar) {
        switch (C0115a.f5537a[pVar.getType().ordinal()]) {
            case 1:
                return D.f((String) pVar.getValue());
            case 2:
                return l.f(((Boolean) pVar.getValue()).booleanValue());
            case 3:
                return w.f(((Long) pVar.getValue()).longValue());
            case 4:
                return p.f(((Double) pVar.getValue()).doubleValue());
            case 5:
                return h.f((List) pVar.getValue());
            case 6:
                return y.f((List) pVar.getValue());
            case 7:
                return n.f((ByteBuffer) pVar.getValue());
            default:
                throw new IllegalArgumentException("Unsupported Value type: " + pVar.getType());
        }
    }
}
