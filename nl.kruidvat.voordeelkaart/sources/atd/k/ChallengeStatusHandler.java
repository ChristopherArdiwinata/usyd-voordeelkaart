package atd.k;

import android.app.Application;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/PackageName;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Success$StringValue;", "getDeviceParameterResult-GaL_DrQ", "()Ljava/lang/String;", "getDeviceParameterResult", "Landroid/app/Application;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ChallengeStatusHandler extends DeviceParameter {
    private static int BuildConfig = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;
    private static char[] getSDKTransactionID;
    private final Application AuthenticationRequestParameters;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/PackageName$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKReferenceNumber {
        private getSDKReferenceNumber() {
        }

        public /* synthetic */ getSDKReferenceNumber(byte b11) {
            this();
        }
    }

    static {
        getSDKAppID();
        new getSDKReferenceNumber((byte) 0);
        getSDKReferenceNumber = (BuildConfig + 33) % 128;
    }

    public ChallengeStatusHandler(Application application) {
        s.i(application, "");
        this.AuthenticationRequestParameters = application;
    }

    private String AuthenticationRequestParameters() {
        int i11 = getSDKAppID + 43;
        getDeviceData = i11 % 128;
        if (i11 % 2 == 0) {
            String packageName = this.AuthenticationRequestParameters.getPackageName();
            s.h(packageName, "");
            return DeviceParameterResult.Success.StringValue.m47constructorimpl(packageName);
        }
        String packageName2 = this.AuthenticationRequestParameters.getPackageName();
        s.h(packageName2, "");
        DeviceParameterResult.Success.StringValue.m47constructorimpl(packageName2);
        throw null;
    }

    static void getSDKAppID() {
        getSDKTransactionID = new char[]{63406, 63414, 63423, 63421};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getDeviceData = (getSDKAppID + 81) % 128;
        DeviceParameterResult.Success.StringValue stringValueM46boximpl = DeviceParameterResult.Success.StringValue.m46boximpl(AuthenticationRequestParameters());
        getDeviceData = (getSDKAppID + 107) % 128;
        return stringValueM46boximpl;
    }
}
