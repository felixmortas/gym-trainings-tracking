package androidx.media3.ui;

import C1.C0705a;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.media3.ui.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1239a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f15268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f15269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f15271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C0705a f15272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f15273f;

    public C1239a(Context context) {
        this(context, null);
    }

    private static p178n0.a b(p178n0.a aVar) {
        n0.a.b bVarP = aVar.a().k(-3.4028235E38f).l(androidx.customview.widget.a.INVALID_ID).p(null);
        if (aVar.f32346f == 0) {
            bVarP.h(1.0f - aVar.f32345e, 0);
        } else {
            bVarP.h((-aVar.f32345e) - 1.0f, 1);
        }
        int i10 = aVar.f32347g;
        if (i10 == 0) {
            bVarP.i(2);
        } else if (i10 == 2) {
            bVarP.i(0);
        }
        return bVarP.a();
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List list, C0705a c0705a, float f10, int i10, float f11) {
        this.f15269b = list;
        this.f15272e = c0705a;
        this.f15271d = f10;
        this.f15270c = i10;
        this.f15273f = f11;
        while (this.f15268a.size() < list.size()) {
            this.f15268a.add(new C(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f15269b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float f10 = F.f(this.f15270c, this.f15271d, height, i10);
        if (f10 <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            p178n0.a aVarB = (p178n0.a) list.get(i11);
            if (aVarB.f32356p != Integer.MIN_VALUE) {
                aVarB = b(aVarB);
            }
            ((C) this.f15268a.get(i11)).b(aVarB, this.f15272e, f10, F.f(aVarB.f32354n, aVarB.f32355o, height, i10), this.f15273f, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public C1239a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15268a = new ArrayList();
        this.f15269b = Collections.EMPTY_LIST;
        this.f15270c = 0;
        this.f15271d = 0.0533f;
        this.f15272e = C0705a.f1192g;
        this.f15273f = 0.08f;
    }
}
