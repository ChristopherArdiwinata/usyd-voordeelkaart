package atd.h;

import atd.am.getSDKEphemeralPublicKey;
import atd.c.ChallengeResultCancelled;
import atd.n.getSDKReferenceNumber;
import atd.z.getSDKAppID;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.threeds2.ProtocolErrorEvent;
import com.adyen.threeds2.R;
import com.adyen.threeds2.RuntimeErrorEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000\u001a:\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0000\u001a.\u0010\u0010\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0000¨\u0006\u0012"}, d2 = {"toErrorMessageRequest", "Lcom/adyen/threeds2/internal/api/challenge/model/ErrorMessageRequest;", "Lcom/adyen/threeds2/internal/api/challenge/model/type/ErrorType;", "messageRequest", "Lcom/adyen/threeds2/internal/api/challenge/model/MessageRequest;", "errorDetail", "", "toProtocolErrorEvent", "Lcom/adyen/threeds2/ProtocolErrorEvent;", "transactionIdentifiers", "Lcom/adyen/threeds2/internal/result/models/TransactionIdentifiers;", StatusResponse.RESULT_CODE, "Lcom/adyen/threeds2/internal/result/ResultCode;", "field", "Lcom/adyen/threeds2/internal/result/MessageField;", "messageVersion", "toRuntimeErrorEvent", "Lcom/adyen/threeds2/RuntimeErrorEvent;", "threeds2_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AuthenticationRequestParameters {
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;

    public static final atd.c.getSDKReferenceNumber AuthenticationRequestParameters(getSDKReferenceNumber getsdkreferencenumber, ChallengeResultCancelled challengeResultCancelled, String str) {
        int sDKAppID = atd.bc.getDeviceData.getSDKAppID();
        int sDKAppID2 = atd.bc.getDeviceData.getSDKAppID();
        return (atd.c.getSDKReferenceNumber) getDeviceData(atd.bc.getDeviceData.getSDKAppID(), sDKAppID2, -752075480, sDKAppID, 752075482, atd.bc.getDeviceData.getSDKAppID(), new Object[]{getsdkreferencenumber, challengeResultCancelled, str});
    }

    public static /* synthetic */ Object getDeviceData(int i11, int i12, int i13, int i14, int i15, int i16, Object[] objArr) {
        int i17 = ~((~i14) | i13);
        int i18 = (~((~i13) | (~i15))) | i17;
        int i19 = i13 | i15;
        int i21 = i13 + i15 + i12 + ((-39394691) * i11) + ((-2104995841) * i16);
        int i22 = i21 * i21;
        int i23 = ((i13 * 1773844906) - 1404835566) + (i15 * 1773844906) + (i17 * (-613)) + (i18 * 613) + (i19 * 613) + (1773845519 * i12) + (1055723859 * i11) + (1996616689 * i16) + (i22 * (-1450508288));
        int i24 = (i13 * (-1880913482)) + 198443008 + ((-1880913482) * i15) + ((-1126725195) * i17) + (i18 * 1126725195) + (1126725195 * i19) + ((-754188288) * i12) + ((-1529085952) * i11) + ((-319553536) * i16) + ((-289079296) * i22) + (i23 * i23 * (-778371072));
        if (i24 == 1) {
            getSDKReferenceNumber getsdkreferencenumber = (getSDKReferenceNumber) objArr[0];
            atd.ao.getSDKReferenceNumber getsdkreferencenumber2 = (atd.ao.getSDKReferenceNumber) objArr[1];
            String str = (String) objArr[2];
            getSDKEphemeralPublicKey getsdkephemeralpublickey = (getSDKEphemeralPublicKey) objArr[3];
            atd.am.getSDKReferenceNumber getsdkreferencenumber3 = (atd.am.getSDKReferenceNumber) objArr[4];
            String str2 = (String) objArr[5];
            s.i(getsdkreferencenumber, "");
            s.i(getsdkreferencenumber2, "");
            s.i(getsdkephemeralpublickey, "");
            s.i(getsdkreferencenumber3, "");
            String str3 = (String) atd.ao.getSDKReferenceNumber.getSDKAppID(getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), 2021838210, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), -2021838209, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), new Object[]{getsdkreferencenumber2});
            return new atd.ab.getSDKAppID(str3, new atd.ab.getSDKTransactionID(str3, getsdkreferencenumber.getSDKTransactionID(), getsdkreferencenumber.getSDKAppID(), str), atd.am.getSDKAppID.getSDKTransactionID(getsdkephemeralpublickey, getsdkreferencenumber3 != atd.am.getSDKReferenceNumber.NONE ? getsdkreferencenumber3 : null, getsdkreferencenumber2, str2));
        }
        if (i24 == 2) {
            getSDKReferenceNumber getsdkreferencenumber4 = (getSDKReferenceNumber) objArr[0];
            ChallengeResultCancelled challengeResultCancelled = (ChallengeResultCancelled) objArr[1];
            String str4 = (String) objArr[2];
            s.i(getsdkreferencenumber4, "");
            s.i(challengeResultCancelled, "");
            atd.ao.getSDKReferenceNumber getsdkreferencenumber5 = (atd.ao.getSDKReferenceNumber) atd.ao.getSDKReferenceNumber.getSDKAppID(getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), -1663327888, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), 1663327893, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), new Object[]{challengeResultCancelled.ChallengeResultCancelled()});
            atd.bc.AuthenticationRequestParameters authenticationRequestParameters = new atd.bc.AuthenticationRequestParameters(str4 != null ? str4 : "");
            String str5 = (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{challengeResultCancelled.getMessageVersion()}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
            atd.bc.AuthenticationRequestParameters sDKEphemeralPublicKey = challengeResultCancelled.getSDKEphemeralPublicKey();
            return new atd.c.getSDKReferenceNumber(getsdkreferencenumber4, getsdkreferencenumber5, authenticationRequestParameters, str5, sDKEphemeralPublicKey != null ? (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{sDKEphemeralPublicKey}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID()) : null);
        }
        getSDKReferenceNumber getsdkreferencenumber6 = (getSDKReferenceNumber) objArr[0];
        atd.ao.getSDKReferenceNumber getsdkreferencenumber7 = (atd.ao.getSDKReferenceNumber) objArr[1];
        String str6 = (String) objArr[2];
        getSDKEphemeralPublicKey getsdkephemeralpublickey2 = (getSDKEphemeralPublicKey) objArr[3];
        String str7 = (String) objArr[4];
        s.i(getsdkreferencenumber6, "");
        s.i(getsdkreferencenumber7, "");
        s.i(str6, "");
        s.i(getsdkephemeralpublickey2, "");
        atd.ab.getSDKReferenceNumber getsdkreferencenumber8 = new atd.ab.getSDKReferenceNumber(getsdkreferencenumber6.getSDKTransactionID(), getsdkreferencenumber6.getSDKAppID(), atd.am.getSDKAppID.getDeviceData(getsdkephemeralpublickey2, getsdkreferencenumber7, str7));
        int i25 = getSDKAppID;
        int i26 = i25 & 1;
        int i27 = -(-((i25 ^ 1) | i26));
        getSDKReferenceNumber = ((i26 & i27) + (i27 | i26)) % 128;
        return getsdkreferencenumber8;
    }

    public static final RuntimeErrorEvent getSDKTransactionID(getSDKReferenceNumber getsdkreferencenumber, atd.ao.getSDKReferenceNumber getsdkreferencenumber2, String str, getSDKEphemeralPublicKey getsdkephemeralpublickey, String str2) {
        int sDKAppID = atd.bc.getDeviceData.getSDKAppID();
        int sDKAppID2 = atd.bc.getDeviceData.getSDKAppID();
        return (RuntimeErrorEvent) getDeviceData(atd.bc.getDeviceData.getSDKAppID(), sDKAppID2, -500890710, sDKAppID, 500890710, atd.bc.getDeviceData.getSDKAppID(), new Object[]{getsdkreferencenumber, getsdkreferencenumber2, str, getsdkephemeralpublickey, str2});
    }

    public static final ProtocolErrorEvent getSDKTransactionID(getSDKReferenceNumber getsdkreferencenumber, atd.ao.getSDKReferenceNumber getsdkreferencenumber2, String str, getSDKEphemeralPublicKey getsdkephemeralpublickey, atd.am.getSDKReferenceNumber getsdkreferencenumber3, String str2) {
        int sDKAppID = atd.bc.getDeviceData.getSDKAppID();
        int sDKAppID2 = atd.bc.getDeviceData.getSDKAppID();
        return (ProtocolErrorEvent) getDeviceData(atd.bc.getDeviceData.getSDKAppID(), sDKAppID2, 1168736133, sDKAppID, -1168736132, atd.bc.getDeviceData.getSDKAppID(), new Object[]{getsdkreferencenumber, getsdkreferencenumber2, str, getsdkephemeralpublickey, getsdkreferencenumber3, str2});
    }
}
