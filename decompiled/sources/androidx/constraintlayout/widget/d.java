package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f12179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12180b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12181c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray f12182d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray f12183e = new SparseArray();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f12185b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        e f12187d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f12186c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f12402R4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f12408S4) {
                    this.f12184a = typedArrayObtainStyledAttributes.getResourceId(index, this.f12184a);
                } else if (index == i.f12414T4) {
                    this.f12186c = typedArrayObtainStyledAttributes.getResourceId(index, this.f12186c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f12186c);
                    context.getResources().getResourceName(this.f12186c);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f12187d = eVar;
                        eVar.e(context, this.f12186c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f12185b.add(bVar);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f12188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f12189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f12190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f12191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        e f12193f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f12188a = Float.NaN;
            this.f12189b = Float.NaN;
            this.f12190c = Float.NaN;
            this.f12191d = Float.NaN;
            this.f12192e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f12548n5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f12555o5) {
                    this.f12192e = typedArrayObtainStyledAttributes.getResourceId(index, this.f12192e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f12192e);
                    context.getResources().getResourceName(this.f12192e);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f12193f = eVar;
                        eVar.e(context, this.f12192e);
                    }
                } else if (index == i.f12562p5) {
                    this.f12191d = typedArrayObtainStyledAttributes.getDimension(index, this.f12191d);
                } else if (index == i.f12569q5) {
                    this.f12189b = typedArrayObtainStyledAttributes.getDimension(index, this.f12189b);
                } else if (index == i.f12576r5) {
                    this.f12190c = typedArrayObtainStyledAttributes.getDimension(index, this.f12190c);
                } else if (index == i.f12583s5) {
                    this.f12188a = typedArrayObtainStyledAttributes.getDimension(index, this.f12188a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    d(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f12179a = constraintLayout;
        a(context, i10);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(Context context, int i10) {
        byte b10;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b10 = 4;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 != 0 && b10 != 1) {
                        if (b10 == 2) {
                            aVar = new a(context, xml);
                            this.f12182d.put(aVar.f12184a, aVar);
                        } else if (b10 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (b10 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        e eVar = new e();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if ("id".equals(xmlPullParser.getAttributeName(i10))) {
                String attributeValue = xmlPullParser.getAttributeValue(i10);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                eVar.l(context, xmlPullParser);
                this.f12183e.put(identifier, eVar);
                return;
            }
        }
    }

    public void c(f fVar) {
    }
}
