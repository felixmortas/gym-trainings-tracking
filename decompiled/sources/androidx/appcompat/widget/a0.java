package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class a0 extends P.c implements View.OnClickListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SearchView f11643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SearchableInfo f11644m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f11645n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final WeakHashMap f11646o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f11647p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11648q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11649r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f11650s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11651t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f11652u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f11653v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f11654w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f11655x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f11656y;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f11657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f11658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f11659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f11660d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f11661e;

        public a(View view) {
            this.f11657a = (TextView) view.findViewById(R.id.text1);
            this.f11658b = (TextView) view.findViewById(R.id.text2);
            this.f11659c = (ImageView) view.findViewById(R.id.icon1);
            this.f11660d = (ImageView) view.findViewById(R.id.icon2);
            this.f11661e = (ImageView) view.findViewById(p098h.f.f28979r);
        }
    }

    public a0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f11648q = false;
        this.f11649r = 1;
        this.f11651t = -1;
        this.f11652u = -1;
        this.f11653v = -1;
        this.f11654w = -1;
        this.f11655x = -1;
        this.f11656y = -1;
        this.f11643l = searchView;
        this.f11644m = searchableInfo;
        this.f11647p = searchView.getSuggestionCommitIconResId();
        this.f11645n = context;
        this.f11646o = weakHashMap;
    }

    private void A(String str, Drawable drawable) {
        if (drawable != null) {
            this.f11646o.put(str, drawable.getConstantState());
        }
    }

    private void B(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable k(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f11646o.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence l(CharSequence charSequence) {
        if (this.f11650s == null) {
            TypedValue typedValue = new TypedValue();
            this.f11645n.getTheme().resolveAttribute(p098h.a.f28849J, typedValue, true);
            this.f11650s = this.f11645n.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f11650s, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable m(ComponentName componentName) {
        PackageManager packageManager = this.f11645n.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("SuggestionsAdapter", e10.toString());
            return null;
        }
    }

    private Drawable n(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f11646o.containsKey(strFlattenToShortString)) {
            Drawable drawableM = m(componentName);
            this.f11646o.put(strFlattenToShortString, drawableM != null ? drawableM.getConstantState() : null);
            return drawableM;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f11646o.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f11645n.getResources());
    }

    public static String o(Cursor cursor, String str) {
        return w(cursor, cursor.getColumnIndex(str));
    }

    private Drawable p() {
        Drawable drawableN = n(this.f11644m.getSearchActivity());
        return drawableN != null ? drawableN : this.f11645n.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable q(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return r(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f11645n.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException e10) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e10);
                    return drawableCreateFromStream;
                }
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e11) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e11);
                }
                throw th;
            }
        } catch (FileNotFoundException e12) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
        return null;
    }

    private Drawable s(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f11645n.getPackageName() + "/" + i10;
            Drawable drawableK = k(str2);
            if (drawableK != null) {
                return drawableK;
            }
            Drawable drawableE = androidx.core.content.c.e(this.f11645n, i10);
            A(str2, drawableE);
            return drawableE;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableK2 = k(str);
            if (drawableK2 != null) {
                return drawableK2;
            }
            Drawable drawableQ = q(Uri.parse(str));
            A(str, drawableQ);
            return drawableQ;
        }
    }

    private Drawable t(Cursor cursor) {
        int i10 = this.f11654w;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableS = s(cursor.getString(i10));
        return drawableS != null ? drawableS : p();
    }

    private Drawable u(Cursor cursor) {
        int i10 = this.f11655x;
        if (i10 == -1) {
            return null;
        }
        return s(cursor.getString(i10));
    }

    private static String w(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    private void y(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void z(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // P.a, P.b.a
    public void a(Cursor cursor) {
        if (this.f11648q) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f11651t = cursor.getColumnIndex("suggest_text_1");
                this.f11652u = cursor.getColumnIndex("suggest_text_2");
                this.f11653v = cursor.getColumnIndex("suggest_text_2_url");
                this.f11654w = cursor.getColumnIndex("suggest_icon_1");
                this.f11655x = cursor.getColumnIndex("suggest_icon_2");
                this.f11656y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e10);
        }
    }

    @Override // P.a, P.b.a
    public CharSequence b(Cursor cursor) {
        String strO;
        String strO2;
        if (cursor == null) {
            return null;
        }
        String strO3 = o(cursor, "suggest_intent_query");
        if (strO3 != null) {
            return strO3;
        }
        if (this.f11644m.shouldRewriteQueryFromData() && (strO2 = o(cursor, "suggest_intent_data")) != null) {
            return strO2;
        }
        if (!this.f11644m.shouldRewriteQueryFromText() || (strO = o(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strO;
    }

    @Override // P.b.a
    public Cursor c(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f11643l.getVisibility() == 0 && this.f11643l.getWindowVisibility() == 0) {
            try {
                Cursor cursorV = v(this.f11644m, string, 50);
                if (cursorV != null) {
                    cursorV.getCount();
                    return cursorV;
                }
            } catch (RuntimeException e10) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e10);
            }
        }
        return null;
    }

    @Override // P.a
    public void e(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.f11656y;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.f11657a != null) {
            z(aVar.f11657a, w(cursor, this.f11651t));
        }
        if (aVar.f11658b != null) {
            String strW = w(cursor, this.f11653v);
            CharSequence charSequenceL = strW != null ? l(strW) : w(cursor, this.f11652u);
            if (TextUtils.isEmpty(charSequenceL)) {
                TextView textView = aVar.f11657a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f11657a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f11657a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f11657a.setMaxLines(1);
                }
            }
            z(aVar.f11658b, charSequenceL);
        }
        ImageView imageView = aVar.f11659c;
        if (imageView != null) {
            y(imageView, t(cursor), 4);
        }
        ImageView imageView2 = aVar.f11660d;
        if (imageView2 != null) {
            y(imageView2, u(cursor), 8);
        }
        int i12 = this.f11649r;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            aVar.f11661e.setVisibility(8);
            return;
        }
        aVar.f11661e.setVisibility(0);
        aVar.f11661e.setTag(aVar.f11657a.getText());
        aVar.f11661e.setOnClickListener(this);
    }

    @Override // P.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewG = g(this.f11645n, d(), viewGroup);
            if (viewG != null) {
                ((a) viewG.getTag()).f11657a.setText(e10.toString());
            }
            return viewG;
        }
    }

    @Override // P.a, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewH = h(this.f11645n, d(), viewGroup);
            if (viewH != null) {
                ((a) viewH.getTag()).f11657a.setText(e10.toString());
            }
            return viewH;
        }
    }

    @Override // P.c, P.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewH = super.h(context, cursor, viewGroup);
        viewH.setTag(new a(viewH));
        ((ImageView) viewH.findViewById(p098h.f.f28979r)).setImageResource(this.f11647p);
        return viewH;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        B(d());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        B(d());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f11643l.U((CharSequence) tag);
        }
    }

    Drawable r(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f11645n.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor v(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f11645n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void x(int i10) {
        this.f11649r = i10;
    }
}
