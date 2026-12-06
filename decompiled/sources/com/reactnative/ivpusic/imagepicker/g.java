package com.reactnative.ivpusic.imagepicker;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
abstract class g {
    private static String a(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        Throwable th;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data", "_display_name"}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex("_data");
                        if ((columnIndex > -1 ? cursorQuery.getString(columnIndex) : null) != null) {
                            String string = cursorQuery.getString(columnIndex);
                            cursorQuery.close();
                            return string;
                        }
                        String absolutePath = d(context, cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name")), uri).getAbsolutePath();
                        cursorQuery.close();
                        return absolutePath;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static String b(Context context, Uri uri) {
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            return c(uri) ? uri.getLastPathSegment() : a(context, uri, null, null);
        }
        if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return null;
    }

    private static boolean c(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    private static File d(Context context, String str, Uri uri) {
        String str2 = context.getCacheDir() + "/react-native-image-crop-picker";
        new File(str2).mkdir();
        File file = new File(new File(str2), str.substring(str.lastIndexOf(47) + 1));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[8192];
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            while (true) {
                int i10 = inputStreamOpenInputStream.read(bArr, 0, 8192);
                if (i10 <= 0) {
                    fileOutputStream.close();
                    inputStreamOpenInputStream.close();
                    return file;
                }
                fileOutputStream.write(bArr, 0, i10);
                fileOutputStream.flush();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return file;
        }
    }
}
