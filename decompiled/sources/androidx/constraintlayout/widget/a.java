package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p307x.a f12154k;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void o(p307x.e eVar, int i10, boolean z10) {
        this.f12153j = i10;
        if (z10) {
            int i11 = this.f12152i;
            if (i11 == 5) {
                this.f12153j = 1;
            } else if (i11 == 6) {
                this.f12153j = 0;
            }
        } else {
            int i12 = this.f12152i;
            if (i12 == 5) {
                this.f12153j = 0;
            } else if (i12 == 6) {
                this.f12153j = 1;
            }
        }
        if (eVar instanceof p307x.a) {
            ((p307x.a) eVar).P0(this.f12153j);
        }
    }

    @Override // androidx.constraintlayout.widget.c
    protected void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f12154k = new p307x.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f12453a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f12565q1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12558p1) {
                    this.f12154k.O0(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == i.f12572r1) {
                    this.f12154k.Q0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f12174d = this.f12154k;
        m();
    }

    public int getMargin() {
        return this.f12154k.M0();
    }

    public int getType() {
        return this.f12152i;
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(p307x.e eVar, boolean z10) {
        o(eVar, this.f12152i, z10);
    }

    public boolean n() {
        return this.f12154k.K0();
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f12154k.O0(z10);
    }

    public void setDpMargin(int i10) {
        this.f12154k.Q0((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f12154k.Q0(i10);
    }

    public void setType(int i10) {
        this.f12152i = i10;
    }
}
