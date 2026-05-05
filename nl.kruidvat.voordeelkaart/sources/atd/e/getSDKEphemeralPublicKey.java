package atd.e;

import atd.n.getSDKTransactionID;
import atd.z.getSDKAppID;
import com.adyen.threeds2.R;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/adyen/threeds2/internal/SdkTransactionIdentifier;", "", "<init>", "()V", "Ll30/j0;", "generate", "destroy", "Lcom/adyen/threeds2/internal/util/DestroyableString;", "_value", "Lcom/adyen/threeds2/internal/util/DestroyableString;", "", "getValue", "()Ljava/lang/String;", "value", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKEphemeralPublicKey {
    private static atd.bc.AuthenticationRequestParameters AuthenticationRequestParameters = null;
    private static int getDeviceData = 1;
    private static int getMessageVersion = 1;
    private static int getSDKAppID;
    public static final getSDKEphemeralPublicKey getSDKReferenceNumber = new getSDKEphemeralPublicKey();
    private static int getSDKTransactionID;

    static {
        int i11 = getSDKAppID + 48;
        int i12 = (i11 ^ (-1)) + (i11 << 1);
        getMessageVersion = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    private getSDKEphemeralPublicKey() {
    }

    public static /* synthetic */ Object AuthenticationRequestParameters(int i11, int i12, int i13, Object[] objArr, int i14, int i15, int i16) {
        int i17 = ~i16;
        int i18 = ~i13;
        int i19 = (~(i17 | i18)) | (~(i17 | i11)) | (~(i18 | i11));
        int i21 = ~(i13 | i17);
        int i22 = i11 | i21 | (~(i18 | i16));
        int i23 = i11 + i16 + i12 + (1997535707 * i14) + (1930545336 * i15);
        int i24 = i23 * i23;
        int i25 = ((-1352905585) * i11) + 1468203008 + ((-417352845) * i16) + (i19 * 1679707278) + (1679707278 * i21) + ((-1679707278) * i22) + (1262354432 * i12) + ((-1408630784) * i14) + ((-2070937600) * i15) + (392888320 * i24);
        int i26 = (i11 * (-2054695253)) + 138751921 + (i16 * (-2054693473)) + (i19 * (-890)) + (i21 * (-890)) + (i22 * 890) + (i12 * (-2054694363)) + (i14 * 1502648999) + (i15 * 931574424) + (i24 * (-2139684864));
        int i27 = i25 + (i26 * i26 * (-174260224));
        if (i27 != 1) {
            return i27 != 2 ? getDeviceData(objArr) : AuthenticationRequestParameters(objArr);
        }
        String string = UUID.randomUUID().toString();
        s.h(string, "");
        AuthenticationRequestParameters = new atd.bc.AuthenticationRequestParameters(string);
        int i28 = getSDKTransactionID;
        getDeviceData = (((i28 | 57) << 1) - (i28 ^ 57)) % 128;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004f, code lost:
    
        if (r9 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (r9 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
    
        r0 = atd.e.getSDKEphemeralPublicKey.getSDKTransactionID;
        r2 = r0 & 83;
        r1 = ((r0 ^ 83) | r2) << 1;
        r0 = -((r0 | 83) & (~r2));
        r2 = ((r1 & r0) + (r0 | r1)) % 128;
        atd.e.getSDKEphemeralPublicKey.getDeviceData = r2;
        r0 = ((r2 | 91) << 1) - (r2 ^ 91);
        atd.e.getSDKEphemeralPublicKey.getSDKTransactionID = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009a, code lost:
    
        if ((r0 % 2) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009c, code lost:
    
        r0 = 17 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a0, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getDeviceData(java.lang.Object[] r9) throws atd.e.ChallengeResultCancelled {
        /*
            int r9 = atd.e.getSDKEphemeralPublicKey.getSDKTransactionID
            int r0 = r9 + 5
            int r1 = r0 % 128
            atd.e.getSDKEphemeralPublicKey.getDeviceData = r1
            int r0 = r0 % 2
            if (r0 == 0) goto Lad
            atd.bc.AuthenticationRequestParameters r0 = atd.e.getSDKEphemeralPublicKey.AuthenticationRequestParameters     // Catch: atd.bc.getSDKTransactionID -> La7
            if (r0 == 0) goto La1
            r1 = r9 ^ 105(0x69, float:1.47E-43)
            r2 = r9 & 105(0x69, float:1.47E-43)
            r1 = r1 | r2
            int r1 = r1 << 1
            r2 = r9 & (-106(0xffffffffffffff96, float:NaN))
            int r9 = ~r9
            r3 = 105(0x69, float:1.47E-43)
            r9 = r9 & r3
            r9 = r9 | r2
            int r9 = -r9
            int r9 = ~r9
            int r1 = r1 - r9
            int r1 = r1 + (-1)
            int r9 = r1 % 128
            atd.e.getSDKEphemeralPublicKey.getDeviceData = r9
            int r1 = r1 % 2
            if (r1 != 0) goto L55
            java.lang.Object[] r6 = new java.lang.Object[]{r0}     // Catch: atd.bc.getSDKTransactionID -> La7
            int r5 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()     // Catch: atd.bc.getSDKTransactionID -> La7
            int r8 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()     // Catch: atd.bc.getSDKTransactionID -> La7
            int r2 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()     // Catch: atd.bc.getSDKTransactionID -> La7
            int r7 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()     // Catch: atd.bc.getSDKTransactionID -> La7
            r4 = 600043858(0x23c3f152, float:2.1244145E-17)
            r3 = -600043858(0xffffffffdc3c0eae, float:-2.1173374E17)
            java.lang.Object r9 = atd.bc.AuthenticationRequestParameters.getDeviceData(r2, r3, r4, r5, r6, r7, r8)     // Catch: atd.bc.getSDKTransactionID -> La7
            java.lang.String r9 = (java.lang.String) r9     // Catch: atd.bc.getSDKTransactionID -> La7
            r0 = 61
            int r0 = r0 / 0
            if (r9 == 0) goto La1
            goto L77
        L52:
            r0 = move-exception
            r9 = r0
            throw r9
        L55:
            java.lang.Object[] r4 = new java.lang.Object[]{r0}     // Catch: atd.bc.getSDKTransactionID -> La7
            int r3 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()     // Catch: atd.bc.getSDKTransactionID -> La7
            int r6 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()     // Catch: atd.bc.getSDKTransactionID -> La7
            int r0 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()     // Catch: atd.bc.getSDKTransactionID -> La7
            int r5 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()     // Catch: atd.bc.getSDKTransactionID -> La7
            r2 = 600043858(0x23c3f152, float:2.1244145E-17)
            r1 = -600043858(0xffffffffdc3c0eae, float:-2.1173374E17)
            java.lang.Object r9 = atd.bc.AuthenticationRequestParameters.getDeviceData(r0, r1, r2, r3, r4, r5, r6)     // Catch: atd.bc.getSDKTransactionID -> La7
            java.lang.String r9 = (java.lang.String) r9     // Catch: atd.bc.getSDKTransactionID -> La7
            if (r9 == 0) goto La1
        L77:
            int r0 = atd.e.getSDKEphemeralPublicKey.getSDKTransactionID
            r1 = r0 ^ 83
            r2 = r0 & 83
            r1 = r1 | r2
            int r1 = r1 << 1
            int r2 = ~r2
            r0 = r0 | 83
            r0 = r0 & r2
            int r0 = -r0
            r2 = r1 & r0
            r0 = r0 | r1
            int r2 = r2 + r0
            int r2 = r2 % 128
            atd.e.getSDKEphemeralPublicKey.getDeviceData = r2
            r0 = r2 | 91
            int r0 = r0 << 1
            r1 = r2 ^ 91
            int r0 = r0 - r1
            int r1 = r0 % 128
            atd.e.getSDKEphemeralPublicKey.getSDKTransactionID = r1
            int r0 = r0 % 2
            if (r0 == 0) goto La0
            r0 = 17
            int r0 = r0 / 0
        La0:
            return r9
        La1:
            atd.e.ChallengeResultCancelled r9 = new atd.e.ChallengeResultCancelled     // Catch: atd.bc.getSDKTransactionID -> La7
            r9.<init>()     // Catch: atd.bc.getSDKTransactionID -> La7
            throw r9     // Catch: atd.bc.getSDKTransactionID -> La7
        La7:
            atd.e.ChallengeResultCancelled r9 = new atd.e.ChallengeResultCancelled
            r9.<init>()
            throw r9
        Lad:
            r9 = 0
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.getSDKEphemeralPublicKey.getDeviceData(java.lang.Object[]):java.lang.Object");
    }

    public static String getSDKAppID() {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        return (String) AuthenticationRequestParameters(-899766066, getSDKTransactionID.getSDKAppID.getSDKAppID(), sDKAppID, new Object[0], getSDKTransactionID.getSDKAppID.getSDKAppID(), getSDKTransactionID.getSDKAppID.getSDKAppID(), 899766066);
    }

    public static void getSDKReferenceNumber() {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        AuthenticationRequestParameters(1085225141, getSDKTransactionID.getSDKAppID.getSDKAppID(), sDKAppID, new Object[0], getSDKTransactionID.getSDKAppID.getSDKAppID(), getSDKTransactionID.getSDKAppID.getSDKAppID(), -1085225140);
    }

    public static void getSDKTransactionID() {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        AuthenticationRequestParameters(-1415593479, getSDKTransactionID.getSDKAppID.getSDKAppID(), sDKAppID, new Object[0], getSDKTransactionID.getSDKAppID.getSDKAppID(), getSDKTransactionID.getSDKAppID.getSDKAppID(), 1415593481);
    }

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) throws atd.bc.getSDKTransactionID {
        int i11 = getDeviceData;
        int i12 = i11 & 91;
        int i13 = ((i12 - (~((i11 ^ 91) | i12))) - 1) % 128;
        getSDKTransactionID = i13;
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters = AuthenticationRequestParameters;
        if (authenticationRequestParameters != null) {
            int i14 = ((i13 & 29) - (~(-(-(i13 | 29))))) - 1;
            getDeviceData = i14 % 128;
            if (i14 % 2 == 0) {
                atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
                throw null;
            }
            atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
            getSDKTransactionID = (getDeviceData + 53) % 128;
        } else {
            int i15 = ((i11 ^ 3) | (i11 & 3)) << 1;
            int i16 = -(((~i11) & 3) | (i11 & (-4)));
            getSDKTransactionID = (((i15 | i16) << 1) - (i16 ^ i15)) % 128;
        }
        AuthenticationRequestParameters = null;
        int i17 = getSDKTransactionID;
        int i18 = i17 & 13;
        int i19 = ((i17 ^ 13) | i18) << 1;
        int i21 = -((i17 | 13) & (~i18));
        int i22 = (i19 ^ i21) + ((i21 & i19) << 1);
        getDeviceData = i22 % 128;
        if (i22 % 2 != 0) {
            return null;
        }
        throw null;
    }
}
