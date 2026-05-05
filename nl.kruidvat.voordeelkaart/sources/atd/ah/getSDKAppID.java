package atd.ah;

import android.os.Process;
import atd.n.ChallengeResult;
import com.adyen.threeds2.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class getSDKAppID {
    private static int BuildConfig = 0;
    private static int ChallengeResultCancelled = 1;
    public static int getDeviceData;
    public static int getSDKReferenceNumber;
    private final byte[] AuthenticationRequestParameters;
    private final byte[] getSDKAppID;
    private final byte[] getSDKTransactionID;

    getSDKAppID(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.AuthenticationRequestParameters = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.getSDKTransactionID = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : null;
        this.getSDKAppID = bArr3 != null ? Arrays.copyOf(bArr3, bArr3.length) : null;
    }

    public static int AuthenticationRequestParameters() {
        int i11 = getDeviceData;
        int i12 = i11 % 6243167;
        getDeviceData = i11 + 1;
        if (i12 != 0) {
            return getSDKReferenceNumber;
        }
        int iMyTid = Process.myTid();
        getSDKReferenceNumber = iMyTid;
        return iMyTid;
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i11 = BuildConfig;
        ChallengeResultCancelled = (((i11 | 25) << 1) - (i11 ^ 25)) % 128;
        byte[] bArr = getsdkappid.AuthenticationRequestParameters;
        if (bArr != null) {
            int i12 = ((i11 | 69) << 1) - (i11 ^ 69);
            ChallengeResultCancelled = i12 % 128;
            if (i12 % 2 == 0) {
                Arrays.fill(bArr, (byte) 1);
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            int i13 = BuildConfig;
            int i14 = i13 & 47;
            ChallengeResultCancelled = ((((i13 | 47) & (~i14)) - (~(i14 << 1))) - 1) % 128;
        }
        byte[] bArr2 = getsdkappid.getSDKTransactionID;
        if (bArr2 != null) {
            ChallengeResultCancelled = (BuildConfig + 71) % 128;
            Arrays.fill(bArr2, (byte) 0);
            int i15 = BuildConfig;
            int i16 = i15 ^ 29;
            ChallengeResultCancelled = (((((i15 & 29) | i16) << 1) - (~(-i16))) - 1) % 128;
        }
        byte[] bArr3 = getsdkappid.getSDKAppID;
        if (bArr3 != null) {
            int i17 = BuildConfig;
            int i18 = i17 & 105;
            ChallengeResultCancelled = (((((i17 ^ 105) | i18) << 1) - (~(-((i17 | 105) & (~i18))))) - 1) % 128;
            Arrays.fill(bArr3, (byte) 0);
            int i19 = BuildConfig;
            int i21 = i19 | 87;
            ChallengeResultCancelled = (((i21 << 1) - (~(-((~(i19 & 87)) & i21)))) - 1) % 128;
        }
        int i22 = BuildConfig;
        int i23 = i22 & 7;
        int i24 = -(-((i22 ^ 7) | i23));
        int i25 = ((i23 | i24) << 1) - (i24 ^ i23);
        ChallengeResultCancelled = i25 % 128;
        if (i25 % 2 == 0) {
            int i26 = 35 / 0;
        }
        return null;
    }

    public static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr, int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17 = ~i13;
        int i18 = ~i16;
        int i19 = ~(i17 | i18);
        int i21 = ~(i17 | i14);
        int i22 = i19 | i21 | (~(i18 | i14));
        int i23 = i21 | i16;
        int i24 = ~i14;
        int i25 = (~(i16 | i24 | i13)) | (~(i17 | i24 | i18)) | (~(i18 | i13 | i14));
        int i26 = i13 + i14 + i12 + ((-1329026341) * i15) + ((-1277752516) * i11);
        int i27 = i26 * i26;
        int i28 = ((1212708917 * i13) - 1912602624) + ((-659060787) * i14) + ((-1871769704) * i22) + (i23 * 935884852) + (935884852 * i25) + (276824064 * i12) + (494927872 * i15) + (1577058304 * i11) + ((-1783103488) * i27);
        int i29 = (i13 * 595972471) + 129777640 + (i14 * 595971967) + (i22 * (-504)) + (i23 * 252) + (i25 * 252) + (i12 * 595972219) + (i15 * (-1341978823)) + (i11 * 731850196) + (i27 * 1869086720);
        int i31 = i28 + (i29 * i29 * (-846725120));
        if (i31 != 1) {
            return i31 != 2 ? getSDKReferenceNumber(objArr) : getSDKAppID(objArr);
        }
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i32 = ChallengeResultCancelled;
        int i33 = i32 & R.styleable.AppCompatTheme_tooltipFrameBackground;
        BuildConfig = ((i33 - (~(-(-((i32 ^ R.styleable.AppCompatTheme_tooltipFrameBackground) | i33))))) - 1) % 128;
        byte[] bArr = getsdkappid.getSDKTransactionID;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i34 = BuildConfig;
        ChallengeResultCancelled = (((i34 & (-100)) | ((~i34) & 99)) + ((i34 & 99) << 1)) % 128;
        return bArrCopyOf;
    }

    public final void getDeviceData() {
        int sDKAppID = ChallengeResult.getSDKTransactionID.getSDKAppID();
        getSDKReferenceNumber(new Object[]{this}, ChallengeResult.getSDKTransactionID.getSDKAppID(), ChallengeResult.getSDKTransactionID.getSDKAppID(), -309456216, 309456218, ChallengeResult.getSDKTransactionID.getSDKAppID(), sDKAppID);
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i11 = BuildConfig;
        int i12 = (i11 ^ 83) + ((i11 & 83) << 1);
        ChallengeResultCancelled = i12 % 128;
        int i13 = i12 % 2;
        byte[] bArr = getsdkappid.getSDKAppID;
        if (i13 == 0) {
            Arrays.copyOf(bArr, bArr.length);
            throw null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i14 = ChallengeResultCancelled;
        BuildConfig = ((((i14 | 70) << 1) - (i14 ^ 70)) - 1) % 128;
        return bArrCopyOf;
    }

    public final byte[] getSDKReferenceNumber() {
        int sDKAppID = ChallengeResult.getSDKTransactionID.getSDKAppID();
        return (byte[]) getSDKReferenceNumber(new Object[]{this}, ChallengeResult.getSDKTransactionID.getSDKAppID(), ChallengeResult.getSDKTransactionID.getSDKAppID(), -1853715844, 1853715845, ChallengeResult.getSDKTransactionID.getSDKAppID(), sDKAppID);
    }

    public final byte[] getSDKAppID() {
        int sDKAppID = ChallengeResult.getSDKTransactionID.getSDKAppID();
        return (byte[]) getSDKReferenceNumber(new Object[]{this}, ChallengeResult.getSDKTransactionID.getSDKAppID(), ChallengeResult.getSDKTransactionID.getSDKAppID(), -799161082, 799161082, ChallengeResult.getSDKTransactionID.getSDKAppID(), sDKAppID);
    }
}
