package androidx.biometric;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f11898b;

    c(int i10, CharSequence charSequence) {
        this.f11897a = i10;
        this.f11898b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String strA = a(this.f11898b);
        String strA2 = a(charSequence);
        if (strA == null && strA2 == null) {
            return true;
        }
        return strA != null && strA.equals(strA2);
    }

    int b() {
        return this.f11897a;
    }

    CharSequence c() {
        return this.f11898b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f11897a == cVar.f11897a && d(cVar.f11898b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f11897a), a(this.f11898b)});
    }
}
