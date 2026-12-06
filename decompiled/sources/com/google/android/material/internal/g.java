package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes2.dex */
final class g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f22575n = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f22576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f22577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22578c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22580e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22587l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22579d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f22581f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22582g = ViewDefaults.NUMBER_OF_LINES;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f22583h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f22584i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22585j = f22575n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22586k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f22588m = null;

    static class a extends Exception {
    }

    private g(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f22576a = charSequence;
        this.f22577b = textPaint;
        this.f22578c = i10;
        this.f22580e = charSequence.length();
    }

    public static g b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new g(charSequence, textPaint, i10);
    }

    public StaticLayout a() {
        if (this.f22576a == null) {
            this.f22576a = "";
        }
        int iMax = Math.max(0, this.f22578c);
        CharSequence charSequenceEllipsize = this.f22576a;
        if (this.f22582g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f22577b, iMax, this.f22588m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f22580e);
        this.f22580e = iMin;
        if (this.f22587l && this.f22582g == 1) {
            this.f22581f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f22579d, iMin, this.f22577b, iMax);
        builderObtain.setAlignment(this.f22581f);
        builderObtain.setIncludePad(this.f22586k);
        builderObtain.setTextDirection(this.f22587l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f22588m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f22582g);
        float f10 = this.f22583h;
        if (f10 != 0.0f || this.f22584i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f22584i);
        }
        if (this.f22582g > 1) {
            builderObtain.setHyphenationFrequency(this.f22585j);
        }
        return builderObtain.build();
    }

    public g c(Layout.Alignment alignment) {
        this.f22581f = alignment;
        return this;
    }

    public g d(TextUtils.TruncateAt truncateAt) {
        this.f22588m = truncateAt;
        return this;
    }

    public g e(int i10) {
        this.f22585j = i10;
        return this;
    }

    public g f(boolean z10) {
        this.f22586k = z10;
        return this;
    }

    public g g(boolean z10) {
        this.f22587l = z10;
        return this;
    }

    public g h(float f10, float f11) {
        this.f22583h = f10;
        this.f22584i = f11;
        return this;
    }

    public g i(int i10) {
        this.f22582g = i10;
        return this;
    }

    public g j(h hVar) {
        return this;
    }
}
