package androidx.media3.ui;

import C1.C0709e;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.google.common.collect.AbstractC1768x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p152l0.C2212t;
import p152l0.L;
import p152l0.M;
import p152l0.O;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f15253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckedTextView f15254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckedTextView f15255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f15256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f15257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f15258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f15260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C1.E f15261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckedTextView[][] f15262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Comparator f15264m;

    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.c(view);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O.a f15266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15267b;

        public c(O.a aVar, int i10) {
            this.f15266a = aVar;
            this.f15267b = i10;
        }

        public C2212t a() {
            return this.f15266a.b(this.f15267b);
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static Map b(Map map, List list, boolean z10) {
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            M m10 = (M) map.get(((O.a) list.get(i10)).a());
            if (m10 != null && (z10 || map2.isEmpty())) {
                map2.put(m10.f31129a, m10);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(View view) {
        if (view == this.f15254c) {
            e();
        } else if (view == this.f15255d) {
            d();
        } else {
            f(view);
        }
        i();
    }

    private void d() {
        this.f15263l = false;
        this.f15258g.clear();
    }

    private void e() {
        this.f15263l = true;
        this.f15258g.clear();
    }

    private void f(View view) {
        this.f15263l = false;
        c cVar = (c) AbstractC2240a.e(view.getTag());
        L lA = cVar.f15266a.a();
        int i10 = cVar.f15267b;
        M m10 = (M) this.f15258g.get(lA);
        if (m10 == null) {
            if (!this.f15260i && this.f15258g.size() > 0) {
                this.f15258g.clear();
            }
            this.f15258g.put(lA, new M(lA, AbstractC1768x.x(Integer.valueOf(i10))));
            return;
        }
        ArrayList arrayList = new ArrayList(m10.f31130b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zG = g(cVar.f15266a);
        boolean z10 = zG || h();
        if (zIsChecked && z10) {
            arrayList.remove(Integer.valueOf(i10));
            if (arrayList.isEmpty()) {
                this.f15258g.remove(lA);
                return;
            } else {
                this.f15258g.put(lA, new M(lA, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zG) {
            this.f15258g.put(lA, new M(lA, AbstractC1768x.x(Integer.valueOf(i10))));
        } else {
            arrayList.add(Integer.valueOf(i10));
            this.f15258g.put(lA, new M(lA, arrayList));
        }
    }

    private boolean g(O.a aVar) {
        return this.f15259h && aVar.e();
    }

    private boolean h() {
        return this.f15260i && this.f15257f.size() > 1;
    }

    private void i() {
        this.f15254c.setChecked(this.f15263l);
        this.f15255d.setChecked(!this.f15263l && this.f15258g.size() == 0);
        for (int i10 = 0; i10 < this.f15262k.length; i10++) {
            M m10 = (M) this.f15258g.get(((O.a) this.f15257f.get(i10)).a());
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f15262k[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (m10 != null) {
                        this.f15262k[i10][i11].setChecked(m10.f31130b.contains(Integer.valueOf(((c) AbstractC2240a.e(checkedTextViewArr[i11].getTag())).f15267b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    private void j() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f15257f.isEmpty()) {
            this.f15254c.setEnabled(false);
            this.f15255d.setEnabled(false);
            return;
        }
        this.f15254c.setEnabled(true);
        this.f15255d.setEnabled(true);
        this.f15262k = new CheckedTextView[this.f15257f.size()][];
        boolean zH = h();
        for (int i10 = 0; i10 < this.f15257f.size(); i10++) {
            O.a aVar = (O.a) this.f15257f.get(i10);
            boolean zG = g(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f15262k;
            int i11 = aVar.f31237a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            c[] cVarArr = new c[i11];
            for (int i12 = 0; i12 < aVar.f31237a; i12++) {
                cVarArr[i12] = new c(aVar, i12);
            }
            Comparator comparator = this.f15264m;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.f15253b.inflate(C1.z.f1285a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f15253b.inflate((zG || zH) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f15252a);
                checkedTextView.setText(this.f15261j.a(cVarArr[i13].a()));
                checkedTextView.setTag(cVarArr[i13]);
                if (aVar.i(i13)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f15256e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f15262k[i10][i13] = checkedTextView;
                addView(checkedTextView);
            }
        }
        i();
    }

    public boolean getIsDisabled() {
        return this.f15263l;
    }

    public Map<L, M> getOverrides() {
        return this.f15258g;
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f15259h != z10) {
            this.f15259h = z10;
            j();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f15260i != z10) {
            this.f15260i = z10;
            if (!z10 && this.f15258g.size() > 1) {
                Map mapB = b(this.f15258g, this.f15257f, false);
                this.f15258g.clear();
                this.f15258g.putAll(mapB);
            }
            j();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f15254c.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(C1.E e10) {
        this.f15261j = (C1.E) AbstractC2240a.e(e10);
        j();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f15252a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f15253b = layoutInflaterFrom;
        b bVar = new b();
        this.f15256e = bVar;
        this.f15261j = new C0709e(getResources());
        this.f15257f = new ArrayList();
        this.f15258g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f15254c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(C1.B.f1118x);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(C1.z.f1285a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f15255d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(C1.B.f1117w);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
