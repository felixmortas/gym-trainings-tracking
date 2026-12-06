package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.DialogInterfaceC1070c;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: renamed from: androidx.appcompat.widget.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1095z extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f11841i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1075e f11842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f11843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Q f11844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SpinnerAdapter f11845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f11847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f11848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f11849h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$a */
    class a extends Q {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ h f11850j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, h hVar) {
            super(view);
            this.f11850j = hVar;
        }

        @Override // androidx.appcompat.widget.Q
        public androidx.appcompat.view.menu.p b() {
            return this.f11850j;
        }

        @Override // androidx.appcompat.widget.Q
        public boolean c() {
            if (C1095z.this.getInternalPopup().isShowing()) {
                return true;
            }
            C1095z.this.b();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$b */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!C1095z.this.getInternalPopup().isShowing()) {
                C1095z.this.b();
            }
            ViewTreeObserver viewTreeObserver = C1095z.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                c.a(viewTreeObserver, this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$c */
    private static final class c {
        static void a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$d */
    private static final class d {
        static int a(View view) {
            return view.getTextAlignment();
        }

        static int b(View view) {
            return view.getTextDirection();
        }

        static void c(View view, int i10) {
            view.setTextAlignment(i10);
        }

        static void d(View view, int i10) {
            view.setTextDirection(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$e */
    private static final class e {
        static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (L.c.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$f */
    class f implements j, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        DialogInterfaceC1070c f11853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f11854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f11855c;

        f() {
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public int a() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void c(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public CharSequence d() {
            return this.f11855c;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void dismiss() {
            DialogInterfaceC1070c dialogInterfaceC1070c = this.f11853a;
            if (dialogInterfaceC1070c != null) {
                dialogInterfaceC1070c.dismiss();
                this.f11853a = null;
            }
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public Drawable e() {
            return null;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void f(CharSequence charSequence) {
            this.f11855c = charSequence;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void g(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void h(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void i(int i10, int i11) {
            if (this.f11854b == null) {
                return;
            }
            DialogInterfaceC1070c.a aVar = new DialogInterfaceC1070c.a(C1095z.this.getPopupContext());
            CharSequence charSequence = this.f11855c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            DialogInterfaceC1070c dialogInterfaceC1070cCreate = aVar.j(this.f11854b, C1095z.this.getSelectedItemPosition(), this).create();
            this.f11853a = dialogInterfaceC1070cCreate;
            ListView listViewI = dialogInterfaceC1070cCreate.i();
            d.d(listViewI, i10);
            d.c(listViewI, i11);
            this.f11853a.show();
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public boolean isShowing() {
            DialogInterfaceC1070c dialogInterfaceC1070c = this.f11853a;
            if (dialogInterfaceC1070c != null) {
                return dialogInterfaceC1070c.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public int j() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void k(ListAdapter listAdapter) {
            this.f11854b = listAdapter;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void n(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C1095z.this.setSelection(i10);
            if (C1095z.this.getOnItemClickListener() != null) {
                C1095z.this.performItemClick(null, i10, this.f11854b.getItemId(i10));
            }
            dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$g */
    private static class g implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SpinnerAdapter f11857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f11858b;

        public g(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f11857a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f11858b = (ListAdapter) spinnerAdapter;
            }
            if (theme == null || !(spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                return;
            }
            e.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f11858b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f11857a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f11857a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f11857a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f11857a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f11857a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f11858b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f11857a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f11857a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$h */
    class h extends T implements j {

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private CharSequence f11859I;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        ListAdapter f11860Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        private final Rect f11861R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        private int f11862S;

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$h$a */
        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C1095z f11864a;

            a(C1095z c1095z) {
                this.f11864a = c1095z;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                C1095z.this.setSelection(i10);
                if (C1095z.this.getOnItemClickListener() != null) {
                    h hVar = h.this;
                    C1095z.this.performItemClick(view, i10, hVar.f11860Q.getItemId(i10));
                }
                h.this.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$h$b */
        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                h hVar = h.this;
                if (!hVar.T(C1095z.this)) {
                    h.this.dismiss();
                } else {
                    h.this.R();
                    h.super.show();
                }
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$h$c */
        class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f11867a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f11867a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = C1095z.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f11867a);
                }
            }
        }

        public h(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f11861R = new Rect();
            B(C1095z.this);
            H(true);
            N(0);
            J(new a(C1095z.this));
        }

        void R() {
            int i10;
            Drawable drawableE = e();
            if (drawableE != null) {
                drawableE.getPadding(C1095z.this.f11849h);
                i10 = r0.b(C1095z.this) ? C1095z.this.f11849h.right : -C1095z.this.f11849h.left;
            } else {
                Rect rect = C1095z.this.f11849h;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = C1095z.this.getPaddingLeft();
            int paddingRight = C1095z.this.getPaddingRight();
            int width = C1095z.this.getWidth();
            C1095z c1095z = C1095z.this;
            int i11 = c1095z.f11848g;
            if (i11 == -2) {
                int iA = c1095z.a((SpinnerAdapter) this.f11860Q, e());
                int i12 = C1095z.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = C1095z.this.f11849h;
                int i13 = (i12 - rect2.left) - rect2.right;
                if (iA > i13) {
                    iA = i13;
                }
                D(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                D((width - paddingLeft) - paddingRight);
            } else {
                D(i11);
            }
            c(r0.b(C1095z.this) ? i10 + (((width - paddingRight) - x()) - S()) : i10 + paddingLeft + S());
        }

        public int S() {
            return this.f11862S;
        }

        boolean T(View view) {
            return AbstractC1099b0.R(view) && view.getGlobalVisibleRect(this.f11861R);
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public CharSequence d() {
            return this.f11859I;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void f(CharSequence charSequence) {
            this.f11859I = charSequence;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void h(int i10) {
            this.f11862S = i10;
        }

        @Override // androidx.appcompat.widget.C1095z.j
        public void i(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean zIsShowing = isShowing();
            R();
            G(2);
            super.show();
            ListView listViewM = m();
            listViewM.setChoiceMode(1);
            d.d(listViewM, i10);
            d.c(listViewM, i11);
            O(C1095z.this.getSelectedItemPosition());
            if (zIsShowing || (viewTreeObserver = C1095z.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            I(new c(bVar));
        }

        @Override // androidx.appcompat.widget.T, androidx.appcompat.widget.C1095z.j
        public void k(ListAdapter listAdapter) {
            super.k(listAdapter);
            this.f11860Q = listAdapter;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$i */
    static class i extends View.BaseSavedState {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f11869a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$i$a */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        i(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f11869a ? (byte) 1 : (byte) 0);
        }

        i(Parcel parcel) {
            super(parcel);
            this.f11869a = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$j */
    interface j {
        int a();

        void c(int i10);

        CharSequence d();

        void dismiss();

        Drawable e();

        void f(CharSequence charSequence);

        void g(int i10);

        void h(int i10);

        void i(int i10, int i11);

        boolean isShowing();

        int j();

        void k(ListAdapter listAdapter);

        void n(Drawable drawable);
    }

    public C1095z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28847H);
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f11849h);
        Rect rect = this.f11849h;
        return iMax2 + rect.left + rect.right;
    }

    void b() {
        this.f11847f.i(d.b(this), d.a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1075e c1075e = this.f11842a;
        if (c1075e != null) {
            c1075e.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        j jVar = this.f11847f;
        return jVar != null ? jVar.a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        j jVar = this.f11847f;
        return jVar != null ? jVar.j() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f11847f != null ? this.f11848g : super.getDropDownWidth();
    }

    final j getInternalPopup() {
        return this.f11847f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        j jVar = this.f11847f;
        return jVar != null ? jVar.e() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f11843b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        j jVar = this.f11847f;
        return jVar != null ? jVar.d() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1075e c1075e = this.f11842a;
        if (c1075e != null) {
            return c1075e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1075e c1075e = this.f11842a;
        if (c1075e != null) {
            return c1075e.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.f11847f;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        this.f11847f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f11847f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        if (!iVar.f11869a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        j jVar = this.f11847f;
        iVar.f11869a = jVar != null && jVar.isShowing();
        return iVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Q q10 = this.f11844c;
        if (q10 == null || !q10.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        j jVar = this.f11847f;
        if (jVar == null) {
            return super.performClick();
        }
        if (jVar.isShowing()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1075e c1075e = this.f11842a;
        if (c1075e != null) {
            c1075e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1075e c1075e = this.f11842a;
        if (c1075e != null) {
            c1075e.g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        j jVar = this.f11847f;
        if (jVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            jVar.h(i10);
            this.f11847f.c(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        j jVar = this.f11847f;
        if (jVar != null) {
            jVar.g(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f11847f != null) {
            this.f11848g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        j jVar = this.f11847f;
        if (jVar != null) {
            jVar.n(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(p112i.a.b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        j jVar = this.f11847f;
        if (jVar != null) {
            jVar.f(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1075e c1075e = this.f11842a;
        if (c1075e != null) {
            c1075e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1075e c1075e = this.f11842a;
        if (c1075e != null) {
            c1075e.j(mode);
        }
    }

    public C1095z(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f11846e) {
            this.f11845d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f11847f != null) {
            Context context = this.f11843b;
            if (context == null) {
                context = getContext();
            }
            this.f11847f.k(new g(spinnerAdapter, context.getTheme()));
        }
    }

    public C1095z(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.z] */
    public C1095z(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrQ;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f11849h = new Rect();
        c0.a(this, getContext());
        g0 g0VarV = g0.v(context, attributeSet, p098h.j.f29266x2, i10, 0);
        this.f11842a = new C1075e(this);
        if (theme != null) {
            this.f11843b = new androidx.appcompat.view.d(context, theme);
        } else {
            int iN = g0VarV.n(p098h.j.f29039C2, 0);
            if (iN != 0) {
                this.f11843b = new androidx.appcompat.view.d(context, iN);
            } else {
                this.f11843b = context;
            }
        }
        ?? r11 = -1;
        ?? r10 = 0;
        try {
            if (i11 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f11841i, i10, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i11 != 0) {
                            f fVar = new f();
                            this.f11847f = fVar;
                            fVar.f(g0VarV.o(p098h.j.f29029A2));
                        } else if (i11 == 1) {
                            h hVar = new h(this.f11843b, attributeSet, i10);
                            g0 g0VarV2 = g0.v(this.f11843b, attributeSet, p098h.j.f29266x2, i10, 0);
                            this.f11848g = g0VarV2.m(p098h.j.f29034B2, -2);
                            hVar.n(g0VarV2.g(p098h.j.f29276z2));
                            hVar.f(g0VarV.o(p098h.j.f29029A2));
                            g0VarV2.w();
                            this.f11847f = hVar;
                            this.f11844c = new a(this, hVar);
                        }
                        charSequenceArrQ = g0VarV.q(p098h.j.f29271y2);
                        if (charSequenceArrQ != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                            arrayAdapter.setDropDownViewResource(p098h.g.f29007t);
                            setAdapter(arrayAdapter);
                        }
                        g0VarV.w();
                        this.f11846e = true;
                        spinnerAdapter = this.f11845d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f11845d = null;
                        }
                        this.f11842a.e(attributeSet, i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th) {
                    th = th;
                    if (r10 != 0) {
                        r10.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i11 != 0) {
                f fVar2 = new f();
                this.f11847f = fVar2;
                fVar2.f(g0VarV.o(p098h.j.f29029A2));
            } else if (i11 == 1) {
                h hVar2 = new h(this.f11843b, attributeSet, i10);
                g0 g0VarV3 = g0.v(this.f11843b, attributeSet, p098h.j.f29266x2, i10, 0);
                this.f11848g = g0VarV3.m(p098h.j.f29034B2, -2);
                hVar2.n(g0VarV3.g(p098h.j.f29276z2));
                hVar2.f(g0VarV.o(p098h.j.f29029A2));
                g0VarV3.w();
                this.f11847f = hVar2;
                this.f11844c = new a(this, hVar2);
            }
            charSequenceArrQ = g0VarV.q(p098h.j.f29271y2);
            if (charSequenceArrQ != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                arrayAdapter2.setDropDownViewResource(p098h.g.f29007t);
                setAdapter(arrayAdapter2);
            }
            g0VarV.w();
            this.f11846e = true;
            spinnerAdapter = this.f11845d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f11845d = null;
            }
            this.f11842a.e(attributeSet, i10);
        } catch (Throwable th2) {
            th = th2;
            r10 = r11;
        }
    }
}
