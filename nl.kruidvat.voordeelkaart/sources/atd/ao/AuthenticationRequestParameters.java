package atd.ao;

import atd.bc.getSDKTransactionID;
import atd.y.ChallengeResultCompleted;
import atd.z.getSDKAppID;
import com.adyen.threeds2.R;
import g40.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001b\u0010\u0003\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f*\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u001b\u0010\u0004\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u0013\u0010\u000f*\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u001b\u0010\u0005\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u0016\u0010\u000f*\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/adyen/threeds2/internal/result/models/DeviceIdentifiers;", "", "", "platform", "platformVersion", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ll30/j0;", "destroy", "()V", "Lcom/adyen/threeds2/internal/util/DestroyableString;", "_platform", "Lcom/adyen/threeds2/internal/util/DestroyableString;", "getPlatform", "()Ljava/lang/String;", "getPlatform$delegate", "(Lcom/adyen/threeds2/internal/result/models/DeviceIdentifiers;)Ljava/lang/Object;", "_platformVersion", "getPlatformVersion", "getPlatformVersion$delegate", "_model", "getModel", "getModel$delegate", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AuthenticationRequestParameters {
    private static int ChallengeResultCancelled = 1;
    private static /* synthetic */ l<Object>[] getDeviceData = {o0.h(new f0(AuthenticationRequestParameters.class, "platform", "getPlatform()Ljava/lang/String;", 0)), o0.h(new f0(AuthenticationRequestParameters.class, "platformVersion", "getPlatformVersion()Ljava/lang/String;", 0)), o0.h(new f0(AuthenticationRequestParameters.class, "model", "getModel()Ljava/lang/String;", 0))};
    private static int getMessageVersion = 1;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKTransactionID;
    private final atd.bc.AuthenticationRequestParameters AuthenticationRequestParameters;
    private final atd.bc.AuthenticationRequestParameters getSDKAppID;
    private final atd.bc.AuthenticationRequestParameters getSDKReferenceNumber;

    static {
        int i11 = getMessageVersion;
        getSDKEphemeralPublicKey = ((((i11 | 36) << 1) - (i11 ^ 36)) - 1) % 128;
    }

    public AuthenticationRequestParameters(String str, String str2, String str3) {
        s.i(str, "");
        s.i(str2, "");
        s.i(str3, "");
        this.getSDKReferenceNumber = new atd.bc.AuthenticationRequestParameters(str);
        this.getSDKAppID = new atd.bc.AuthenticationRequestParameters(str2);
        this.AuthenticationRequestParameters = new atd.bc.AuthenticationRequestParameters(str3);
    }

    private static /* synthetic */ Object getDeviceData(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i11 = getSDKTransactionID;
        int i12 = i11 & 111;
        ChallengeResultCancelled = (i12 + ((i11 ^ 111) | i12)) % 128;
        String str = (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 889709166, -889709163, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters.AuthenticationRequestParameters, getDeviceData[2]}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        int i13 = getSDKTransactionID;
        int i14 = ((i13 & 59) - (~(i13 | 59))) - 1;
        ChallengeResultCancelled = i14 % 128;
        if (i14 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ Object getSDKAppID(int i11, int i12, int i13, Object[] objArr, int i14, int i15, int i16) {
        int i17 = ~i14;
        int i18 = (~(i17 | i11)) | i13;
        int i19 = i11 | i13 | i17;
        int i21 = i13 + i14 + i16 + (1159740906 * i15) + ((-617157175) * i12);
        int i22 = i21 * i21;
        int i23 = ((i13 * 934236018) - 2089811968) + (934236018 * i14) + (i18 * (-953110385)) + ((-953110385) * i19) + (953110385 * i17) + ((-18874368) * i16) + (1488977920 * i15) + (2111832064 * i12) + (2070937600 * i22);
        int i24 = (i13 * (-824977050)) + 1921657099 + (i14 * (-824977050)) + (i18 * (-923)) + (i19 * (-923)) + (i17 * 923) + (i16 * (-824977973)) + (i15 * (-135083378)) + (i12 * 1125239651) + (i22 * 298844160);
        int i25 = i23 + (i24 * i24 * 2098200576);
        if (i25 != 1) {
            if (i25 == 2) {
                return getDeviceData(objArr);
            }
            if (i25 != 3) {
                return getSDKAppID(objArr);
            }
            AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
            int i26 = ChallengeResultCancelled;
            getSDKTransactionID = (((i26 | 87) << 1) - (i26 ^ 87)) % 128;
            String str = (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 889709166, -889709163, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters.getSDKAppID, getDeviceData[1]}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
            int i27 = getSDKTransactionID;
            int i28 = i27 & 9;
            ChallengeResultCancelled = (((i27 | 9) & (~i28)) + (i28 << 1)) % 128;
            return str;
        }
        AuthenticationRequestParameters authenticationRequestParameters2 = (AuthenticationRequestParameters) objArr[0];
        int i29 = getSDKTransactionID;
        int i31 = i29 ^ R.styleable.AppCompatTheme_windowActionModeOverlay;
        int i32 = -(-((i29 & R.styleable.AppCompatTheme_windowActionModeOverlay) << 1));
        int i33 = (i31 & i32) + (i32 | i31);
        ChallengeResultCancelled = i33 % 128;
        int i34 = i33 % 2;
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters3 = authenticationRequestParameters2.getSDKReferenceNumber;
        if (i34 == 0) {
            return (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 889709166, -889709163, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters3, getDeviceData[1]}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        }
        return (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 889709166, -889709163, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters3, getDeviceData[0]}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
    }

    public final String AuthenticationRequestParameters() {
        int sDKReferenceNumber = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        return (String) getSDKAppID(sDKReferenceNumber, ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), -1292630607, new Object[]{this}, 1292630608, sDKReferenceNumber3, sDKReferenceNumber2);
    }

    public final String getSDKTransactionID() {
        int sDKReferenceNumber = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        return (String) getSDKAppID(sDKReferenceNumber, ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), 571649277, new Object[]{this}, -571649275, sDKReferenceNumber3, sDKReferenceNumber2);
    }

    public final void getDeviceData() {
        int sDKReferenceNumber = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        getSDKAppID(sDKReferenceNumber, ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), 2128887261, new Object[]{this}, -2128887261, sDKReferenceNumber3, sDKReferenceNumber2);
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) throws getSDKTransactionID {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i11 = getSDKTransactionID;
        ChallengeResultCancelled = (((i11 ^ 2) + ((i11 & 2) << 1)) - 1) % 128;
        atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters.getSDKReferenceNumber}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters.getSDKAppID}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters.AuthenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        int i12 = getSDKTransactionID;
        int i13 = (i12 & (-4)) | ((~i12) & 3);
        int i14 = -(-((i12 & 3) << 1));
        int i15 = (i13 & i14) + (i14 | i13);
        ChallengeResultCancelled = i15 % 128;
        if (i15 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final String getSDKAppID() {
        int sDKReferenceNumber = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
        return (String) getSDKAppID(sDKReferenceNumber, ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), 1952063035, new Object[]{this}, -1952063032, sDKReferenceNumber3, sDKReferenceNumber2);
    }
}
