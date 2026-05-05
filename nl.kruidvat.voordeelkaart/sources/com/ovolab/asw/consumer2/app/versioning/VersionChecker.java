package com.ovolab.asw.consumer2.app.versioning;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.KeyEvent;
import androidx.appcompat.app.b;
import com.adyen.threeds2.R;
import com.google.gson.internal.LinkedTreeMap;
import com.ovolab.asw.consumer2.app.versioning.VersionChecker;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: VersionChecker.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0006*\u0001,\b\u0007\u0018\u0000 /2\u00020\u0001:\u0002/0B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JQ\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b26\u0010\r\u001a2\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0018\u00010\nj\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0018\u0001`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JO\u0010\u0011\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b26\u0010\r\u001a2\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0018\u00010\nj\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0018\u0001`\f¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010!R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "", "Landroid/app/Application;", "app", "", "buildVersion", "<init>", "(Landroid/app/Application;I)V", "", "storeUrl", "Ljava/util/ArrayList;", "Lcom/google/gson/internal/LinkedTreeMap;", "Lkotlin/collections/ArrayList;", "versions", "Ll30/j0;", "callCheckVersion", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "checkVersion", "onDestroy", "()V", "closedWithAffinity", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "I", "getBuildVersion", "()I", "", "checkVersionWhenLoaded", "Z", "getCheckVersionWhenLoaded", "()Z", "setCheckVersionWhenLoaded", "(Z)V", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;", "checkEvents", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;", "getCheckEvents", "()Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;", "setCheckEvents", "(Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;)V", "visibleAlert", "getVisibleAlert", "setVisibleAlert", "com/ovolab/asw/consumer2/app/versioning/VersionChecker$broadcastReceiver$1", "broadcastReceiver", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$broadcastReceiver$1;", "Companion", "Events", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class VersionChecker {
    public static final String ACTION_CONTINUE_BROADCAST = "ACTION_CONTINUE_BROADCAST";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Application app;
    private final VersionChecker$broadcastReceiver$1 broadcastReceiver;
    private final int buildVersion;
    private Events checkEvents;
    private boolean checkVersionWhenLoaded;
    private boolean visibleAlert;

    /* JADX INFO: compiled from: VersionChecker.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "storeUrl", "Ll30/j0;", "openMarket", "(Landroid/content/Context;Ljava/lang/String;)V", "", "hardMode", "Lkotlin/Function0;", "onDismiss", "showAlert", "(Landroid/content/Context;ZLjava/lang/String;Lz30/a;)V", VersionChecker.ACTION_CONTINUE_BROADCAST, "Ljava/lang/String;", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void openMarket(Context context, String storeUrl) {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + context.getPackageName())));
            } catch (ActivityNotFoundException unused) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(storeUrl)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showAlert$lambda$0(Context context, String str, z30.a aVar, DialogInterface dialogInterface, int i11) {
            VersionChecker.INSTANCE.openMarket(context, str);
            aVar.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean showAlert$lambda$2(z30.a aVar, DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
            if (i11 != 4) {
                return true;
            }
            dialogInterface.dismiss();
            aVar.invoke();
            return true;
        }

        public final void showAlert(final Context context, boolean hardMode, final String storeUrl, final z30.a<j0> onDismiss) {
            s.i(context, "context");
            s.i(storeUrl, "storeUrl");
            s.i(onDismiss, "onDismiss");
            b.a aVarD = new b.a(context, com.ovolab.asw.consumer2.R.style.VersionCheckerAlertStyle).h(hardMode ? com.ovolab.asw.consumer2.R.string.UpdateAppMandatoryMessage : com.ovolab.asw.consumer2.R.string.UpdateAppOptionalMessage).p(hardMode ? com.ovolab.asw.consumer2.R.string.UpdateAppMandatoryTitle : com.ovolab.asw.consumer2.R.string.UpdateAppOptionalTitle).m(com.ovolab.asw.consumer2.R.string.UpdateAppPositiveButton, new DialogInterface.OnClickListener() { // from class: com.ovolab.asw.consumer2.app.versioning.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    VersionChecker.Companion.showAlert$lambda$0(context, storeUrl, onDismiss, dialogInterface, i11);
                }
            }).k(new DialogInterface.OnDismissListener() { // from class: com.ovolab.asw.consumer2.app.versioning.b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    onDismiss.invoke();
                }
            }).l(new DialogInterface.OnKeyListener() { // from class: com.ovolab.asw.consumer2.app.versioning.c
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
                    return VersionChecker.Companion.showAlert$lambda$2(onDismiss, dialogInterface, i11, keyEvent);
                }
            }).d(!hardMode);
            if (!hardMode) {
                aVarD.j(com.ovolab.asw.consumer2.R.string.UpdateAppNegativeButton, new DialogInterface.OnClickListener() { // from class: com.ovolab.asw.consumer2.app.versioning.d
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        onDismiss.invoke();
                    }
                });
            }
            aVarD.s();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.BroadcastReceiver, com.ovolab.asw.consumer2.app.versioning.VersionChecker$broadcastReceiver$1] */
    public VersionChecker(Application app2, int i11) {
        s.i(app2, "app");
        this.app = app2;
        this.buildVersion = i11;
        ?? r42 = new BroadcastReceiver() { // from class: com.ovolab.asw.consumer2.app.versioning.VersionChecker$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                VersionChecker.Events checkEvents = this.this$0.getCheckEvents();
                if (checkEvents != null) {
                    checkEvents.onContinue();
                }
                this.this$0.setVisibleAlert(false);
            }
        };
        this.broadcastReceiver = r42;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_CONTINUE_BROADCAST);
        c9.a.b(app2).c(r42, intentFilter);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void callCheckVersion(java.lang.String r7, java.util.ArrayList<com.google.gson.internal.LinkedTreeMap<java.lang.String, java.lang.Object>> r8) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.app.versioning.VersionChecker.callCheckVersion(java.lang.String, java.util.ArrayList):void");
    }

    public final void checkVersion(String storeUrl, ArrayList<LinkedTreeMap<String, Object>> versions) {
        callCheckVersion(storeUrl, versions);
    }

    public final void closedWithAffinity() {
        this.checkVersionWhenLoaded = false;
        this.checkEvents = null;
        this.visibleAlert = false;
    }

    public final Application getApp() {
        return this.app;
    }

    public final int getBuildVersion() {
        return this.buildVersion;
    }

    public final Events getCheckEvents() {
        return this.checkEvents;
    }

    public final boolean getCheckVersionWhenLoaded() {
        return this.checkVersionWhenLoaded;
    }

    public final boolean getVisibleAlert() {
        return this.visibleAlert;
    }

    public final void onDestroy() {
        c9.a.b(this.app).e(this.broadcastReceiver);
    }

    public final void setCheckEvents(Events events) {
        this.checkEvents = events;
    }

    public final void setCheckVersionWhenLoaded(boolean z11) {
        this.checkVersionWhenLoaded = z11;
    }

    public final void setVisibleAlert(boolean z11) {
        this.visibleAlert = z11;
    }

    /* JADX INFO: compiled from: VersionChecker.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;", "", "<init>", "()V", "Ll30/j0;", "onComplete", "", "mandatory", "onAlertShown", "(Z)V", "onCheckStarted", "onContinue", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static class Events {
        public void onCheckStarted() {
        }

        public void onComplete() {
        }

        public void onContinue() {
        }

        public void onAlertShown(boolean mandatory) {
        }
    }
}
