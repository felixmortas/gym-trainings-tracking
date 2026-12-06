package Oa;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: Oa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0833b implements Ma.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0833b f5538a = new C0833b();

    /* JADX INFO: renamed from: Oa.b$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5539a;

        static {
            int[] iArr = new int[X9.z.values().length];
            f5539a = iArr;
            try {
                iArr[X9.z.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5539a[X9.z.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5539a[X9.z.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5539a[X9.z.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5539a[X9.z.ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5539a[X9.z.KEY_VALUE_LIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5539a[X9.z.BYTES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private C0833b() {
    }

    @Override // Ma.y
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(X9.p pVar, Ma.k kVar) {
        switch (a.f5539a[pVar.getType().ordinal()]) {
            case 1:
                return E.f5536a.b((String) pVar.getValue(), kVar);
            case 2:
                return m.f5550a.b((Boolean) pVar.getValue(), kVar);
            case 3:
                return x.f5579a.b((Long) pVar.getValue(), kVar);
            case 4:
                return q.f5554a.b((Double) pVar.getValue(), kVar);
            case 5:
                return Ma.C.l(Ua.a.f8517e, (List) pVar.getValue(), i.f5542a, kVar);
            case 6:
                return Ma.C.l(Ua.a.f8518f, (List) pVar.getValue(), z.f5582a, kVar);
            case 7:
                return o.f5552a.b((ByteBuffer) pVar.getValue(), kVar);
            default:
                throw new IllegalArgumentException("Unsupported value type.");
        }
    }

    @Override // Ma.y
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(Ma.w wVar, X9.p pVar, Ma.k kVar) {
        switch (a.f5539a[pVar.getType().ordinal()]) {
            case 1:
                E.f5536a.a(wVar, (String) pVar.getValue(), kVar);
                return;
            case 2:
                m.f5550a.a(wVar, (Boolean) pVar.getValue(), kVar);
                return;
            case 3:
                x.f5579a.a(wVar, (Long) pVar.getValue(), kVar);
                return;
            case 4:
                q.f5554a.a(wVar, (Double) pVar.getValue(), kVar);
                return;
            case 5:
                wVar.v(Ua.a.f8517e, (List) pVar.getValue(), i.f5542a, kVar);
                return;
            case 6:
                wVar.v(Ua.a.f8518f, (List) pVar.getValue(), z.f5582a, kVar);
                return;
            case 7:
                o.f5552a.a(wVar, (ByteBuffer) pVar.getValue(), kVar);
                return;
            default:
                throw new IllegalArgumentException("Unsupported value type.");
        }
    }
}
