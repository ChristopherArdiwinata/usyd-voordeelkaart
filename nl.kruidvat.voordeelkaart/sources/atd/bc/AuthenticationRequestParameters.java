package atd.bc;

import atd.z.getSDKAppID;
import com.adyen.threeds2.R;
import g40.l;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/adyen/threeds2/internal/util/DestroyableString;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "thisRef", "Lg40/l;", "property", "getValue", "(Ljava/lang/Object;Lg40/l;)Ljava/lang/String;", "get", "()Ljava/lang/String;", "Ll30/j0;", "destroy", "()V", "_value", "Ljava/lang/String;", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AuthenticationRequestParameters {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 1;
    private String getSDKTransactionID;

    public AuthenticationRequestParameters(String str) {
        s.i(str, "");
        this.getSDKTransactionID = str;
    }

    private final String AuthenticationRequestParameters() {
        int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 11538006, -11538005, sDKAppID, new Object[]{this}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
    }

    public static /* synthetic */ Object getDeviceData(int i11, int i12, int i13, int i14, Object[] objArr, int i15, int i16) throws getSDKTransactionID {
        int i17 = ~i14;
        int i18 = (~(i17 | i13)) | i12;
        int i19 = ~i12;
        int i21 = ~(i19 | i13 | i14);
        int i22 = (~(i14 | i19)) | i13 | (~(i17 | i12));
        int i23 = i13 + i12 + i16 + ((-381402339) * i11) + ((-2062754392) * i15);
        int i24 = i23 * i23;
        int i25 = (1317609343 * i13) + 1063714816 + (1288888451 * i12) + (i18 * 14360446) + (14360446 * i21) + ((-14360446) * i22) + (1303248896 * i16) + (1454768128 * i11) + (808452096 * i15) + ((-1790509056) * i24);
        int i26 = ((i13 * (-1355236691)) - 921838429) + (i12 * (-1355236103)) + (i18 * (-294)) + (i21 * (-294)) + (i22 * 294) + (i16 * (-1355236397)) + (i11 * (-1583251481)) + (i15 * 1682205048) + (i24 * (-427491328));
        int i27 = i25 + (i26 * i26 * 844169216);
        if (i27 != 1) {
            return i27 != 2 ? i27 != 3 ? getSDKAppID(objArr) : getSDKTransactionID(objArr) : getSDKReferenceNumber(objArr);
        }
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i28 = getDeviceData;
        int i29 = (((i28 | 47) << 1) - (i28 ^ 47)) % 128;
        AuthenticationRequestParameters = i29;
        String str = authenticationRequestParameters.getSDKTransactionID;
        if (str == null) {
            throw new getSDKTransactionID();
        }
        getDeviceData = (i29 + 67) % 128;
        return str;
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i11 = getDeviceData;
        int i12 = i11 ^ 31;
        int i13 = -(-((i11 & 31) << 1));
        int i14 = (i12 ^ i13) + ((i13 & i12) << 1);
        AuthenticationRequestParameters = i14 % 128;
        if (i14 % 2 == 0) {
            int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
            int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
            return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 11538006, -11538005, sDKAppID, new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
        }
        int sDKAppID3 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID4 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        throw null;
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i11 = getDeviceData;
        int i12 = ((i11 | 83) << 1) - (i11 ^ 83);
        int i13 = i12 % 128;
        AuthenticationRequestParameters = i13;
        if (i12 % 2 != 0) {
            authenticationRequestParameters.getSDKTransactionID = null;
            int i14 = 43 / 0;
        } else {
            authenticationRequestParameters.getSDKTransactionID = null;
        }
        int i15 = ((i13 | 5) << 1) - (i13 ^ 5);
        getDeviceData = i15 % 128;
        if (i15 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        l lVar = (l) objArr[1];
        int i11 = AuthenticationRequestParameters;
        int i12 = i11 & 43;
        int i13 = (i11 | 43) & (~i12);
        int i14 = -(-(i12 << 1));
        int i15 = ((i13 | i14) << 1) - (i13 ^ i14);
        getDeviceData = i15 % 128;
        if (i15 % 2 != 0) {
            s.i(lVar, "");
            int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
            int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
            return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 11538006, -11538005, sDKAppID, new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
        }
        s.i(lVar, "");
        int sDKAppID3 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        throw null;
    }

    public final void getDeviceData() throws getSDKTransactionID {
        int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, sDKAppID, new Object[]{this}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
    }

    public final String getSDKTransactionID(l<?> lVar) {
        int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 889709166, -889709163, sDKAppID, new Object[]{this, lVar}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
    }

    public final String getSDKTransactionID() {
        int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, sDKAppID, new Object[]{this}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
    }
}
