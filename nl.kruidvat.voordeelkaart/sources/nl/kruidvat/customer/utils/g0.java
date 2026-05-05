package nl.kruidvat.customer.utils;

import android.os.Build;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManufacturerUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "()Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {
    public static final boolean a() {
        String str = Build.MANUFACTURER;
        String str2 = Build.BRAND;
        kotlin.jvm.internal.s.f(str);
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.s.h(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
        if (x60.r.b0(lowerCase, "huawei", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.s.f(str2);
        Locale locale2 = Locale.getDefault();
        kotlin.jvm.internal.s.h(locale2, "getDefault(...)");
        String lowerCase2 = str2.toLowerCase(locale2);
        kotlin.jvm.internal.s.h(lowerCase2, "toLowerCase(...)");
        return x60.r.b0(lowerCase2, "huawei", false, 2, null);
    }
}
