package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.facebook.react.uimanager.ViewProps;
import io.sentry.SentryLockReason;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f11376a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f11377b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f11378c = new Rect();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final boolean f11379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Method f11380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Field f11381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Field f11382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Field f11383e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Field f11384f;

        /* JADX WARN: Code duplicated, block: B:25:0x004c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z10;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", new Class[0]);
                try {
                    field = cls.getField("left");
                    try {
                        field2 = cls.getField("top");
                        try {
                            field3 = cls.getField(ViewProps.RIGHT);
                            try {
                                field4 = cls.getField(ViewProps.BOTTOM);
                                z10 = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z10 = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f11380b = method;
                            f11381c = field;
                            f11382d = field2;
                            f11383e = field3;
                            f11384f = field4;
                            f11379a = true;
                            return;
                        }
                        f11380b = null;
                        f11381c = null;
                        f11382d = null;
                        f11383e = null;
                        f11384f = null;
                        f11379a = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f11380b = method;
                            f11381c = field;
                            f11382d = field2;
                            f11383e = field3;
                            f11384f = field4;
                            f11379a = true;
                            return;
                        }
                        f11380b = null;
                        f11381c = null;
                        f11382d = null;
                        f11383e = null;
                        f11384f = null;
                        f11379a = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f11380b = method;
                            f11381c = field;
                            f11382d = field2;
                            f11383e = field3;
                            f11384f = field4;
                            f11379a = true;
                            return;
                        }
                        f11380b = null;
                        f11381c = null;
                        f11382d = null;
                        f11383e = null;
                        f11384f = null;
                        f11379a = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f11380b = method;
                        f11381c = field;
                        f11382d = field2;
                        f11383e = field3;
                        f11384f = field4;
                        f11379a = true;
                        return;
                    }
                    f11380b = null;
                    f11381c = null;
                    f11382d = null;
                    f11383e = null;
                    f11384f = null;
                    f11379a = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f11380b = method;
                        f11381c = field;
                        f11382d = field2;
                        f11383e = field3;
                        f11384f = field4;
                        f11379a = true;
                        return;
                    }
                    f11380b = null;
                    f11381c = null;
                    f11382d = null;
                    f11383e = null;
                    f11384f = null;
                    f11379a = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f11380b = method;
                        f11381c = field;
                        f11382d = field2;
                        f11383e = field3;
                        f11384f = field4;
                        f11379a = true;
                        return;
                    }
                    f11380b = null;
                    f11381c = null;
                    f11382d = null;
                    f11383e = null;
                    f11384f = null;
                    f11379a = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z10) {
                f11380b = method;
                f11381c = field;
                f11382d = field2;
                f11383e = field3;
                f11384f = field4;
                f11379a = true;
                return;
            }
            f11380b = null;
            f11381c = null;
            f11382d = null;
            f11383e = null;
            f11384f = null;
            f11379a = false;
        }

        static Rect a(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f11379a) {
                try {
                    Object objInvoke = f11380b.invoke(drawable, new Object[0]);
                    if (objInvoke != null) {
                        return new Rect(f11381c.getInt(objInvoke), f11382d.getInt(objInvoke), f11383e.getInt(objInvoke), f11384f.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return N.f11378c;
        }
    }

    static class b {
        static Insets a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    public static boolean a(Drawable drawable) {
        return true;
    }

    static void b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || i10 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        c(drawable);
    }

    private static void c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f11376a);
        } else {
            drawable.setState(f11377b);
        }
        drawable.setState(state);
    }

    public static Rect d(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return a.a(D.a.q(drawable));
        }
        Insets insetsA = b.a(drawable);
        return new Rect(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
    }

    public static PorterDuff.Mode e(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case SentryLockReason.ANY /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
