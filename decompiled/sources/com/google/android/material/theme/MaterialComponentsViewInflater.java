package com.google.android.material.theme;

import C6.a;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.app.s;
import androidx.appcompat.widget.C;
import androidx.appcompat.widget.C1074d;
import androidx.appcompat.widget.C1076f;
import androidx.appcompat.widget.C1077g;
import androidx.appcompat.widget.C1090u;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.w;
import p275u6.b;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialComponentsViewInflater extends s {
    @Override // androidx.appcompat.app.s
    protected C1074d c(Context context, AttributeSet attributeSet) {
        return new w(context, attributeSet);
    }

    @Override // androidx.appcompat.app.s
    protected C1076f d(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // androidx.appcompat.app.s
    protected C1077g e(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.appcompat.app.s
    protected C1090u k(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // androidx.appcompat.app.s
    protected C o(Context context, AttributeSet attributeSet) {
        return new I6.a(context, attributeSet);
    }
}
