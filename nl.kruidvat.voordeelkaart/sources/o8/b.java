package o8;

import android.os.PowerManager;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: IdleEventBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo8/b;", "", "<init>", "()V", "Landroid/os/PowerManager;", "pm", "", "a", "(Landroid/os/PowerManager;)Z", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f56839a = new b();

    private b() {
    }

    public final boolean a(PowerManager pm2) {
        return pm2.isLowPowerStandbyEnabled() || pm2.isDeviceLightIdleMode();
    }
}
