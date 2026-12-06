package K;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements Spannable {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f4174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f4175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f4177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f4178e;

        /* JADX INFO: renamed from: K.m$a$a, reason: collision with other inner class name */
        public static class C0090a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f4179a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f4181c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f4182d = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f4180b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0090a(TextPaint textPaint) {
                this.f4179a = textPaint;
            }

            public a a() {
                return new a(this.f4179a, this.f4180b, this.f4181c, this.f4182d);
            }

            public C0090a b(int i10) {
                this.f4181c = i10;
                return this;
            }

            public C0090a c(int i10) {
                this.f4182d = i10;
                return this;
            }

            public C0090a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f4180b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f4178e = l.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f4178e = null;
            }
            this.f4174a = textPaint;
            this.f4175b = textDirectionHeuristic;
            this.f4176c = i10;
            this.f4177d = i11;
        }

        public boolean a(a aVar) {
            if (this.f4176c != aVar.b() || this.f4177d != aVar.c() || this.f4174a.getTextSize() != aVar.e().getTextSize() || this.f4174a.getTextScaleX() != aVar.e().getTextScaleX() || this.f4174a.getTextSkewX() != aVar.e().getTextSkewX() || this.f4174a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f4174a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f4174a.getFlags() != aVar.e().getFlags() || !this.f4174a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f4174a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f4174a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f4176c;
        }

        public int c() {
            return this.f4177d;
        }

        public TextDirectionHeuristic d() {
            return this.f4175b;
        }

        public TextPaint e() {
            return this.f4174a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f4175b == aVar.d();
        }

        public int hashCode() {
            return L.c.b(Float.valueOf(this.f4174a.getTextSize()), Float.valueOf(this.f4174a.getTextScaleX()), Float.valueOf(this.f4174a.getTextSkewX()), Float.valueOf(this.f4174a.getLetterSpacing()), Integer.valueOf(this.f4174a.getFlags()), this.f4174a.getTextLocales(), this.f4174a.getTypeface(), Boolean.valueOf(this.f4174a.isElegantTextHeight()), this.f4175b, Integer.valueOf(this.f4176c), Integer.valueOf(this.f4177d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f4174a.getTextSize());
            sb2.append(", textScaleX=" + this.f4174a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f4174a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f4174a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f4174a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f4174a.getTextLocales());
            sb2.append(", typeface=" + this.f4174a.getTypeface());
            if (i10 >= 26) {
                sb2.append(", variationSettings=" + this.f4174a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f4175b);
            sb2.append(", breakStrategy=" + this.f4176c);
            sb2.append(", hyphenationFrequency=" + this.f4177d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f4174a = params.getTextPaint();
            this.f4175b = params.getTextDirection();
            this.f4176c = params.getBreakStrategy();
            this.f4177d = params.getHyphenationFrequency();
            this.f4178e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
