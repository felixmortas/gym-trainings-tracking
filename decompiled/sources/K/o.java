package K;

import io.sentry.SentryLockReason;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f4183a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f4184b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f4185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f4186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f4187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f4188f;

    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f4189b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f4190a;

        private a(boolean z10) {
            this.f4190a = z10;
        }

        @Override // K.o.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iA = o.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f4190a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.f4190a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f4190a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f4191a = new b();

        private b() {
        }

        @Override // K.o.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iB = 2;
            while (i10 < i12 && iB == 2) {
                iB = o.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iB;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    private static abstract class d implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f4192a;

        d(c cVar) {
            this.f4192a = cVar;
        }

        private boolean c(CharSequence charSequence, int i10, int i11) {
            int iA = this.f4192a.a(charSequence, i10, i11);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return b();
            }
            return false;
        }

        @Override // K.n
        public boolean a(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f4192a == null ? b() : c(charSequence, i10, i11);
        }

        protected abstract boolean b();
    }

    private static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4193b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f4193b = z10;
        }

        @Override // K.o.d
        protected boolean b() {
            return this.f4193b;
        }
    }

    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f4194b = new f();

        f() {
            super(null);
        }

        @Override // K.o.d
        protected boolean b() {
            return p.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f4191a;
        f4185c = new e(bVar, false);
        f4186d = new e(bVar, true);
        f4187e = new e(a.f4189b, false);
        f4188f = f.f4194b;
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case SentryLockReason.ANY /* 15 */:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
