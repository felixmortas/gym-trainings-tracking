package com.facebook.react.modules.fresco;

import Rb.m;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.imagepipeline.image.d;
import com.facebook.imagepipeline.image.f;
import com.facebook.imagepipeline.image.h;
import java.util.List;
import kotlin.jvm.internal.q;
import p019b4.c;
import p143k4.a;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class XmlFormat {
    private static final String TAG = "XmlFormat";
    public static final XmlFormat INSTANCE = new XmlFormat();
    private static final c FORMAT = new c("XML", "xml");
    private static final byte[] BINARY_XML_HEADER = {3, 0, 8, 0};

    private static final class CloseableXmlImage extends f {
        private boolean closed;
        private final Drawable drawable;
        private final String name;

        public CloseableXmlImage(String name, Drawable drawable) {
            q.g(name, "name");
            q.g(drawable, "drawable");
            this.name = name;
            this.drawable = drawable;
        }

        @Override // com.facebook.imagepipeline.image.d, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.closed = true;
        }

        public final Drawable getDrawable() {
            return this.drawable;
        }

        @Override // com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.j
        public int getHeight() {
            Integer numValueOf = Integer.valueOf(this.drawable.getIntrinsicHeight());
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return 0;
        }

        public final String getName() {
            return this.name;
        }

        @Override // com.facebook.imagepipeline.image.d
        public int getSizeInBytes() {
            return getWidth() * getHeight() * 4;
        }

        @Override // com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.j
        public int getWidth() {
            Integer numValueOf = Integer.valueOf(this.drawable.getIntrinsicWidth());
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return 0;
        }

        @Override // com.facebook.imagepipeline.image.d
        public boolean isClosed() {
            return this.closed;
        }
    }

    private static final class XmlDrawableFactory implements a {
        @Override // p143k4.a
        public Drawable createDrawable(d image) {
            q.g(image, "image");
            return ((CloseableXmlImage) image).getDrawable();
        }

        @Override // p143k4.a
        public boolean supportsImageType(d image) {
            q.g(image, "image");
            return image instanceof CloseableXmlImage;
        }
    }

    private static final class XmlFormatChecker implements c.b {
        private final int headerSize = XmlFormat.BINARY_XML_HEADER.length;

        @Override // b4.c.b
        public c determineFormat(byte[] headerBytes, int i10) {
            q.g(headerBytes, "headerBytes");
            if (i10 < XmlFormat.BINARY_XML_HEADER.length) {
                return c.f16862d;
            }
            return p019b4.f.c(headerBytes, XmlFormat.BINARY_XML_HEADER) ? XmlFormat.FORMAT : c.f16862d;
        }

        @Override // b4.c.b
        public int getHeaderSize() {
            return this.headerSize;
        }
    }

    private static final class XmlFormatDecoder implements p130j4.c {
        private final Context context;

        public XmlFormatDecoder(Context context) {
            q.g(context, "context");
            this.context = context;
        }

        private final int parseImageSourceResourceId(Uri uri) {
            Integer numL;
            List<String> pathSegments = uri.getPathSegments();
            q.f(pathSegments, "getPathSegments(...)");
            String str = (String) AbstractC2399p.n0(pathSegments);
            if (str == null || (numL = m.l(str)) == null) {
                throw new IllegalStateException("Invalid resource id");
            }
            return numL.intValue();
        }

        @Override // p130j4.c
        public d decode(h encodedImage, int i10, com.facebook.imagepipeline.image.m qualityInfo, p075f4.d options) {
            q.g(encodedImage, "encodedImage");
            q.g(qualityInfo, "qualityInfo");
            q.g(options, "options");
            try {
                String strB0 = encodedImage.b0();
                if (strB0 == null) {
                    throw new IllegalStateException("No source in encoded image");
                }
                Uri uri = Uri.parse(strB0);
                q.d(uri);
                Drawable drawable = this.context.getApplicationContext().getResources().getDrawable(parseImageSourceResourceId(uri), null);
                q.d(drawable);
                return new CloseableXmlImage(strB0, drawable);
            } catch (Throwable th) {
                p298w3.a.n(XmlFormat.TAG, "Cannot decode xml " + th, th);
                return null;
            }
        }
    }

    private XmlFormat() {
    }

    public final j4.d.a addDecodingCapability(j4.d.a builder, Context context) {
        q.g(builder, "builder");
        q.g(context, "context");
        j4.d.a aVarC = builder.c(FORMAT, new XmlFormatChecker(), new XmlFormatDecoder(context));
        q.f(aVarC, "addDecodingCapability(...)");
        return aVarC;
    }

    public final a getDrawableFactory() {
        return new XmlDrawableFactory();
    }
}
