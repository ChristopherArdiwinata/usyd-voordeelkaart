package atd.n;

import android.os.Build;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/build/Display;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "<init>", "()V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Success$StringValue;", "getDeviceParameterResult-GaL_DrQ", "()Ljava/lang/String;", "getDeviceParameterResult", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKReferenceNumber extends DeviceParameter {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 1;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/build/Display$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKTransactionID {
        public static int getSDKAppID;
        public static int getSDKReferenceNumber;

        private getSDKTransactionID() {
        }

        public static int getSDKReferenceNumber() {
            int i11 = getSDKReferenceNumber;
            int i12 = i11 % 8999292;
            getSDKReferenceNumber = i11 + 1;
            if (i12 != 0) {
                return getSDKAppID;
            }
            int iNextInt = new Random().nextInt();
            getSDKAppID = iNextInt;
            return iNextInt;
        }

        public /* synthetic */ getSDKTransactionID(byte b11) {
            this();
        }
    }

    static {
        AuthenticationRequestParameters();
        Gravity.getAbsoluteGravity(0, 0);
        ViewConfiguration.getMaximumDrawingCacheSize();
        KeyEvent.getDeadChar(0, 0);
        new getSDKTransactionID((byte) 0);
        getSDKReferenceNumber = (getSDKTransactionID + 79) % 128;
    }

    static void AuthenticationRequestParameters() {
        AuthenticationRequestParameters = 711855171;
    }

    private static String getSDKAppID() {
        getDeviceData = (getSDKAppID + 29) % 128;
        String str = Build.DISPLAY;
        s.h(str, "");
        String strM47constructorimpl = DeviceParameterResult.Success.StringValue.m47constructorimpl(str);
        getSDKAppID = (getDeviceData + 7) % 128;
        return strM47constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i11 = getSDKAppID + 25;
        getDeviceData = i11 % 128;
        if (i11 % 2 == 0) {
            DeviceParameterResult.Success.StringValue.m46boximpl(getSDKAppID());
            throw null;
        }
        DeviceParameterResult.Success.StringValue stringValueM46boximpl = DeviceParameterResult.Success.StringValue.m46boximpl(getSDKAppID());
        getSDKAppID = (getDeviceData + 57) % 128;
        return stringValueM46boximpl;
    }
}
