package atd.k;

import android.location.Location;
import android.view.ViewConfiguration;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/Latitude;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/Location;", "location", "<init>", "(Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/Location;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/Location;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ChallengeResult extends DeviceParameter {
    private static boolean AuthenticationRequestParameters = false;
    private static int ChallengeResult = 0;
    private static int ChallengeResultCancelled = 1;
    private static int getMessageVersion = 0;
    private static char[] getSDKAppID = null;
    private static int getSDKEphemeralPublicKey = 1;
    private static boolean getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final getAdditionalDetails getDeviceData;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/Latitude$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "MIN_VALUE", "", "MAX_VALUE", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b11) {
            this();
        }
    }

    static {
        getSDKTransactionID();
        ViewConfiguration.getScrollBarFadeDuration();
        new getDeviceData((byte) 0);
        int i11 = getSDKEphemeralPublicKey + R.styleable.AppCompatTheme_windowMinWidthMinor;
        getMessageVersion = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 71 / 0;
        }
    }

    public ChallengeResult(getAdditionalDetails getadditionaldetails) {
        s.i(getadditionaldetails, "");
        this.getDeviceData = getadditionaldetails;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double getSDKReferenceNumber(Location location) {
        int i11 = ChallengeResultCancelled + 41;
        ChallengeResult = i11 % 128;
        if (i11 % 2 != 0) {
            s.i(location, "");
            location.getLatitude();
            throw null;
        }
        s.i(location, "");
        double latitude = location.getLatitude();
        int i12 = ChallengeResult + 53;
        ChallengeResultCancelled = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 67 / 0;
        }
        return latitude;
    }

    static void getSDKTransactionID() {
        getSDKAppID = new char[]{21786, 21735, 21732};
        getSDKTransactionID = 1286296791;
        getSDKReferenceNumber = true;
        AuthenticationRequestParameters = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r8 = this;
            int r0 = atd.k.ChallengeResult.ChallengeResultCancelled
            int r0 = r0 + 57
            int r0 = r0 % 128
            atd.k.ChallengeResult.ChallengeResult = r0
            atd.k.getAdditionalDetails r0 = r8.getDeviceData
            atd.k.a r1 = new atd.k.a
            r1.<init>()
            atd.k.ChallengeResultCompleted r0 = r0.getSDKTransactionID(r1)
            boolean r1 = r0 instanceof atd.k.ChallengeResultCompleted.getDeviceData
            if (r1 == 0) goto L7a
            atd.k.ChallengeResultCompleted$getDeviceData r0 = (atd.k.ChallengeResultCompleted.getDeviceData) r0
            double r0 = r0.getSDKReferenceNumber()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            double r1 = r0.doubleValue()
            r3 = -4587338432941916160(0xc056800000000000, double:-90.0)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r4 = 0
            if (r3 > 0) goto L52
            int r3 = atd.k.ChallengeResult.ChallengeResult
            int r3 = r3 + 67
            int r5 = r3 % 128
            atd.k.ChallengeResult.ChallengeResultCancelled = r5
            int r3 = r3 % 2
            if (r3 == 0) goto L51
            r6 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 > 0) goto L5a
            int r5 = r5 + 85
            int r5 = r5 % 128
            atd.k.ChallengeResult.ChallengeResult = r5
            int r5 = r5 + 47
            int r5 = r5 % 128
            atd.k.ChallengeResult.ChallengeResultCancelled = r5
            goto L5b
        L51:
            throw r4
        L52:
            int r0 = atd.k.ChallengeResult.ChallengeResult
            int r0 = r0 + 115
            int r0 = r0 % 128
            atd.k.ChallengeResult.ChallengeResultCancelled = r0
        L5a:
            r0 = r4
        L5b:
            if (r0 == 0) goto L72
            int r1 = atd.k.ChallengeResult.ChallengeResult
            int r1 = r1 + 109
            int r1 = r1 % 128
            atd.k.ChallengeResult.ChallengeResultCancelled = r1
            double r0 = r0.doubleValue()
            double r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.DoubleValue.m19constructorimpl(r0)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$DoubleValue r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.DoubleValue.m18boximpl(r0)
            return r0
        L72:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r0 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r1 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r0.<init>(r1)
            return r0
        L7a:
            atd.k.ChallengeResultCompleted$getSDKReferenceNumber$getDeviceData r1 = atd.k.ChallengeResultCompleted.getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters
            boolean r1 = kotlin.jvm.internal.s.e(r0, r1)
            if (r1 == 0) goto L8a
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r0 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r1 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r0.<init>(r1)
            return r0
        L8a:
            atd.k.ChallengeResultCompleted$getSDKReferenceNumber$getSDKReferenceNumber r1 = atd.k.ChallengeResultCompleted.getSDKReferenceNumber.C0136getSDKReferenceNumber.getSDKAppID
            boolean r0 = kotlin.jvm.internal.s.e(r0, r1)
            if (r0 == 0) goto L9a
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r0 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r1 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.MISSING_PERMISSION
            r0.<init>(r1)
            return r0
        L9a:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.ChallengeResult.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }
}
