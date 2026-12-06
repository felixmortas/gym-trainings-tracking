package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends S implements androidx.appcompat.view.c {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    static final o f11431w0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Rect f11432A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int[] f11433B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int[] f11434C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ImageView f11435D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Drawable f11436E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final int f11437F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final int f11438G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Intent f11439H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Intent f11440I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final CharSequence f11441Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private m f11442R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private l f11443S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    View.OnFocusChangeListener f11444T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private View.OnClickListener f11445U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f11446V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f11447W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    P.a f11448a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f11449b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private CharSequence f11450c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f11451d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f11452e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f11453f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f11454g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private CharSequence f11455h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private CharSequence f11456i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f11457j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f11458k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    SearchableInfo f11459l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Bundle f11460m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Runnable f11461n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Runnable f11462o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final SearchAutoComplete f11463p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final WeakHashMap f11464p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f11465q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final View.OnClickListener f11466q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View f11467r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    View.OnKeyListener f11468r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final View f11469s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final TextView.OnEditorActionListener f11470s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final ImageView f11471t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f11472t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final ImageView f11473u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f11474u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final ImageView f11475v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private TextWatcher f11476v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final ImageView f11477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View f11478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private q f11479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Rect f11480z;

    public static class SearchAutoComplete extends C1074d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f11481e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SearchView f11482f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f11483g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Runnable f11484h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, p098h.a.f28864m);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f11431w0.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f11483g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f11483g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f11481e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.C1074d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f11483g) {
                removeCallbacks(this.f11484h);
                post(this.f11484h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f11482f.Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f11482f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f11482f.hasFocus() && getVisibility() == 0) {
                this.f11483g = true;
                if (SearchView.M(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f11483g = false;
                removeCallbacks(this.f11484h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f11483g = true;
                    return;
                }
                this.f11483g = false;
                removeCallbacks(this.f11484h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f11482f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f11481e = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f11484h = new a();
            this.f11481e = getThreshold();
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.Y(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.f0();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            P.a aVar = SearchView.this.f11448a0;
            if (aVar instanceof a0) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f11444T;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.B();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f11471t) {
                searchView.V();
                return;
            }
            if (view == searchView.f11475v) {
                searchView.R();
                return;
            }
            if (view == searchView.f11473u) {
                searchView.W();
            } else if (view == searchView.f11477w) {
                searchView.a0();
            } else if (view == searchView.f11463p) {
                searchView.H();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f11459l0 == null) {
                return false;
            }
            if (searchView.f11463p.isPopupShowing() && SearchView.this.f11463p.getListSelection() != -1) {
                return SearchView.this.X(view, i10, keyEvent);
            }
            if (SearchView.this.f11463p.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.P(0, null, searchView2.f11463p.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.W();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            SearchView.this.S(i10, 0, null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            SearchView.this.T(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
        boolean a();
    }

    public interface m {
        boolean a(String str);

        boolean b(String str);
    }

    public interface n {
    }

    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Method f11496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f11497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f11498c;

        o() {
            this.f11496a = null;
            this.f11497b = null;
            this.f11498c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f11496a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f11497b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f11498c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f11497b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f11496a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f11498c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    static class p extends R.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11499c;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel) {
                return new p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public p[] newArray(int i10) {
                return new p[i10];
            }
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f11499c + "}";
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f11499c));
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f11499c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    private static class q extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f11500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f11501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f11502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f11503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f11504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f11505f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f11504e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f11501b = new Rect();
            this.f11503d = new Rect();
            this.f11502c = new Rect();
            a(rect, rect2);
            this.f11500a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f11501b.set(rect);
            this.f11503d.set(rect);
            Rect rect3 = this.f11503d;
            int i10 = this.f11504e;
            rect3.inset(-i10, -i10);
            this.f11502c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f11505f;
                    if (z11 && !this.f11503d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f11505f;
                    this.f11505f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f11501b.contains(x10, y10)) {
                this.f11505f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.f11502c.contains(x10, y10)) {
                Rect rect = this.f11502c;
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(this.f11500a.getWidth() / 2, this.f11500a.getHeight() / 2);
            }
            return this.f11500a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f11431w0 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private Intent C(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f11456i0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f11460m0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f11459l0.getSearchActivity());
        return intent;
    }

    private Intent D(Cursor cursor, int i10, String str) {
        int position;
        String strO;
        try {
            String strO2 = a0.o(cursor, "suggest_intent_action");
            if (strO2 == null) {
                strO2 = this.f11459l0.getSuggestIntentAction();
            }
            if (strO2 == null) {
                strO2 = "android.intent.action.SEARCH";
            }
            String str2 = strO2;
            String strO3 = a0.o(cursor, "suggest_intent_data");
            if (strO3 == null) {
                strO3 = this.f11459l0.getSuggestIntentData();
            }
            if (strO3 != null && (strO = a0.o(cursor, "suggest_intent_data_id")) != null) {
                strO3 = strO3 + "/" + Uri.encode(strO);
            }
            return C(str2, strO3 == null ? null : Uri.parse(strO3), a0.o(cursor, "suggest_intent_extra_data"), a0.o(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            return null;
        }
    }

    private Intent E(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f11460m0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent F(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void G() {
        this.f11463p.dismissDropDown();
    }

    private void I(View view, Rect rect) {
        view.getLocationInWindow(this.f11433B);
        getLocationInWindow(this.f11434C);
        int[] iArr = this.f11433B;
        int i10 = iArr[1];
        int[] iArr2 = this.f11434C;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private CharSequence J(CharSequence charSequence) {
        if (!this.f11446V || this.f11436E == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f11463p.getTextSize()) * 1.25d);
        this.f11436E.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f11436E), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean K() {
        Intent intent;
        SearchableInfo searchableInfo = this.f11459l0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.f11459l0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f11439H;
            } else {
                intent = this.f11459l0.getVoiceSearchLaunchRecognizer() ? this.f11440I : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean M(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean N() {
        return (this.f11449b0 || this.f11454g0) && !L();
    }

    private void O(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e("SearchView", "Failed launch activity: " + intent, e10);
        }
    }

    private boolean Q(int i10, int i11, String str) {
        Cursor cursorD = this.f11448a0.d();
        if (cursorD == null || !cursorD.moveToPosition(i10)) {
            return false;
        }
        O(D(cursorD, i11, str));
        return true;
    }

    private void b0() {
        post(this.f11461n0);
    }

    private void c0(int i10) {
        Editable text = this.f11463p.getText();
        Cursor cursorD = this.f11448a0.d();
        if (cursorD == null) {
            return;
        }
        if (!cursorD.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceB = this.f11448a0.b(cursorD);
        if (charSequenceB != null) {
            setQuery(charSequenceB);
        } else {
            setQuery(text);
        }
    }

    private void e0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f11463p.getText());
        this.f11475v.setVisibility(!zIsEmpty || (this.f11446V && !this.f11457j0) ? 0 : 8);
        Drawable drawable = this.f11475v.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void g0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f11463p;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(J(queryHint));
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(p098h.d.f28891e);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(p098h.d.f28892f);
    }

    private void h0() {
        this.f11463p.setThreshold(this.f11459l0.getSuggestThreshold());
        this.f11463p.setImeOptions(this.f11459l0.getImeOptions());
        int inputType = this.f11459l0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f11459l0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f11463p.setInputType(inputType);
        P.a aVar = this.f11448a0;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f11459l0.getSuggestAuthority() != null) {
            a0 a0Var = new a0(getContext(), this, this.f11459l0, this.f11464p0);
            this.f11448a0 = a0Var;
            this.f11463p.setAdapter(a0Var);
            ((a0) this.f11448a0).x(this.f11451d0 ? 2 : 1);
        }
    }

    private void i0() {
        this.f11469s.setVisibility((N() && (this.f11473u.getVisibility() == 0 || this.f11477w.getVisibility() == 0)) ? 0 : 8);
    }

    private void j0(boolean z10) {
        this.f11473u.setVisibility((this.f11449b0 && N() && hasFocus() && (z10 || !this.f11454g0)) ? 0 : 8);
    }

    private void k0(boolean z10) {
        this.f11447W = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f11463p.getText());
        this.f11471t.setVisibility(i11);
        j0(!zIsEmpty);
        this.f11465q.setVisibility(z10 ? 8 : 0);
        if (this.f11435D.getDrawable() != null && !this.f11446V) {
            i10 = 0;
        }
        this.f11435D.setVisibility(i10);
        e0();
        l0(zIsEmpty);
        i0();
    }

    private void l0(boolean z10) {
        int i10 = 8;
        if (this.f11454g0 && !L() && z10) {
            this.f11473u.setVisibility(8);
            i10 = 0;
        }
        this.f11477w.setVisibility(i10);
    }

    private void setQuery(CharSequence charSequence) {
        this.f11463p.setText(charSequence);
        this.f11463p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void B() {
        if (this.f11478x.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f11467r.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = r0.b(this);
            int dimensionPixelSize = this.f11446V ? resources.getDimensionPixelSize(p098h.d.f28889c) + resources.getDimensionPixelSize(p098h.d.f28890d) : 0;
            this.f11463p.getDropDownBackground().getPadding(rect);
            this.f11463p.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f11463p.setDropDownWidth((((this.f11478x.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    void H() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f11463p);
            return;
        }
        o oVar = f11431w0;
        oVar.b(this.f11463p);
        oVar.a(this.f11463p);
    }

    public boolean L() {
        return this.f11447W;
    }

    void P(int i10, String str, String str2) {
        getContext().startActivity(C("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    void R() {
        if (!TextUtils.isEmpty(this.f11463p.getText())) {
            this.f11463p.setText("");
            this.f11463p.requestFocus();
            this.f11463p.setImeVisibility(true);
        } else if (this.f11446V) {
            l lVar = this.f11443S;
            if (lVar == null || !lVar.a()) {
                clearFocus();
                k0(true);
            }
        }
    }

    boolean S(int i10, int i11, String str) {
        Q(i10, 0, null);
        this.f11463p.setImeVisibility(false);
        G();
        return true;
    }

    boolean T(int i10) {
        c0(i10);
        return true;
    }

    protected void U(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void V() {
        k0(false);
        this.f11463p.requestFocus();
        this.f11463p.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f11445U;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void W() {
        Editable text = this.f11463p.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.f11442R;
        if (mVar == null || !mVar.b(text.toString())) {
            if (this.f11459l0 != null) {
                P(0, null, text.toString());
            }
            this.f11463p.setImeVisibility(false);
            G();
        }
    }

    boolean X(View view, int i10, KeyEvent keyEvent) {
        if (this.f11459l0 != null && this.f11448a0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return S(this.f11463p.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.f11463p.setSelection(i10 == 21 ? 0 : this.f11463p.length());
                this.f11463p.setListSelection(0);
                this.f11463p.clearListSelection();
                this.f11463p.b();
                return true;
            }
            if (i10 == 19) {
                this.f11463p.getListSelection();
                return false;
            }
        }
        return false;
    }

    void Y(CharSequence charSequence) {
        Editable text = this.f11463p.getText();
        this.f11456i0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        j0(!zIsEmpty);
        l0(zIsEmpty);
        e0();
        i0();
        if (this.f11442R != null && !TextUtils.equals(charSequence, this.f11455h0)) {
            this.f11442R.a(charSequence.toString());
        }
        this.f11455h0 = charSequence.toString();
    }

    void Z() {
        k0(L());
        b0();
        if (this.f11463p.hasFocus()) {
            H();
        }
    }

    void a0() {
        SearchableInfo searchableInfo = this.f11459l0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(F(this.f11439H, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(E(this.f11440I, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // androidx.appcompat.view.c
    public void b() {
        if (this.f11457j0) {
            return;
        }
        this.f11457j0 = true;
        int imeOptions = this.f11463p.getImeOptions();
        this.f11458k0 = imeOptions;
        this.f11463p.setImeOptions(imeOptions | 33554432);
        this.f11463p.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f11452e0 = true;
        super.clearFocus();
        this.f11463p.clearFocus();
        this.f11463p.setImeVisibility(false);
        this.f11452e0 = false;
    }

    public void d0(CharSequence charSequence, boolean z10) {
        this.f11463p.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f11463p;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f11456i0 = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        W();
    }

    @Override // androidx.appcompat.view.c
    public void f() {
        d0("", false);
        clearFocus();
        k0(true);
        this.f11463p.setImeOptions(this.f11458k0);
        this.f11457j0 = false;
    }

    void f0() {
        int[] iArr = this.f11463p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f11467r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f11469s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f11463p.getImeOptions();
    }

    public int getInputType() {
        return this.f11463p.getInputType();
    }

    public int getMaxWidth() {
        return this.f11453f0;
    }

    public CharSequence getQuery() {
        return this.f11463p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f11450c0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f11459l0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f11441Q : getContext().getText(this.f11459l0.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f11438G;
    }

    int getSuggestionRowLayout() {
        return this.f11437F;
    }

    public P.a getSuggestionsAdapter() {
        return this.f11448a0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f11461n0);
        post(this.f11462o0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.S, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            I(this.f11463p, this.f11480z);
            Rect rect = this.f11432A;
            Rect rect2 = this.f11480z;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            q qVar = this.f11479y;
            if (qVar != null) {
                qVar.a(this.f11432A, this.f11480z);
                return;
            }
            q qVar2 = new q(this.f11432A, this.f11480z, this.f11463p);
            this.f11479y = qVar2;
            setTouchDelegate(qVar2);
        }
    }

    @Override // androidx.appcompat.widget.S, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        if (L()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f11453f0;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f11453f0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f11453f0) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.d());
        k0(pVar.f11499c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f11499c = L();
        return pVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.f11452e0 || !isFocusable()) {
            return false;
        }
        if (L()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f11463p.requestFocus(i10, rect);
        if (zRequestFocus) {
            k0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f11460m0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            R();
        } else {
            V();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f11446V == z10) {
            return;
        }
        this.f11446V = z10;
        k0(z10);
        g0();
    }

    public void setImeOptions(int i10) {
        this.f11463p.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f11463p.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f11453f0 = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.f11443S = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f11444T = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f11442R = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f11445U = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f11450c0 = charSequence;
        g0();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f11451d0 = z10;
        P.a aVar = this.f11448a0;
        if (aVar instanceof a0) {
            ((a0) aVar).x(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f11459l0 = searchableInfo;
        if (searchableInfo != null) {
            h0();
            g0();
        }
        boolean zK = K();
        this.f11454g0 = zK;
        if (zK) {
            this.f11463p.setPrivateImeOptions("nm");
        }
        k0(L());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f11449b0 = z10;
        k0(L());
    }

    public void setSuggestionsAdapter(P.a aVar) {
        this.f11448a0 = aVar;
        this.f11463p.setAdapter(aVar);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28845F);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11480z = new Rect();
        this.f11432A = new Rect();
        this.f11433B = new int[2];
        this.f11434C = new int[2];
        this.f11461n0 = new b();
        this.f11462o0 = new c();
        this.f11464p0 = new WeakHashMap();
        f fVar = new f();
        this.f11466q0 = fVar;
        this.f11468r0 = new g();
        h hVar = new h();
        this.f11470s0 = hVar;
        i iVar = new i();
        this.f11472t0 = iVar;
        j jVar = new j();
        this.f11474u0 = jVar;
        this.f11476v0 = new a();
        g0 g0VarV = g0.v(context, attributeSet, p098h.j.f29176f2, i10, 0);
        AbstractC1099b0.l0(this, context, p098h.j.f29176f2, attributeSet, g0VarV.r(), i10, 0);
        LayoutInflater.from(context).inflate(g0VarV.n(p098h.j.f29226p2, p098h.g.f29005r), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(p098h.f.f28949E);
        this.f11463p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f11465q = findViewById(p098h.f.f28945A);
        View viewFindViewById = findViewById(p098h.f.f28948D);
        this.f11467r = viewFindViewById;
        View viewFindViewById2 = findViewById(p098h.f.f28955K);
        this.f11469s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(p098h.f.f28986y);
        this.f11471t = imageView;
        ImageView imageView2 = (ImageView) findViewById(p098h.f.f28946B);
        this.f11473u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(p098h.f.f28987z);
        this.f11475v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(p098h.f.f28950F);
        this.f11477w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(p098h.f.f28947C);
        this.f11435D = imageView5;
        AbstractC1099b0.r0(viewFindViewById, g0VarV.g(p098h.j.f29231q2));
        AbstractC1099b0.r0(viewFindViewById2, g0VarV.g(p098h.j.f29251u2));
        imageView.setImageDrawable(g0VarV.g(p098h.j.f29246t2));
        imageView2.setImageDrawable(g0VarV.g(p098h.j.f29216n2));
        imageView3.setImageDrawable(g0VarV.g(p098h.j.f29201k2));
        imageView4.setImageDrawable(g0VarV.g(p098h.j.f29261w2));
        imageView5.setImageDrawable(g0VarV.g(p098h.j.f29246t2));
        this.f11436E = g0VarV.g(p098h.j.f29241s2);
        l0.a(imageView, getResources().getString(p098h.h.f29021n));
        this.f11437F = g0VarV.n(p098h.j.f29256v2, p098h.g.f29004q);
        this.f11438G = g0VarV.n(p098h.j.f29206l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f11476v0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f11468r0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(g0VarV.a(p098h.j.f29221o2, true));
        int iF = g0VarV.f(p098h.j.f29186h2, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.f11441Q = g0VarV.p(p098h.j.f29211m2);
        this.f11450c0 = g0VarV.p(p098h.j.f29236r2);
        int iK = g0VarV.k(p098h.j.f29196j2, -1);
        if (iK != -1) {
            setImeOptions(iK);
        }
        int iK2 = g0VarV.k(p098h.j.f29191i2, -1);
        if (iK2 != -1) {
            setInputType(iK2);
        }
        setFocusable(g0VarV.a(p098h.j.f29181g2, true));
        g0VarV.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f11439H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f11440I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f11478x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        k0(this.f11446V);
        g0();
    }
}
