package atd.z;

import android.graphics.Color;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/wifi/WifiMacAddress;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "<init>", "()V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Failure;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Failure;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class InitializeResultSuccess extends DeviceParameter {
    private static boolean AuthenticationRequestParameters = false;
    private static int BuildConfig = 1;
    private static int ChallengeResultCancelled = 0;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static char[] getSDKReferenceNumber;
    private static boolean getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/wifi/WifiMacAddress$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKReferenceNumber {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int AuthenticationRequestParameters;
        private static int[] getDeviceData;
        private static int getSDKReferenceNumber;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static java.lang.String $$e(int r6, byte r7, short r8) {
            /*
                byte[] r0 = atd.z.InitializeResultSuccess.getSDKReferenceNumber.$$c
                int r7 = 114 - r7
                int r8 = r8 * 4
                int r1 = r8 + 1
                int r6 = r6 * 3
                int r6 = 4 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L16
                r7 = r6
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2b
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r3 = r0[r6]
                r5 = r7
                r7 = r6
                r6 = r3
                r3 = r0
                r0 = r5
            L2b:
                int r6 = r6 + r0
                int r7 = r7 + 1
                r0 = r7
                r7 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.z.InitializeResultSuccess.getSDKReferenceNumber.$$e(int, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            AuthenticationRequestParameters = 0;
            getSDKReferenceNumber = 1;
            getDeviceData = new int[]{1861438879, 1150208972, -32443084, 1420083726, 1948825026, -1159812740, -1900919605, -1499467320, -1470445048, -693099641, -452928064, 45735554, -1051391072, 2043114907, -2074680585, 2044526253, 50949285, -870575723};
        }

        private getSDKReferenceNumber() {
        }

        private static void a(int[] iArr, int i11, Object[] objArr) throws Throwable {
            char c11;
            char[] cArr;
            int[] iArr2;
            int length;
            int[] iArr3;
            int i12;
            int i13;
            int i14;
            atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
            char[] cArr2 = new char[4];
            int i15 = 2;
            char[] cArr3 = new char[iArr.length * 2];
            int[] iArr4 = getDeviceData;
            int i16 = -1667528016;
            Class cls = Integer.TYPE;
            int i17 = 16;
            int i18 = 0;
            if (iArr4 != null) {
                int i19 = $11 + 107;
                $10 = i19 % 128;
                if (i19 % 2 != 0) {
                    length = iArr4.length;
                    iArr3 = new int[length];
                } else {
                    length = iArr4.length;
                    iArr3 = new int[length];
                }
                int i21 = 0;
                while (i21 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr4[i21])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i16);
                        if (sDKTransactionID == null) {
                            i13 = i16;
                            i12 = i15;
                            byte b11 = (byte) i18;
                            i14 = i17;
                            byte b12 = b11;
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2222, (char) (53070 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), 21 - ((Process.getThreadPriority(i18) + 20) >> 6), 1089703072, false, $$e(b11, b12, b12), new Class[]{cls});
                        } else {
                            i12 = i15;
                            i13 = i16;
                            i14 = i17;
                        }
                        iArr3[i21] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                        i21++;
                        i15 = i12;
                        i16 = i13;
                        i17 = i14;
                        i18 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr4 = iArr3;
            }
            int i22 = i15;
            int i23 = i16;
            int i24 = i17;
            int length2 = iArr4.length;
            int[] iArr5 = new int[length2];
            int[] iArr6 = getDeviceData;
            if (iArr6 != null) {
                int length3 = iArr6.length;
                int[] iArr7 = new int[length3];
                int i25 = 0;
                while (i25 < length3) {
                    $11 = ($10 + 103) % 128;
                    Object[] objArr3 = {Integer.valueOf(iArr6[i25])};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i23);
                    if (sDKTransactionID2 == null) {
                        cArr = cArr2;
                        byte b13 = (byte) 0;
                        byte b14 = b13;
                        iArr2 = iArr6;
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(2222 - TextUtils.lastIndexOf("", '0', 0), (char) (53070 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 21 - ExpandableListView.getPackedPositionType(0L), 1089703072, false, $$e(b13, b14, b14), new Class[]{cls});
                    } else {
                        cArr = cArr2;
                        iArr2 = iArr6;
                    }
                    iArr7[i25] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    i25++;
                    $11 = ($10 + 71) % 128;
                    cArr2 = cArr;
                    iArr6 = iArr2;
                }
                iArr6 = iArr7;
            }
            char[] cArr4 = cArr2;
            char c12 = 0;
            System.arraycopy(iArr6, 0, iArr5, 0, length2);
            getmessageversion.getSDKAppID = 0;
            while (true) {
                int i26 = getmessageversion.getSDKAppID;
                if (i26 >= iArr.length) {
                    objArr[0] = new String(cArr3, 0, i11);
                    return;
                }
                int i27 = iArr[i26];
                char c13 = (char) (i27 >> 16);
                cArr4[c12] = c13;
                char c14 = (char) i27;
                char c15 = 1;
                cArr4[1] = c14;
                char c16 = (char) (iArr[i26 + 1] >> 16);
                cArr4[i22] = c16;
                char c17 = (char) iArr[i26 + 1];
                cArr4[3] = c17;
                getmessageversion.getDeviceData = (c13 << 16) + c14;
                getmessageversion.AuthenticationRequestParameters = (c16 << 16) + c17;
                atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
                int i28 = 0;
                while (i28 < i24) {
                    int i29 = getmessageversion.getDeviceData ^ iArr5[i28];
                    getmessageversion.getDeviceData = i29;
                    int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i29);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = getmessageversion;
                    objArr4[i22] = getmessageversion;
                    objArr4[c15] = Integer.valueOf(sDKReferenceNumber);
                    objArr4[0] = getmessageversion;
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                    if (sDKTransactionID3 == null) {
                        byte b15 = (byte) 0;
                        byte b16 = (byte) (b15 + 2);
                        c11 = c15;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(2386 - Color.argb(0, 0, 0, 0), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 19 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), -2040903174, false, $$e(b15, b16, (byte) (b16 - 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                    } else {
                        c11 = c15;
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                    getmessageversion.AuthenticationRequestParameters = iIntValue;
                    i28++;
                    c15 = c11;
                    i24 = 16;
                }
                char c18 = c15;
                int i31 = getmessageversion.getDeviceData;
                int i32 = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.getDeviceData = i32;
                getmessageversion.AuthenticationRequestParameters = i31;
                int i33 = i31 ^ iArr5[16];
                getmessageversion.AuthenticationRequestParameters = i33;
                int i34 = i32 ^ iArr5[17];
                getmessageversion.getDeviceData = i34;
                cArr4[0] = (char) (i34 >>> 16);
                cArr4[c18] = (char) i34;
                cArr4[i22] = (char) (i33 >>> 16);
                cArr4[3] = (char) i33;
                atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
                int i35 = getmessageversion.getSDKAppID;
                cArr3[i35 * 2] = cArr4[0];
                cArr3[(i35 * 2) + 1] = cArr4[c18];
                cArr3[(i35 * 2) + 2] = cArr4[i22];
                cArr3[(i35 * 2) + 3] = cArr4[3];
                int i36 = i22;
                Object[] objArr5 = new Object[i36];
                objArr5[c18] = getmessageversion;
                objArr5[0] = getmessageversion;
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
                if (sDKTransactionID4 == null) {
                    i24 = 16;
                    byte b17 = (byte) 0;
                    byte b18 = (byte) (b17 + 1);
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(TextUtils.indexOf("", "", 0, 0) + 1861, (char) TextUtils.indexOf("", "", 0, 0), (KeyEvent.getMaxKeyCode() >> 16) + 40, -562771681, false, $$e(b17, b18, (byte) (b18 - 1)), new Class[]{Object.class, Object.class});
                } else {
                    i24 = 16;
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
                i22 = i36;
                c12 = 0;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static void b(byte r7, int r8, int r9, java.lang.Object[] r10) {
            /*
                int r7 = r7 + 4
                byte[] r0 = atd.z.InitializeResultSuccess.getSDKReferenceNumber.$$a
                int r9 = 104 - r9
                int r8 = 19 - r8
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L11
                r3 = r0
                r5 = r2
                r0 = r8
                goto L27
            L11:
                r3 = r2
            L12:
                byte r4 = (byte) r9
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r8) goto L21
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L21:
                r3 = r0[r7]
                r6 = r0
                r0 = r9
                r9 = r3
                r3 = r6
            L27:
                int r9 = -r9
                int r0 = r0 + r9
                int r9 = r0 + (-2)
                int r7 = r7 + 1
                r0 = r3
                r3 = r5
                goto L12
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.z.InitializeResultSuccess.getSDKReferenceNumber.b(byte, int, int, java.lang.Object[]):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x031e  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x035e A[Catch: all -> 0x0399, TryCatch #3 {all -> 0x0399, blocks: (B:50:0x0351, B:52:0x035e, B:55:0x039c), top: B:101:0x0351, outer: #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0447  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x044a  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x047d A[Catch: all -> 0x04c0, TryCatch #0 {all -> 0x04c0, blocks: (B:66:0x0470, B:68:0x047d, B:71:0x04c2), top: B:96:0x0470, outer: #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x04f6  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x055f  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0563  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object[] getDeviceData(android.content.Context r33, int r34, int r35, int r36) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1624
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.z.InitializeResultSuccess.getSDKReferenceNumber.getDeviceData(android.content.Context, int, int, int):java.lang.Object[]");
        }

        static void init$0() {
            $$a = new byte[]{77, 37, -113, 18, 0, -17, 31, 13, -9, 8, -49, -2, 37, 3, 0, -17, 31, 13, -9, -11, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 35, 3, -3, 3, -3, 50};
            $$b = 58;
        }

        static void init$1() {
            $$c = new byte[]{13, 19, 98, -85};
            $$d = 59;
        }

        public /* synthetic */ getSDKReferenceNumber(byte b11) {
            this();
        }
    }

    static {
        getSDKAppID();
        ViewConfiguration.getGlobalActionKeyTimeout();
        new getSDKReferenceNumber((byte) 0);
        BuildConfig = (ChallengeResultCancelled + R.styleable.AppCompatTheme_windowActionBar) % 128;
    }

    private static DeviceParameterResult.Failure AuthenticationRequestParameters() {
        DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        int i11 = getSDKAppID + 35;
        getSDKEphemeralPublicKey = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 5 / 0;
        }
        return failure;
    }

    static void getSDKAppID() {
        getSDKReferenceNumber = new char[]{21641, 21656, 21662, 21632};
        getDeviceData = 1286296648;
        AuthenticationRequestParameters = true;
        getSDKTransactionID = true;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getSDKEphemeralPublicKey = (getSDKAppID + 61) % 128;
        DeviceParameterResult.Failure failureAuthenticationRequestParameters = AuthenticationRequestParameters();
        getSDKAppID = (getSDKEphemeralPublicKey + 47) % 128;
        return failureAuthenticationRequestParameters;
    }
}
