package O6;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f5500a = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f5501b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: O6.b$b, reason: collision with other inner class name */
    public static abstract class EnumC0112b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0112b f5502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final EnumC0112b f5503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ EnumC0112b[] f5504c;

        /* JADX INFO: renamed from: O6.b$b$a */
        final enum a extends EnumC0112b {
            a(String str, int i10) {
                super(str, i10);
            }

            @Override // O6.b.EnumC0112b
            public boolean a() {
                return !b.c();
            }
        }

        /* JADX INFO: renamed from: O6.b$b$b, reason: collision with other inner class name */
        final enum C0113b extends EnumC0112b {
            C0113b(String str, int i10) {
                super(str, i10);
            }

            @Override // O6.b.EnumC0112b
            public boolean a() {
                return !b.c() || b.b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            f5502a = aVar;
            C0113b c0113b = new C0113b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            f5503b = c0113b;
            f5504c = new EnumC0112b[]{aVar, c0113b};
        }

        private EnumC0112b(String str, int i10) {
            super(str, i10);
        }

        public static EnumC0112b valueOf(String str) {
            return (EnumC0112b) Enum.valueOf(EnumC0112b.class, str);
        }

        public static EnumC0112b[] values() {
            return (EnumC0112b[]) f5504c.clone();
        }

        public abstract boolean a();
    }

    static Boolean a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            f5500a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    public static boolean b() {
        return a().booleanValue();
    }

    public static boolean c() {
        return O6.a.a() || f5501b.get();
    }
}
