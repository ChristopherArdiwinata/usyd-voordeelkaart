package atd.ag;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import atd.bb.ChallengeResultKt;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class getMessageVersion {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResult;
    public static final getDeviceData getDeviceData;
    private static int getMessageVersion;
    public static final getSDKAppID getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char getSDKReferenceNumber;
    public static final getSDKTransactionID getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(byte r5, int r6, int r7) {
        /*
            int r7 = r7 * 4
            int r0 = r7 + 1
            int r6 = 122 - r6
            int r5 = r5 * 2
            int r5 = r5 + 4
            byte[] r1 = atd.ag.getMessageVersion.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r7
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L20:
            int r3 = r3 + 1
            r4 = r1[r5]
        L24:
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ag.getMessageVersion.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getMessageVersion = 0;
        ChallengeResult = 1;
        BuildConfig = 0;
        getSDKEphemeralPublicKey = 1;
        getSDKTransactionID();
        getSDKAppID = new getSDKReferenceNumber();
        getSDKTransactionID = new AuthenticationRequestParameters();
        getDeviceData = new ChallengeResult();
        getMessageVersion = (ChallengeResult + 15) % 128;
    }

    private static void a(String str, int i11, byte b11, Object[] objArr) throws Throwable {
        int i12;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        int i13;
        char[] charArray = str != null ? str.toCharArray() : str;
        ChallengeResultKt challengeResultKt = new ChallengeResultKt();
        char[] cArr = AuthenticationRequestParameters;
        Class cls = Integer.TYPE;
        int i14 = -317146529;
        int i15 = 0;
        char c16 = 1;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i16 = 0;
            while (i16 < length) {
                $11 = ($10 + 73) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i16])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i14);
                    if (sDKTransactionID == null) {
                        int iCombineMeasuredStates = View.combineMeasuredStates(i15, i15) + 2158;
                        char cResolveSize = (char) View.resolveSize(i15, i15);
                        int iResolveSize = View.resolveSize(i15, i15) + 36;
                        int i17 = $$b;
                        i13 = i14;
                        byte b12 = (byte) (i17 - 1);
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(iCombineMeasuredStates, cResolveSize, iResolveSize, 829471823, false, $$c(b12, (byte) (b12 | 57), (byte) (i17 - 1)), new Class[]{cls});
                    } else {
                        i13 = i14;
                    }
                    cArr2[i16] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i16++;
                    i14 = i13;
                    i15 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        int i18 = i14;
        Object[] objArr3 = {Integer.valueOf(getSDKReferenceNumber)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i18);
        char c17 = '\b';
        if (sDKTransactionID2 == null) {
            int iIndexOf = 2158 - TextUtils.indexOf("", "");
            char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
            int maxKeyCode = 36 - (KeyEvent.getMaxKeyCode() >> 16);
            int i19 = $$b;
            byte b13 = (byte) (i19 - 1);
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(iIndexOf, touchSlop, maxKeyCode, 829471823, false, $$c(b13, (byte) (b13 | 57), (byte) (i19 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i11];
        if (i11 % 2 != 0) {
            i12 = i11 - 1;
            cArr3[i12] = (char) (charArray[i12] - b11);
            $10 = ($11 + 73) % 128;
        } else {
            i12 = i11;
        }
        if (i12 > 1) {
            int i21 = $11 + 75;
            $10 = i21 % 128;
            char c18 = 2;
            if (i21 % 2 != 0) {
                challengeResultKt.getSDKReferenceNumber = 1;
            } else {
                challengeResultKt.getSDKReferenceNumber = 0;
            }
            while (true) {
                int i22 = challengeResultKt.getSDKReferenceNumber;
                if (i22 >= i12) {
                    break;
                }
                char c19 = charArray[i22];
                challengeResultKt.getDeviceData = c19;
                char c21 = charArray[i22 + 1];
                challengeResultKt.getSDKAppID = c21;
                if (c19 == c21) {
                    cArr3[i22] = (char) (c19 - b11);
                    cArr3[i22 + 1] = (char) (c21 - b11);
                    c11 = c16;
                    c12 = c17;
                    c13 = c18;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = challengeResultKt;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = challengeResultKt;
                    objArr4[9] = challengeResultKt;
                    objArr4[c17] = Integer.valueOf(cCharValue);
                    objArr4[7] = challengeResultKt;
                    objArr4[6] = challengeResultKt;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = challengeResultKt;
                    objArr4[3] = challengeResultKt;
                    objArr4[c18] = Integer.valueOf(cCharValue);
                    objArr4[c16] = challengeResultKt;
                    c11 = c16;
                    objArr4[0] = challengeResultKt;
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                    if (sDKTransactionID3 == null) {
                        c12 = c17;
                        int offsetBefore = TextUtils.getOffsetBefore("", 0) + 1258;
                        c13 = c18;
                        char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 34414);
                        int offsetBefore2 = TextUtils.getOffsetBefore("", 0) + 41;
                        int i23 = $$b;
                        c14 = '\n';
                        byte b14 = (byte) (i23 - 1);
                        c15 = '\t';
                        String str$$c = $$c(b14, (byte) (b14 | 55), (byte) (i23 - 1));
                        Class cls2 = Integer.TYPE;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(offsetBefore, minimumFlingVelocity, offsetBefore2, -307955329, false, str$$c, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    } else {
                        c12 = c17;
                        c13 = c18;
                        c14 = '\n';
                        c15 = '\t';
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    int i24 = challengeResultKt.ChallengeResultCancelled;
                    if (iIntValue == i24) {
                        Object[] objArr5 = new Object[11];
                        objArr5[c14] = challengeResultKt;
                        objArr5[c15] = Integer.valueOf(cCharValue);
                        objArr5[c12] = challengeResultKt;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = challengeResultKt;
                        objArr5[4] = challengeResultKt;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c13] = Integer.valueOf(cCharValue);
                        objArr5[c11] = challengeResultKt;
                        objArr5[0] = challengeResultKt;
                        Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                        if (sDKTransactionID4 == null) {
                            int touchSlop2 = 2223 - (ViewConfiguration.getTouchSlop() >> 8);
                            char cKeyCodeFromString = (char) (53070 - KeyEvent.keyCodeFromString(""));
                            int gidForName = Process.getGidForName("") + 22;
                            byte b15 = (byte) ($$b - 1);
                            byte b16 = b15;
                            String str$$c2 = $$c(b15, b16, b16);
                            Class cls3 = Integer.TYPE;
                            sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(touchSlop2, cKeyCodeFromString, gidForName, 246098488, false, str$$c2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                        int i25 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                        int i26 = challengeResultKt.getSDKReferenceNumber;
                        cArr3[i26] = cArr[iIntValue2];
                        cArr3[i26 + 1] = cArr[i25];
                    } else {
                        int i27 = challengeResultKt.AuthenticationRequestParameters;
                        int i28 = challengeResultKt.getSDKTransactionID;
                        if (i27 == i28) {
                            int i29 = ((challengeResultKt.getMessageVersion + cCharValue) - 1) % cCharValue;
                            challengeResultKt.getMessageVersion = i29;
                            int i31 = ((i24 + cCharValue) - 1) % cCharValue;
                            challengeResultKt.ChallengeResultCancelled = i31;
                            int i32 = (i28 * cCharValue) + i31;
                            int i33 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i33] = cArr[(i27 * cCharValue) + i29];
                            cArr3[i33 + 1] = cArr[i32];
                        } else {
                            int i34 = (i27 * cCharValue) + i24;
                            int i35 = (i28 * cCharValue) + challengeResultKt.getMessageVersion;
                            int i36 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i36] = cArr[i34];
                            cArr3[i36 + 1] = cArr[i35];
                        }
                    }
                }
                challengeResultKt.getSDKReferenceNumber += 2;
                c16 = c11;
                c17 = c12;
                c18 = c13;
            }
        }
        for (int i37 = 0; i37 < i11; i37++) {
            cArr3[i37] = (char) (cArr3[i37] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    public static BuildConfig getDeviceData(String str) throws Throwable {
        int i11 = getSDKEphemeralPublicKey + 71;
        BuildConfig = i11 % 128;
        if (i11 % 2 != 0) {
            getSDKAppID.AuthenticationRequestParameters().equals(str);
            throw null;
        }
        getSDKAppID getsdkappid = getSDKAppID;
        if (getsdkappid.AuthenticationRequestParameters().equals(str)) {
            BuildConfig = (getSDKEphemeralPublicKey + 37) % 128;
            return getsdkappid;
        }
        getSDKTransactionID getsdktransactionid = getSDKTransactionID;
        if (getsdktransactionid.AuthenticationRequestParameters().equals(str)) {
            return getsdktransactionid;
        }
        getDeviceData getdevicedata = getDeviceData;
        if (getdevicedata.AuthenticationRequestParameters().equals(str)) {
            getSDKEphemeralPublicKey = (BuildConfig + 37) % 128;
            return getdevicedata;
        }
        Object[] objArr = new Object[1];
        a("\u0018\u0000\u0007\r㙜㙜\t\u0016\u0013\f\u0014\u0006\t\u0016\n\u0005\u0002\u0018\u000e\u0010\u0001\u0014\u0006\n\u0012\u000e\t\u0016\u0002\u000f\u0000\u0011\t\u0000\n\u0010\u000b\u0004", 39 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (byte) (113 - TextUtils.lastIndexOf("", '0', 0, 0)), objArr);
        throw new IllegalArgumentException(((String) objArr[0]).intern());
    }

    static void getSDKTransactionID() {
        AuthenticationRequestParameters = new char[]{30895, 30952, 30894, 30886, 30888, 30950, 30885, 30889, 30901, 30902, 30880, 30887, 30899, 30881, 30883, 30891, 30884, 30898, 31580, 30890, 30867, 30882, 30896, 31581, 30900};
        getSDKReferenceNumber = (char) 19801;
    }

    static void init$0() {
        $$a = new byte[]{41, 118, 37, -24};
        $$b = 1;
    }
}
