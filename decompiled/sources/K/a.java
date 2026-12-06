package K;

import android.text.SpannableStringBuilder;
import io.sentry.SentryLockReason;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final n f4157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f4158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f4159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f4160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f4161h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f4164c;

    /* JADX INFO: renamed from: K.a$a, reason: collision with other inner class name */
    public static final class C0089a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n f4167c;

        public C0089a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z10) {
            return z10 ? a.f4161h : a.f4160g;
        }

        private void c(boolean z10) {
            this.f4165a = z10;
            this.f4167c = a.f4157d;
            this.f4166b = 2;
        }

        public a a() {
            return (this.f4166b == 2 && this.f4167c == a.f4157d) ? b(this.f4165a) : new a(this.f4165a, this.f4166b, this.f4167c);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f4168f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f4169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4171c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4172d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f4173e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f4168f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f4169a = charSequence;
            this.f4170b = z10;
            this.f4171c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < 1792 ? f4168f[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char cCharAt;
            int i10 = this.f4172d;
            do {
                int i11 = this.f4172d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f4169a;
                int i12 = i11 - 1;
                this.f4172d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f4173e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f4172d = i10;
            this.f4173e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i10 = this.f4172d;
                if (i10 >= this.f4171c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f4169a;
                this.f4172d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f4173e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i10 = this.f4172d;
            while (true) {
                int i11 = this.f4172d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f4169a;
                int i12 = i11 - 1;
                this.f4172d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f4173e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f4172d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f4169a;
                        int i14 = i13 - 1;
                        this.f4172d = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.f4173e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f4172d = i10;
            this.f4173e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i10 = this.f4172d;
            while (true) {
                int i11 = this.f4172d;
                if (i11 >= this.f4171c) {
                    this.f4172d = i10;
                    this.f4173e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f4169a;
                this.f4172d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f4173e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f4172d;
                        if (i12 >= this.f4171c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f4169a;
                        this.f4172d = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.f4173e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f4169a.charAt(this.f4172d - 1);
            this.f4173e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f4169a, this.f4172d);
                this.f4172d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f4172d--;
            byte bC = c(this.f4173e);
            if (!this.f4170b) {
                return bC;
            }
            char c10 = this.f4173e;
            if (c10 == '>') {
                return h();
            }
            return c10 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f4169a.charAt(this.f4172d);
            this.f4173e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f4169a, this.f4172d);
                this.f4172d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f4172d++;
            byte bC = c(this.f4173e);
            if (!this.f4170b) {
                return bC;
            }
            char c10 = this.f4173e;
            if (c10 == '<') {
                return i();
            }
            return c10 == '&' ? g() : bC;
        }

        int d() {
            this.f4172d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f4172d < this.f4171c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case SentryLockReason.ANY /* 15 */:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f4172d > 0) {
                switch (a()) {
                    case 14:
                    case SentryLockReason.ANY /* 15 */:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }

        int e() {
            this.f4172d = this.f4171c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f4172d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case SentryLockReason.ANY /* 15 */:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        n nVar = o.f4185c;
        f4157d = nVar;
        f4158e = Character.toString((char) 8206);
        f4159f = Character.toString((char) 8207);
        f4160g = new a(false, 2, nVar);
        f4161h = new a(true, 2, nVar);
    }

    a(boolean z10, int i10, n nVar) {
        this.f4162a = z10;
        this.f4163b = i10;
        this.f4164c = nVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0089a().a();
    }

    static boolean e(Locale locale) {
        return p.a(locale) == 1;
    }

    private String f(CharSequence charSequence, n nVar) {
        boolean zA = nVar.a(charSequence, 0, charSequence.length());
        if (!this.f4162a && (zA || b(charSequence) == 1)) {
            return f4158e;
        }
        if (this.f4162a) {
            return (!zA || b(charSequence) == -1) ? f4159f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, n nVar) {
        boolean zA = nVar.a(charSequence, 0, charSequence.length());
        if (!this.f4162a && (zA || a(charSequence) == 1)) {
            return f4158e;
        }
        if (this.f4162a) {
            return (!zA || a(charSequence) == -1) ? f4159f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f4163b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f4164c, true);
    }

    public CharSequence i(CharSequence charSequence, n nVar, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = nVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z10) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zA ? o.f4184b : o.f4183a));
        }
        if (zA != this.f4162a) {
            spannableStringBuilder.append(zA ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zA ? o.f4184b : o.f4183a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f4164c, true);
    }

    public String k(String str, n nVar, boolean z10) {
        if (str == null) {
            return null;
        }
        return i(str, nVar, z10).toString();
    }
}
