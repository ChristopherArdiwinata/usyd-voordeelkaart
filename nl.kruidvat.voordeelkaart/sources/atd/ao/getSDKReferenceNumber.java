package atd.ao;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import atd.bb.completed;
import atd.bc.getSDKTransactionID;
import atd.e.ChallengeResult;
import atd.n.getSDKReferenceNumber;
import atd.z.getSDKAppID;
import com.adyen.threeds2.R;
import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/adyen/threeds2/internal/result/models/TransactionIdentifiers;", "", "", "sdkTransactionId", "serverTransactionId", "acsTransactionId", "acsReferenceNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "()Lcom/adyen/threeds2/internal/result/models/TransactionIdentifiers;", "Ll30/j0;", "destroy", "()V", "Lcom/adyen/threeds2/internal/util/DestroyableString;", "_sdkTransactionId", "Lcom/adyen/threeds2/internal/util/DestroyableString;", "getSdkTransactionId", "()Ljava/lang/String;", "_serverTransactionId", "getServerTransactionId", "_acsTransactionId", "getAcsTransactionId", "_acsReferenceNumber", "getAcsReferenceNumber", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKReferenceNumber {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int getMessageVersion;
    private final atd.bc.AuthenticationRequestParameters getDeviceData;
    private final atd.bc.AuthenticationRequestParameters getSDKAppID;
    private final atd.bc.AuthenticationRequestParameters getSDKReferenceNumber;
    private final atd.bc.AuthenticationRequestParameters getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$e(short r7, int r8, int r9) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r7 = r7 * 3
            int r7 = 120 - r7
            byte[] r0 = atd.ao.getSDKReferenceNumber.$$c
            int r9 = r9 * 4
            int r9 = 3 - r9
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2d
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2d:
            int r9 = -r9
            int r7 = r7 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ao.getSDKReferenceNumber.$$e(short, int, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        getMessageVersion = 0;
        BuildConfig = 1;
        AuthenticationRequestParameters = 3418618998705522115L;
    }

    public /* synthetic */ getSDKReferenceNumber(byte b11) {
        this(null, null, null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0053, code lost:
    
        r1 = 17 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0056, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0057, code lost:
    
        r8 = r2 ^ 69;
        r0 = (r2 & 69) << 1;
        atd.ao.getSDKReferenceNumber.getMessageVersion = ((r8 & r0) + (r8 | r0)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (r8 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0020, code lost:
    
        if (r8 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        r4 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID();
        r7 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID();
        r8 = (java.lang.String) atd.bc.AuthenticationRequestParameters.getDeviceData(atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, r4, new java.lang.Object[]{r8}, atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID(), r7);
        r1 = atd.ao.getSDKReferenceNumber.getMessageVersion;
        r2 = ((r1 | 59) << 1) - (r1 ^ 59);
        atd.ao.getSDKReferenceNumber.BuildConfig = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0051, code lost:
    
        if ((r2 % 2) != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object AuthenticationRequestParameters(java.lang.Object[] r8) {
        /*
            r0 = 0
            r8 = r8[r0]
            atd.ao.getSDKReferenceNumber r8 = (atd.ao.getSDKReferenceNumber) r8
            int r1 = atd.ao.getSDKReferenceNumber.getMessageVersion
            r2 = r1 & 65
            int r3 = ~r2
            r1 = r1 | 65
            r1 = r1 & r3
            int r2 = r2 << 1
            int r1 = r1 + r2
            int r2 = r1 % 128
            atd.ao.getSDKReferenceNumber.BuildConfig = r2
            int r1 = r1 % 2
            atd.bc.AuthenticationRequestParameters r8 = r8.getSDKTransactionID
            if (r1 != 0) goto L20
            r1 = 11
            int r1 = r1 / r0
            if (r8 == 0) goto L57
            goto L22
        L20:
            if (r8 == 0) goto L57
        L22:
            java.lang.Object[] r5 = new java.lang.Object[]{r8}
            int r4 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()
            int r7 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()
            int r1 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()
            int r6 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()
            r3 = 600043858(0x23c3f152, float:2.1244145E-17)
            r2 = -600043858(0xffffffffdc3c0eae, float:-2.1173374E17)
            java.lang.Object r8 = atd.bc.AuthenticationRequestParameters.getDeviceData(r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r8 = (java.lang.String) r8
            int r1 = atd.ao.getSDKReferenceNumber.getMessageVersion
            r2 = r1 | 59
            int r2 = r2 << 1
            r1 = r1 ^ 59
            int r2 = r2 - r1
            int r1 = r2 % 128
            atd.ao.getSDKReferenceNumber.BuildConfig = r1
            int r2 = r2 % 2
            if (r2 != 0) goto L56
            r1 = 17
            int r1 = r1 / r0
        L56:
            return r8
        L57:
            r8 = r2 ^ 69
            r0 = r2 & 69
            int r0 = r0 << 1
            r1 = r8 & r0
            r8 = r8 | r0
            int r1 = r1 + r8
            int r1 = r1 % 128
            atd.ao.getSDKReferenceNumber.getMessageVersion = r1
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ao.getSDKReferenceNumber.AuthenticationRequestParameters(java.lang.Object[]):java.lang.Object");
    }

    private static void a(String str, int i11, Object[] objArr) throws Throwable {
        char c11;
        int i12 = $10 + 99;
        $11 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        completed completedVar = new completed();
        char[] sDKTransactionID = completed.getSDKTransactionID(AuthenticationRequestParameters ^ 2436480605514729170L, charArray, i11);
        completedVar.getSDKTransactionID = 4;
        while (true) {
            int i13 = completedVar.getSDKTransactionID;
            if (i13 >= sDKTransactionID.length) {
                objArr[0] = new String(sDKTransactionID, 4, sDKTransactionID.length - 4);
                return;
            }
            $11 = ($10 + 57) % 128;
            int i14 = i13 - 4;
            completedVar.getSDKAppID = i14;
            try {
                Object[] objArr2 = {Long.valueOf(sDKTransactionID[i13] ^ sDKTransactionID[i13 % 4]), Long.valueOf(i14), Long.valueOf(AuthenticationRequestParameters)};
                Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(2011691457);
                if (sDKTransactionID2 == null) {
                    int iResolveSize = 2774 - View.resolveSize(0, 0);
                    char cRgb = (char) ((-16764156) - Color.rgb(0, 0, 0));
                    int mirror = 'I' - AndroidCharacter.getMirror('0');
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    c11 = 1;
                    String str$$e = $$e(b11, b12, b12);
                    Class cls = Long.TYPE;
                    sDKTransactionID2 = ChallengeResult.getDeviceData(iResolveSize, cRgb, mirror, -1416626223, false, str$$e, new Class[]{cls, cls, cls});
                } else {
                    c11 = 1;
                }
                sDKTransactionID[i13] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[c11] = completedVar;
                objArr3[0] = completedVar;
                Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(-721583866);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = ChallengeResult.getDeviceData(409 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), (-16777186) - Color.rgb(0, 0, 0), 144017174, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr3);
                $11 = ($10 + 33) % 128;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 104
            byte[] r0 = atd.ao.getSDKReferenceNumber.$$a
            int r6 = r6 * 2
            int r1 = r6 + 4
            int r5 = r5 * 2
            int r5 = r5 + 4
            byte[] r1 = new byte[r1]
            int r6 = r6 + 3
            r2 = 0
            if (r0 != 0) goto L19
            r7 = r5
            r4 = r6
            r3 = r2
            goto L2b
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L27:
            int r3 = r3 + 1
            r4 = r0[r5]
        L2b:
            int r4 = -r4
            int r5 = r5 + 1
            int r7 = r7 + r4
            int r7 = r7 + (-2)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ao.getSDKReferenceNumber.b(byte, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005e, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0060, code lost:
    
        atd.ao.getSDKReferenceNumber.BuildConfig = (r1 + 1) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0020, code lost:
    
        if (r11 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r11 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        atd.ao.getSDKReferenceNumber.BuildConfig = ((r1 & 63) + (r1 | 63)) % 128;
        r7 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID();
        r10 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID();
        r11 = (java.lang.String) atd.bc.AuthenticationRequestParameters.getDeviceData(atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, r7, new java.lang.Object[]{r11}, atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID(), r10);
        r0 = atd.ao.getSDKReferenceNumber.BuildConfig;
        r1 = r0 & 17;
        r1 = r1 + ((r0 ^ 17) | r1);
        atd.ao.getSDKReferenceNumber.getMessageVersion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005c, code lost:
    
        if ((r1 % 2) != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getDeviceData(java.lang.Object[] r11) {
        /*
            r0 = 0
            r11 = r11[r0]
            atd.ao.getSDKReferenceNumber r11 = (atd.ao.getSDKReferenceNumber) r11
            int r1 = atd.ao.getSDKReferenceNumber.getMessageVersion
            r2 = r1 | 95
            int r2 = r2 << 1
            r3 = r1 & (-96)
            int r4 = ~r1
            r4 = r4 & 95
            r3 = r3 | r4
            int r2 = r2 - r3
            int r3 = r2 % 128
            atd.ao.getSDKReferenceNumber.BuildConfig = r3
            int r2 = r2 % 2
            r3 = 0
            atd.bc.AuthenticationRequestParameters r11 = r11.getSDKAppID
            if (r2 != 0) goto L23
            r2 = 64
            int r2 = r2 / r0
            if (r11 == 0) goto L60
            goto L25
        L23:
            if (r11 == 0) goto L60
        L25:
            r0 = r1 & 63
            r1 = r1 | 63
            int r0 = r0 + r1
            int r0 = r0 % 128
            atd.ao.getSDKReferenceNumber.BuildConfig = r0
            java.lang.Object[] r8 = new java.lang.Object[]{r11}
            int r7 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()
            int r10 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()
            int r4 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()
            int r9 = atd.z.getSDKAppID.getSDKTransactionID.getSDKAppID()
            r6 = 600043858(0x23c3f152, float:2.1244145E-17)
            r5 = -600043858(0xffffffffdc3c0eae, float:-2.1173374E17)
            java.lang.Object r11 = atd.bc.AuthenticationRequestParameters.getDeviceData(r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r11 = (java.lang.String) r11
            int r0 = atd.ao.getSDKReferenceNumber.BuildConfig
            r1 = r0 & 17
            r0 = r0 ^ 17
            r0 = r0 | r1
            int r1 = r1 + r0
            int r0 = r1 % 128
            atd.ao.getSDKReferenceNumber.getMessageVersion = r0
            int r1 = r1 % 2
            if (r1 != 0) goto L5f
            return r11
        L5f:
            throw r3
        L60:
            int r1 = r1 + 1
            int r1 = r1 % 128
            atd.ao.getSDKReferenceNumber.BuildConfig = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ao.getSDKReferenceNumber.getDeviceData(java.lang.Object[]):java.lang.Object");
    }

    public static /* synthetic */ Object getSDKAppID(int i11, int i12, int i13, int i14, int i15, int i16, Object[] objArr) {
        int i17 = ~i15;
        int i18 = ~i12;
        int i19 = ~((~i11) | i18);
        int i21 = i11 | i18;
        int i22 = i12 + i15 + i16 + ((-189913888) * i14) + ((-1809372279) * i13);
        int i23 = i22 * i22;
        int i24 = (((-554582804) * i12) - 1671495680) + (10634006 * i15) + (i17 * 282608405) + (282608405 * i19) + ((-282608405) * i21) + ((-271974400) * i16) + (952107008 * i14) + (1092222976 * i13) + ((-70844416) * i23);
        int i25 = (i12 * 986545540) + 223666697 + (i15 * 986543778) + (i17 * (-881)) + (i19 * (-881)) + (i21 * 881) + (i16 * 986544659) + (i14 * 1843362976) + (i13 * (-1872984789)) + (i23 * (-2050686976));
        int i26 = i24 + (i25 * i25 * 1179713536);
        if (i26 == 1) {
            return getDeviceData(objArr);
        }
        if (i26 == 2) {
            return getSDKAppID(objArr);
        }
        if (i26 != 3) {
            if (i26 == 4) {
                return AuthenticationRequestParameters(objArr);
            }
            if (i26 != 5) {
                return getSDKReferenceNumber(objArr);
            }
            getSDKReferenceNumber getsdkreferencenumber = (getSDKReferenceNumber) objArr[0];
            getSDKReferenceNumber getsdkreferencenumber2 = new getSDKReferenceNumber(getsdkreferencenumber.getSDKAppID(), getsdkreferencenumber.getDeviceData(), getsdkreferencenumber.getSDKReferenceNumber(), getsdkreferencenumber.AuthenticationRequestParameters());
            int i27 = BuildConfig;
            int i28 = (i27 ^ 62) + ((i27 & 62) << 1);
            getMessageVersion = ((i28 ^ (-1)) + (i28 << 1)) % 128;
            return getsdkreferencenumber2;
        }
        getSDKReferenceNumber getsdkreferencenumber3 = (getSDKReferenceNumber) objArr[0];
        int i29 = BuildConfig;
        int i31 = ((-2) - ((((i29 | 76) << 1) - (i29 ^ 76)) ^ (-1))) % 128;
        getMessageVersion = i31;
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters = getsdkreferencenumber3.getSDKReferenceNumber;
        if (authenticationRequestParameters == null) {
            BuildConfig = (i31 + 21) % 128;
            return null;
        }
        int i32 = i31 & 81;
        int i33 = -(-((i31 ^ 81) | i32));
        BuildConfig = ((i32 ^ i33) + ((i33 & i32) << 1)) % 128;
        String str = (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        int i34 = BuildConfig;
        getMessageVersion = (((i34 ^ 88) + ((i34 & 88) << 1)) - 1) % 128;
        return str;
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) throws getSDKTransactionID {
        getSDKReferenceNumber getsdkreferencenumber = (getSDKReferenceNumber) objArr[0];
        int i11 = getMessageVersion;
        BuildConfig = ((i11 ^ 63) + ((i11 & 63) << 1)) % 128;
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters = getsdkreferencenumber.getSDKAppID;
        if (authenticationRequestParameters != null) {
            BuildConfig = (((i11 | 109) << 1) - (i11 ^ 109)) % 128;
            atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
            int i12 = BuildConfig;
            int i13 = (i12 | 31) << 1;
            int i14 = -(i12 ^ 31);
            getMessageVersion = ((i13 & i14) + (i14 | i13)) % 128;
        } else {
            BuildConfig = (((i11 | 65) << 1) - (i11 ^ 65)) % 128;
        }
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters2 = getsdkreferencenumber.getDeviceData;
        if (authenticationRequestParameters2 != null) {
            int i15 = BuildConfig;
            getMessageVersion = ((i15 & 101) + (i15 | 101)) % 128;
            atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters2}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
            int i16 = BuildConfig;
            int i17 = i16 & 73;
            int i18 = (i16 | 73) & (~i17);
            int i19 = -(-(i17 << 1));
            getMessageVersion = (((i18 | i19) << 1) - (i18 ^ i19)) % 128;
        } else {
            int i21 = getMessageVersion;
            BuildConfig = ((((i21 ^ 25) | (i21 & 25)) << 1) - (((~i21) & 25) | (i21 & (-26)))) % 128;
        }
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters3 = getsdkreferencenumber.getSDKTransactionID;
        if (authenticationRequestParameters3 != null) {
            int i22 = getMessageVersion & 35;
            BuildConfig = ((i22 - (~((r2 ^ 35) | i22))) - 1) % 128;
            atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters3}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
            int i23 = getMessageVersion;
            int i24 = i23 ^ 99;
            int i25 = ((i23 & 99) | i24) << 1;
            int i26 = -i24;
            BuildConfig = ((i25 ^ i26) + ((i25 & i26) << 1)) % 128;
        } else {
            int i27 = BuildConfig;
            int i28 = ((i27 ^ 53) | (i27 & 53)) << 1;
            int i29 = -(((~i27) & 53) | (i27 & (-54)));
            getMessageVersion = ((i28 ^ i29) + ((i29 & i28) << 1)) % 128;
        }
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters4 = getsdkreferencenumber.getSDKReferenceNumber;
        if (authenticationRequestParameters4 == null) {
            int i31 = getMessageVersion;
            int i32 = (i31 | 33) << 1;
            int i33 = -(((~i31) & 33) | (i31 & (-34)));
            int i34 = (i32 ^ i33) + ((i33 & i32) << 1);
            BuildConfig = i34 % 128;
            if (i34 % 2 != 0) {
                return null;
            }
            throw null;
        }
        int i35 = BuildConfig;
        int i36 = (i35 & 67) + (i35 | 67);
        getMessageVersion = i36 % 128;
        if (i36 % 2 != 0) {
            atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters4}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
            int i37 = 90 / 0;
        } else {
            atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters4}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        }
        return null;
    }

    static void init$0() {
        $$a = new byte[]{9, -85, -40, 20, -3, 3, -3};
        $$b = 19;
    }

    static void init$1() {
        $$c = new byte[]{112, -4, 67, 92};
        $$d = 192;
    }

    public final void getMessageVersion() {
        int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        getSDKAppID(sDKReferenceNumber, 1724941056, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), sDKReferenceNumber3, -1724941056, sDKReferenceNumber2, new Object[]{this});
    }

    public final getSDKReferenceNumber getSDKTransactionID() {
        int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        return (getSDKReferenceNumber) getSDKAppID(sDKReferenceNumber, -1663327888, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), sDKReferenceNumber3, 1663327893, sDKReferenceNumber2, new Object[]{this});
    }

    public getSDKReferenceNumber(String str, String str2, String str3, String str4) {
        this.getSDKAppID = str != null ? new atd.bc.AuthenticationRequestParameters(str) : null;
        this.getDeviceData = str2 != null ? new atd.bc.AuthenticationRequestParameters(str2) : null;
        this.getSDKTransactionID = str3 != null ? new atd.bc.AuthenticationRequestParameters(str3) : null;
        this.getSDKReferenceNumber = str4 != null ? new atd.bc.AuthenticationRequestParameters(str4) : null;
    }

    public final String AuthenticationRequestParameters() {
        int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        return (String) getSDKAppID(sDKReferenceNumber, -559760497, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), sDKReferenceNumber3, 559760500, sDKReferenceNumber2, new Object[]{this});
    }

    public final String getDeviceData() {
        int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        return (String) getSDKAppID(sDKReferenceNumber, -1801278926, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), sDKReferenceNumber3, 1801278928, sDKReferenceNumber2, new Object[]{this});
    }

    public getSDKReferenceNumber() {
        this((byte) 0);
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        getSDKReferenceNumber getsdkreferencenumber = (getSDKReferenceNumber) objArr[0];
        int i11 = getMessageVersion;
        int i12 = (((i11 | 47) << 1) - (i11 ^ 47)) % 128;
        BuildConfig = i12;
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters = getsdkreferencenumber.getDeviceData;
        if (authenticationRequestParameters == null) {
            int i13 = i11 & 1;
            BuildConfig = ((i13 - (~(-(-((i11 ^ 1) | i13))))) - 1) % 128;
            return null;
        }
        int i14 = i12 & 107;
        int i15 = i12 | 107;
        int i16 = (i14 ^ i15) + ((i14 & i15) << 1);
        getMessageVersion = i16 % 128;
        if (i16 % 2 == 0) {
            return (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [long] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1638)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:310)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] getSDKAppID(int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 2044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ao.getSDKReferenceNumber.getSDKAppID(int, int):java.lang.Object[]");
    }

    public final String getSDKAppID() {
        int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        return (String) getSDKAppID(sDKReferenceNumber, 2021838210, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), sDKReferenceNumber3, -2021838209, sDKReferenceNumber2, new Object[]{this});
    }

    public final String getSDKReferenceNumber() {
        int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber3 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        return (String) getSDKAppID(sDKReferenceNumber, 284769600, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), sDKReferenceNumber3, -284769596, sDKReferenceNumber2, new Object[]{this});
    }
}
