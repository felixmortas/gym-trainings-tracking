package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f23462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23464c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f23466e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ArrayDeque f23465d = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23467f = false;

    private Z(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f23462a = sharedPreferences;
        this.f23463b = str;
        this.f23464c = str2;
        this.f23466e = executor;
    }

    private boolean b(boolean z10) {
        if (z10 && !this.f23467f) {
            i();
        }
        return z10;
    }

    static Z c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        Z z10 = new Z(sharedPreferences, str, str2, executor);
        z10.d();
        return z10;
    }

    private void d() {
        synchronized (this.f23465d) {
            try {
                this.f23465d.clear();
                String string = this.f23462a.getString(this.f23463b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f23464c)) {
                    String[] strArrSplit = string.split(this.f23464c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f23465d.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        synchronized (this.f23465d) {
            this.f23462a.edit().putString(this.f23463b, g()).commit();
        }
    }

    private void i() {
        this.f23466e.execute(new Runnable() { // from class: com.google.firebase.messaging.Y
            @Override // java.lang.Runnable
            public final void run() {
                this.f23461a.h();
            }
        });
    }

    public String e() {
        String str;
        synchronized (this.f23465d) {
            str = (String) this.f23465d.peek();
        }
        return str;
    }

    public boolean f(Object obj) {
        boolean zB;
        synchronized (this.f23465d) {
            zB = b(this.f23465d.remove(obj));
        }
        return zB;
    }

    public String g() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f23465d.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(this.f23464c);
        }
        return sb2.toString();
    }
}
