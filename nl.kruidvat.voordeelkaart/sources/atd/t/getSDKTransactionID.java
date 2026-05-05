package atd.t;

import android.app.Application;
import android.provider.Settings;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/SecureSettings;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "get", "", "setting", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKTransactionID implements getSDKReferenceNumber {
    private static int getSDKAppID = 1;
    private static int getSDKTransactionID;
    private final Application getSDKReferenceNumber;

    public getSDKTransactionID(Application application) {
        s.i(application, "");
        this.getSDKReferenceNumber = application;
    }

    @Override // atd.t.getSDKReferenceNumber
    public final String AuthenticationRequestParameters(String str) {
        int i11 = getSDKAppID;
        int i12 = (i11 & (-50)) | ((~i11) & 49);
        int i13 = -(-((i11 & 49) << 1));
        int i14 = (i12 ^ i13) + ((i13 & i12) << 1);
        getSDKTransactionID = i14 % 128;
        if (i14 % 2 != 0) {
            s.i(str, "");
            Settings.Secure.getString(this.getSDKReferenceNumber.getContentResolver(), str);
            throw null;
        }
        s.i(str, "");
        String string = Settings.Secure.getString(this.getSDKReferenceNumber.getContentResolver(), str);
        int i15 = getSDKTransactionID + 111;
        getSDKAppID = i15 % 128;
        if (i15 % 2 != 0) {
            return string;
        }
        throw null;
    }
}
