package atd.w;

import android.app.Application;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/telephony/IsSmsCapable;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/telephony/TelephonyDeviceParameter;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getMessageVersion extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 1;
    private static int getSDKAppID = 1;
    private static char[] getSDKReferenceNumber;
    private static int getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/telephony/IsSmsCapable$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b11) {
            this();
        }
    }

    static {
        getSDKTransactionID();
        new getDeviceData((byte) 0);
        int i11 = getSDKTransactionID + 95;
        getDeviceData = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 20 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getMessageVersion(Application application) {
        super(application);
        s.i(application, "");
    }

    static void getSDKTransactionID() {
        getSDKReferenceNumber = new char[]{63382, 63422, 63415, 63413};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final DeviceParameterResult getSDKReferenceNumber() {
        if (Build.VERSION.SDK_INT >= 35) {
            getSDKAppID = (AuthenticationRequestParameters + 27) % 128;
            TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
            if (telephonyManagerChallengeResult != null) {
                getSDKAppID = (AuthenticationRequestParameters + 41) % 128;
                return DeviceParameterResult.Success.BooleanValue.m11boximpl(DeviceParameterResult.Success.BooleanValue.m12constructorimpl(telephonyManagerChallengeResult.isDeviceSmsCapable()));
            }
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            getSDKAppID = (AuthenticationRequestParameters + 95) % 128;
            return failure;
        }
        TelephonyManager telephonyManagerChallengeResult2 = ChallengeResult();
        if (telephonyManagerChallengeResult2 == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        int i11 = getSDKAppID + 1;
        AuthenticationRequestParameters = i11 % 128;
        if (i11 % 2 == 0) {
            return DeviceParameterResult.Success.BooleanValue.m11boximpl(DeviceParameterResult.Success.BooleanValue.m12constructorimpl(telephonyManagerChallengeResult2.isSmsCapable()));
        }
        int i12 = 61 / 0;
        return DeviceParameterResult.Success.BooleanValue.m11boximpl(DeviceParameterResult.Success.BooleanValue.m12constructorimpl(telephonyManagerChallengeResult2.isSmsCapable()));
    }
}
