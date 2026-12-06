package Rb;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f6552b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f6553a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private static final class b implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f6554c = new a(null);
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f6555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6556b;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(String pattern, int i10) {
            kotlin.jvm.internal.q.g(pattern, "pattern");
            this.f6555a = pattern;
            this.f6556b = i10;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.f6555a, this.f6556b);
            kotlin.jvm.internal.q.f(patternCompile, "compile(...)");
            return new j(patternCompile);
        }
    }

    public j(Pattern nativePattern) {
        kotlin.jvm.internal.q.g(nativePattern, "nativePattern");
        this.f6553a = nativePattern;
    }

    public static /* synthetic */ h b(j jVar, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return jVar.a(charSequence, i10);
    }

    private final Object writeReplace() {
        String strPattern = this.f6553a.pattern();
        kotlin.jvm.internal.q.f(strPattern, "pattern(...)");
        return new b(strPattern, this.f6553a.flags());
    }

    public final h a(CharSequence input, int i10) {
        kotlin.jvm.internal.q.g(input, "input");
        Matcher matcher = this.f6553a.matcher(input);
        kotlin.jvm.internal.q.f(matcher, "matcher(...)");
        return k.e(matcher, i10, input);
    }

    public final h c(CharSequence input) {
        kotlin.jvm.internal.q.g(input, "input");
        Matcher matcher = this.f6553a.matcher(input);
        kotlin.jvm.internal.q.f(matcher, "matcher(...)");
        return k.f(matcher, input);
    }

    public final boolean d(CharSequence input) {
        kotlin.jvm.internal.q.g(input, "input");
        return this.f6553a.matcher(input).matches();
    }

    public final String e(CharSequence input, String replacement) {
        kotlin.jvm.internal.q.g(input, "input");
        kotlin.jvm.internal.q.g(replacement, "replacement");
        String strReplaceAll = this.f6553a.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.q.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String f(CharSequence input, Function1 transform) {
        kotlin.jvm.internal.q.g(input, "input");
        kotlin.jvm.internal.q.g(transform, "transform");
        int iIntValue = 0;
        h hVarB = b(this, input, 0, 2, null);
        if (hVarB == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            sb2.append(input, iIntValue, hVarB.c().b().intValue());
            sb2.append((CharSequence) transform.invoke(hVarB));
            iIntValue = hVarB.c().c().intValue() + 1;
            hVarB = hVarB.next();
            if (iIntValue >= length) {
                break;
            }
        } while (hVarB != null);
        if (iIntValue < length) {
            sb2.append(input, iIntValue, length);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    public final String g(CharSequence input, String replacement) {
        kotlin.jvm.internal.q.g(input, "input");
        kotlin.jvm.internal.q.g(replacement, "replacement");
        String strReplaceFirst = this.f6553a.matcher(input).replaceFirst(replacement);
        kotlin.jvm.internal.q.f(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    public final List h(CharSequence input, int i10) {
        kotlin.jvm.internal.q.g(input, "input");
        w.u0(i10);
        Matcher matcher = this.f6553a.matcher(input);
        if (i10 == 1 || !matcher.find()) {
            return AbstractC2399p.e(input.toString());
        }
        ArrayList arrayList = new ArrayList(i10 > 0 ? Ob.k.g(i10, 10) : 10);
        int i11 = i10 - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i11 >= 0 && arrayList.size() == i11) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.f6553a.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(String pattern) {
        kotlin.jvm.internal.q.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.q.f(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
