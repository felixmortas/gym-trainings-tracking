package p012ab;

import io.sentry.SentryOptions;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    private static class b implements Predicate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Pattern f10397b;

        @Override // java.util.function.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(String str) {
            if (this.f10396a.equals("*")) {
                return true;
            }
            Pattern pattern = this.f10397b;
            return pattern != null ? pattern.matcher(str).matches() : this.f10396a.equalsIgnoreCase(str);
        }

        public String toString() {
            return "GlobPatternPredicate{globPattern=" + this.f10396a + "}";
        }

        private b(String str, Pattern pattern) {
            this.f10396a = str;
            this.f10397b = pattern;
        }
    }

    public static Predicate a(String str) {
        Pattern patternB;
        int i10 = 0;
        while (true) {
            if (i10 >= str.length()) {
                patternB = null;
                break;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt == '*' || cCharAt == '?') {
                patternB = b(str);
                break;
            }
            i10++;
        }
        return new b(str, patternB);
    }

    private static Pattern b(String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = -1;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '*' || cCharAt == '?') {
                if (i10 != -1) {
                    sb2.append(Pattern.quote(str.substring(i10, i11)));
                    i10 = -1;
                }
                if (cCharAt == '*') {
                    sb2.append(SentryOptions.DEFAULT_PROPAGATION_TARGETS);
                } else {
                    sb2.append(".");
                }
            } else if (i10 == -1) {
                i10 = i11;
            }
        }
        if (i10 != -1) {
            sb2.append(Pattern.quote(str.substring(i10)));
        }
        return Pattern.compile(sb2.toString());
    }
}
