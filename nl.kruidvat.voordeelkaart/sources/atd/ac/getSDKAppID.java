package atd.ac;

import atd.am.getSDKEphemeralPublicKey;
import atd.h.getSDKReferenceNumber;
import atd.y.getSDKAppID;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0019B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/adyen/threeds2/internal/exception/ThreeDS2ChallengeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "protocolErrorMessage", "Lcom/adyen/threeds2/internal/api/challenge/model/type/ErrorType;", "protocolErrorType", "Lcom/adyen/threeds2/internal/result/ResultCode;", StatusResponse.RESULT_CODE, "Lcom/adyen/threeds2/internal/result/MessageField;", "messageField", "<init>", "(Ljava/lang/String;Lcom/adyen/threeds2/internal/api/challenge/model/type/ErrorType;Lcom/adyen/threeds2/internal/result/ResultCode;Lcom/adyen/threeds2/internal/result/MessageField;)V", "message", "errorType", "(Ljava/lang/String;Lcom/adyen/threeds2/internal/api/challenge/model/type/ErrorType;Lcom/adyen/threeds2/internal/result/ResultCode;)V", "Lcom/adyen/threeds2/internal/api/challenge/model/type/ErrorType;", "getProtocolErrorType", "()Lcom/adyen/threeds2/internal/api/challenge/model/type/ErrorType;", "Lcom/adyen/threeds2/internal/result/ResultCode;", "getResultCode", "()Lcom/adyen/threeds2/internal/result/ResultCode;", "Lcom/adyen/threeds2/internal/result/MessageField;", "getMessageField", "()Lcom/adyen/threeds2/internal/result/MessageField;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKAppID extends Exception {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static int getMessageVersion = 1;
    private static int getSDKEphemeralPublicKey;
    private final getSDKReferenceNumber getSDKAppID;
    private final getSDKEphemeralPublicKey getSDKReferenceNumber;
    private final atd.am.getSDKReferenceNumber getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/exception/ThreeDS2ChallengeException$Companion;", "", "<init>", "()V", "serialVersionUID", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b11) {
            this();
        }
    }

    static {
        new getDeviceData((byte) 0);
        int i11 = getMessageVersion;
        int i12 = i11 & 45;
        int i13 = i12 + ((i11 ^ 45) | i12);
        getSDKEphemeralPublicKey = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
    }

    public /* synthetic */ getSDKAppID(String str, getSDKReferenceNumber getsdkreferencenumber, getSDKEphemeralPublicKey getsdkephemeralpublickey, byte b11) {
        this(str, getsdkreferencenumber, getsdkephemeralpublickey, atd.am.getSDKReferenceNumber.NONE);
    }

    public static /* synthetic */ Object AuthenticationRequestParameters(int i11, Object[] objArr, int i12, int i13, int i14, int i15, int i16) {
        int i17 = ~i12;
        int i18 = (~(i17 | i14)) | i15;
        int i19 = (~(i17 | (~i14))) | (~((~i15) | i17)) | (~(i15 | i12 | i14));
        int i21 = ~(i14 | i15);
        int i22 = i15 + i12 + i13 + ((-813770285) * i11) + (135932771 * i16);
        int i23 = i22 * i22;
        int i24 = (526900465 * i15) + 74317824 + ((-1745228167) * i12) + ((-249289968) * i18) + (2022838664 * i19) + ((-2022838664) * i21) + (277610496 * i13) + (1331953664 * i11) + ((-366739456) * i16) + ((-1308753920) * i23);
        int i25 = (i15 * 1149714451) + 247108311 + (i12 * 1149714091) + (i18 * (-720)) + (i19 * (-360)) + (i21 * 360) + (i13 * 1149713731) + (i11 * 1918847289) + (i16 * (-2006650391)) + (i23 * 460980224);
        int i26 = i24 + (i25 * i25 * (-1418592256));
        if (i26 == 1) {
            return getSDKTransactionID(objArr);
        }
        if (i26 == 2) {
            return getSDKReferenceNumber(objArr);
        }
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i27 = getDeviceData;
        int i28 = i27 & 99;
        int i29 = (i27 ^ 99) | i28;
        AuthenticationRequestParameters = ((i28 & i29) + (i28 | i29)) % 128;
        getSDKReferenceNumber getsdkreferencenumber = getsdkappid.getSDKAppID;
        AuthenticationRequestParameters = (((i27 | 23) << 1) - (i27 ^ 23)) % 128;
        return getsdkreferencenumber;
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i11 = AuthenticationRequestParameters;
        int i12 = i11 & 45;
        int i13 = (i11 ^ 45) | i12;
        getDeviceData = (((i12 | i13) << 1) - (i12 ^ i13)) % 128;
        getSDKEphemeralPublicKey getsdkephemeralpublickey = getsdkappid.getSDKReferenceNumber;
        int i14 = i11 + 39;
        getDeviceData = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 49 / 0;
        }
        return getsdkephemeralpublickey;
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i11 = AuthenticationRequestParameters;
        int i12 = ((i11 ^ 10) + ((i11 & 10) << 1)) - 1;
        getDeviceData = i12 % 128;
        int i13 = i12 % 2;
        atd.am.getSDKReferenceNumber getsdkreferencenumber = getsdkappid.getSDKTransactionID;
        if (i13 == 0) {
            return getsdkreferencenumber;
        }
        throw null;
    }

    public final getSDKReferenceNumber getDeviceData() {
        int iAuthenticationRequestParameters = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters2 = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        return (getSDKReferenceNumber) AuthenticationRequestParameters(getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters(), new Object[]{this}, -1765154184, iAuthenticationRequestParameters2, iAuthenticationRequestParameters, 1765154184, getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters());
    }

    public final atd.am.getSDKReferenceNumber getSDKAppID() {
        int iAuthenticationRequestParameters = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters2 = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        return (atd.am.getSDKReferenceNumber) AuthenticationRequestParameters(getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters(), new Object[]{this}, -1231393214, iAuthenticationRequestParameters2, iAuthenticationRequestParameters, 1231393215, getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters());
    }

    public final getSDKEphemeralPublicKey getSDKReferenceNumber() {
        int iAuthenticationRequestParameters = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters2 = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        return (getSDKEphemeralPublicKey) AuthenticationRequestParameters(getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters(), new Object[]{this}, -1410018444, iAuthenticationRequestParameters2, iAuthenticationRequestParameters, 1410018446, getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getSDKAppID(String str, getSDKReferenceNumber getsdkreferencenumber, getSDKEphemeralPublicKey getsdkephemeralpublickey, atd.am.getSDKReferenceNumber getsdkreferencenumber2) {
        super(str);
        s.i(str, "");
        s.i(getsdkreferencenumber, "");
        s.i(getsdkephemeralpublickey, "");
        s.i(getsdkreferencenumber2, "");
        this.getSDKAppID = getsdkreferencenumber;
        this.getSDKReferenceNumber = getsdkephemeralpublickey;
        this.getSDKTransactionID = getsdkreferencenumber2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public getSDKAppID(String str, getSDKReferenceNumber getsdkreferencenumber, getSDKEphemeralPublicKey getsdkephemeralpublickey) {
        this(str, getsdkreferencenumber, getsdkephemeralpublickey, atd.am.getSDKReferenceNumber.NONE);
        s.i(str, "");
        s.i(getsdkreferencenumber, "");
        s.i(getsdkephemeralpublickey, "");
    }
}
