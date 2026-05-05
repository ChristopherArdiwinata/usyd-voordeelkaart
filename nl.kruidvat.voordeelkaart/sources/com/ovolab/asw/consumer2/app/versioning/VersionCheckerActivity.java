package com.ovolab.asw.consumer2.app.versioning;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: VersionCheckerActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\r\u0010\u0003¨\u0006\u000e"}, d2 = {"Lcom/ovolab/asw/consumer2/app/versioning/VersionCheckerActivity;", "Landroid/app/Activity;", "<init>", "()V", "Ll30/j0;", "sendContinueEvent", "", "isBlocking", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class VersionCheckerActivity extends Activity {
    private final boolean isBlocking() {
        return getIntent().getBooleanExtra("HardMode", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 onCreate$lambda$1$lambda$0(VersionCheckerActivity versionCheckerActivity) {
        versionCheckerActivity.onBackPressed();
        return j0.f45804a;
    }

    private final void sendContinueEvent() {
        c9.a.b(this).d(new Intent(VersionChecker.ACTION_CONTINUE_BROADCAST));
    }

    @Override // android.app.Activity
    @l30.e
    public void onBackPressed() {
        if (!isBlocking()) {
            sendContinueEvent();
            super.onBackPressed();
        } else {
            VersionChecker versionChecker = VersionCheckerExtKt.getVersionChecker(this);
            if (versionChecker != null) {
                versionChecker.closedWithAffinity();
            }
            androidx.core.app.b.s(this);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra("AppStoreURL");
        if (stringExtra != null) {
            VersionChecker.INSTANCE.showAlert(this, isBlocking(), stringExtra, new z30.a() { // from class: com.ovolab.asw.consumer2.app.versioning.e
                @Override // z30.a
                public final Object invoke() {
                    return VersionCheckerActivity.onCreate$lambda$1$lambda$0(this.f21336a);
                }
            });
        }
    }
}
