package com.oblador.keychain;

import Ab.d;
import Pb.i;
import T.h;
import Tb.AbstractC0928g;
import Tb.J;
import X.a;
import Y.c;
import android.content.Context;
import android.util.Base64;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.cipherStorage.CipherStorage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import kotlin.properties.b;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class DataStorePrefsStorage implements PrefsStorageBase {
    static final /* synthetic */ i[] $$delegatedProperties = {K.h(new E(DataStorePrefsStorage.class, "prefs", "getPrefs(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    private final J coroutineScope;
    private final h prefs;
    private final b prefs$delegate;

    /* JADX INFO: renamed from: com.oblador.keychain.DataStorePrefsStorage$callSuspendable$1, reason: invalid class name */
    @f(c = "com.oblador.keychain.DataStorePrefsStorage$callSuspendable$1", f = "DataStorePrefsStorage.kt", l = {95}, m = "invokeSuspend")
    static final class AnonymousClass1 extends l implements Function2 {
        final /* synthetic */ Function1 $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function1 function1, d dVar) {
            super(2, dVar);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.$block, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((AnonymousClass1) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            Function1 function1 = this.$block;
            this.label = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == objE ? objE : objInvoke;
        }
    }

    /* JADX INFO: renamed from: com.oblador.keychain.DataStorePrefsStorage$removeEntry$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.oblador.keychain.DataStorePrefsStorage$removeEntry$1", f = "DataStorePrefsStorage.kt", l = {56}, m = "invokeSuspend")
    static final class C17961 extends l implements Function1 {
        final /* synthetic */ Y.f.a $keyForCipherStorage;
        final /* synthetic */ Y.f.a $keyForPassword;
        final /* synthetic */ Y.f.a $keyForUsername;
        int label;

        /* JADX INFO: renamed from: com.oblador.keychain.DataStorePrefsStorage$removeEntry$1$1, reason: invalid class name and collision with other inner class name */
        @f(c = "com.oblador.keychain.DataStorePrefsStorage$removeEntry$1$1", f = "DataStorePrefsStorage.kt", l = {}, m = "invokeSuspend")
        static final class C03891 extends l implements Function2 {
            final /* synthetic */ Y.f.a $keyForCipherStorage;
            final /* synthetic */ Y.f.a $keyForPassword;
            final /* synthetic */ Y.f.a $keyForUsername;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03891(Y.f.a aVar, Y.f.a aVar2, Y.f.a aVar3, d dVar) {
                super(2, dVar);
                this.$keyForUsername = aVar;
                this.$keyForPassword = aVar2;
                this.$keyForCipherStorage = aVar3;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final d create(Object obj, d dVar) {
                C03891 c03891 = new C03891(this.$keyForUsername, this.$keyForPassword, this.$keyForCipherStorage, dVar);
                c03891.L$0 = obj;
                return c03891;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(c cVar, d dVar) {
                return ((C03891) create(cVar, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Bb.b.e();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                c cVar = (c) this.L$0;
                cVar.h(this.$keyForUsername);
                cVar.h(this.$keyForPassword);
                cVar.h(this.$keyForCipherStorage);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17961(Y.f.a aVar, Y.f.a aVar2, Y.f.a aVar3, d dVar) {
            super(1, dVar);
            this.$keyForUsername = aVar;
            this.$keyForPassword = aVar2;
            this.$keyForCipherStorage = aVar3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return DataStorePrefsStorage.this.new C17961(this.$keyForUsername, this.$keyForPassword, this.$keyForCipherStorage, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((C17961) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            h hVar = DataStorePrefsStorage.this.prefs;
            C03891 c03891 = new C03891(this.$keyForUsername, this.$keyForPassword, this.$keyForCipherStorage, null);
            this.label = 1;
            Object objA = Y.i.a(hVar, c03891, this);
            return objA == objE ? objE : objA;
        }
    }

    /* JADX INFO: renamed from: com.oblador.keychain.DataStorePrefsStorage$storeEncryptedEntry$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.oblador.keychain.DataStorePrefsStorage$storeEncryptedEntry$1", f = "DataStorePrefsStorage.kt", l = {72}, m = "invokeSuspend")
    static final class C17971 extends l implements Function1 {
        final /* synthetic */ CipherStorage.EncryptionResult $encryptionResult;
        final /* synthetic */ Y.f.a $keyForCipherStorage;
        final /* synthetic */ Y.f.a $keyForPassword;
        final /* synthetic */ Y.f.a $keyForUsername;
        int label;

        /* JADX INFO: renamed from: com.oblador.keychain.DataStorePrefsStorage$storeEncryptedEntry$1$1, reason: invalid class name and collision with other inner class name */
        @f(c = "com.oblador.keychain.DataStorePrefsStorage$storeEncryptedEntry$1$1", f = "DataStorePrefsStorage.kt", l = {}, m = "invokeSuspend")
        static final class C03901 extends l implements Function2 {
            final /* synthetic */ CipherStorage.EncryptionResult $encryptionResult;
            final /* synthetic */ Y.f.a $keyForCipherStorage;
            final /* synthetic */ Y.f.a $keyForPassword;
            final /* synthetic */ Y.f.a $keyForUsername;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03901(Y.f.a aVar, CipherStorage.EncryptionResult encryptionResult, Y.f.a aVar2, Y.f.a aVar3, d dVar) {
                super(2, dVar);
                this.$keyForUsername = aVar;
                this.$encryptionResult = encryptionResult;
                this.$keyForPassword = aVar2;
                this.$keyForCipherStorage = aVar3;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final d create(Object obj, d dVar) {
                C03901 c03901 = new C03901(this.$keyForUsername, this.$encryptionResult, this.$keyForPassword, this.$keyForCipherStorage, dVar);
                c03901.L$0 = obj;
                return c03901;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(c cVar, d dVar) {
                return ((C03901) create(cVar, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Bb.b.e();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                c cVar = (c) this.L$0;
                cVar.i(this.$keyForUsername, Base64.encodeToString(this.$encryptionResult.getUsername(), 0));
                cVar.i(this.$keyForPassword, Base64.encodeToString(this.$encryptionResult.getPassword(), 0));
                cVar.i(this.$keyForCipherStorage, this.$encryptionResult.getCipherName());
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17971(Y.f.a aVar, CipherStorage.EncryptionResult encryptionResult, Y.f.a aVar2, Y.f.a aVar3, d dVar) {
            super(1, dVar);
            this.$keyForUsername = aVar;
            this.$encryptionResult = encryptionResult;
            this.$keyForPassword = aVar2;
            this.$keyForCipherStorage = aVar3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return DataStorePrefsStorage.this.new C17971(this.$keyForUsername, this.$encryptionResult, this.$keyForPassword, this.$keyForCipherStorage, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((C17971) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            h hVar = DataStorePrefsStorage.this.prefs;
            C03901 c03901 = new C03901(this.$keyForUsername, this.$encryptionResult, this.$keyForPassword, this.$keyForCipherStorage, null);
            this.label = 1;
            Object objA = Y.i.a(hVar, c03901, this);
            return objA == objE ? objE : objA;
        }
    }

    public DataStorePrefsStorage(ReactApplicationContext reactContext, J coroutineScope) {
        q.g(reactContext, "reactContext");
        q.g(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.prefs$delegate = a.b("RN_KEYCHAIN", null, new DataStorePrefsStorage$prefs$2(this), coroutineScope, 2, null);
        this.prefs = getPrefs(reactContext);
    }

    private final <T> T callSuspendable(Function1 function1) {
        return (T) AbstractC0928g.e(this.coroutineScope.X(), new AnonymousClass1(function1, null));
    }

    private final byte[] getBytes(Y.f.a aVar) {
        String str = (String) getPrefsData().b(aVar);
        if (str != null) {
            return Base64.decode(str, 0);
        }
        return null;
    }

    private final byte[] getBytesForPassword(String str) {
        return getBytes(Y.h.g(PrefsStorageBase.Companion.getKeyForPassword(str)));
    }

    private final byte[] getBytesForUsername(String str) {
        return getBytes(Y.h.g(PrefsStorageBase.Companion.getKeyForUsername(str)));
    }

    private final String getCipherStorageName(String str) {
        return (String) getPrefsData().b(Y.h.g(PrefsStorageBase.Companion.getKeyForCipherStorage(str)));
    }

    private final h getPrefs(Context context) {
        return (h) this.prefs$delegate.getValue(context, $$delegatedProperties[0]);
    }

    private final Y.f getPrefsData() {
        return (Y.f) callSuspendable(new DataStorePrefsStorage$prefsData$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<T.f> sharedPreferencesMigration(Context context) {
        return AbstractC2399p.e(X.i.b(context, "RN_KEYCHAIN", null, 4, null));
    }

    @Override // com.oblador.keychain.PrefsStorageBase
    public PrefsStorageBase.ResultSet getEncryptedEntry(String service) {
        q.g(service, "service");
        byte[] bytesForUsername = getBytesForUsername(service);
        byte[] bytesForPassword = getBytesForPassword(service);
        String cipherStorageName = getCipherStorageName(service);
        if (bytesForUsername == null || bytesForPassword == null || cipherStorageName == null) {
            return null;
        }
        return new PrefsStorageBase.ResultSet(cipherStorageName, bytesForUsername, bytesForPassword);
    }

    @Override // com.oblador.keychain.PrefsStorageBase
    public Set<String> getUsedCipherNames() {
        HashSet hashSet = new HashSet();
        Set setKeySet = getPrefsData().a().keySet();
        ArrayList<String> arrayList = new ArrayList(AbstractC2399p.u(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.f.a) it.next()).a());
        }
        for (String str : arrayList) {
            if (PrefsStorageBase.Companion.isKeyForCipherStorage(str)) {
                hashSet.add((String) getPrefsData().b(Y.h.g(str)));
            }
        }
        return hashSet;
    }

    @Override // com.oblador.keychain.PrefsStorageBase
    public void removeEntry(String service) {
        q.g(service, "service");
        PrefsStorageBase.Companion companion = PrefsStorageBase.Companion;
        callSuspendable(new C17961(Y.h.g(companion.getKeyForUsername(service)), Y.h.g(companion.getKeyForPassword(service)), Y.h.g(companion.getKeyForCipherStorage(service)), null));
    }

    @Override // com.oblador.keychain.PrefsStorageBase
    public void storeEncryptedEntry(String service, CipherStorage.EncryptionResult encryptionResult) {
        q.g(service, "service");
        q.g(encryptionResult, "encryptionResult");
        PrefsStorageBase.Companion companion = PrefsStorageBase.Companion;
        callSuspendable(new C17971(Y.h.g(companion.getKeyForUsername(service)), encryptionResult, Y.h.g(companion.getKeyForPassword(service)), Y.h.g(companion.getKeyForCipherStorage(service)), null));
    }
}
