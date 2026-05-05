package atd.k;

import com.adyen.threeds2.R;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/DefaultTimeZoneConverter;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/TimeZoneConverter;", "<init>", "()V", "getTimeZoneInMinutes", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getDeviceData implements cancelled {
    private static int getSDKAppID = 0;
    private static int getSDKTransactionID = 1;

    @Override // atd.k.cancelled
    public final long getSDKAppID() {
        int i11 = getSDKAppID;
        int i12 = i11 ^ R.styleable.AppCompatTheme_tooltipFrameBackground;
        int i13 = i11 & R.styleable.AppCompatTheme_tooltipFrameBackground;
        int i14 = (i12 | i13) << 1;
        int i15 = -((i11 | R.styleable.AppCompatTheme_tooltipFrameBackground) & (~i13));
        int i16 = ((i14 | i15) << 1) - (i15 ^ i14);
        getSDKTransactionID = i16 % 128;
        int i17 = i16 % 2;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        if (i17 == 0) {
            timeUnit.convert(TimeZone.getDefault().getRawOffset(), TimeUnit.MILLISECONDS);
            throw null;
        }
        long jConvert = timeUnit.convert(TimeZone.getDefault().getRawOffset(), TimeUnit.MILLISECONDS);
        int i18 = getSDKTransactionID;
        int i19 = i18 ^ R.styleable.AppCompatTheme_windowActionModeOverlay;
        int i21 = -(-((i18 & R.styleable.AppCompatTheme_windowActionModeOverlay) << 1));
        int i22 = ((i19 | i21) << 1) - (i21 ^ i19);
        getSDKAppID = i22 % 128;
        if (i22 % 2 == 0) {
            return jConvert;
        }
        throw null;
    }
}
