package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC1099b0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class g extends ConstraintLayout {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f22994x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22995y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private G6.g f22996z;

    public g(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(p210p6.g.f34041f, this);
        AbstractC1099b0.r0(this, u());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p210p6.j.f34436m4, i10, 0);
        this.f22995y = typedArrayObtainStyledAttributes.getDimensionPixelSize(p210p6.j.f34444n4, 0);
        this.f22994x = new Runnable() { // from class: com.google.android.material.timepicker.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f22993a.z();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    private void A() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f22994x);
            handler.post(this.f22994x);
        }
    }

    private void t(List list, androidx.constraintlayout.widget.e eVar, int i10) {
        Iterator it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            eVar.g(((View) it.next()).getId(), p210p6.e.f34010c, i10, size);
            size += 360.0f / list.size();
        }
    }

    private Drawable u() {
        G6.g gVar = new G6.g();
        this.f22996z = gVar;
        gVar.T(new G6.i(0.5f));
        this.f22996z.V(ColorStateList.valueOf(-1));
        return this.f22996z;
    }

    private static boolean y(View view) {
        return "skip".equals(view.getTag());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(AbstractC1099b0.k());
        }
        A();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        z();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        A();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f22996z.V(ColorStateList.valueOf(i10));
    }

    int v(int i10) {
        return i10 == 2 ? Math.round(this.f22995y * 0.66f) : this.f22995y;
    }

    public int w() {
        return this.f22995y;
    }

    public void x(int i10) {
        this.f22995y = i10;
        z();
    }

    protected void z() {
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        eVar.f(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != p210p6.e.f34010c && !y(childAt)) {
                int i11 = (Integer) childAt.getTag(p210p6.e.f34019l);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            t((List) entry.getValue(), eVar, v(((Integer) entry.getKey()).intValue()));
        }
        eVar.c(this);
    }
}
