package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.i;
import androidx.constraintlayout.widget.j;
import p307x.e;
import p307x.g;
import p307x.l;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f12051k;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.j, androidx.constraintlayout.widget.c
    protected void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f12051k = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f12453a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f12460b1) {
                    this.f12051k.S1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12467c1) {
                    this.f12051k.Y0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12537m1) {
                    this.f12051k.d1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12544n1) {
                    this.f12051k.a1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12474d1) {
                    this.f12051k.b1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12481e1) {
                    this.f12051k.e1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12488f1) {
                    this.f12051k.c1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12495g1) {
                    this.f12051k.Z0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12363L1) {
                    this.f12051k.X1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12303B1) {
                    this.f12051k.M1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12357K1) {
                    this.f12051k.W1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12600v1) {
                    this.f12051k.G1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12315D1) {
                    this.f12051k.O1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12613x1) {
                    this.f12051k.I1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12327F1) {
                    this.f12051k.Q1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f12625z1) {
                    this.f12051k.K1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f12593u1) {
                    this.f12051k.F1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f12309C1) {
                    this.f12051k.N1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f12607w1) {
                    this.f12051k.H1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f12321E1) {
                    this.f12051k.P1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f12345I1) {
                    this.f12051k.U1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f12619y1) {
                    this.f12051k.J1(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == i.f12339H1) {
                    this.f12051k.T1(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == i.f12297A1) {
                    this.f12051k.L1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12351J1) {
                    this.f12051k.V1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f12333G1) {
                    this.f12051k.R1(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
        }
        this.f12174d = this.f12051k;
        m();
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(e eVar, boolean z10) {
        this.f12051k.K0(z10);
    }

    @Override // androidx.constraintlayout.widget.j
    public void n(l lVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (lVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            lVar.S0(mode, size, mode2, size2);
            setMeasuredDimension(lVar.N0(), lVar.M0());
        }
    }

    @Override // androidx.constraintlayout.widget.c, android.view.View
    protected void onMeasure(int i10, int i11) {
        n(this.f12051k, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f12051k.F1(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f12051k.G1(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f12051k.H1(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f12051k.I1(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f12051k.J1(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f12051k.K1(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f12051k.L1(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f12051k.M1(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f12051k.R1(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f12051k.S1(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f12051k.Y0(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f12051k.Z0(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f12051k.b1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f12051k.c1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f12051k.e1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f12051k.T1(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f12051k.U1(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f12051k.V1(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f12051k.W1(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f12051k.X1(i10);
        requestLayout();
    }
}
