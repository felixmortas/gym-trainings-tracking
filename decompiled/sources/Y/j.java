package Y;

import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import androidx.datastore.preferences.protobuf.AbstractC1152f;
import androidx.datastore.preferences.protobuf.AbstractC1165t;
import com.facebook.react.uimanager.Spacing;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.o;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class j implements V.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f9628a = new j();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9629a;

        static {
            int[] iArr = new int[X.h.b.values().length];
            try {
                iArr[X.h.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[X.h.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[X.h.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[X.h.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[X.h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[X.h.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[X.h.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[X.h.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[X.h.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f9629a = iArr;
        }
    }

    private j() {
    }

    private final void d(String str, X.h hVar, c cVar) throws T.c {
        X.h.b bVarG0 = hVar.g0();
        switch (bVarG0 == null ? -1 : a.f9629a[bVarG0.ordinal()]) {
            case -1:
                throw new T.c("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new o();
            case 1:
                cVar.i(h.a(str), Boolean.valueOf(hVar.X()));
                return;
            case 2:
                cVar.i(h.d(str), Float.valueOf(hVar.b0()));
                return;
            case 3:
                cVar.i(h.c(str), Double.valueOf(hVar.a0()));
                return;
            case 4:
                cVar.i(h.e(str), Integer.valueOf(hVar.c0()));
                return;
            case 5:
                cVar.i(h.f(str), Long.valueOf(hVar.d0()));
                return;
            case 6:
                f.a aVarG = h.g(str);
                String strE0 = hVar.e0();
                q.f(strE0, "value.string");
                cVar.i(aVarG, strE0);
                return;
            case 7:
                f.a aVarH = h.h(str);
                List listS = hVar.f0().S();
                q.f(listS, "value.stringSet.stringsList");
                cVar.i(aVarH, AbstractC2399p.J0(listS));
                return;
            case 8:
                f.a aVarB = h.b(str);
                byte[] bArrT = hVar.Y().t();
                q.f(bArrT, "value.bytes.toByteArray()");
                cVar.i(aVarB, bArrT);
                return;
            case Spacing.BLOCK /* 9 */:
                throw new T.c("Value not set.", null, 2, null);
        }
    }

    private final X.h f(Object obj) {
        if (obj instanceof Boolean) {
            AbstractC1165t abstractC1165tJ = X.h.h0().r(((Boolean) obj).booleanValue()).j();
            q.f(abstractC1165tJ, "newBuilder().setBoolean(value).build()");
            return (X.h) abstractC1165tJ;
        }
        if (obj instanceof Float) {
            AbstractC1165t abstractC1165tJ2 = X.h.h0().u(((Number) obj).floatValue()).j();
            q.f(abstractC1165tJ2, "newBuilder().setFloat(value).build()");
            return (X.h) abstractC1165tJ2;
        }
        if (obj instanceof Double) {
            AbstractC1165t abstractC1165tJ3 = X.h.h0().t(((Number) obj).doubleValue()).j();
            q.f(abstractC1165tJ3, "newBuilder().setDouble(value).build()");
            return (X.h) abstractC1165tJ3;
        }
        if (obj instanceof Integer) {
            AbstractC1165t abstractC1165tJ4 = X.h.h0().v(((Number) obj).intValue()).j();
            q.f(abstractC1165tJ4, "newBuilder().setInteger(value).build()");
            return (X.h) abstractC1165tJ4;
        }
        if (obj instanceof Long) {
            AbstractC1165t abstractC1165tJ5 = X.h.h0().w(((Number) obj).longValue()).j();
            q.f(abstractC1165tJ5, "newBuilder().setLong(value).build()");
            return (X.h) abstractC1165tJ5;
        }
        if (obj instanceof String) {
            AbstractC1165t abstractC1165tJ6 = X.h.h0().x((String) obj).j();
            q.f(abstractC1165tJ6, "newBuilder().setString(value).build()");
            return (X.h) abstractC1165tJ6;
        }
        if (obj instanceof Set) {
            X.h.a aVarH0 = X.h.h0();
            X.g.a aVarT = X.g.T();
            q.e(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            AbstractC1165t abstractC1165tJ7 = aVarH0.y(aVarT.r((Set) obj)).j();
            q.f(abstractC1165tJ7, "newBuilder().setStringSe…                ).build()");
            return (X.h) abstractC1165tJ7;
        }
        if (obj instanceof byte[]) {
            AbstractC1165t abstractC1165tJ8 = X.h.h0().s(AbstractC1152f.g((byte[]) obj)).j();
            q.f(abstractC1165tJ8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (X.h) abstractC1165tJ8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // V.c
    public Object b(InterfaceC0716g interfaceC0716g, Ab.d dVar) throws T.c {
        X.f fVarA = X.d.f9263a.a(interfaceC0716g.m1());
        c cVarB = g.b(new f.b[0]);
        Map mapQ = fVarA.Q();
        q.f(mapQ, "preferencesProto.preferencesMap");
        for (Map.Entry entry : mapQ.entrySet()) {
            String name = (String) entry.getKey();
            X.h value = (X.h) entry.getValue();
            j jVar = f9628a;
            q.f(name, "name");
            q.f(value, "value");
            jVar.d(name, value, cVarB);
        }
        return cVarB.d();
    }

    @Override // V.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f a() {
        return g.a();
    }

    @Override // V.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object c(f fVar, InterfaceC0715f interfaceC0715f, Ab.d dVar) {
        Map mapA = fVar.a();
        X.f.a aVarT = X.f.T();
        for (Map.Entry entry : mapA.entrySet()) {
            aVarT.r(((f.a) entry.getKey()).a(), f(entry.getValue()));
        }
        ((X.f) aVarT.j()).h(interfaceC0715f.k1());
        return H.f36859a;
    }
}
