package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.S;
import androidx.core.view.AbstractC1099b0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    NestedScrollView f10626A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Drawable f10628C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ImageView f10629D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private TextView f10630E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextView f10631F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private View f10632G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    ListAdapter f10633H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f10635J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f10636K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f10637L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f10638M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f10639N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    int f10640O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f10641P;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    Handler f10643R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r f10646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f10647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f10649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f10650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f10651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f10652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10655k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f10657m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f10659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f10660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f10661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f10662r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f10663s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f10664t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f10665u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f10666v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f10667w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f10668x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f10669y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f10670z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10658n = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f10627B = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f10634I = -1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f10642Q = 0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f10644S = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10672b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p098h.j.f29161c2);
            this.f10672b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p098h.j.f29166d2, -1);
            this.f10671a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p098h.j.f29171e2, -1);
        }

        public void a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f10671a, getPaddingRight(), z11 ? getPaddingBottom() : this.f10672b);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f10659o && (message3 = alertController.f10661q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f10663s || (message2 = alertController.f10665u) == null) {
                messageObtain = (view != alertController.f10667w || (message = alertController.f10669y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f10643R.obtainMessage(1, alertController2.f10646b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f10674A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f10675B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f10676C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f10677D;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean[] f10679F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public boolean f10680G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f10681H;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f10683J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public Cursor f10684K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public String f10685L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public String f10686M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f10687N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f10690b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f10692d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f10694f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f10695g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f10696h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f10697i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f10698j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f10699k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f10700l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f10701m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f10702n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f10703o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f10704p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f10705q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f10707s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f10708t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f10709u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f10710v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f10711w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f10712x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f10713y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f10714z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10691c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10693e = 0;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f10678E = false;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f10682I = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public boolean f10688O = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f10706r = true;

        class a extends ArrayAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f10715a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f10715a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = b.this.f10679F;
                if (zArr != null && zArr[i10]) {
                    this.f10715a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0217b extends CursorAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f10717a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f10718b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ RecycleListView f10719c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AlertController f10720d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0217b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f10719c = recycleListView;
                this.f10720d = alertController;
                Cursor cursor2 = getCursor();
                this.f10717a = cursor2.getColumnIndexOrThrow(b.this.f10685L);
                this.f10718b = cursor2.getColumnIndexOrThrow(b.this.f10686M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f10717a));
                this.f10719c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f10718b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f10690b.inflate(this.f10720d.f10638M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertController f10722a;

            c(AlertController alertController) {
                this.f10722a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                b.this.f10712x.onClick(this.f10722a.f10646b, i10);
                if (b.this.f10681H) {
                    return;
                }
                this.f10722a.f10646b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f10724a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f10725b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f10724a = recycleListView;
                this.f10725b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                boolean[] zArr = b.this.f10679F;
                if (zArr != null) {
                    zArr[i10] = this.f10724a.isItemChecked(i10);
                }
                b.this.f10683J.onClick(this.f10725b.f10646b, i10, this.f10724a.isItemChecked(i10));
            }
        }

        public b(Context context) {
            this.f10689a = context;
            this.f10690b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            b bVar;
            AlertController alertController2;
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f10690b.inflate(alertController.f10637L, (ViewGroup) null);
            if (!this.f10680G) {
                bVar = this;
                alertController2 = alertController;
                int i10 = bVar.f10681H ? alertController2.f10639N : alertController2.f10640O;
                if (bVar.f10684K != null) {
                    dVar = new SimpleCursorAdapter(bVar.f10689a, i10, bVar.f10684K, new String[]{bVar.f10685L}, new int[]{R.id.text1});
                } else {
                    dVar = bVar.f10711w;
                    if (dVar == null) {
                        dVar = new d(bVar.f10689a, i10, R.id.text1, bVar.f10710v);
                    }
                }
            } else if (this.f10684K == null) {
                bVar = this;
                dVar = bVar.new a(this.f10689a, alertController.f10638M, R.id.text1, this.f10710v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                bVar = this;
                alertController2 = alertController;
                dVar = bVar.new C0217b(bVar.f10689a, bVar.f10684K, false, recycleListView, alertController2);
            }
            alertController2.f10633H = dVar;
            alertController2.f10634I = bVar.f10682I;
            if (bVar.f10712x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (bVar.f10683J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.f10687N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (bVar.f10681H) {
                recycleListView.setChoiceMode(1);
            } else if (bVar.f10680G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f10651g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f10695g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f10694f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f10692d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i10 = this.f10691c;
                if (i10 != 0) {
                    alertController.l(i10);
                }
                int i11 = this.f10693e;
                if (i11 != 0) {
                    alertController.l(alertController.c(i11));
                }
            }
            CharSequence charSequence2 = this.f10696h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f10697i;
            if (charSequence3 == null && this.f10698j == null) {
                alertController2 = alertController;
            } else {
                alertController.j(-1, charSequence3, this.f10699k, null, this.f10698j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f10700l;
            if (charSequence4 != null || this.f10701m != null) {
                alertController2.j(-2, charSequence4, this.f10702n, null, this.f10701m);
            }
            CharSequence charSequence5 = this.f10703o;
            if (charSequence5 != null || this.f10704p != null) {
                alertController2.j(-3, charSequence5, this.f10705q, null, this.f10704p);
            }
            if (this.f10710v != null || this.f10684K != null || this.f10711w != null) {
                b(alertController2);
            }
            View view2 = this.f10714z;
            if (view2 != null) {
                if (this.f10678E) {
                    alertController2.s(view2, this.f10674A, this.f10675B, this.f10676C, this.f10677D);
                    return;
                } else {
                    alertController2.r(view2);
                    return;
                }
            }
            int i12 = this.f10713y;
            if (i12 != 0) {
                alertController2.q(i12);
            }
        }
    }

    private static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference f10727a;

        public c(DialogInterface dialogInterface) {
            this.f10727a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f10727a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class d extends ArrayAdapter {
        public d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, r rVar, Window window) {
        this.f10645a = context;
        this.f10646b = rVar;
        this.f10647c = window;
        this.f10643R = new c(rVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p098h.j.f29051F, p098h.a.f28862k, 0);
        this.f10635J = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29056G, 0);
        this.f10636K = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29066I, 0);
        this.f10637L = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29076K, 0);
        this.f10638M = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29081L, 0);
        this.f10639N = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29091N, 0);
        this.f10640O = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29071J, 0);
        this.f10641P = typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29086M, true);
        this.f10648d = typedArrayObtainStyledAttributes.getDimensionPixelSize(p098h.j.f29061H, 0);
        typedArrayObtainStyledAttributes.recycle();
        rVar.h(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int i() {
        int i10 = this.f10636K;
        if (i10 == 0) {
            return this.f10635J;
        }
        return this.f10642Q == 1 ? i10 : this.f10635J;
    }

    private void o(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f10647c.findViewById(p098h.f.f28984w);
        View viewFindViewById2 = this.f10647c.findViewById(p098h.f.f28983v);
        AbstractC1099b0.E0(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f10659o = button;
        button.setOnClickListener(this.f10644S);
        if (TextUtils.isEmpty(this.f10660p) && this.f10662r == null) {
            this.f10659o.setVisibility(8);
            i10 = 0;
        } else {
            this.f10659o.setText(this.f10660p);
            Drawable drawable = this.f10662r;
            if (drawable != null) {
                int i11 = this.f10648d;
                drawable.setBounds(0, 0, i11, i11);
                this.f10659o.setCompoundDrawables(this.f10662r, null, null, null);
            }
            this.f10659o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f10663s = button2;
        button2.setOnClickListener(this.f10644S);
        if (TextUtils.isEmpty(this.f10664t) && this.f10666v == null) {
            this.f10663s.setVisibility(8);
        } else {
            this.f10663s.setText(this.f10664t);
            Drawable drawable2 = this.f10666v;
            if (drawable2 != null) {
                int i12 = this.f10648d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f10663s.setCompoundDrawables(this.f10666v, null, null, null);
            }
            this.f10663s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f10667w = button3;
        button3.setOnClickListener(this.f10644S);
        if (TextUtils.isEmpty(this.f10668x) && this.f10670z == null) {
            this.f10667w.setVisibility(8);
        } else {
            this.f10667w.setText(this.f10668x);
            Drawable drawable3 = this.f10670z;
            if (drawable3 != null) {
                int i13 = this.f10648d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f10667w.setCompoundDrawables(this.f10670z, null, null, null);
            }
            this.f10667w.setVisibility(0);
            i10 |= 4;
        }
        if (y(this.f10645a)) {
            if (i10 == 1) {
                b(this.f10659o);
            } else if (i10 == 2) {
                b(this.f10663s);
            } else if (i10 == 4) {
                b(this.f10667w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f10647c.findViewById(p098h.f.f28985x);
        this.f10626A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f10626A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f10631F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f10650f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f10626A.removeView(this.f10631F);
        if (this.f10651g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f10626A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f10626A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f10651g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View viewInflate = this.f10652h;
        if (viewInflate == null) {
            viewInflate = this.f10653i != 0 ? LayoutInflater.from(this.f10645a).inflate(this.f10653i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !a(viewInflate)) {
            this.f10647c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f10647c.findViewById(p098h.f.f28976o);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f10658n) {
            frameLayout.setPadding(this.f10654j, this.f10655k, this.f10656l, this.f10657m);
        }
        if (this.f10651g != null) {
            ((LinearLayout.LayoutParams) ((S.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.f10632G != null) {
            viewGroup.addView(this.f10632G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f10647c.findViewById(p098h.f.f28960P).setVisibility(8);
            return;
        }
        this.f10629D = (ImageView) this.f10647c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f10649e) || !this.f10641P) {
            this.f10647c.findViewById(p098h.f.f28960P).setVisibility(8);
            this.f10629D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f10647c.findViewById(p098h.f.f28972k);
        this.f10630E = textView;
        textView.setText(this.f10649e);
        int i10 = this.f10627B;
        if (i10 != 0) {
            this.f10629D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.f10628C;
        if (drawable != null) {
            this.f10629D.setImageDrawable(drawable);
        } else {
            this.f10630E.setPadding(this.f10629D.getPaddingLeft(), this.f10629D.getPaddingTop(), this.f10629D.getPaddingRight(), this.f10629D.getPaddingBottom());
            this.f10629D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f10647c.findViewById(p098h.f.f28982u);
        View viewFindViewById4 = viewFindViewById3.findViewById(p098h.f.f28961Q);
        View viewFindViewById5 = viewFindViewById3.findViewById(p098h.f.f28975n);
        View viewFindViewById6 = viewFindViewById3.findViewById(p098h.f.f28973l);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(p098h.f.f28977p);
        v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(p098h.f.f28961Q);
        View viewFindViewById8 = viewGroup.findViewById(p098h.f.f28975n);
        View viewFindViewById9 = viewGroup.findViewById(p098h.f.f28973l);
        ViewGroup viewGroupH = h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupH2 = h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupH3 = h(viewFindViewById9, viewFindViewById6);
        u(viewGroupH2);
        t(viewGroupH3);
        w(viewGroupH);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupH == null || viewGroupH.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupH3 == null || viewGroupH3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupH2 != null && (viewFindViewById2 = viewGroupH2.findViewById(p098h.f.f28956L)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.f10626A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f10650f == null && this.f10651g == null) ? null : viewGroupH.findViewById(p098h.f.f28959O);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupH2 != null && (viewFindViewById = viewGroupH2.findViewById(p098h.f.f28957M)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f10651g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z11, z12);
        }
        if (!z10) {
            View view = this.f10651g;
            if (view == null) {
                view = this.f10626A;
            }
            if (view != null) {
                o(viewGroupH2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f10651g;
        if (listView2 == null || (listAdapter = this.f10633H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.f10634I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(p098h.a.f28861j, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f10645a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f10651g;
    }

    public void e() {
        this.f10646b.setContentView(i());
        x();
    }

    public boolean f(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f10626A;
        return nestedScrollView != null && nestedScrollView.n(keyEvent);
    }

    public boolean g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f10626A;
        return nestedScrollView != null && nestedScrollView.n(keyEvent);
    }

    public void j(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f10643R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f10668x = charSequence;
            this.f10669y = message;
            this.f10670z = drawable;
        } else if (i10 == -2) {
            this.f10664t = charSequence;
            this.f10665u = message;
            this.f10666v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f10660p = charSequence;
            this.f10661q = message;
            this.f10662r = drawable;
        }
    }

    public void k(View view) {
        this.f10632G = view;
    }

    public void l(int i10) {
        this.f10628C = null;
        this.f10627B = i10;
        ImageView imageView = this.f10629D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f10629D.setImageResource(this.f10627B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.f10628C = drawable;
        this.f10627B = 0;
        ImageView imageView = this.f10629D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f10629D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f10650f = charSequence;
        TextView textView = this.f10631F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f10649e = charSequence;
        TextView textView = this.f10630E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i10) {
        this.f10652h = null;
        this.f10653i = i10;
        this.f10658n = false;
    }

    public void r(View view) {
        this.f10652h = view;
        this.f10653i = 0;
        this.f10658n = false;
    }

    public void s(View view, int i10, int i11, int i12, int i13) {
        this.f10652h = view;
        this.f10653i = 0;
        this.f10658n = true;
        this.f10654j = i10;
        this.f10655k = i11;
        this.f10656l = i12;
        this.f10657m = i13;
    }
}
