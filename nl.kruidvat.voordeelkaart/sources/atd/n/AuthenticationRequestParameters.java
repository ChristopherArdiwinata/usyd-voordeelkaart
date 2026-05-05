package atd.n;

import android.os.Build;
import android.os.SystemClock;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/build/Board;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "<init>", "()V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Success$StringValue;", "getDeviceParameterResult-GaL_DrQ", "()Ljava/lang/String;", "getDeviceParameterResult", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AuthenticationRequestParameters extends DeviceParameter {
    private static char AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static char getDeviceData = 0;
    private static int getMessageVersion = 0;
    private static char getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static char getSDKReferenceNumber;
    private static int getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/build/Board$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getDeviceData {
        public static int AuthenticationRequestParameters;
        public static int getDeviceData;

        private getDeviceData() {
        }

        public static int getSDKReferenceNumber() {
            int i11 = getDeviceData;
            int i12 = i11 % 5878329;
            getDeviceData = i11 + 1;
            if (i12 != 0) {
                return AuthenticationRequestParameters;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            AuthenticationRequestParameters = iMaxMemory;
            return iMaxMemory;
        }

        public /* synthetic */ getDeviceData(byte b11) {
            this();
        }
    }

    static {
        getSDKTransactionID();
        SystemClock.uptimeMillis();
        new getDeviceData((byte) 0);
        int i11 = getMessageVersion + 97;
        getSDKEphemeralPublicKey = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    private static String AuthenticationRequestParameters() {
        BuildConfig = (getSDKTransactionID + 55) % 128;
        String str = Build.BOARD;
        s.h(str, "");
        String strM47constructorimpl = DeviceParameterResult.Success.StringValue.m47constructorimpl(str);
        int i11 = BuildConfig + 11;
        getSDKTransactionID = i11 % 128;
        if (i11 % 2 == 0) {
            return strM47constructorimpl;
        }
        throw null;
    }

    static void getSDKTransactionID() {
        getSDKReferenceNumber = (char) 34281;
        AuthenticationRequestParameters = (char) 35930;
        getSDKAppID = (char) 2162;
        getDeviceData = (char) 3643;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        BuildConfig = (getSDKTransactionID + 45) % 128;
        DeviceParameterResult.Success.StringValue stringValueM46boximpl = DeviceParameterResult.Success.StringValue.m46boximpl(AuthenticationRequestParameters());
        getSDKTransactionID = (BuildConfig + 53) % 128;
        return stringValueM46boximpl;
    }
}
