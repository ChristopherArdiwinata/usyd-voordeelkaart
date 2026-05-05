package atd.g;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.onCompletion;
import atd.e.ChallengeResult;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¨\u0006\r"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/DeviceInformationFactory;", "", "<init>", "()V", "create", "Lcom/adyen/threeds2/internal/deviceinfo/DeviceInformation;", "application", "Landroid/app/Application;", "configParameters", "Lcom/adyen/threeds2/parameters/ConfigParameters;", "warnings", "", "Lcom/adyen/threeds2/Warning;", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKReferenceNumber {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResultCancelled;
    private static long getDeviceData;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    public static final getSDKReferenceNumber getSDKReferenceNumber;
    private static char getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$g(byte r7, int r8, int r9) {
        /*
            int r9 = r9 + 68
            int r8 = r8 * 3
            int r8 = 4 - r8
            byte[] r0 = atd.g.getSDKReferenceNumber.$$c
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r5 = r2
            r0 = r9
            r9 = r8
            goto L2b
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r8 = r8 + r0
            int r9 = r9 + 1
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.g.getSDKReferenceNumber.$$g(byte, int, int):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        getSDKEphemeralPublicKey = 0;
        ChallengeResultCancelled = 1;
        AuthenticationRequestParameters = 0;
        BuildConfig = 1;
        AuthenticationRequestParameters();
        getSDKReferenceNumber = new getSDKReferenceNumber();
        int i11 = getSDKEphemeralPublicKey + 27;
        ChallengeResultCancelled = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    private getSDKReferenceNumber() {
    }

    static void AuthenticationRequestParameters() {
        getDeviceData = 1905653906042338631L;
        getSDKAppID = -2038612665;
        getSDKTransactionID = (char) 57580;
    }

    private static void a(String str, String str2, String str3, int i11, char c11, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        long j11;
        int i12;
        int i13;
        char c12;
        if (str3 != null) {
            $11 = ($10 + 81) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        int i14 = 2;
        int i15 = 0;
        if (str != null) {
            int i16 = $11 + 15;
            $10 = i16 % 128;
            if (i16 % 2 != 0) {
                charArray2 = str.toCharArray();
                int i17 = 78 / 0;
            } else {
                charArray2 = str.toCharArray();
            }
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        onCompletion oncompletion = new onCompletion();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c11);
        cArr4[2] = (char) (cArr4[2] + ((char) i11));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        oncompletion.getDeviceData = 0;
        while (oncompletion.getDeviceData < length3) {
            $10 = ($11 + 85) % 128;
            try {
                Object[] objArr2 = {oncompletion};
                Object sDKTransactionID = ChallengeResult.getSDKTransactionID(874886523);
                if (sDKTransactionID == null) {
                    byte b11 = (byte) i15;
                    j11 = 0;
                    byte b12 = b11;
                    sDKTransactionID = ChallengeResult.getDeviceData(2068 - (ExpandableListView.getPackedPositionForChild(i15, i15) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i15, i15) == 0L ? 0 : -1)), (char) ((-16732559) - Color.rgb(i15, i15, i15)), (KeyEvent.getMaxKeyCode() >> 16) + 32, -397560981, false, $$g(b11, b12, (byte) (b12 | 49)), new Class[]{Object.class});
                } else {
                    j11 = 0;
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {oncompletion};
                Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(1806403515);
                if (sDKTransactionID2 == null) {
                    byte b13 = (byte) i15;
                    i12 = i14;
                    byte b14 = b13;
                    sDKTransactionID2 = ChallengeResult.getDeviceData(3095 - Color.argb(i15, i15, i15, i15), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 14366), 19 - (SystemClock.elapsedRealtimeNanos() > j11 ? 1 : (SystemClock.elapsedRealtimeNanos() == j11 ? 0 : -1)), -1211924053, false, $$g(b13, b14, (byte) (b14 | 50)), new Class[]{Object.class});
                } else {
                    i12 = i14;
                }
                int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                int i18 = cArr3[oncompletion.getDeviceData % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i12] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i18);
                objArr4[i15] = oncompletion;
                Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(1695612280);
                Class cls = Integer.TYPE;
                if (sDKTransactionID3 == null) {
                    c12 = 1;
                    byte b15 = (byte) i15;
                    i13 = i15;
                    byte b16 = b15;
                    sDKTransactionID3 = ChallengeResult.getDeviceData((SystemClock.uptimeMillis() > j11 ? 1 : (SystemClock.uptimeMillis() == j11 ? 0 : -1)) + 1427, (char) ((-16777216) - Color.rgb(i15, i15, i15)), 30 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -1183253656, false, $$g(b15, b16, (byte) (b16 | 51)), new Class[]{Object.class, cls, cls});
                } else {
                    i13 = i15;
                    c12 = 1;
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                int i19 = cArr3[iIntValue2] * 32718;
                int i21 = i12;
                Object[] objArr5 = new Object[i21];
                objArr5[c12] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[i13] = Integer.valueOf(i19);
                Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(814479823);
                if (sDKTransactionID4 == null) {
                    int i22 = 2774 - (TypedValue.complexToFloat(i13) > 0.0f ? 1 : (TypedValue.complexToFloat(i13) == 0.0f ? 0 : -1));
                    int i23 = i13;
                    char defaultSize = (char) (13060 - View.getDefaultSize(i23, i23));
                    int offsetBefore = TextUtils.getOffsetBefore("", i23) + 25;
                    byte b17 = (byte) i23;
                    byte b18 = b17;
                    sDKTransactionID4 = ChallengeResult.getDeviceData(i22, defaultSize, offsetBefore, -320602145, false, $$g(b17, b18, b18), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                cArr3[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                int i24 = oncompletion.getDeviceData;
                cArr5[i24] = (char) (((((long) (r3 ^ cArr[i24])) ^ (getDeviceData ^ 1905653906042338631L)) ^ ((long) ((int) (((long) getSDKAppID) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) getSDKTransactionID) ^ 1905653906042338631L))));
                oncompletion.getDeviceData = i24 + 1;
                i14 = i21;
                i15 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(byte r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = 155 - r7
            byte[] r0 = atd.g.getSDKReferenceNumber.$$a
            int r6 = r6 * 2
            int r6 = r6 + 65
            int r1 = 31 - r8
            byte[] r1 = new byte[r1]
            int r8 = 30 - r8
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2e
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r7 = -r7
            int r6 = r6 + r7
            int r6 = r6 + 1
            r7 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.g.getSDKReferenceNumber.b(byte, int, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void c(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = atd.g.getSDKReferenceNumber.$$d
            int r6 = r6 * 2
            int r6 = 103 - r6
            int r1 = 70 - r8
            int r7 = r7 + 4
            byte[] r1 = new byte[r1]
            int r8 = 69 - r8
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r7
            r7 = r8
            goto L30
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r3 = r3 + 1
            int r7 = r7 + 1
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L30:
            int r6 = -r6
            int r7 = r7 + r6
            int r6 = r7 + (-2)
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.g.getSDKReferenceNumber.c(byte, short, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{52, -114, -70, 47, 3, -14, 34, 16, -6, -6, -18, 0, 2, -12, 14, -8, 12, -1, 24, -38, 9, 12, -2, -12, 3, -14, 34, 16, -6, -8, -29, 18, -12, -4, 19, -1, -16, 12, -5, 2, 38, 6, 3, -14, 34, 16, -6, 11, -46, 1, 40, 6, -51, 2, 13, 4, -8, -5, 12, 7, 3, -18, 12, -5, 2, 29, -18, -11, -3, 17, -13, 0, 37, -16, -16, 18, -11, 9, -14, 16, -12, 0, 3, -14, 34, 16, -6, 7, -42, 9, 4, -7, 9, -12, 18, -10, 29, -36, 20, -9, 4, 7, 25, -25, -19, 3, -14, 40, -23, -13, 1, 19, -5, 3, 16, -14, -12, 0, 11, -5, 2, -36, 8, -10, 1, 8, -8, 8, 3, 20, -18, -13, -1, 10, -7, 50, -29, -12, 12, -1, -6, 1, 8, 2, 3, -14, 49, -32, -16, 14, 7, -1, 34, -28, -18, 20, -36, 8, -10, 1, 8, -8, 8, 3, 20, -18, -13, -1, 10, -7};
        $$b = 252;
    }

    static void init$1() {
        $$d = new byte[]{43, -52, -24, 121, -21, 14, 52, -53, -3, 50, -59, 0, -17, 31, 13, -9, 8, -49, -2, 37, 3, 0, -17, 31, 13, -9, -11, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 35, 3, -21, 14, 52, -53, -11, 58, -21, -54, -1, 10, 1, -11, -8, 9, 4, 0, -21, 9, -8, -1, 26, -21, -14, -6, 14, -16, -3, 34, -19, -19, 15, -14, 6, -17, 13, -15, -3, 77, -31, -54, -1, 10, 1, -11, -8, 9, 4, 0, -21, 9, -8, -1, 26, -21, -14, -6, 14, -16, -3, 34, -19, -19, 15, -14, 6, -17, 13, -15, -3, -21, 14, 52, -75, 71, -29, -39, 3, -13, 9, 6, -13, 1, -19, 19, 17, -21, -16, -4, 7, -10, 78, -31, -54, -1, 10, 1, -11, -8, 9, 4, 0, -21, 9, -8, -1, 26, -21, -14, -6, 14, -16, -3, 34, -19, -19, 15, -14, 6, -17, 13, -15, -3, 0, -17, 31, 13, -9, 8, -49, -2, 37, 3, -21, 14, 52, -76, 72, -22, -53, 10, -5, 6, 31, -46, -1, 6, -5, 0, 65, -69, 0, -17, 31, 13, -9, -11, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 35, 3, -21, 14, 52, -77, 73, -59, 0, -17, 30, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 25, -35, 17, -21, -3, 0, 77, -69, 0, -17, 31, 13, -9, 8, -49, -2, 37, 3, 0, -17, 31, 13, -9, -9, -21, -3, -1, -15, 11, -11, 9, -4, 21, -41, 6, 9, -5, -15, -21, 14, 52, -75, 71, -59, 0, -17, 46, -35, -19, 11, 4, -4, 31, -31, -21, 17, 59, -69, 0, -17, 31, 13, -9, -11, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 35, 3, -54, -1, 10, 1, -11, -8, 9, 4, 0, -21, 9, -8, -1, 26, -21, -14, -6, 14, -16, -3, 34, -19, -19, 15, -14, 6, -17, 13, -15, -3, -21, 14, 52, -78, 74, -59, 0, -17, 30, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 25, -35, 17, -21, -3, 0, 77, -69, 0, -17, 31, 13, -9, 8, -49, -2, 37, 3, 0, -17, 46, -35, -19, 11, 4, -4, 31, -31, -21, 17};
        $$e = OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION;
    }

    static void init$2() {
        $$c = new byte[]{112, -4, 67, 92};
        $$f = 44;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0b59  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0bb9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0c12  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0cdc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0e7a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0eda  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0fb4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x1017  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x1069  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x1137  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x1352  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x13c8  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x1492  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x14f8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x154a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x160d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x17ac  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x1815  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x18fc  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x192a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x192c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x192f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final atd.g.getSDKTransactionID getSDKTransactionID(android.app.Application r40, com.adyen.threeds2.parameters.ConfigParameters r41, java.util.List<? extends com.adyen.threeds2.Warning> r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 6505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.g.getSDKReferenceNumber.getSDKTransactionID(android.app.Application, com.adyen.threeds2.parameters.ConfigParameters, java.util.List):atd.g.getSDKTransactionID");
    }
}
