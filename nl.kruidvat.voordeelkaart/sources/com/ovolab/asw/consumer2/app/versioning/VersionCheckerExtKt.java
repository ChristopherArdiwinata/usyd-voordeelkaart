package com.ovolab.asw.consumer2.app.versioning;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.app.ConsumerApp;
import com.ovolab.asw.consumer2.app.versioning.VersionChecker;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: VersionCheckerExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0004H\u0007¢\u0006\u0004\b\u0002\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\n*\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000b\u001a\u00020\n*\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/Fragment;", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "getVersionChecker", "(Landroidx/fragment/app/Fragment;)Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "Landroid/content/Context;", "(Landroid/content/Context;)Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;", "events", "", "refresh", "Ll30/j0;", "checkAppVersion", "(Landroidx/fragment/app/Fragment;Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;Z)V", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;Z)V", "consumer2_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class VersionCheckerExtKt {
    @l30.e
    public static final void checkAppVersion(Fragment fragment, VersionChecker.Events events, boolean z11) {
        s.i(fragment, "<this>");
        ConsumerApp.INSTANCE.get().checkVersion(events, z11);
    }

    public static /* synthetic */ void checkAppVersion$default(Fragment fragment, VersionChecker.Events events, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            events = null;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        checkAppVersion(fragment, events, z11);
    }

    @l30.e
    public static final VersionChecker getVersionChecker(Fragment fragment) {
        s.i(fragment, "<this>");
        return ConsumerApp.INSTANCE.get().getVersionChecker();
    }

    @l30.e
    public static final void checkAppVersion(Context context, VersionChecker.Events events, boolean z11) {
        s.i(context, "<this>");
        ConsumerApp.INSTANCE.get().checkVersion(events, z11);
    }

    public static /* synthetic */ void checkAppVersion$default(Context context, VersionChecker.Events events, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            events = null;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        checkAppVersion(context, events, z11);
    }

    @l30.e
    public static final VersionChecker getVersionChecker(Context context) {
        s.i(context, "<this>");
        return ConsumerApp.INSTANCE.get().getVersionChecker();
    }
}
