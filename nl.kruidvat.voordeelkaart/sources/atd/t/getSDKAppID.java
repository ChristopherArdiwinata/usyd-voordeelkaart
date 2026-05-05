package atd.t;

import android.app.Application;
import android.provider.Settings;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/GlobalSettings;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "get", "", "setting", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKAppID implements getSDKReferenceNumber {
    private static int AuthenticationRequestParameters = 1;
    private static int getSDKAppID;
    private final Application getDeviceData;

    public getSDKAppID(Application application) {
        s.i(application, "");
        this.getDeviceData = application;
    }

    @Override // atd.t.getSDKReferenceNumber
    public final String AuthenticationRequestParameters(String str) {
        getSDKAppID = (AuthenticationRequestParameters + 25) % 128;
        s.i(str, "");
        String string = Settings.Global.getString(this.getDeviceData.getContentResolver(), str);
        int i11 = getSDKAppID;
        AuthenticationRequestParameters = (((((i11 ^ R.styleable.AppCompatTheme_toolbarStyle) | (i11 & R.styleable.AppCompatTheme_toolbarStyle)) << 1) - (~(-(((~i11) & R.styleable.AppCompatTheme_toolbarStyle) | (i11 & (-114)))))) - 1) % 128;
        return string;
    }
}
