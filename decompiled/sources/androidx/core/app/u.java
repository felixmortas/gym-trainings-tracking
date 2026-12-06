package androidx.core.app;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f12860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence[] f12861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f12862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f12864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f12865g;

    static class a {
        public static RemoteInput a(u uVar) {
            Set setD;
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(uVar.i()).setLabel(uVar.h()).setChoices(uVar.e()).setAllowFreeFormInput(uVar.c()).addExtras(uVar.g());
            if (Build.VERSION.SDK_INT >= 26 && (setD = uVar.d()) != null) {
                Iterator it = setD.iterator();
                while (it.hasNext()) {
                    b.a(builderAddExtras, (String) it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.a(builderAddExtras, uVar.f());
            }
            return builderAddExtras.build();
        }

        static Bundle b(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    static class b {
        static RemoteInput.Builder a(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    static class c {
        static RemoteInput.Builder a(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12866a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f12869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence[] f12870e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f12867b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Bundle f12868c = new Bundle();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f12871f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f12872g = 0;

        public d(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f12866a = str;
        }

        public u a() {
            return new u(this.f12866a, this.f12869d, this.f12870e, this.f12871f, this.f12872g, this.f12868c, this.f12867b);
        }

        public d b(boolean z10) {
            this.f12871f = z10;
            return this;
        }

        public d c(CharSequence[] charSequenceArr) {
            this.f12870e = charSequenceArr;
            return this;
        }

        public d d(int i10) {
            this.f12872g = i10;
            return this;
        }

        public d e(CharSequence charSequence) {
            this.f12869d = charSequence;
            return this;
        }
    }

    u(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set set) {
        this.f12859a = str;
        this.f12860b = charSequence;
        this.f12861c = charSequenceArr;
        this.f12862d = z10;
        this.f12863e = i10;
        this.f12864f = bundle;
        this.f12865g = set;
        if (f() == 2 && !c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    static RemoteInput a(u uVar) {
        return a.a(uVar);
    }

    static RemoteInput[] b(u[] uVarArr) {
        if (uVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[uVarArr.length];
        for (int i10 = 0; i10 < uVarArr.length; i10++) {
            remoteInputArr[i10] = a(uVarArr[i10]);
        }
        return remoteInputArr;
    }

    public static Bundle j(Intent intent) {
        return a.b(intent);
    }

    public boolean c() {
        return this.f12862d;
    }

    public Set d() {
        return this.f12865g;
    }

    public CharSequence[] e() {
        return this.f12861c;
    }

    public int f() {
        return this.f12863e;
    }

    public Bundle g() {
        return this.f12864f;
    }

    public CharSequence h() {
        return this.f12860b;
    }

    public String i() {
        return this.f12859a;
    }

    public boolean k() {
        if (c()) {
            return false;
        }
        return ((e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
