package U2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import io.sentry.protocol.SentryStackFrame;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f7962g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private F f7963a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7964b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7965c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7966d = 96.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.r f7967e = new b.r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f7968f = new HashMap();

    static class A extends C0991z {
        A() {
        }

        @Override // U2.g.C0991z, U2.g.N
        String o() {
            return "polygon";
        }
    }

    static class B extends AbstractC0977l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C0981p f7969o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0981p f7970p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f7971q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C0981p f7972r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C0981p f7973s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C0981p f7974t;

        B() {
        }

        @Override // U2.g.N
        String o() {
            return "rect";
        }
    }

    static class E implements Cloneable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        Boolean f7976A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        Boolean f7977B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        O f7978C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        Float f7979D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        String f7980E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        a f7981F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        String f7982G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        O f7983H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        Float f7984I;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        O f7985Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        Float f7986R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        i f7987S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        e f7988T;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f7989a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        O f7990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f7991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Float f7992d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        O f7993e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Float f7994f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        C0981p f7995g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c f7996h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        d f7997i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Float f7998j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        C0981p[] f7999k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        C0981p f8000l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Float f8001m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        C0972f f8002n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        List f8003o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0981p f8004p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Integer f8005q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        b f8006r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        EnumC0170g f8007s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        h f8008t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        f f8009u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Boolean f8010v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        C0969c f8011w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f8012x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f8013y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        String f8014z;

        public enum a {
            NonZero,
            EvenOdd
        }

        public enum b {
            Normal,
            Italic,
            Oblique
        }

        public enum c {
            Butt,
            Round,
            Square
        }

        public enum d {
            Miter,
            Round,
            Bevel
        }

        public enum e {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        public enum f {
            Start,
            Middle,
            End
        }

        /* JADX INFO: renamed from: U2.g$E$g, reason: collision with other inner class name */
        public enum EnumC0170g {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        public enum h {
            LTR,
            RTL
        }

        public enum i {
            None,
            NonScalingStroke
        }

        E() {
        }

        static E a() {
            E e10 = new E();
            e10.f7989a = -1L;
            C0972f c0972f = C0972f.f8126b;
            e10.f7990b = c0972f;
            a aVar = a.NonZero;
            e10.f7991c = aVar;
            Float fValueOf = Float.valueOf(1.0f);
            e10.f7992d = fValueOf;
            e10.f7993e = null;
            e10.f7994f = fValueOf;
            e10.f7995g = new C0981p(1.0f);
            e10.f7996h = c.Butt;
            e10.f7997i = d.Miter;
            e10.f7998j = Float.valueOf(4.0f);
            e10.f7999k = null;
            e10.f8000l = new C0981p(0.0f);
            e10.f8001m = fValueOf;
            e10.f8002n = c0972f;
            e10.f8003o = null;
            e10.f8004p = new C0981p(12.0f, d0.pt);
            e10.f8005q = 400;
            e10.f8006r = b.Normal;
            e10.f8007s = EnumC0170g.None;
            e10.f8008t = h.LTR;
            e10.f8009u = f.Start;
            Boolean bool = Boolean.TRUE;
            e10.f8010v = bool;
            e10.f8011w = null;
            e10.f8012x = null;
            e10.f8013y = null;
            e10.f8014z = null;
            e10.f7976A = bool;
            e10.f7977B = bool;
            e10.f7978C = c0972f;
            e10.f7979D = fValueOf;
            e10.f7980E = null;
            e10.f7981F = aVar;
            e10.f7982G = null;
            e10.f7983H = null;
            e10.f7984I = fValueOf;
            e10.f7985Q = null;
            e10.f7986R = fValueOf;
            e10.f7987S = i.None;
            e10.f7988T = e.auto;
            return e10;
        }

        void b(boolean z10) {
            Boolean bool = Boolean.TRUE;
            this.f7976A = bool;
            if (!z10) {
                bool = Boolean.FALSE;
            }
            this.f8010v = bool;
            this.f8011w = null;
            this.f7980E = null;
            this.f8001m = Float.valueOf(1.0f);
            this.f7978C = C0972f.f8126b;
            this.f7979D = Float.valueOf(1.0f);
            this.f7982G = null;
            this.f7983H = null;
            this.f7984I = Float.valueOf(1.0f);
            this.f7985Q = null;
            this.f7986R = Float.valueOf(1.0f);
            this.f7987S = i.None;
        }

        protected Object clone() {
            E e10 = (E) super.clone();
            C0981p[] c0981pArr = this.f7999k;
            if (c0981pArr != null) {
                e10.f7999k = (C0981p[]) c0981pArr.clone();
            }
            return e10;
        }
    }

    static class F extends R {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f8050q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C0981p f8051r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C0981p f8052s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C0981p f8053t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public String f8054u;

        F() {
        }

        @Override // U2.g.N
        String o() {
            return "svg";
        }
    }

    interface G {
        Set b();

        String c();

        void d(Set set);

        void f(Set set);

        Set g();

        void i(Set set);

        void j(Set set);

        void k(String str);

        Set m();

        Set n();
    }

    static abstract class H extends K implements J, G {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        List f8055i = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Set f8056j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        String f8057k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Set f8058l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Set f8059m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Set f8060n = null;

        H() {
        }

        @Override // U2.g.J
        public List a() {
            return this.f8055i;
        }

        @Override // U2.g.G
        public Set b() {
            return null;
        }

        @Override // U2.g.G
        public String c() {
            return this.f8057k;
        }

        @Override // U2.g.G
        public void d(Set set) {
            this.f8060n = set;
        }

        @Override // U2.g.G
        public void f(Set set) {
            this.f8056j = set;
        }

        @Override // U2.g.G
        public Set g() {
            return this.f8056j;
        }

        @Override // U2.g.J
        public void h(N n10) {
            this.f8055i.add(n10);
        }

        @Override // U2.g.G
        public void i(Set set) {
            this.f8058l = set;
        }

        @Override // U2.g.G
        public void j(Set set) {
            this.f8059m = set;
        }

        @Override // U2.g.G
        public void k(String str) {
            this.f8057k = str;
        }

        @Override // U2.g.G
        public Set m() {
            return this.f8059m;
        }

        @Override // U2.g.G
        public Set n() {
            return this.f8060n;
        }
    }

    static abstract class I extends K implements G {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Set f8061i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f8062j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Set f8063k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Set f8064l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Set f8065m = null;

        I() {
        }

        @Override // U2.g.G
        public Set b() {
            return this.f8063k;
        }

        @Override // U2.g.G
        public String c() {
            return this.f8062j;
        }

        @Override // U2.g.G
        public void d(Set set) {
            this.f8065m = set;
        }

        @Override // U2.g.G
        public void f(Set set) {
            this.f8061i = set;
        }

        @Override // U2.g.G
        public Set g() {
            return this.f8061i;
        }

        @Override // U2.g.G
        public void i(Set set) {
            this.f8063k = set;
        }

        @Override // U2.g.G
        public void j(Set set) {
            this.f8064l = set;
        }

        @Override // U2.g.G
        public void k(String str) {
            this.f8062j = str;
        }

        @Override // U2.g.G
        public Set m() {
            return this.f8064l;
        }

        @Override // U2.g.G
        public Set n() {
            return this.f8065m;
        }
    }

    interface J {
        List a();

        void h(N n10);
    }

    static abstract class K extends L {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0968b f8066h = null;

        K() {
        }
    }

    static abstract class L extends N {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f8067c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Boolean f8068d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        E f8069e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        E f8070f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List f8071g = null;

        L() {
        }

        public String toString() {
            return o();
        }
    }

    static class M extends AbstractC0975j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C0981p f8072m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        C0981p f8073n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C0981p f8074o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0981p f8075p;

        M() {
        }

        @Override // U2.g.N
        String o() {
            return "linearGradient";
        }
    }

    static class N {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f8076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        J f8077b;

        N() {
        }

        abstract String o();
    }

    static abstract class O implements Cloneable {
        O() {
        }
    }

    static abstract class P extends H {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        e f8078o = null;

        P() {
        }
    }

    static class Q extends AbstractC0975j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C0981p f8079m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        C0981p f8080n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C0981p f8081o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0981p f8082p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f8083q;

        Q() {
        }

        @Override // U2.g.N
        String o() {
            return "radialGradient";
        }
    }

    static abstract class R extends P {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0968b f8084p;

        R() {
        }
    }

    static class S extends C0978m {
        S() {
        }

        @Override // U2.g.C0978m, U2.g.N
        String o() {
            return "switch";
        }
    }

    static class T extends R implements InterfaceC0985t {
        T() {
        }

        @Override // U2.g.N
        String o() {
            return SentryStackFrame.JsonKeys.SYMBOL;
        }
    }

    static class U extends Y implements X {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f8085o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private b0 f8086p;

        U() {
        }

        @Override // U2.g.X
        public b0 e() {
            return this.f8086p;
        }

        @Override // U2.g.N
        String o() {
            return "tref";
        }

        public void p(b0 b0Var) {
            this.f8086p = b0Var;
        }
    }

    static class V extends a0 implements X {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private b0 f8087s;

        V() {
        }

        @Override // U2.g.X
        public b0 e() {
            return this.f8087s;
        }

        @Override // U2.g.N
        String o() {
            return "tspan";
        }

        public void p(b0 b0Var) {
            this.f8087s = b0Var;
        }
    }

    static class W extends a0 implements b0, InterfaceC0979n {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Matrix f8088s;

        W() {
        }

        @Override // U2.g.InterfaceC0979n
        public void l(Matrix matrix) {
            this.f8088s = matrix;
        }

        @Override // U2.g.N
        String o() {
            return "text";
        }
    }

    interface X {
        b0 e();
    }

    static abstract class Y extends H {
        Y() {
        }

        @Override // U2.g.H, U2.g.J
        public void h(N n10) throws j {
            if (n10 instanceof X) {
                this.f8055i.add(n10);
                return;
            }
            throw new j("Text content elements cannot contain " + n10 + " elements.");
        }
    }

    static class Z extends Y implements X {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f8089o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0981p f8090p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private b0 f8091q;

        Z() {
        }

        @Override // U2.g.X
        public b0 e() {
            return this.f8091q;
        }

        @Override // U2.g.N
        String o() {
            return "textPath";
        }

        public void p(b0 b0Var) {
            this.f8091q = b0Var;
        }
    }

    /* JADX INFO: renamed from: U2.g$a, reason: case insensitive filesystem */
    static /* synthetic */ class C0967a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8092a;

        static {
            int[] iArr = new int[d0.values().length];
            f8092a = iArr;
            try {
                iArr[d0.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8092a[d0.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8092a[d0.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8092a[d0.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8092a[d0.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8092a[d0.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8092a[d0.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8092a[d0.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8092a[d0.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static abstract class a0 extends Y {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        List f8093o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        List f8094p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        List f8095q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        List f8096r;

        a0() {
        }
    }

    interface b0 {
    }

    /* JADX INFO: renamed from: U2.g$c, reason: case insensitive filesystem */
    static class C0969c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C0981p f8101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C0981p f8102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        C0981p f8103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        C0981p f8104d;

        C0969c(C0981p c0981p, C0981p c0981p2, C0981p c0981p3, C0981p c0981p4) {
            this.f8101a = c0981p;
            this.f8102b = c0981p2;
            this.f8103c = c0981p3;
            this.f8104d = c0981p4;
        }
    }

    static class c0 extends N implements X {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f8105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b0 f8106d;

        c0(String str) {
            this.f8105c = str;
        }

        @Override // U2.g.X
        public b0 e() {
            return this.f8106d;
        }

        public String toString() {
            return "TextChild: '" + this.f8105c + "'";
        }
    }

    /* JADX INFO: renamed from: U2.g$d, reason: case insensitive filesystem */
    static class C0970d extends AbstractC0977l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C0981p f8107o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0981p f8108p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f8109q;

        C0970d() {
        }

        @Override // U2.g.N
        String o() {
            return "circle";
        }
    }

    enum d0 {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* JADX INFO: renamed from: U2.g$e, reason: case insensitive filesystem */
    static class C0971e extends C0978m implements InterfaceC0985t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f8120p;

        C0971e() {
        }

        @Override // U2.g.C0978m, U2.g.N
        String o() {
            return "clipPath";
        }
    }

    static class e0 extends C0978m {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f8121p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f8122q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C0981p f8123r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C0981p f8124s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C0981p f8125t;

        e0() {
        }

        @Override // U2.g.C0978m, U2.g.N
        String o() {
            return "use";
        }
    }

    /* JADX INFO: renamed from: U2.g$f, reason: case insensitive filesystem */
    static class C0972f extends O {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final C0972f f8126b = new C0972f(-16777216);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final C0972f f8127c = new C0972f(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8128a;

        C0972f(int i10) {
            this.f8128a = i10;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f8128a));
        }
    }

    static class f0 extends R implements InterfaceC0985t {
        f0() {
        }

        @Override // U2.g.N
        String o() {
            return "view";
        }
    }

    /* JADX INFO: renamed from: U2.g$g, reason: collision with other inner class name */
    static class C0171g extends O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static C0171g f8129a = new C0171g();

        private C0171g() {
        }

        static C0171g a() {
            return f8129a;
        }
    }

    /* JADX INFO: renamed from: U2.g$h, reason: case insensitive filesystem */
    static class C0973h extends C0978m implements InterfaceC0985t {
        C0973h() {
        }

        @Override // U2.g.C0978m, U2.g.N
        String o() {
            return "defs";
        }
    }

    /* JADX INFO: renamed from: U2.g$i, reason: case insensitive filesystem */
    static class C0974i extends AbstractC0977l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C0981p f8130o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0981p f8131p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f8132q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C0981p f8133r;

        C0974i() {
        }

        @Override // U2.g.N
        String o() {
            return "ellipse";
        }
    }

    /* JADX INFO: renamed from: U2.g$j, reason: case insensitive filesystem */
    static abstract class AbstractC0975j extends L implements J {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List f8134h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Boolean f8135i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Matrix f8136j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        EnumC0976k f8137k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f8138l;

        AbstractC0975j() {
        }

        @Override // U2.g.J
        public List a() {
            return this.f8134h;
        }

        @Override // U2.g.J
        public void h(N n10) throws j {
            if (n10 instanceof D) {
                this.f8134h.add(n10);
                return;
            }
            throw new j("Gradient elements cannot contain " + n10 + " elements.");
        }
    }

    /* JADX INFO: renamed from: U2.g$k, reason: case insensitive filesystem */
    enum EnumC0976k {
        pad,
        reflect,
        repeat
    }

    /* JADX INFO: renamed from: U2.g$l, reason: case insensitive filesystem */
    static abstract class AbstractC0977l extends I implements InterfaceC0979n {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Matrix f8143n;

        AbstractC0977l() {
        }

        @Override // U2.g.InterfaceC0979n
        public void l(Matrix matrix) {
            this.f8143n = matrix;
        }
    }

    /* JADX INFO: renamed from: U2.g$m, reason: case insensitive filesystem */
    static class C0978m extends H implements InterfaceC0979n {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Matrix f8144o;

        C0978m() {
        }

        @Override // U2.g.InterfaceC0979n
        public void l(Matrix matrix) {
            this.f8144o = matrix;
        }

        @Override // U2.g.N
        String o() {
            return "group";
        }
    }

    /* JADX INFO: renamed from: U2.g$n, reason: case insensitive filesystem */
    interface InterfaceC0979n {
        void l(Matrix matrix);
    }

    /* JADX INFO: renamed from: U2.g$o, reason: case insensitive filesystem */
    static class C0980o extends P implements InterfaceC0979n {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f8145p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f8146q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C0981p f8147r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C0981p f8148s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C0981p f8149t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Matrix f8150u;

        C0980o() {
        }

        @Override // U2.g.InterfaceC0979n
        public void l(Matrix matrix) {
            this.f8150u = matrix;
        }

        @Override // U2.g.N
        String o() {
            return "image";
        }
    }

    /* JADX INFO: renamed from: U2.g$q, reason: case insensitive filesystem */
    static class C0982q extends AbstractC0977l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C0981p f8153o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C0981p f8154p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f8155q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C0981p f8156r;

        C0982q() {
        }

        @Override // U2.g.N
        String o() {
            return "line";
        }
    }

    /* JADX INFO: renamed from: U2.g$r, reason: case insensitive filesystem */
    static class C0983r extends R implements InterfaceC0985t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f8157q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C0981p f8158r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C0981p f8159s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C0981p f8160t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        C0981p f8161u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Float f8162v;

        C0983r() {
        }

        @Override // U2.g.N
        String o() {
            return "marker";
        }
    }

    /* JADX INFO: renamed from: U2.g$s, reason: case insensitive filesystem */
    static class C0984s extends H implements InterfaceC0985t {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f8163o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f8164p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C0981p f8165q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C0981p f8166r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C0981p f8167s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C0981p f8168t;

        C0984s() {
        }

        @Override // U2.g.N
        String o() {
            return "mask";
        }
    }

    /* JADX INFO: renamed from: U2.g$t, reason: case insensitive filesystem */
    interface InterfaceC0985t {
    }

    /* JADX INFO: renamed from: U2.g$u, reason: case insensitive filesystem */
    static class C0986u extends O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f8169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        O f8170b;

        C0986u(String str, O o10) {
            this.f8169a = str;
            this.f8170b = o10;
        }

        public String toString() {
            return this.f8169a + " " + this.f8170b;
        }
    }

    /* JADX INFO: renamed from: U2.g$v, reason: case insensitive filesystem */
    static class C0987v extends AbstractC0977l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C0988w f8171o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Float f8172p;

        C0987v() {
        }

        @Override // U2.g.N
        String o() {
            return "path";
        }
    }

    /* JADX INFO: renamed from: U2.g$w, reason: case insensitive filesystem */
    static class C0988w implements InterfaceC0989x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8174b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8176d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f8173a = new byte[8];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float[] f8175c = new float[16];

        C0988w() {
        }

        private void f(byte b10) {
            int i10 = this.f8174b;
            byte[] bArr = this.f8173a;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f8173a = bArr2;
            }
            byte[] bArr3 = this.f8173a;
            int i11 = this.f8174b;
            this.f8174b = i11 + 1;
            bArr3[i11] = b10;
        }

        private void g(int i10) {
            float[] fArr = this.f8175c;
            if (fArr.length < this.f8176d + i10) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f8175c = fArr2;
            }
        }

        @Override // U2.g.InterfaceC0989x
        public void a(float f10, float f11, float f12, float f13) {
            f((byte) 3);
            g(4);
            float[] fArr = this.f8175c;
            int i10 = this.f8176d;
            int i11 = i10 + 1;
            this.f8176d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f8176d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f8176d = i13;
            fArr[i12] = f12;
            this.f8176d = i10 + 4;
            fArr[i13] = f13;
        }

        @Override // U2.g.InterfaceC0989x
        public void b(float f10, float f11) {
            f((byte) 0);
            g(2);
            float[] fArr = this.f8175c;
            int i10 = this.f8176d;
            int i11 = i10 + 1;
            this.f8176d = i11;
            fArr[i10] = f10;
            this.f8176d = i10 + 2;
            fArr[i11] = f11;
        }

        @Override // U2.g.InterfaceC0989x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            f((byte) 2);
            g(6);
            float[] fArr = this.f8175c;
            int i10 = this.f8176d;
            int i11 = i10 + 1;
            this.f8176d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f8176d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f8176d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f8176d = i14;
            fArr[i13] = f13;
            int i15 = i10 + 5;
            this.f8176d = i15;
            fArr[i14] = f14;
            this.f8176d = i10 + 6;
            fArr[i15] = f15;
        }

        @Override // U2.g.InterfaceC0989x
        public void close() {
            f((byte) 8);
        }

        @Override // U2.g.InterfaceC0989x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            f((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
            g(5);
            float[] fArr = this.f8175c;
            int i10 = this.f8176d;
            int i11 = i10 + 1;
            this.f8176d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f8176d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f8176d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f8176d = i14;
            fArr[i13] = f13;
            this.f8176d = i10 + 5;
            fArr[i14] = f14;
        }

        @Override // U2.g.InterfaceC0989x
        public void e(float f10, float f11) {
            f((byte) 1);
            g(2);
            float[] fArr = this.f8175c;
            int i10 = this.f8176d;
            int i11 = i10 + 1;
            this.f8176d = i11;
            fArr[i10] = f10;
            this.f8176d = i10 + 2;
            fArr[i11] = f11;
        }

        void h(InterfaceC0989x interfaceC0989x) {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f8174b; i11++) {
                byte b10 = this.f8173a[i11];
                if (b10 == 0) {
                    float[] fArr = this.f8175c;
                    int i12 = i10 + 1;
                    float f10 = fArr[i10];
                    i10 += 2;
                    interfaceC0989x.b(f10, fArr[i12]);
                } else if (b10 == 1) {
                    float[] fArr2 = this.f8175c;
                    int i13 = i10 + 1;
                    float f11 = fArr2[i10];
                    i10 += 2;
                    interfaceC0989x.e(f11, fArr2[i13]);
                } else if (b10 == 2) {
                    float[] fArr3 = this.f8175c;
                    interfaceC0989x.c(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3], fArr3[i10 + 4], fArr3[i10 + 5]);
                    i10 += 6;
                } else if (b10 == 3) {
                    float[] fArr4 = this.f8175c;
                    float f12 = fArr4[i10];
                    float f13 = fArr4[i10 + 1];
                    int i14 = i10 + 3;
                    float f14 = fArr4[i10 + 2];
                    i10 += 4;
                    interfaceC0989x.a(f12, f13, f14, fArr4[i14]);
                } else if (b10 != 8) {
                    boolean z10 = (b10 & 2) != 0;
                    boolean z11 = (b10 & 1) != 0;
                    float[] fArr5 = this.f8175c;
                    interfaceC0989x.d(fArr5[i10], fArr5[i10 + 1], fArr5[i10 + 2], z10, z11, fArr5[i10 + 3], fArr5[i10 + 4]);
                    i10 += 5;
                } else {
                    interfaceC0989x.close();
                }
            }
        }

        boolean i() {
            return this.f8174b == 0;
        }
    }

    /* JADX INFO: renamed from: U2.g$x, reason: case insensitive filesystem */
    interface InterfaceC0989x {
        void a(float f10, float f11, float f12, float f13);

        void b(float f10, float f11);

        void c(float f10, float f11, float f12, float f13, float f14, float f15);

        void close();

        void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14);

        void e(float f10, float f11);
    }

    /* JADX INFO: renamed from: U2.g$y, reason: case insensitive filesystem */
    static class C0990y extends R implements InterfaceC0985t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Boolean f8177q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Boolean f8178r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Matrix f8179s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C0981p f8180t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        C0981p f8181u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        C0981p f8182v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        C0981p f8183w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f8184x;

        C0990y() {
        }

        @Override // U2.g.N
        String o() {
            return "pattern";
        }
    }

    /* JADX INFO: renamed from: U2.g$z, reason: case insensitive filesystem */
    static class C0991z extends AbstractC0977l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float[] f8185o;

        C0991z() {
        }

        @Override // U2.g.N
        String o() {
            return "polyline";
        }
    }

    g() {
    }

    private String c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private L e(J j10, String str) {
        L lE;
        L l10 = (L) j10;
        if (str.equals(l10.f8067c)) {
            return l10;
        }
        for (Object obj : j10.a()) {
            if (obj instanceof L) {
                L l11 = (L) obj;
                if (str.equals(l11.f8067c)) {
                    return l11;
                }
                if ((obj instanceof J) && (lE = e((J) obj, str)) != null) {
                    return lE;
                }
            }
        }
        return null;
    }

    static i g() {
        return null;
    }

    public static g h(InputStream inputStream) {
        return new k().z(inputStream, f7962g);
    }

    void a(b.r rVar) {
        this.f7967e.b(rVar);
    }

    void b() {
        this.f7967e.e(b.u.RenderOptions);
    }

    List d() {
        return this.f7967e.c();
    }

    L f(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f7963a.f8067c)) {
            return this.f7963a;
        }
        if (this.f7968f.containsKey(str)) {
            return (L) this.f7968f.get(str);
        }
        L lE = e(this.f7963a, str);
        this.f7968f.put(str, lE);
        return lE;
    }

    F i() {
        return this.f7963a;
    }

    boolean j() {
        return !this.f7967e.d();
    }

    public Picture k() {
        return m(null);
    }

    public Picture l(int i10, int i11, f fVar) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i10, i11);
        if (fVar == null || fVar.f7961f == null) {
            fVar = fVar == null ? new f() : new f(fVar);
            fVar.g(0.0f, 0.0f, i10, i11);
        }
        new h(canvasBeginRecording, this.f7966d).G0(this, fVar);
        picture.endRecording();
        return picture;
    }

    public Picture m(f fVar) {
        C0981p c0981p;
        C0968b c0968b = (fVar == null || !fVar.e()) ? this.f7963a.f8084p : fVar.f7959d;
        if (fVar != null && fVar.f()) {
            return l((int) Math.ceil(fVar.f7961f.b()), (int) Math.ceil(fVar.f7961f.c()), fVar);
        }
        F f10 = this.f7963a;
        C0981p c0981p2 = f10.f8052s;
        if (c0981p2 != null) {
            d0 d0Var = c0981p2.f8152b;
            d0 d0Var2 = d0.percent;
            if (d0Var != d0Var2 && (c0981p = f10.f8053t) != null && c0981p.f8152b != d0Var2) {
                return l((int) Math.ceil(c0981p2.b(this.f7966d)), (int) Math.ceil(this.f7963a.f8053t.b(this.f7966d)), fVar);
            }
        }
        if (c0981p2 != null && c0968b != null) {
            float fB = c0981p2.b(this.f7966d);
            return l((int) Math.ceil(fB), (int) Math.ceil((c0968b.f8100d * fB) / c0968b.f8099c), fVar);
        }
        C0981p c0981p3 = f10.f8053t;
        if (c0981p3 == null || c0968b == null) {
            return l(512, 512, fVar);
        }
        float fB2 = c0981p3.b(this.f7966d);
        return l((int) Math.ceil((c0968b.f8099c * fB2) / c0968b.f8100d), (int) Math.ceil(fB2), fVar);
    }

    N n(String str) {
        if (str == null) {
            return null;
        }
        String strC = c(str);
        if (strC.length() <= 1 || !strC.startsWith("#")) {
            return null;
        }
        return f(strC.substring(1));
    }

    void o(String str) {
        this.f7965c = str;
    }

    public void p(float f10) {
        F f11 = this.f7963a;
        if (f11 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f11.f8053t = new C0981p(f10);
    }

    public void q(float f10) {
        F f11 = this.f7963a;
        if (f11 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f11.f8052s = new C0981p(f10);
    }

    void r(F f10) {
        this.f7963a = f10;
    }

    void s(String str) {
        this.f7964b = str;
    }

    /* JADX INFO: renamed from: U2.g$p, reason: case insensitive filesystem */
    static class C0981p implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f8151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d0 f8152b;

        C0981p(float f10, d0 d0Var) {
            this.f8151a = f10;
            this.f8152b = d0Var;
        }

        float a() {
            return this.f8151a;
        }

        float b(float f10) {
            int i10 = C0967a.f8092a[this.f8152b.ordinal()];
            if (i10 == 1) {
                return this.f8151a;
            }
            switch (i10) {
                case 4:
                    return this.f8151a * f10;
                case 5:
                    return (this.f8151a * f10) / 2.54f;
                case 6:
                    return (this.f8151a * f10) / 25.4f;
                case 7:
                    return (this.f8151a * f10) / 72.0f;
                case 8:
                    return (this.f8151a * f10) / 6.0f;
                default:
                    return this.f8151a;
            }
        }

        float c(h hVar) {
            if (this.f8152b != d0.percent) {
                return f(hVar);
            }
            C0968b c0968bS = hVar.S();
            if (c0968bS == null) {
                return this.f8151a;
            }
            float f10 = c0968bS.f8099c;
            float f11 = c0968bS.f8100d;
            if (f10 == f11) {
                return (this.f8151a * f10) / 100.0f;
            }
            return (this.f8151a * ((float) (Math.sqrt((f10 * f10) + (f11 * f11)) / 1.414213562373095d))) / 100.0f;
        }

        float e(h hVar, float f10) {
            return this.f8152b == d0.percent ? (this.f8151a * f10) / 100.0f : f(hVar);
        }

        float f(h hVar) {
            switch (C0967a.f8092a[this.f8152b.ordinal()]) {
                case 1:
                    return this.f8151a;
                case 2:
                    return this.f8151a * hVar.Q();
                case 3:
                    return this.f8151a * hVar.R();
                case 4:
                    return this.f8151a * hVar.T();
                case 5:
                    return (this.f8151a * hVar.T()) / 2.54f;
                case 6:
                    return (this.f8151a * hVar.T()) / 25.4f;
                case 7:
                    return (this.f8151a * hVar.T()) / 72.0f;
                case 8:
                    return (this.f8151a * hVar.T()) / 6.0f;
                case Spacing.BLOCK /* 9 */:
                    C0968b c0968bS = hVar.S();
                    return c0968bS == null ? this.f8151a : (this.f8151a * c0968bS.f8099c) / 100.0f;
                default:
                    return this.f8151a;
            }
        }

        float g(h hVar) {
            if (this.f8152b != d0.percent) {
                return f(hVar);
            }
            C0968b c0968bS = hVar.S();
            return c0968bS == null ? this.f8151a : (this.f8151a * c0968bS.f8100d) / 100.0f;
        }

        boolean h() {
            return this.f8151a < 0.0f;
        }

        boolean j() {
            return this.f8151a == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f8151a) + this.f8152b;
        }

        C0981p(float f10) {
            this.f8151a = f10;
            this.f8152b = d0.px;
        }
    }

    /* JADX INFO: renamed from: U2.g$b, reason: case insensitive filesystem */
    static class C0968b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f8097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f8100d;

        C0968b(float f10, float f11, float f12, float f13) {
            this.f8097a = f10;
            this.f8098b = f11;
            this.f8099c = f12;
            this.f8100d = f13;
        }

        static C0968b a(float f10, float f11, float f12, float f13) {
            return new C0968b(f10, f11, f12 - f10, f13 - f11);
        }

        float b() {
            return this.f8097a + this.f8099c;
        }

        float c() {
            return this.f8098b + this.f8100d;
        }

        void d(C0968b c0968b) {
            float f10 = c0968b.f8097a;
            if (f10 < this.f8097a) {
                this.f8097a = f10;
            }
            float f11 = c0968b.f8098b;
            if (f11 < this.f8098b) {
                this.f8098b = f11;
            }
            if (c0968b.b() > b()) {
                this.f8099c = c0968b.b() - this.f8097a;
            }
            if (c0968b.c() > c()) {
                this.f8100d = c0968b.c() - this.f8098b;
            }
        }

        public String toString() {
            return "[" + this.f8097a + " " + this.f8098b + " " + this.f8099c + " " + this.f8100d + "]";
        }

        C0968b(C0968b c0968b) {
            this.f8097a = c0968b.f8097a;
            this.f8098b = c0968b.f8098b;
            this.f8099c = c0968b.f8099c;
            this.f8100d = c0968b.f8100d;
        }
    }

    static class C extends L implements J {
        C() {
        }

        @Override // U2.g.J
        public List a() {
            return Collections.EMPTY_LIST;
        }

        @Override // U2.g.N
        String o() {
            return "solidColor";
        }

        @Override // U2.g.J
        public void h(N n10) {
        }
    }

    static class D extends L implements J {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Float f7975h;

        D() {
        }

        @Override // U2.g.J
        public List a() {
            return Collections.EMPTY_LIST;
        }

        @Override // U2.g.N
        String o() {
            return "stop";
        }

        @Override // U2.g.J
        public void h(N n10) {
        }
    }
}
