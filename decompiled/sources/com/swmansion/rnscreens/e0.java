package com.swmansion.rnscreens;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SearchView f26919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f26920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f26921c;

    public e0(SearchView searchView) {
        kotlin.jvm.internal.q.g(searchView, "searchView");
        this.f26919a = searchView;
    }

    private final ImageView a() {
        return (ImageView) this.f26919a.findViewById(p098h.f.f28987z);
    }

    private final EditText b() {
        View viewFindViewById = this.f26919a.findViewById(p098h.f.f28949E);
        if (viewFindViewById instanceof EditText) {
            return (EditText) viewFindViewById;
        }
        return null;
    }

    private final ImageView c() {
        return (ImageView) this.f26919a.findViewById(p098h.f.f28986y);
    }

    private final View d() {
        return this.f26919a.findViewById(p098h.f.f28948D);
    }

    public final void e(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            c().setColorFilter(iIntValue);
            a().setColorFilter(iIntValue);
        }
    }

    public final void f(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            EditText editTextB = b();
            if (editTextB != null) {
                editTextB.setHintTextColor(iIntValue);
            }
        }
    }

    public final void g(String placeholder, boolean z10) {
        kotlin.jvm.internal.q.g(placeholder, "placeholder");
        if (z10) {
            this.f26919a.setQueryHint(placeholder);
            return;
        }
        EditText editTextB = b();
        if (editTextB != null) {
            editTextB.setHint(placeholder);
        }
    }

    public final void h(Integer num) {
        EditText editTextB;
        ColorStateList textColors;
        Integer num2 = this.f26920b;
        if (num == null) {
            if (num2 == null || (editTextB = b()) == null) {
                return;
            }
            editTextB.setTextColor(num2.intValue());
            return;
        }
        if (num2 == null) {
            EditText editTextB2 = b();
            this.f26920b = (editTextB2 == null || (textColors = editTextB2.getTextColors()) == null) ? null : Integer.valueOf(textColors.getDefaultColor());
        }
        EditText editTextB3 = b();
        if (editTextB3 != null) {
            editTextB3.setTextColor(num.intValue());
        }
    }

    public final void i(Integer num) {
        Drawable drawable = this.f26921c;
        if (num != null) {
            if (drawable == null) {
                this.f26921c = d().getBackground();
            }
            d().setBackgroundColor(num.intValue());
        } else if (drawable != null) {
            d().setBackground(drawable);
        }
    }
}
