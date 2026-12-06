package p139k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f30635f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static a f30636g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f30637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f30638b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f30639c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f30640d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f30641e;

    /* JADX INFO: renamed from: k0.a$a, reason: collision with other inner class name */
    class HandlerC0568a extends Handler {
        HandlerC0568a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                a.this.a();
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f30643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f30644b;

        b(Intent intent, ArrayList arrayList) {
            this.f30643a = intent;
            this.f30644b = arrayList;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final IntentFilter f30645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f30646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f30647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f30648d;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f30645a = intentFilter;
            this.f30646b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            sb2.append("Receiver{");
            sb2.append(this.f30646b);
            sb2.append(" filter=");
            sb2.append(this.f30645a);
            if (this.f30648d) {
                sb2.append(" DEAD");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    private a(Context context) {
        this.f30637a = context;
        this.f30641e = new HandlerC0568a(context.getMainLooper());
    }

    public static a b(Context context) {
        a aVar;
        synchronized (f30635f) {
            try {
                if (f30636g == null) {
                    f30636g = new a(context.getApplicationContext());
                }
                aVar = f30636g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f30638b) {
                try {
                    size = this.f30640d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f30640d.toArray(bVarArr);
                    this.f30640d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                int size2 = bVar.f30644b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c cVar = (c) bVar.f30644b.get(i11);
                    if (!cVar.f30648d) {
                        cVar.f30646b.onReceive(this.f30637a, bVar.f30643a);
                    }
                }
            }
        }
    }

    public void c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f30638b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) this.f30638b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f30638b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList arrayList2 = (ArrayList) this.f30639c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f30639c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(Intent intent) {
        String str;
        synchronized (this.f30638b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f30637a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList = (ArrayList) this.f30639c.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    ArrayList arrayList2 = null;
                    int i10 = 0;
                    while (i10 < arrayList.size()) {
                        c cVar = (c) arrayList.get(i10);
                        if (z10) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f30645a);
                        }
                        if (cVar.f30647c) {
                            if (z10) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            action = action;
                        } else {
                            int iMatch = cVar.f30645a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (z10) {
                                    Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(cVar);
                                cVar.f30647c = true;
                            } else {
                                action = action;
                                if (z10) {
                                    if (iMatch == -4) {
                                        str = "category";
                                    } else if (iMatch == -3) {
                                        str = "action";
                                    } else if (iMatch != -2) {
                                        str = iMatch != -1 ? "unknown reason" : "type";
                                    } else {
                                        str = "data";
                                    }
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + str);
                                }
                            }
                        }
                        i10++;
                        action = action;
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((c) arrayList2.get(i11)).f30647c = false;
                        }
                        this.f30640d.add(new b(intent, arrayList2));
                        if (!this.f30641e.hasMessages(1)) {
                            this.f30641e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f30638b) {
            try {
                ArrayList arrayList = (ArrayList) this.f30638b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) arrayList.get(size);
                    cVar.f30648d = true;
                    for (int i10 = 0; i10 < cVar.f30645a.countActions(); i10++) {
                        String action = cVar.f30645a.getAction(i10);
                        ArrayList arrayList2 = (ArrayList) this.f30639c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = (c) arrayList2.get(size2);
                                if (cVar2.f30646b == broadcastReceiver) {
                                    cVar2.f30648d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f30639c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
