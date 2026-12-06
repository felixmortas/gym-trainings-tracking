package p022b7;

import Y6.b;
import Y6.c;
import Y6.d;
import Y6.e;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class f implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f16925f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f16926g = c.a(SubscriberAttributeKt.JSON_NAME_KEY).b(p022b7.a.b().c(1).a()).a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f16927h = c.a("value").b(p022b7.a.b().c(2).a()).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f16928i = new d() { // from class: b7.e
        @Override // Y6.d
        public final void a(Object obj, Object obj2) {
            f.b((Map.Entry) obj, (Y6.e) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f16929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f16931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f16932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f16933e = new i(this);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16934a;

        static {
            int[] iArr = new int[d.a.values().length];
            f16934a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16934a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16934a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map map, Map map2, d dVar) {
        this.f16929a = outputStream;
        this.f16930b = map;
        this.f16931c = map2;
        this.f16932d = dVar;
    }

    public static /* synthetic */ void b(Map.Entry entry, e eVar) {
        eVar.a(f16926g, entry.getKey());
        eVar.a(f16927h, entry.getValue());
    }

    private static ByteBuffer m(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private long n(d dVar, Object obj) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f16929a;
            this.f16929a = bVar;
            try {
                dVar.a(obj, this);
                this.f16929a = outputStream;
                long jA = bVar.a();
                bVar.close();
                return jA;
            } catch (Throwable th) {
                this.f16929a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private f o(d dVar, c cVar, Object obj, boolean z10) throws IOException {
        long jN = n(dVar, obj);
        if (z10 && jN == 0) {
            return this;
        }
        t((s(cVar) << 3) | 2);
        u(jN);
        dVar.a(obj, this);
        return this;
    }

    private f p(Y6.f fVar, c cVar, Object obj, boolean z10) {
        this.f16933e.c(cVar, z10);
        fVar.a(obj, this.f16933e);
        return this;
    }

    private static d r(c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new b("Field has no @Protobuf config");
    }

    private static int s(c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new b("Field has no @Protobuf config");
    }

    private void t(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f16929a.write((i10 & 127) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            i10 >>>= 7;
        }
        this.f16929a.write(i10 & 127);
    }

    private void u(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f16929a.write((((int) j10) & 127) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            j10 >>>= 7;
        }
        this.f16929a.write(((int) j10) & 127);
    }

    @Override // Y6.e
    public e a(c cVar, Object obj) {
        return g(cVar, obj, true);
    }

    e e(c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        t((s(cVar) << 3) | 1);
        this.f16929a.write(m(8).putDouble(d10).array());
        return this;
    }

    e f(c cVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        t((s(cVar) << 3) | 5);
        this.f16929a.write(m(4).putFloat(f10).array());
        return this;
    }

    e g(c cVar, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    t((s(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f16925f);
                    t(bytes.length);
                    this.f16929a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    g(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    o(f16928i, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return e(cVar, ((Double) obj).doubleValue(), z10);
                }
                if (obj instanceof Float) {
                    return f(cVar, ((Float) obj).floatValue(), z10);
                }
                if (obj instanceof Number) {
                    return k(cVar, ((Number) obj).longValue(), z10);
                }
                if (obj instanceof Boolean) {
                    return l(cVar, ((Boolean) obj).booleanValue(), z10);
                }
                if (!(obj instanceof byte[])) {
                    d dVar = (d) this.f16930b.get(obj.getClass());
                    if (dVar != null) {
                        return o(dVar, cVar, obj, z10);
                    }
                    Y6.f fVar = (Y6.f) this.f16931c.get(obj.getClass());
                    if (fVar != null) {
                        return p(fVar, cVar, obj, z10);
                    }
                    if (obj instanceof c) {
                        return d(cVar, ((c) obj).d());
                    }
                    return obj instanceof Enum ? d(cVar, ((Enum) obj).ordinal()) : o(this.f16932d, cVar, obj, z10);
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    t((s(cVar) << 3) | 2);
                    t(bArr.length);
                    this.f16929a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // Y6.e
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public f d(c cVar, int i10) {
        return i(cVar, i10, true);
    }

    f i(c cVar, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            d dVarR = r(cVar);
            int i11 = a.f16934a[dVarR.intEncoding().ordinal()];
            if (i11 == 1) {
                t(dVarR.tag() << 3);
                t(i10);
                return this;
            }
            if (i11 == 2) {
                t(dVarR.tag() << 3);
                t((i10 << 1) ^ (i10 >> 31));
                return this;
            }
            if (i11 == 3) {
                t((dVarR.tag() << 3) | 5);
                this.f16929a.write(m(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    @Override // Y6.e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f c(c cVar, long j10) {
        return k(cVar, j10, true);
    }

    f k(c cVar, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            d dVarR = r(cVar);
            int i10 = a.f16934a[dVarR.intEncoding().ordinal()];
            if (i10 == 1) {
                t(dVarR.tag() << 3);
                u(j10);
                return this;
            }
            if (i10 == 2) {
                t(dVarR.tag() << 3);
                u((j10 >> 63) ^ (j10 << 1));
                return this;
            }
            if (i10 == 3) {
                t((dVarR.tag() << 3) | 1);
                this.f16929a.write(m(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    f l(c cVar, boolean z10, boolean z11) {
        return i(cVar, z10 ? 1 : 0, z11);
    }

    f q(Object obj) {
        if (obj == null) {
            return this;
        }
        d dVar = (d) this.f16930b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new b("No encoder for " + obj.getClass());
    }
}
