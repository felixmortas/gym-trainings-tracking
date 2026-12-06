package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.N;
import androidx.appcompat.widget.g0;
import androidx.core.view.A;
import androidx.core.view.AbstractC1098b;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class[] f10958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class[] f10959f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f10960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f10961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f10962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f10963d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class[] f10964c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f10965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f10966b;

        public a(Object obj, String str) {
            this.f10965a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f10966b = cls.getMethod(str, f10964c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f10966b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f10966b.invoke(this.f10965a, menuItem)).booleanValue();
                }
                this.f10966b.invoke(this.f10965a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        AbstractC1098b f10967A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private CharSequence f10968B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private CharSequence f10969C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private ColorStateList f10970D = null;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private PorterDuff.Mode f10971E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f10973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f10976d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10977e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f10978f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f10979g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f10980h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f10981i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f10982j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f10983k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f10984l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f10985m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f10986n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f10987o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f10988p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f10989q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f10990r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f10991s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f10992t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f10993u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f10994v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f10995w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f10996x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f10997y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f10998z;

        public b(Menu menu) {
            this.f10973a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f10962c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f10991s).setVisible(this.f10992t).setEnabled(this.f10993u).setCheckable(this.f10990r >= 1).setTitleCondensed(this.f10984l).setIcon(this.f10985m);
            int i10 = this.f10994v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f10998z != null) {
                if (g.this.f10962c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f10998z));
            }
            if (this.f10990r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.i) {
                    ((androidx.appcompat.view.menu.i) menuItem).t(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).h(true);
                }
            }
            String str = this.f10996x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f10958e, g.this.f10960a));
                z10 = true;
            }
            int i11 = this.f10995w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            AbstractC1098b abstractC1098b = this.f10967A;
            if (abstractC1098b != null) {
                A.a(menuItem, abstractC1098b);
            }
            A.c(menuItem, this.f10968B);
            A.g(menuItem, this.f10969C);
            A.b(menuItem, this.f10986n, this.f10987o);
            A.f(menuItem, this.f10988p, this.f10989q);
            PorterDuff.Mode mode = this.f10971E;
            if (mode != null) {
                A.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f10970D;
            if (colorStateList != null) {
                A.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f10980h = true;
            i(this.f10973a.add(this.f10974b, this.f10981i, this.f10982j, this.f10983k));
        }

        public SubMenu b() {
            this.f10980h = true;
            SubMenu subMenuAddSubMenu = this.f10973a.addSubMenu(this.f10974b, this.f10981i, this.f10982j, this.f10983k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f10980h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f10962c.obtainStyledAttributes(attributeSet, p098h.j.f29220o1);
            this.f10974b = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29230q1, 0);
            this.f10975c = typedArrayObtainStyledAttributes.getInt(p098h.j.f29240s1, 0);
            this.f10976d = typedArrayObtainStyledAttributes.getInt(p098h.j.f29245t1, 0);
            this.f10977e = typedArrayObtainStyledAttributes.getInt(p098h.j.f29250u1, 0);
            this.f10978f = typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29235r1, true);
            this.f10979g = typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29225p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            g0 g0VarU = g0.u(g.this.f10962c, attributeSet, p098h.j.f29255v1);
            this.f10981i = g0VarU.n(p098h.j.f29270y1, 0);
            this.f10982j = (g0VarU.k(p098h.j.f29033B1, this.f10975c) & (-65536)) | (g0VarU.k(p098h.j.f29038C1, this.f10976d) & 65535);
            this.f10983k = g0VarU.p(p098h.j.f29043D1);
            this.f10984l = g0VarU.p(p098h.j.f29048E1);
            this.f10985m = g0VarU.n(p098h.j.f29260w1, 0);
            this.f10986n = c(g0VarU.o(p098h.j.f29053F1));
            this.f10987o = g0VarU.k(p098h.j.f29088M1, 4096);
            this.f10988p = c(g0VarU.o(p098h.j.f29058G1));
            this.f10989q = g0VarU.k(p098h.j.f29108Q1, 4096);
            if (g0VarU.s(p098h.j.f29063H1)) {
                this.f10990r = g0VarU.a(p098h.j.f29063H1, false) ? 1 : 0;
            } else {
                this.f10990r = this.f10977e;
            }
            this.f10991s = g0VarU.a(p098h.j.f29275z1, false);
            this.f10992t = g0VarU.a(p098h.j.f29028A1, this.f10978f);
            this.f10993u = g0VarU.a(p098h.j.f29265x1, this.f10979g);
            this.f10994v = g0VarU.k(p098h.j.f29113R1, -1);
            this.f10998z = g0VarU.o(p098h.j.f29068I1);
            this.f10995w = g0VarU.n(p098h.j.f29073J1, 0);
            this.f10996x = g0VarU.o(p098h.j.f29083L1);
            String strO = g0VarU.o(p098h.j.f29078K1);
            this.f10997y = strO;
            boolean z10 = strO != null;
            if (z10 && this.f10995w == 0 && this.f10996x == null) {
                this.f10967A = (AbstractC1098b) e(strO, g.f10959f, g.this.f10961b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f10967A = null;
            }
            this.f10968B = g0VarU.p(p098h.j.f29093N1);
            this.f10969C = g0VarU.p(p098h.j.f29118S1);
            if (g0VarU.s(p098h.j.f29103P1)) {
                this.f10971E = N.e(g0VarU.k(p098h.j.f29103P1, -1), this.f10971E);
            } else {
                this.f10971E = null;
            }
            if (g0VarU.s(p098h.j.f29098O1)) {
                this.f10970D = g0VarU.c(p098h.j.f29098O1);
            } else {
                this.f10970D = null;
            }
            g0VarU.w();
            this.f10980h = false;
        }

        public void h() {
            this.f10974b = 0;
            this.f10975c = 0;
            this.f10976d = 0;
            this.f10977e = 0;
            this.f10978f = true;
            this.f10979g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f10958e = clsArr;
        f10959f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f10962c = context;
        Object[] objArr = {context};
        this.f10960a = objArr;
        this.f10961b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            AbstractC1098b abstractC1098b = bVar.f10967A;
                            if (abstractC1098b == null || !abstractC1098b.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f10963d == null) {
            this.f10963d = a(this.f10962c);
        }
        return this.f10963d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof F.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f10962c.getResources().getLayout(i10);
                    c(layout, Xml.asAttributeSet(layout), menu);
                    if (layout != null) {
                        layout.close();
                    }
                } catch (IOException e10) {
                    throw new InflateException("Error inflating menu XML", e10);
                }
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
