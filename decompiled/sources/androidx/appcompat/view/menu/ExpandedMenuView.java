package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.g0;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements g.b, n, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f11021c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f11022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11023b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(g gVar) {
        this.f11022a = gVar;
    }

    @Override // androidx.appcompat.view.menu.g.b
    public boolean d(i iVar) {
        return this.f11022a.L(iVar, 0);
    }

    public int getWindowAnimations() {
        return this.f11023b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        d((i) getAdapter().getItem(i10));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        g0 g0VarV = g0.v(context, attributeSet, f11021c, i10, 0);
        if (g0VarV.s(0)) {
            setBackgroundDrawable(g0VarV.g(0));
        }
        if (g0VarV.s(1)) {
            setDivider(g0VarV.g(1));
        }
        g0VarV.w();
    }
}
