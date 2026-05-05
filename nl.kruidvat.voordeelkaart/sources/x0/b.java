package x0;

import android.os.Build;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: Device.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u0004*\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lx0/b;", "", "<init>", "()V", "", "d", "()Z", "c", "", OTUXParamsKeys.OT_UX_VENDOR, "b", "(Ljava/lang/String;)Z", "other", "a", "(Ljava/lang/String;Ljava/lang/String;)Z", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f85085a = new b();

    private b() {
    }

    private final boolean a(String str, String str2) {
        return r.H(str, str2, true);
    }

    private final boolean b(String vendor) {
        String MANUFACTURER = Build.MANUFACTURER;
        s.h(MANUFACTURER, "MANUFACTURER");
        if (a(MANUFACTURER, vendor)) {
            return true;
        }
        String BRAND = Build.BRAND;
        s.h(BRAND, "BRAND");
        return a(BRAND, vendor);
    }

    private final boolean c() {
        return b("Itel");
    }

    public static final boolean d() {
        if (Build.VERSION.SDK_INT < 31 || !r.H("Spreadtrum", Build.SOC_MANUFACTURER, true)) {
            String HARDWARE = Build.HARDWARE;
            s.h(HARDWARE, "HARDWARE");
            Locale locale = Locale.ROOT;
            String lowerCase = HARDWARE.toLowerCase(locale);
            s.h(lowerCase, "toLowerCase(...)");
            if (!r.V(lowerCase, "ums", false, 2, null)) {
                if (f85085a.c()) {
                    s.h(HARDWARE, "HARDWARE");
                    String lowerCase2 = HARDWARE.toLowerCase(locale);
                    s.h(lowerCase2, "toLowerCase(...)");
                    if (r.V(lowerCase2, "sp", false, 2, null)) {
                    }
                }
                return false;
            }
        }
        return true;
    }
}
