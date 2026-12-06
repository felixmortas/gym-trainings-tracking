package com.facebook.react.modules.network;

import Cc.C0717h;
import Cc.H;
import Cc.InterfaceC0715f;
import Cc.X;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.amazon.a.a.o.b.f;
import com.facebook.react.common.ReactConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.zip.GZIPOutputStream;
import nc.C;
import nc.x;

/* JADX INFO: loaded from: classes.dex */
class RequestBodyUtil {
    private static final String CONTENT_ENCODING_GZIP = "gzip";
    private static final String NAME = "RequestBodyUtil";
    private static final String TEMP_FILE_SUFFIX = "temp";

    RequestBodyUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeQuietly(X x10) {
        try {
            x10.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static C create(final x xVar, final InputStream inputStream) {
        return new C() { // from class: com.facebook.react.modules.network.RequestBodyUtil.1
            @Override // nc.C
            public long contentLength() {
                try {
                    return inputStream.available();
                } catch (IOException unused) {
                    return 0L;
                }
            }

            @Override // nc.C
            public x contentType() {
                return xVar;
            }

            @Override // nc.C
            public void writeTo(InterfaceC0715f interfaceC0715f) {
                X xL = null;
                try {
                    xL = H.l(inputStream);
                    interfaceC0715f.z0(xL);
                } finally {
                    RequestBodyUtil.closeQuietly(xL);
                }
            }
        };
    }

    public static C createGzip(x xVar, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
            return C.create(xVar, byteArrayOutputStream.toByteArray());
        } catch (IOException unused) {
            return null;
        }
    }

    public static ProgressRequestBody createProgressRequest(C c10, ProgressListener progressListener) {
        return new ProgressRequestBody(c10, progressListener);
    }

    private static InputStream getDownloadFileInputStream(Context context, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile(NAME, TEMP_FILE_SUFFIX, context.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    if (readableByteChannelNewChannel != null) {
                        readableByteChannelNewChannel.close();
                    }
                    if (inputStreamOpenStream != null) {
                        inputStreamOpenStream.close();
                    }
                    fileOutputStream.close();
                    return fileInputStream;
                } catch (Throwable th) {
                    if (readableByteChannelNewChannel == null) {
                        throw th;
                    }
                    try {
                        readableByteChannelNewChannel.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                if (inputStreamOpenStream == null) {
                    throw th4;
                }
                try {
                    inputStreamOpenStream.close();
                    throw th4;
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            fileOutputStream.close();
            throw th6;
        }
    }

    public static C getEmptyBody(String str) {
        if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH")) {
            return C.create((x) null, C0717h.f1453e);
        }
        return null;
    }

    public static InputStream getFileInputStream(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            if (uri.getScheme().startsWith("http")) {
                return getDownloadFileInputStream(context, uri);
            }
            return str.startsWith("data:") ? new ByteArrayInputStream(Base64.decode(str.split(f.f17904a)[1], 0)) : context.getContentResolver().openInputStream(uri);
        } catch (Exception e10) {
            p298w3.a.n(ReactConstants.TAG, "Could not retrieve file for contentUri " + str, e10);
            return null;
        }
    }

    public static boolean isGzipEncoding(String str) {
        return CONTENT_ENCODING_GZIP.equalsIgnoreCase(str);
    }
}
