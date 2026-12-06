package cl.json;

import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f17251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f17252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f17253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f17255e;

    public f(ReadableArray readableArray, ArrayList arrayList, String str, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(readableArray, arrayList, bool, reactApplicationContext);
        this.f17254d = str;
    }

    private String a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    private String b(Uri uri) {
        return d.d(this.f17251a, uri, this.f17255e);
    }

    private boolean e(Uri uri) {
        if (uri.getScheme() == null || !uri.getScheme().equals("data")) {
            return false;
        }
        String strSubstring = uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";"));
        String str = this.f17254d;
        if (str == null) {
            this.f17254d = strSubstring;
            return true;
        }
        if (!str.equalsIgnoreCase(strSubstring) && this.f17254d.split("/")[0].equalsIgnoreCase(strSubstring.split("/")[0])) {
            this.f17254d = this.f17254d.split("/")[0].concat("/*");
            return true;
        }
        if (this.f17254d.equalsIgnoreCase(strSubstring)) {
            return true;
        }
        this.f17254d = "*/*";
        return true;
    }

    private boolean g(Uri uri) {
        if ((uri.getScheme() == null || !uri.getScheme().equals("content")) && !"file".equals(uri.getScheme())) {
            return false;
        }
        String strA = a(uri.toString());
        if (strA == null) {
            strA = a(b(uri));
        }
        if (strA == null) {
            strA = "*/*";
        }
        String str = this.f17254d;
        if (str == null) {
            this.f17254d = strA;
            return true;
        }
        if (!str.equalsIgnoreCase(strA) && this.f17254d.split("/")[0].equalsIgnoreCase(strA.split("/")[0])) {
            this.f17254d = this.f17254d.split("/")[0].concat("/*");
            return true;
        }
        if (this.f17254d.equalsIgnoreCase(strA)) {
            return true;
        }
        this.f17254d = "*/*";
        return true;
    }

    public String c() {
        String str = this.f17254d;
        return str == null ? "*/*" : str;
    }

    public ArrayList d() {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f17252b.size(); i10++) {
            Uri uri = (Uri) this.f17252b.get(i10);
            if (e(uri)) {
                String extensionFromMimeType = singleton.getExtensionFromMimeType(uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";")));
                String strSubstring = uri.getSchemeSpecificPart().substring(uri.getSchemeSpecificPart().indexOf(";base64,") + 8);
                String str = this.f17253c.size() >= i10 + 1 ? (String) this.f17253c.get(i10) : System.currentTimeMillis() + "." + extensionFromMimeType;
                try {
                    File file = new File(this.f17255e.booleanValue() ? this.f17251a.getCacheDir() : this.f17251a.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                    }
                    File file2 = new File(file, str);
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(Base64.decode(strSubstring, 0));
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    arrayList.add(d.a(this.f17251a, file2));
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            } else if (g(uri) && uri.getPath() != null) {
                if (this.f17253c.size() >= i10 + 1) {
                    arrayList.add(d.a(this.f17251a, new File(uri.getPath(), (String) this.f17253c.get(i10))));
                } else {
                    arrayList.add(d.a(this.f17251a, new File(uri.getPath())));
                }
            }
        }
        return arrayList;
    }

    public boolean f() {
        boolean z10 = true;
        for (Uri uri : this.f17252b) {
            z10 = e(uri) || g(uri);
            if (!z10) {
                break;
            }
        }
        return z10;
    }

    public f(ReadableArray readableArray, ArrayList arrayList, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f17252b = new ArrayList();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            String string = readableArray.getString(i10);
            if (string != null) {
                this.f17252b.add(Uri.parse(string));
            }
        }
        this.f17253c = arrayList;
        this.f17255e = bool;
        this.f17251a = reactApplicationContext;
    }
}
