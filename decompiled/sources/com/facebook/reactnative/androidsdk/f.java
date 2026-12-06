package com.facebook.reactnative.androidsdk;

import S4.g;
import S4.j;
import S4.k;
import S4.m;
import S4.n;
import android.net.Uri;
import com.facebook.C1378a;
import com.facebook.EnumC1420l;
import com.facebook.a0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import io.sentry.protocol.App;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static WritableMap a(C1378a c1378a) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("accessToken", c1378a.E());
        writableMapCreateMap.putString("applicationID", c1378a.o());
        writableMapCreateMap.putString("userID", c1378a.F());
        writableMapCreateMap.putArray(App.JsonKeys.APP_PERMISSIONS, Arguments.fromJavaArgs(q(c1378a.C())));
        writableMapCreateMap.putArray("declinedPermissions", Arguments.fromJavaArgs(q(c1378a.x())));
        writableMapCreateMap.putArray("expiredPermissions", Arguments.fromJavaArgs(q(c1378a.y())));
        writableMapCreateMap.putString("accessTokenSource", c1378a.D().name());
        writableMapCreateMap.putDouble("expirationTime", c1378a.z().getTime());
        writableMapCreateMap.putDouble("lastRefreshTime", c1378a.B().getTime());
        writableMapCreateMap.putDouble("dataAccessExpirationTime", c1378a.w().getTime());
        return writableMapCreateMap;
    }

    private static void b(S4.e.a aVar, ReadableMap readableMap) {
        if (readableMap.hasKey("commonParameters")) {
            ReadableMap map = readableMap.getMap("commonParameters");
            aVar.j(map.hasKey("peopleIds") ? p(map.getArray("peopleIds")) : null);
            aVar.k(k(map, "placeId"));
            aVar.l(k(map, "ref"));
            if (map.hasKey("hashtag")) {
                aVar.m(new S4.f.a().e(map.getString("hashtag")).a());
            }
        }
    }

    public static C1378a c(ReadableMap readableMap) {
        String string = readableMap.getString("accessToken");
        String string2 = readableMap.getString("applicationID");
        String string3 = readableMap.getString("userID");
        Date date = null;
        List listP = (!readableMap.hasKey(App.JsonKeys.APP_PERMISSIONS) || readableMap.isNull(App.JsonKeys.APP_PERMISSIONS)) ? null : p(readableMap.getArray(App.JsonKeys.APP_PERMISSIONS));
        List listP2 = (!readableMap.hasKey("declinedPermissions") || readableMap.isNull("declinedPermissions")) ? null : p(readableMap.getArray("declinedPermissions"));
        List listP3 = (!readableMap.hasKey("expiredPermissions") || readableMap.isNull("expiredPermissions")) ? null : p(readableMap.getArray("expiredPermissions"));
        EnumC1420l enumC1420lValueOf = (!readableMap.hasKey("accessTokenSource") || readableMap.isNull("accessTokenSource")) ? null : EnumC1420l.valueOf(readableMap.getString("accessTokenSource"));
        Date date2 = (!readableMap.hasKey("expirationTime") || readableMap.isNull("expirationTime")) ? null : new Date((long) readableMap.getDouble("expirationTime"));
        Date date3 = (!readableMap.hasKey("lastRefreshTime") || readableMap.isNull("lastRefreshTime")) ? null : new Date((long) readableMap.getDouble("lastRefreshTime"));
        if (readableMap.hasKey("dataAccessExpirationTime") && !readableMap.isNull("dataAccessExpirationTime")) {
            date = new Date((long) readableMap.getDouble("dataAccessExpirationTime"));
        }
        return new C1378a(string, string2, string3, listP, listP2, listP3, enumC1420lValueOf, date2, date3, date);
    }

    public static S4.c d(ReadableMap readableMap) {
        S4.c.b bVar = new S4.c.b();
        String strK = k(readableMap, "actionType");
        if (strK != null) {
            bVar.k(S4.c.a.valueOf(strK.toUpperCase(Locale.ROOT)));
        }
        String strK2 = k(readableMap, "filters");
        if (strK2 != null) {
            bVar.m(S4.c.e.valueOf(strK2.toUpperCase(Locale.ROOT)));
        }
        bVar.n(readableMap.getString("message"));
        if (readableMap.hasKey("recipients")) {
            bVar.p(p(readableMap.getArray("recipients")));
        }
        bVar.r(k(readableMap, "title"));
        bVar.l(k(readableMap, "data"));
        bVar.o(k(readableMap, "objectId"));
        if (readableMap.hasKey("suggestions")) {
            bVar.q(p(readableMap.getArray("suggestions")));
        }
        return bVar.a();
    }

    public static S4.e e(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        String string = readableMap.getString("contentType");
        if (string.equals("link")) {
            return f(readableMap);
        }
        if (string.equals("photo")) {
            return h(readableMap);
        }
        if (string.equals(RRWebVideoEvent.EVENT_TAG)) {
            return j(readableMap);
        }
        return null;
    }

    public static g f(ReadableMap readableMap) {
        g.a aVar = new g.a();
        aVar.h(Uri.parse(readableMap.getString("contentUrl")));
        aVar.p(k(readableMap, "quote"));
        b(aVar, readableMap);
        return aVar.n();
    }

    public static j g(ReadableMap readableMap) {
        j.a aVar = new j.a();
        aVar.m(Uri.parse(readableMap.getString("imageUrl")));
        aVar.l(k(readableMap, "caption"));
        if (readableMap.hasKey("userGenerated")) {
            aVar.n(readableMap.getBoolean("userGenerated"));
        }
        return aVar.d();
    }

    public static k h(ReadableMap readableMap) {
        k.a aVar = new k.a();
        aVar.s(o(readableMap.getArray("photos")));
        String strK = k(readableMap, "contentUrl");
        aVar.h(strK != null ? Uri.parse(strK) : null);
        b(aVar, readableMap);
        return aVar.p();
    }

    public static m i(ReadableMap readableMap) {
        m.a aVar = new m.a();
        if (readableMap.hasKey("localUrl")) {
            aVar.h(Uri.parse(readableMap.getString("localUrl")));
        }
        return aVar.d();
    }

    public static S4.e j(ReadableMap readableMap) {
        n.a aVar = new n.a();
        String strK = k(readableMap, "contentUrl");
        aVar.h(strK != null ? Uri.parse(strK) : null);
        aVar.s(k(readableMap, "contentDescription"));
        aVar.t(k(readableMap, "contentTitle"));
        if (readableMap.hasKey("previewPhoto")) {
            aVar.u(g(readableMap.getMap("previewPhoto")));
        }
        if (readableMap.hasKey(RRWebVideoEvent.EVENT_TAG)) {
            aVar.v(i(readableMap.getMap(RRWebVideoEvent.EVENT_TAG)));
        }
        b(aVar, readableMap);
        return aVar.n();
    }

    public static String k(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return readableMap.getString(str);
        }
        return null;
    }

    public static WritableArray l(List list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString((String) it.next());
        }
        return writableArrayCreateArray;
    }

    public static WritableMap m(a0 a0Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n(writableMapCreateMap, "name", a0Var.getName());
        n(writableMapCreateMap, "firstName", a0Var.o());
        n(writableMapCreateMap, "lastName", a0Var.w());
        n(writableMapCreateMap, "middleName", a0Var.y());
        n(writableMapCreateMap, "imageURL", a0Var.z(100, 100).toString());
        n(writableMapCreateMap, "linkURL", a0Var.x().toString());
        n(writableMapCreateMap, "userID", a0Var.v());
        return writableMapCreateMap;
    }

    private static void n(WritableMap writableMap, String str, String str2) {
        if (str2 == null) {
            writableMap.putNull(str);
        } else {
            writableMap.putString(str, str2);
        }
    }

    public static List o(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList(readableArray.size());
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            arrayList.add(g(readableArray.getMap(i10)));
        }
        return arrayList;
    }

    public static List p(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(readableArray.size());
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            arrayList.add(readableArray.getString(i10));
        }
        return arrayList;
    }

    public static String[] q(Set set) {
        String[] strArr = new String[set.size()];
        Iterator it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = (String) it.next();
            i10++;
        }
        return strArr;
    }
}
