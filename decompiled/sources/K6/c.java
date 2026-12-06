package K6;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements n {

    static abstract class a extends c {
        a() {
        }

        @Override // K6.n
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.b((Character) obj);
        }
    }

    private static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f4279a;

        b(char c10) {
            this.f4279a = c10;
        }

        @Override // K6.c
        public boolean e(char c10) {
            return c10 == this.f4279a;
        }

        public String toString() {
            return "CharMatcher.is('" + c.g(this.f4279a) + "')";
        }
    }

    /* JADX INFO: renamed from: K6.c$c, reason: collision with other inner class name */
    static abstract class AbstractC0096c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4280a;

        AbstractC0096c(String str) {
            this.f4280a = (String) m.j(str);
        }

        public final String toString() {
            return this.f4280a;
        }
    }

    private static final class d extends AbstractC0096c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final c f4281b = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // K6.c
        public int c(CharSequence charSequence, int i10) {
            m.m(i10, charSequence.length());
            return -1;
        }

        @Override // K6.c
        public boolean e(char c10) {
            return false;
        }
    }

    protected c() {
    }

    public static c d(char c10) {
        return new b(c10);
    }

    public static c f() {
        return d.f4281b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public boolean b(Character ch) {
        return e(ch.charValue());
    }

    public int c(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        m.m(i10, length);
        while (i10 < length) {
            if (e(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean e(char c10);
}
