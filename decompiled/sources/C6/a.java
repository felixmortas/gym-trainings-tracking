package C6;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C1090u;
import androidx.core.widget.c;
import com.google.android.material.internal.k;
import p210p6.i;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
public class a extends C1090u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f1331g = i.f34111l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[][] f1332h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f1333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1334f;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33875N);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f1333e == null) {
            int iD = p301w6.a.d(this, p210p6.a.f33892f);
            int iD2 = p301w6.a.d(this, p210p6.a.f33895i);
            int iD3 = p301w6.a.d(this, p210p6.a.f33898l);
            int[][] iArr = f1332h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = p301w6.a.j(iD3, iD, 1.0f);
            iArr2[1] = p301w6.a.j(iD3, iD2, 0.54f);
            iArr2[2] = p301w6.a.j(iD3, iD2, 0.38f);
            iArr2[3] = p301w6.a.j(iD3, iD2, 0.38f);
            this.f1333e = new ColorStateList(iArr, iArr2);
        }
        return this.f1333e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1334f && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f1334f = z10;
        if (z10) {
            c.d(this, getMaterialThemeColorsTintList());
        } else {
            c.d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f1331g;
        super(J6.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayI = k.i(context2, attributeSet, j.f34507v3, i10, i11, new int[0]);
        if (typedArrayI.hasValue(j.f34515w3)) {
            c.d(this, D6.c.a(context2, typedArrayI, j.f34515w3));
        }
        this.f1334f = typedArrayI.getBoolean(j.f34523x3, false);
        typedArrayI.recycle();
    }
}
