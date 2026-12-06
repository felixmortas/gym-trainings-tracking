package X;

import androidx.datastore.preferences.protobuf.AbstractC1165t;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.D;
import androidx.datastore.preferences.protobuf.K;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.l0;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC1165t implements K {
    private static final f DEFAULT_INSTANCE;
    private static volatile S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private D preferences_ = D.e();

    public static final class a extends AbstractC1165t.a implements K {
        /* synthetic */ a(e eVar) {
            this();
        }

        public a r(String str, h hVar) {
            str.getClass();
            hVar.getClass();
            m();
            ((f) this.f13476b).P().put(str, hVar);
            return this;
        }

        private a() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C f9265a = C.d(l0.b.f13366k, "", l0.b.f13368m, h.Z());
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        AbstractC1165t.K(f.class, fVar);
    }

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map P() {
        return R();
    }

    private D R() {
        if (!this.preferences_.j()) {
            this.preferences_ = this.preferences_.m();
        }
        return this.preferences_;
    }

    private D S() {
        return this.preferences_;
    }

    public static a T() {
        return (a) DEFAULT_INSTANCE.o();
    }

    public static f U(InputStream inputStream) {
        return (f) AbstractC1165t.I(DEFAULT_INSTANCE, inputStream);
    }

    public Map Q() {
        return Collections.unmodifiableMap(S());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1165t
    protected final Object r(AbstractC1165t.d dVar, Object obj, Object obj2) {
        S bVar;
        e eVar = null;
        switch (e.f9264a[dVar.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new a(eVar);
            case 3:
                return AbstractC1165t.G(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f9265a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                S s10 = PARSER;
                if (s10 != null) {
                    return s10;
                }
                synchronized (f.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC1165t.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
