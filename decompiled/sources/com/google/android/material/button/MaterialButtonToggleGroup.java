package com.google.android.material.button;

import G6.k;
import M.A;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1137v;
import androidx.core.view.C1096a;
import com.google.android.material.internal.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import p210p6.i;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f22072k = i.f34113n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f22074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashSet f22075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator f22076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer[] f22077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f22081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Set f22082j;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    class b extends C1096a {
        b() {
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.u0(A.f.b(0, 1, MaterialButtonToggleGroup.this.j(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    private static class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final G6.c f22085e = new G6.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        G6.c f22086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        G6.c f22087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        G6.c f22088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        G6.c f22089d;

        c(G6.c cVar, G6.c cVar2, G6.c cVar3, G6.c cVar4) {
            this.f22086a = cVar;
            this.f22087b = cVar3;
            this.f22088c = cVar4;
            this.f22089d = cVar2;
        }

        public static c a(c cVar) {
            G6.c cVar2 = f22085e;
            return new c(cVar2, cVar.f22089d, cVar2, cVar.f22088c);
        }

        public static c b(c cVar, View view) {
            return n.h(view) ? c(cVar) : d(cVar);
        }

        public static c c(c cVar) {
            G6.c cVar2 = cVar.f22086a;
            G6.c cVar3 = cVar.f22089d;
            G6.c cVar4 = f22085e;
            return new c(cVar2, cVar3, cVar4, cVar4);
        }

        public static c d(c cVar) {
            G6.c cVar2 = f22085e;
            return new c(cVar2, cVar2, cVar.f22087b, cVar.f22088c);
        }

        public static c e(c cVar, View view) {
            return n.h(view) ? d(cVar) : c(cVar);
        }

        public static c f(c cVar) {
            G6.c cVar2 = cVar.f22086a;
            G6.c cVar3 = f22085e;
            return new c(cVar2, cVar3, cVar.f22087b, cVar3);
        }
    }

    public interface d {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10);
    }

    private class e implements MaterialButton.a {
        private e() {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public void a(MaterialButton materialButton, boolean z10) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ e(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p210p6.a.f33906t);
    }

    private void c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButtonI = i(i10);
            int iMin = Math.min(materialButtonI.getStrokeWidth(), i(i10 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsD = d(materialButtonI);
            if (getOrientation() == 0) {
                AbstractC1137v.c(layoutParamsD, 0);
                AbstractC1137v.d(layoutParamsD, -iMin);
                layoutParamsD.topMargin = 0;
            } else {
                layoutParamsD.bottomMargin = 0;
                layoutParamsD.topMargin = -iMin;
                AbstractC1137v.d(layoutParamsD, 0);
            }
            materialButtonI.setLayoutParams(layoutParamsD);
        }
        o(firstVisibleChildIndex);
    }

    private LinearLayout.LayoutParams d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void f(int i10, boolean z10) {
        if (i10 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i10);
            return;
        }
        HashSet hashSet = new HashSet(this.f22082j);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f22079g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.f22080h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        r(hashSet);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (l(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (l(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && l(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private void h(int i10, boolean z10) {
        Iterator it = this.f22075c.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a(this, i10, z10);
        }
    }

    private MaterialButton i(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == view) {
                return i10;
            }
            if ((getChildAt(i11) instanceof MaterialButton) && l(i11)) {
                i10++;
            }
        }
        return -1;
    }

    private c k(int i10, int i11, int i12) {
        c cVar = (c) this.f22073a.get(i10);
        if (i11 == i12) {
            return cVar;
        }
        boolean z10 = getOrientation() == 0;
        if (i10 == i11) {
            return z10 ? c.e(cVar, this) : c.f(cVar);
        }
        if (i10 == i12) {
            return z10 ? c.b(cVar, this) : c.a(cVar);
        }
        return null;
    }

    private boolean l(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    private void o(int i10) {
        if (getChildCount() == 0 || i10 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) i(i10).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            AbstractC1137v.c(layoutParams, 0);
            AbstractC1137v.d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void p(int i10, boolean z10) {
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById instanceof MaterialButton) {
            this.f22078f = true;
            ((MaterialButton) viewFindViewById).setChecked(z10);
            this.f22078f = false;
        }
    }

    private static void q(k.b bVar, c cVar) {
        if (cVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.C(cVar.f22086a).t(cVar.f22089d).H(cVar.f22087b).x(cVar.f22088c);
        }
    }

    private void r(Set set) {
        Set set2 = this.f22082j;
        this.f22082j = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id = i(i10).getId();
            p(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                h(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    private void s() {
        TreeMap treeMap = new TreeMap(this.f22076d);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(i(i10), Integer.valueOf(i10));
        }
        this.f22077e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(AbstractC1099b0.k());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f22074b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private void u() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            i(i10).setA11yClassName((this.f22079g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        f(materialButton.getId(), materialButton.isChecked());
        k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f22073a.add(new c(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        materialButton.setEnabled(isEnabled());
        AbstractC1099b0.n0(materialButton, new b());
    }

    public void b(d dVar) {
        this.f22075c.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        s();
        super.dispatchDraw(canvas);
    }

    public void e(int i10) {
        f(i10, true);
    }

    public void g() {
        r(new HashSet());
    }

    public int getCheckedButtonId() {
        if (!this.f22079g || this.f22082j.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f22082j.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id = i(i10).getId();
            if (this.f22082j.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f22077e;
        if (numArr != null && i11 < numArr.length) {
            return numArr[i11].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i11;
    }

    public boolean m() {
        return this.f22079g;
    }

    void n(MaterialButton materialButton, boolean z10) {
        if (this.f22078f) {
            return;
        }
        f(materialButton.getId(), z10);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f22081i;
        if (i10 != -1) {
            r(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        A.Y0(accessibilityNodeInfo).t0(A.e.b(1, getVisibleButtonCount(), false, m() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        t();
        c();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f22073a.remove(iIndexOfChild);
        }
        t();
        c();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            i(i10).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.f22080h = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f22079g != z10) {
            this.f22079g = z10;
            g();
        }
        u();
    }

    void t() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton materialButtonI = i(i10);
            if (materialButtonI.getVisibility() != 8) {
                k.b bVarV = materialButtonI.getShapeAppearanceModel().v();
                q(bVarV, k(i10, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonI.setShapeAppearanceModel(bVarV.m());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f22072k;
        super(J6.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f22073a = new ArrayList();
        this.f22074b = new e(this, null);
        this.f22075c = new LinkedHashSet();
        this.f22076d = new a();
        this.f22078f = false;
        this.f22082j = new HashSet();
        TypedArray typedArrayI = com.google.android.material.internal.k.i(getContext(), attributeSet, j.f34177H2, i10, i11, new int[0]);
        setSingleSelection(typedArrayI.getBoolean(j.f34209L2, false));
        this.f22081i = typedArrayI.getResourceId(j.f34193J2, -1);
        this.f22080h = typedArrayI.getBoolean(j.f34201K2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayI.getBoolean(j.f34185I2, true));
        typedArrayI.recycle();
        AbstractC1099b0.w0(this, 1);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
