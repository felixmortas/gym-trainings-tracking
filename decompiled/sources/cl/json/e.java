package cl.json;

import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f17245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f17247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f17249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f17250f;

    public e(String str, String str2, String str3, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(str, str3, bool, reactApplicationContext);
        this.f17248d = str2;
    }

    private String a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    private String b(Uri uri) {
        return d.d(this.f17245a, uri, this.f17250f);
    }

    private boolean e() {
        if (this.f17247c.getScheme() == null || !this.f17247c.getScheme().equals("data")) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        for (char c10 : this.f17247c.toString().substring(5).toCharArray()) {
            if (c10 == ';') {
                break;
            }
            sb2.append(c10);
        }
        this.f17248d = sb2.toString();
        return true;
    }

    private boolean g() {
        if (this.f17247c.getScheme() == null || !(this.f17247c.getScheme().equals("content") || this.f17247c.getScheme().equals("file"))) {
            return false;
        }
        if (this.f17248d != null) {
            return true;
        }
        String strA = a(this.f17247c.toString());
        this.f17248d = strA;
        if (strA == null) {
            String strB = b(this.f17247c);
            if (strB == null) {
                return false;
            }
            this.f17248d = a(strB);
        }
        if (this.f17248d == null) {
            this.f17248d = "*/*";
        }
        return true;
    }

    public String c() {
        String str = this.f17248d;
        return str == null ? "*/*" : str;
    }

    public Uri d() {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(c());
        if (e()) {
            String strSubstring = this.f17247c.toString().substring(this.f17248d.length() + 13);
            String str = this.f17249e;
            if (str == null) {
                str = System.nanoTime() + "";
            }
            try {
                File file = new File(this.f17250f.booleanValue() ? this.f17245a.getCacheDir() : this.f17245a.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                if (!file.exists() && !file.mkdirs()) {
                    throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                }
                File file2 = new File(file, str + "." + extensionFromMimeType);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                fileOutputStream.write(Base64.decode(strSubstring, 0));
                fileOutputStream.flush();
                fileOutputStream.close();
                return d.a(this.f17245a, file2);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        } else if (g()) {
            Uri uri = Uri.parse(this.f17246b);
            if (uri.getPath() == null) {
                return null;
            }
            return d.a(this.f17245a, new File(uri.getPath()));
        }
        return null;
    }

    public boolean f() {
        return e() || g();
    }

    public e(String str, String str2, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f17246b = str;
        this.f17247c = Uri.parse(str);
        this.f17249e = str2;
        this.f17250f = bool;
        this.f17245a = reactApplicationContext;
    }
}
