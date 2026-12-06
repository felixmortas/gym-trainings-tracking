package com.reactcommunity.rndatetimepicker;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.View;
import androidx.fragment.app.I;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class RNMaterialTimePicker {
    private final Bundle args;
    private com.google.android.material.timepicker.d.C0374d builder;
    private final I fragmentManager;
    private final Promise promise;
    private boolean promiseResolved;
    private final ReactApplicationContext reactContext;
    private com.google.android.material.timepicker.d timePicker;

    private final class Listeners implements View.OnClickListener, DialogInterface.OnDismissListener {
        public Listeners() {
        }

        private final Calendar createNewCalendar() {
            RNDate rNDate = new RNDate(RNMaterialTimePicker.this.args);
            Calendar calendar = Calendar.getInstance(Common.getTimeZone(RNMaterialTimePicker.this.args));
            int iYear = rNDate.year();
            int iMonth = rNDate.month();
            int iDay = rNDate.day();
            com.google.android.material.timepicker.d dVar = RNMaterialTimePicker.this.timePicker;
            q.d(dVar);
            int I10 = dVar.I();
            com.google.android.material.timepicker.d dVar2 = RNMaterialTimePicker.this.timePicker;
            q.d(dVar2);
            calendar.set(iYear, iMonth, iDay, I10, dVar2.J(), 0);
            calendar.set(14, 0);
            q.d(calendar);
            return calendar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            q.g(v10, "v");
            if (RNMaterialTimePicker.this.promiseResolved || !RNMaterialTimePicker.this.reactContext.hasActiveReactInstance()) {
                return;
            }
            Calendar calendarCreateNewCalendar = createNewCalendar();
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", RNConstants.ACTION_DATE_SET);
            writableNativeMap.putDouble("timestamp", calendarCreateNewCalendar.getTimeInMillis());
            writableNativeMap.putDouble("utcOffset", (((double) calendarCreateNewCalendar.getTimeZone().getOffset(calendarCreateNewCalendar.getTimeInMillis())) / ((double) 1000)) / ((double) 60));
            RNMaterialTimePicker.this.promise.resolve(writableNativeMap);
            RNMaterialTimePicker.this.promiseResolved = true;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            q.g(dialog, "dialog");
            if (RNMaterialTimePicker.this.promiseResolved || !RNMaterialTimePicker.this.reactContext.hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", RNConstants.ACTION_DISMISSED);
            RNMaterialTimePicker.this.promise.resolve(writableNativeMap);
            RNMaterialTimePicker.this.promiseResolved = true;
        }
    }

    public RNMaterialTimePicker(Bundle args, Promise promise, I fragmentManager, ReactApplicationContext reactContext) {
        q.g(args, "args");
        q.g(promise, "promise");
        q.g(fragmentManager, "fragmentManager");
        q.g(reactContext, "reactContext");
        this.args = args;
        this.promise = promise;
        this.fragmentManager = fragmentManager;
        this.reactContext = reactContext;
        this.builder = new com.google.android.material.timepicker.d.C0374d();
    }

    private final void addListeners() {
        Listeners listeners = new Listeners();
        com.google.android.material.timepicker.d dVar = this.timePicker;
        q.d(dVar);
        dVar.G(listeners);
        com.google.android.material.timepicker.d dVar2 = this.timePicker;
        q.d(dVar2);
        dVar2.F(listeners);
    }

    private final void createTimePicker() {
        setInitialDate();
        setTitle();
        setInputMode();
        setButtons();
        setTimeFormat();
        this.timePicker = this.builder.j();
    }

    private final void setButtons() {
        Bundle bundle = this.args.getBundle(RNConstants.ARG_DIALOG_BUTTONS);
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle(Common.NEGATIVE);
        Bundle bundle3 = bundle.getBundle(Common.POSITIVE);
        if (bundle2 != null) {
            this.builder.n(bundle2.getString(Common.LABEL));
        }
        if (bundle3 != null) {
            this.builder.o(bundle3.getString(Common.LABEL));
        }
    }

    private final void setInitialDate() {
        RNDate rNDate = new RNDate(this.args);
        this.builder.k(rNDate.hour()).m(rNDate.minute());
    }

    private final void setInputMode() {
        String string = this.args.getString(RNConstants.ARG_INITIAL_INPUT_MODE);
        if (string == null || string.length() == 0) {
            this.builder.l(0);
            return;
        }
        String string2 = this.args.getString(RNConstants.ARG_INITIAL_INPUT_MODE);
        q.d(string2);
        String upperCase = string2.toUpperCase(Locale.ROOT);
        q.f(upperCase, "toUpperCase(...)");
        if (RNMaterialInputMode.valueOf(upperCase) == RNMaterialInputMode.KEYBOARD) {
            this.builder.l(1);
        } else {
            this.builder.l(0);
        }
    }

    private final void setTimeFormat() {
        if (this.args.getBoolean(RNConstants.ARG_IS24HOUR)) {
            this.builder.p(1);
        } else if (DateFormat.is24HourFormat(this.reactContext)) {
            this.builder.p(1);
        } else {
            this.builder.p(0);
        }
    }

    private final void setTitle() {
        String string = this.args.getString("title");
        if (string == null || string.length() == 0) {
            return;
        }
        this.builder.q(this.args.getString("title"));
    }

    private final void show() {
        com.google.android.material.timepicker.d dVar = this.timePicker;
        q.d(dVar);
        dVar.show(this.fragmentManager, "RNCMaterialTimePicker");
    }

    public final void open() {
        createTimePicker();
        addListeners();
        show();
    }
}
