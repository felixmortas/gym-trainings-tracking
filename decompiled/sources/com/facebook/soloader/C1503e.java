package com.facebook.soloader;

import android.os.StrictMode;
import com.facebook.hermes.intl.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.soloader.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1503e extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f20538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected q f20539b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Set f20540c = null;

    public C1503e(String str) {
        this.f20538a = str;
    }

    static String g(String str) {
        if (Constants.SENSITIVITY_BASE.equals(str)) {
            return SoLoader.f20518d.getApplicationInfo().sourceDir;
        }
        String[] strArr = SoLoader.f20518d.getApplicationInfo().splitSourceDirs;
        if (strArr == null) {
            throw new IllegalStateException("No splits avaiable");
        }
        String str2 = "split_" + str + ".apk";
        for (String str3 : strArr) {
            if (str3.endsWith(str2)) {
                return str3;
            }
        }
        throw new IllegalStateException("Could not find " + str + " split");
    }

    @Override // com.facebook.soloader.E
    public String c() {
        return "DirectSplitSoSource";
    }

    @Override // com.facebook.soloader.E
    public int d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        Set set = this.f20540c;
        if (set == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (set.contains(str)) {
            return h(str, i10);
        }
        return 0;
    }

    @Override // com.facebook.soloader.E
    protected void e(int i10) throws IOException {
        InputStream inputStreamOpen = SoLoader.f20518d.getAssets().open(this.f20538a + ".soloader-manifest");
        try {
            this.f20539b = q.b(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            this.f20540c = new HashSet(this.f20539b.f20568b);
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String f(String str) {
        Set set = this.f20540c;
        if (set == null || this.f20539b == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (!set.contains(str)) {
            return null;
        }
        return g(this.f20538a) + "!/lib/" + this.f20539b.f20567a + "/" + str;
    }

    protected int h(String str, int i10) {
        String strF = f(str);
        strF.getClass();
        System.load(strF);
        return 1;
    }
}
