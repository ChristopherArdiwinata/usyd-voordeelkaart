package atd.ak;

import atd.bc.getSDKEphemeralPublicKey;
import atd.x.ChallengeResult;
import com.adyen.threeds2.R;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthenticationRequestParameters implements com.adyen.threeds2.AuthenticationRequestParameters {
    private static int ChallengeResultCancelled = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private String AuthenticationRequestParameters;
    private String getDeviceData;
    private String getMessageVersion;
    private String getSDKAppID;
    private String getSDKReferenceNumber;
    private String getSDKTransactionID;

    public AuthenticationRequestParameters(String str, String str2, String str3, String str4, String str5, String str6) throws Throwable {
        getSDKEphemeralPublicKey.getSDKAppID(str, atd.aa.getDeviceData.SDK_TRANSACTION_ID);
        getSDKEphemeralPublicKey.getSDKAppID(str2, atd.aa.getDeviceData.DEVICE_DATA);
        getSDKEphemeralPublicKey.getSDKAppID(str3, atd.aa.getDeviceData.SDK_EPHEMERAL_PUBLIC_KEY);
        getSDKEphemeralPublicKey.getSDKAppID(str4, atd.aa.getDeviceData.SDK_APP_ID);
        getSDKEphemeralPublicKey.getSDKAppID(str5, atd.aa.getDeviceData.SDK_REFERENCE_NUMBER);
        getSDKEphemeralPublicKey.getSDKAppID(str6, atd.aa.getDeviceData.MESSAGE_VERSION);
        this.getSDKAppID = str;
        this.getSDKTransactionID = str2;
        this.getDeviceData = str3;
        this.getSDKReferenceNumber = str4;
        this.AuthenticationRequestParameters = str5;
        this.getMessageVersion = str6;
    }

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i11 = ChallengeResultCancelled;
        int i12 = (i11 | 43) << 1;
        int i13 = -(((~i11) & 43) | (i11 & (-44)));
        int i14 = (i12 & i13) + (i13 | i12);
        getSDKEphemeralPublicKey = i14 % 128;
        int i15 = i14 % 2;
        String str = authenticationRequestParameters.getSDKTransactionID;
        if (i15 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ Object getSDKAppID(int i11, int i12, Object[] objArr, int i13, int i14, int i15, int i16) {
        int i17 = ~i15;
        int i18 = ~i11;
        int i19 = ~i12;
        int i21 = (~(i18 | i19)) | i17;
        int i22 = ~(i12 | i11);
        int i23 = i21 | i22;
        int i24 = (~(i17 | i11)) | (~(i17 | i19)) | (~(i19 | i11));
        int i25 = i11 + i15 + i14 + (669352129 * i13) + (266941808 * i16);
        int i26 = i25 * i25;
        int i27 = (720661947 * i11) + 1572077568 + ((-1243901369) * i15) + (1165201990 * i23) + (i22 * (-1165201990)) + ((-1165201990) * i24) + (1885863936 * i14) + ((-1100480512) * i13) + ((-1249902592) * i16) + ((-491520000) * i26);
        int i28 = (i11 * 1617402437) + 56426783 + (i15 * 1617401273) + (i23 * (-582)) + (i22 * 582) + (i24 * 582) + (i14 * 1617401855) + (i13 * 1244927807) + (i16 * (-404665712)) + (i26 * (-45350912));
        switch (i27 + (i28 * i28 * 1565261824)) {
            case 1:
                return getSDKReferenceNumber(objArr);
            case 2:
                return getSDKTransactionID(objArr);
            case 3:
                AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
                int i29 = ChallengeResultCancelled;
                int i31 = i29 ^ R.styleable.AppCompatTheme_windowFixedWidthMinor;
                int i32 = i29 & R.styleable.AppCompatTheme_windowFixedWidthMinor;
                int i33 = (i31 | i32) << 1;
                int i34 = -((i29 | R.styleable.AppCompatTheme_windowFixedWidthMinor) & (~i32));
                getSDKEphemeralPublicKey = (((i33 | i34) << 1) - (i34 ^ i33)) % 128;
                String str = authenticationRequestParameters.getDeviceData;
                ChallengeResultCancelled = ((((r9 | 6) << 1) - (r9 ^ 6)) - 1) % 128;
                return str;
            case 4:
                AuthenticationRequestParameters authenticationRequestParameters2 = (AuthenticationRequestParameters) objArr[0];
                int i35 = ChallengeResultCancelled;
                int i36 = (i35 & (-30)) | ((~i35) & 29);
                int i37 = -(-((i35 & 29) << 1));
                int i38 = ((i36 ^ i37) + ((i37 & i36) << 1)) % 128;
                getSDKEphemeralPublicKey = i38;
                String str2 = authenticationRequestParameters2.getSDKAppID;
                int i39 = i38 & 15;
                ChallengeResultCancelled = (((~i39) & (i38 | 15)) + (i39 << 1)) % 128;
                return str2;
            case 5:
                AuthenticationRequestParameters authenticationRequestParameters3 = (AuthenticationRequestParameters) objArr[0];
                int i41 = (ChallengeResultCancelled + 55) % 128;
                getSDKEphemeralPublicKey = i41;
                String str3 = authenticationRequestParameters3.getMessageVersion;
                ChallengeResultCancelled = (i41 + 87) % 128;
                return str3;
            case 6:
                AuthenticationRequestParameters authenticationRequestParameters4 = (AuthenticationRequestParameters) objArr[0];
                int i42 = ChallengeResultCancelled;
                int i43 = i42 & 45;
                getSDKEphemeralPublicKey = ((((~i43) & (i42 | 45)) - (~(i43 << 1))) - 1) % 128;
                String str4 = authenticationRequestParameters4.getSDKReferenceNumber;
                int i44 = i42 & 65;
                getSDKEphemeralPublicKey = (((((i42 ^ 65) | i44) << 1) - (~(-((i42 | 65) & (~i44))))) - 1) % 128;
                return str4;
            default:
                return AuthenticationRequestParameters(objArr);
        }
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        System.identityHashCode(authenticationRequestParameters);
        System.identityHashCode(authenticationRequestParameters);
        String str = authenticationRequestParameters.AuthenticationRequestParameters;
        int i11 = ChallengeResultCancelled;
        int i12 = (i11 & (-116)) | ((~i11) & R.styleable.AppCompatTheme_tooltipFrameBackground);
        int i13 = (i11 & R.styleable.AppCompatTheme_tooltipFrameBackground) << 1;
        int i14 = (i12 ^ i13) + ((i13 & i12) << 1);
        getSDKEphemeralPublicKey = i14 % 128;
        if (i14 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i11 = ChallengeResultCancelled;
        int i12 = (-2) - ((((i11 | 22) << 1) - (i11 ^ 22)) ^ (-1));
        getSDKEphemeralPublicKey = i12 % 128;
        if (i12 % 2 == 0) {
            authenticationRequestParameters.getSDKAppID = null;
            authenticationRequestParameters.getSDKTransactionID = null;
            authenticationRequestParameters.getDeviceData = null;
            authenticationRequestParameters.getSDKReferenceNumber = null;
            authenticationRequestParameters.AuthenticationRequestParameters = null;
            authenticationRequestParameters.getMessageVersion = null;
            int i13 = 35 / 0;
        } else {
            authenticationRequestParameters.getSDKAppID = null;
            authenticationRequestParameters.getSDKTransactionID = null;
            authenticationRequestParameters.getDeviceData = null;
            authenticationRequestParameters.getSDKReferenceNumber = null;
            authenticationRequestParameters.AuthenticationRequestParameters = null;
            authenticationRequestParameters.getMessageVersion = null;
        }
        int i14 = ((i11 ^ 63) | (i11 & 63)) << 1;
        int i15 = -((i11 & (-64)) | ((~i11) & 63));
        getSDKEphemeralPublicKey = ((i14 ^ i15) + ((i14 & i15) << 1)) % 128;
        return null;
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getDeviceData() {
        return (String) getSDKAppID(1090422577, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -1090422577, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getMessageVersion() {
        return (String) getSDKAppID(688859004, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -688858999, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getSDKEphemeralPublicKey() {
        return (String) getSDKAppID(1775408355, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -1775408352, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    public final void AuthenticationRequestParameters() {
        getSDKAppID(882022779, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -882022777, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getSDKReferenceNumber() {
        return (String) getSDKAppID(437904200, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -437904199, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getSDKAppID() {
        return (String) getSDKAppID(1501881301, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -1501881295, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getSDKTransactionID() {
        return (String) getSDKAppID(-318274702, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), 318274706, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }
}
