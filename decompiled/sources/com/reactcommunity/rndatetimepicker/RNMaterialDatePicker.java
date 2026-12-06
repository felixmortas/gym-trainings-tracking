package com.reactcommunity.rndatetimepicker;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.fragment.app.I;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.material.datepicker.C1733a;
import com.google.android.material.datepicker.C1736d;
import com.google.android.material.datepicker.l;
import com.google.android.material.datepicker.m;
import com.google.android.material.datepicker.r;
import com.google.android.material.datepicker.s;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class RNMaterialDatePicker {
    private final Bundle args;
    private r.e builder;
    private r<Long> datePicker;
    private final I fragmentManager;
    private final Promise promise;
    private boolean promiseResolved;
    private final ReactApplicationContext reactContext;

    private final class Listeners implements s, DialogInterface.OnDismissListener {
        public Listeners() {
        }

        private final Calendar createNewCalendar(long j10) {
            RNDate rNDate = new RNDate(RNMaterialDatePicker.this.args);
            Calendar calendar = Calendar.getInstance(Common.getTimeZone(RNMaterialDatePicker.this.args));
            calendar.setTimeInMillis(j10);
            calendar.set(11, rNDate.hour());
            calendar.set(12, rNDate.minute());
            calendar.set(13, 0);
            calendar.set(14, 0);
            q.d(calendar);
            return calendar;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            q.g(dialog, "dialog");
            if (RNMaterialDatePicker.this.promiseResolved || !RNMaterialDatePicker.this.reactContext.hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", RNConstants.ACTION_DISMISSED);
            RNMaterialDatePicker.this.promise.resolve(writableNativeMap);
            RNMaterialDatePicker.this.promiseResolved = true;
        }

        @Override // com.google.android.material.datepicker.s
        public /* bridge */ /* synthetic */ void onPositiveButtonClick(Object obj) {
            onPositiveButtonClick(((Number) obj).longValue());
        }

        public void onPositiveButtonClick(long j10) {
            if (RNMaterialDatePicker.this.promiseResolved || !RNMaterialDatePicker.this.reactContext.hasActiveReactInstance()) {
                return;
            }
            Calendar calendarCreateNewCalendar = createNewCalendar(j10);
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", RNConstants.ACTION_DATE_SET);
            writableNativeMap.putDouble("timestamp", calendarCreateNewCalendar.getTimeInMillis());
            writableNativeMap.putDouble("utcOffset", (((double) calendarCreateNewCalendar.getTimeZone().getOffset(calendarCreateNewCalendar.getTimeInMillis())) / ((double) 1000)) / ((double) 60));
            RNMaterialDatePicker.this.promise.resolve(writableNativeMap);
            RNMaterialDatePicker.this.promiseResolved = true;
        }
    }

    public RNMaterialDatePicker(Bundle args, Promise promise, I fragmentManager, ReactApplicationContext reactContext) {
        q.g(args, "args");
        q.g(promise, "promise");
        q.g(fragmentManager, "fragmentManager");
        q.g(reactContext, "reactContext");
        this.args = args;
        this.promise = promise;
        this.fragmentManager = fragmentManager;
        this.reactContext = reactContext;
        r.e eVarC = r.e.c();
        q.f(eVarC, "datePicker(...)");
        this.builder = eVarC;
    }

    private final void addListeners() {
        Listeners listeners = new Listeners();
        r<Long> rVar = this.datePicker;
        q.d(rVar);
        rVar.D(listeners);
        r<Long> rVar2 = this.datePicker;
        q.d(rVar2);
        rVar2.C(listeners);
    }

    private final void createDatePicker() {
        setInitialDate();
        setTitle();
        setInputMode();
        setButtons();
        setConstraints();
        setFullscreen();
        this.datePicker = this.builder.a();
    }

    private final int obtainMaterialThemeOverlayId(int i10) {
        Resources.Theme theme;
        Activity currentActivity = this.reactContext.getCurrentActivity();
        if (currentActivity == null || (theme = currentActivity.getTheme()) == null) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    private final void setButtons() {
        Bundle bundle = this.args.getBundle(RNConstants.ARG_DIALOG_BUTTONS);
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle(Common.NEGATIVE);
        Bundle bundle3 = bundle.getBundle(Common.POSITIVE);
        if (bundle2 != null) {
            this.builder.g(bundle2.getString(Common.LABEL));
        }
        if (bundle3 != null) {
            this.builder.h(bundle3.getString(Common.LABEL));
        }
    }

    private final void setConstraints() {
        C1733a.b bVar = new C1733a.b();
        if (this.args.containsKey(RNConstants.FIRST_DAY_OF_WEEK)) {
            bVar.b(this.args.getInt(RNConstants.FIRST_DAY_OF_WEEK));
        }
        ArrayList arrayList = new ArrayList();
        if (this.args.containsKey(RNConstants.ARG_MINDATE)) {
            m mVarD = m.d(Common.minDateWithTimeZone(this.args));
            q.f(mVarD, "from(...)");
            arrayList.add(mVarD);
        }
        if (this.args.containsKey(RNConstants.ARG_MAXDATE)) {
            l lVarD = l.d(Common.maxDateWithTimeZone(this.args));
            q.f(lVarD, "before(...)");
            arrayList.add(lVarD);
        }
        bVar.d(C1736d.o(arrayList));
        this.builder.e(bVar.a());
    }

    private final void setFullscreen() {
        if (this.args.getBoolean(RNConstants.ARG_FULLSCREEN)) {
            this.builder.j(obtainMaterialThemeOverlayId(p210p6.a.f33907u));
        } else {
            this.builder.j(obtainMaterialThemeOverlayId(p210p6.a.f33909w));
        }
    }

    private final void setInitialDate() {
        this.builder.i(new RNDate(this.args).timestamp());
    }

    private final void setInputMode() {
        String string = this.args.getString(RNConstants.ARG_INITIAL_INPUT_MODE);
        if (string == null || string.length() == 0) {
            this.builder.f(0);
            return;
        }
        String string2 = this.args.getString(RNConstants.ARG_INITIAL_INPUT_MODE);
        q.d(string2);
        String upperCase = string2.toUpperCase(Locale.ROOT);
        q.f(upperCase, "toUpperCase(...)");
        if (RNMaterialInputMode.valueOf(upperCase) == RNMaterialInputMode.KEYBOARD) {
            this.builder.f(1);
        } else {
            this.builder.f(0);
        }
    }

    private final void setTitle() {
        String string = this.args.getString("title");
        if (string == null || string.length() == 0) {
            return;
        }
        this.builder.k(this.args.getString("title"));
    }

    private final void show() {
        r<Long> rVar = this.datePicker;
        q.d(rVar);
        rVar.show(this.fragmentManager, "RNCMaterialDatePicker");
    }

    public final void open() {
        createDatePicker();
        addListeners();
        show();
    }
}
