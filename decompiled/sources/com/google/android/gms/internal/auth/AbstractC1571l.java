package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1571l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static HashMap f21300f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Object f21305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f21306l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f21295a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f21296b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f21297c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f21298d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f21299e = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final HashMap f21301g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final HashMap f21302h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final HashMap f21303i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final HashMap f21304j = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String[] f21307m = new String[0];

    public static String a(ContentResolver contentResolver, String str, String str2) {
        synchronized (AbstractC1571l.class) {
            try {
                String str3 = null;
                if (f21300f == null) {
                    f21299e.set(false);
                    f21300f = new HashMap();
                    f21305k = new Object();
                    f21306l = false;
                    contentResolver.registerContentObserver(f21295a, true, new C1568k(null));
                } else if (f21299e.getAndSet(false)) {
                    f21300f.clear();
                    f21301g.clear();
                    f21302h.clear();
                    f21303i.clear();
                    f21304j.clear();
                    f21305k = new Object();
                    f21306l = false;
                }
                Object obj = f21305k;
                if (f21300f.containsKey(str)) {
                    String str4 = (String) f21300f.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                int length = f21307m.length;
                Cursor cursorQuery = contentResolver.query(f21295a, null, null, new String[]{str}, null);
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (!cursorQuery.moveToFirst()) {
                        c(obj, str, null);
                        return null;
                    }
                    String string = cursorQuery.getString(1);
                    if (string != null && string.equals(null)) {
                        string = null;
                    }
                    c(obj, str, string);
                    return string != null ? string : null;
                } finally {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void c(Object obj, String str, String str2) {
        synchronized (AbstractC1571l.class) {
            try {
                if (obj == f21305k) {
                    f21300f.put(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
