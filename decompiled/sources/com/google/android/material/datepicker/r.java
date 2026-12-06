package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.I;
import androidx.core.view.L0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import androidx.fragment.app.Q;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class r<S> extends DialogInterfaceOnCancelListenerC1186o {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final Object f22373D = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    static final Object f22374E = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static final Object f22375F = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f22376A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private CharSequence f22377B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private CharSequence f22378C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f22379a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f22380b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashSet f22381c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f22382d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f22384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private y f22385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C1733a f22386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p f22387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22388j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f22389k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22391m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22392n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f22393o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22394p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f22395q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22396r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f22397s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22398t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CharSequence f22399u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f22400v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f22401w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CheckableImageButton f22402x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private G6.g f22403y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Button f22404z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = r.this.f22379a.iterator();
            while (it.hasNext()) {
                ((s) it.next()).onPositiveButtonClick(r.this.L());
            }
            r.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = r.this.f22380b.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            r.this.dismiss();
        }
    }

    class c implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f22408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f22409c;

        c(int i10, View view, int i11) {
            this.f22407a = i10;
            this.f22408b = view;
            this.f22409c = i11;
        }

        @Override // androidx.core.view.I
        public L0 b(View view, L0 l10) {
            int i10 = l10.f(L0.n.g()).f901b;
            if (this.f22407a >= 0) {
                this.f22408b.getLayoutParams().height = this.f22407a + i10;
                View view2 = this.f22408b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f22408b;
            view3.setPadding(view3.getPaddingLeft(), this.f22409c + i10, this.f22408b.getPaddingRight(), this.f22408b.getPaddingBottom());
            return l10;
        }
    }

    class d extends x {
        d() {
        }

        @Override // com.google.android.material.datepicker.x
        public void a() {
            r.this.f22404z.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.x
        public void b(Object obj) {
            r rVar = r.this;
            rVar.U(rVar.J());
            r.this.f22404z.setEnabled(r.this.G().q());
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j f22412a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        C1733a f22414c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f22413b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f22415d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f22416e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f22417f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        CharSequence f22418g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f22419h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        CharSequence f22420i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f22421j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f22422k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f22423l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        CharSequence f22424m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f22425n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f22426o = 0;

        private e(j jVar) {
            this.f22412a = jVar;
        }

        private u b() {
            if (!this.f22412a.r().isEmpty()) {
                u uVarY = u.y(((Long) this.f22412a.r().iterator().next()).longValue());
                if (d(uVarY, this.f22414c)) {
                    return uVarY;
                }
            }
            u uVarZ = u.z();
            return d(uVarZ, this.f22414c) ? uVarZ : this.f22414c.D();
        }

        public static e c() {
            return new e(new z());
        }

        private static boolean d(u uVar, C1733a c1733a) {
            return uVar.compareTo(c1733a.D()) >= 0 && uVar.compareTo(c1733a.z()) <= 0;
        }

        public r a() {
            if (this.f22414c == null) {
                this.f22414c = new C1733a.b().a();
            }
            if (this.f22415d == 0) {
                this.f22415d = this.f22412a.b();
            }
            Object obj = this.f22425n;
            if (obj != null) {
                this.f22412a.l(obj);
            }
            if (this.f22414c.C() == null) {
                this.f22414c.G(b());
            }
            return r.R(this);
        }

        public e e(C1733a c1733a) {
            this.f22414c = c1733a;
            return this;
        }

        public e f(int i10) {
            this.f22426o = i10;
            return this;
        }

        public e g(CharSequence charSequence) {
            this.f22422k = charSequence;
            this.f22421j = 0;
            return this;
        }

        public e h(CharSequence charSequence) {
            this.f22418g = charSequence;
            this.f22417f = 0;
            return this;
        }

        public e i(Object obj) {
            this.f22425n = obj;
            return this;
        }

        public e j(int i10) {
            this.f22413b = i10;
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f22416e = charSequence;
            this.f22415d = 0;
            return this;
        }
    }

    private static Drawable E(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, p112i.a.b(context, p210p6.d.f33972b));
        stateListDrawable.addState(new int[0], p112i.a.b(context, p210p6.d.f33973c));
        return stateListDrawable;
    }

    private void F(Window window) {
        if (this.f22376A) {
            return;
        }
        View viewFindViewById = requireView().findViewById(p210p6.e.f34014g);
        com.google.android.material.internal.c.a(window, true, com.google.android.material.internal.n.d(viewFindViewById), null);
        AbstractC1099b0.B0(viewFindViewById, new c(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f22376A = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j G() {
        if (this.f22384f == null) {
            this.f22384f = (j) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f22384f;
    }

    private static CharSequence H(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private String I() {
        return G().e(requireContext());
    }

    private static int K(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(p210p6.c.f33926H);
        int i10 = u.z().f22434d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(p210p6.c.f33928J) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(p210p6.c.f33931M));
    }

    private int M(Context context) {
        int i10 = this.f22383e;
        return i10 != 0 ? i10 : G().f(context);
    }

    private void N(Context context) {
        this.f22402x.setTag(f22375F);
        this.f22402x.setImageDrawable(E(context));
        this.f22402x.setChecked(this.f22391m != 0);
        AbstractC1099b0.n0(this.f22402x, null);
        W(this.f22402x);
        this.f22402x.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.x(this.f22372a, view);
            }
        });
    }

    static boolean O(Context context) {
        return S(context, R.attr.windowFullscreen);
    }

    private boolean P() {
        return getResources().getConfiguration().orientation == 2;
    }

    static boolean Q(Context context) {
        return S(context, p210p6.a.f33874M);
    }

    static r R(e eVar) {
        r rVar = new r();
        Bundle bundle = new Bundle();
        bundle.putInt("OVERRIDE_THEME_RES_ID", eVar.f22413b);
        bundle.putParcelable("DATE_SELECTOR_KEY", eVar.f22412a);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", eVar.f22414c);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", eVar.f22415d);
        bundle.putCharSequence("TITLE_TEXT_KEY", eVar.f22416e);
        bundle.putInt("INPUT_MODE_KEY", eVar.f22426o);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", eVar.f22417f);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", eVar.f22418g);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", eVar.f22419h);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", eVar.f22420i);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", eVar.f22421j);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", eVar.f22422k);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", eVar.f22423l);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", eVar.f22424m);
        rVar.setArguments(bundle);
        return rVar;
    }

    static boolean S(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(D6.b.d(context, p210p6.a.f33908v, p.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    private void T() {
        int iM = M(requireContext());
        p pVarN = p.N(G(), iM, this.f22386h, null);
        this.f22387i = pVarN;
        y yVarX = pVarN;
        if (this.f22391m == 1) {
            yVarX = t.x(G(), iM, this.f22386h);
        }
        this.f22385g = yVarX;
        V();
        U(J());
        Q qR = getChildFragmentManager().r();
        qR.n(p210p6.e.f33988H, this.f22385g);
        qR.i();
        this.f22385g.v(new d());
    }

    private void V() {
        this.f22400v.setText((this.f22391m == 1 && P()) ? this.f22378C : this.f22377B);
    }

    private void W(CheckableImageButton checkableImageButton) {
        this.f22402x.setContentDescription(this.f22391m == 1 ? checkableImageButton.getContext().getString(p210p6.h.f34068M) : checkableImageButton.getContext().getString(p210p6.h.f34070O));
    }

    public static /* synthetic */ void x(r rVar, View view) {
        rVar.f22404z.setEnabled(rVar.G().q());
        rVar.f22402x.toggle();
        rVar.f22391m = rVar.f22391m == 1 ? 0 : 1;
        rVar.W(rVar.f22402x);
        rVar.T();
    }

    public boolean C(DialogInterface.OnDismissListener onDismissListener) {
        return this.f22382d.add(onDismissListener);
    }

    public boolean D(s sVar) {
        return this.f22379a.add(sVar);
    }

    public String J() {
        return G().i(getContext());
    }

    public final Object L() {
        return G().s();
    }

    void U(String str) {
        this.f22401w.setContentDescription(I());
        this.f22401w.setText(str);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f22381c.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f22383e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f22384f = (j) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f22386h = (C1733a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        android.support.v4.media.session.b.a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f22388j = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f22389k = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f22391m = bundle.getInt("INPUT_MODE_KEY");
        this.f22392n = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f22393o = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f22394p = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f22395q = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f22396r = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f22397s = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f22398t = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f22399u = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f22389k;
        if (text == null) {
            text = requireContext().getResources().getText(this.f22388j);
        }
        this.f22377B = text;
        this.f22378C = H(text);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), M(requireContext()));
        Context context = dialog.getContext();
        this.f22390l = O(context);
        this.f22403y = new G6.g(context, null, p210p6.a.f33908v, p210p6.i.f34114o);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p210p6.j.f34217M2, p210p6.a.f33908v, p210p6.i.f34114o);
        int color = typedArrayObtainStyledAttributes.getColor(p210p6.j.f34225N2, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f22403y.L(context);
        this.f22403y.V(ColorStateList.valueOf(color));
        this.f22403y.U(AbstractC1099b0.u(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f22390l ? p210p6.g.f34054s : p210p6.g.f34053r, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f22390l) {
            viewInflate.findViewById(p210p6.e.f33988H).setLayoutParams(new LinearLayout.LayoutParams(K(context), -2));
        } else {
            viewInflate.findViewById(p210p6.e.f33989I).setLayoutParams(new LinearLayout.LayoutParams(K(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(p210p6.e.f33992L);
        this.f22401w = textView;
        AbstractC1099b0.p0(textView, 1);
        this.f22402x = (CheckableImageButton) viewInflate.findViewById(p210p6.e.f33993M);
        this.f22400v = (TextView) viewInflate.findViewById(p210p6.e.f33995O);
        N(context);
        this.f22404z = (Button) viewInflate.findViewById(p210p6.e.f34011d);
        if (G().q()) {
            this.f22404z.setEnabled(true);
        } else {
            this.f22404z.setEnabled(false);
        }
        this.f22404z.setTag(f22373D);
        CharSequence charSequence = this.f22393o;
        if (charSequence != null) {
            this.f22404z.setText(charSequence);
        } else {
            int i10 = this.f22392n;
            if (i10 != 0) {
                this.f22404z.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f22395q;
        if (charSequence2 != null) {
            this.f22404z.setContentDescription(charSequence2);
        } else if (this.f22394p != 0) {
            this.f22404z.setContentDescription(getContext().getResources().getText(this.f22394p));
        }
        this.f22404z.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(p210p6.e.f34007a);
        button.setTag(f22374E);
        CharSequence charSequence3 = this.f22397s;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f22396r;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f22399u;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f22398t != 0) {
            button.setContentDescription(getContext().getResources().getText(this.f22398t));
        }
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f22382d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f22383e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f22384f);
        C1733a.b bVar = new C1733a.b(this.f22386h);
        p pVar = this.f22387i;
        u uVarI = pVar == null ? null : pVar.I();
        if (uVarI != null) {
            bVar.c(uVarI.f22436f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f22388j);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f22389k);
        bundle.putInt("INPUT_MODE_KEY", this.f22391m);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f22392n);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f22393o);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f22394p);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f22395q);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f22396r);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f22397s);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f22398t);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f22399u);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f22390l) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f22403y);
            F(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(p210p6.c.f33930L);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f22403y, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new p314x6.a(requireDialog(), rect));
        }
        T();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onStop() {
        this.f22385g.w();
        super.onStop();
    }
}
