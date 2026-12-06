package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
abstract class g extends com.google.android.material.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f22318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DateFormat f22320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1733a f22321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f22322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f22323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f22324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22325h = 0;

    g(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, C1733a c1733a) {
        this.f22319b = str;
        this.f22320c = dateFormat;
        this.f22318a = textInputLayout;
        this.f22321d = c1733a;
        this.f22322e = textInputLayout.getContext().getString(p210p6.h.f34062G);
        this.f22323f = new Runnable() { // from class: com.google.android.material.datepicker.e
            @Override // java.lang.Runnable
            public final void run() {
                g.b(this.f22314a, str);
            }
        };
    }

    public static /* synthetic */ void a(g gVar, long j10) {
        gVar.getClass();
        gVar.f22318a.setError(String.format(gVar.f22322e, gVar.g(k.a(j10))));
        gVar.d();
    }

    public static /* synthetic */ void b(g gVar, String str) {
        TextInputLayout textInputLayout = gVar.f22318a;
        DateFormat dateFormat = gVar.f22320c;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(p210p6.h.f34057B) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + String.format(context.getString(p210p6.h.f34059D), gVar.g(str)) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + String.format(context.getString(p210p6.h.f34058C), gVar.g(dateFormat.format(new Date(C.k().getTimeInMillis())))));
        gVar.d();
    }

    private Runnable c(final long j10) {
        return new Runnable() { // from class: com.google.android.material.datepicker.f
            @Override // java.lang.Runnable
            public final void run() {
                g.a(this.f22316a, j10);
            }
        };
    }

    private String g(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f22319b.length() && editable.length() >= this.f22325h) {
            char cCharAt = this.f22319b.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.j, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f22325h = charSequence.length();
    }

    abstract void d();

    abstract void e(Long l10);

    public void f(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.google.android.material.internal.j, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f22318a.removeCallbacks(this.f22323f);
        this.f22318a.removeCallbacks(this.f22324g);
        this.f22318a.setError(null);
        e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f22319b.length()) {
            return;
        }
        try {
            Date date = this.f22320c.parse(charSequence.toString());
            this.f22318a.setError(null);
            long time = date.getTime();
            if (this.f22321d.y().g(time) && this.f22321d.F(time)) {
                e(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableC = c(time);
            this.f22324g = runnableC;
            f(this.f22318a, runnableC);
        } catch (ParseException unused) {
            f(this.f22318a, this.f22323f);
        }
    }
}
