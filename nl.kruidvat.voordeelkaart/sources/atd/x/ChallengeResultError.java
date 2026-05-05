package atd.x;

import android.app.Application;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/secure/SecureFrpMode;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "secureSettings", "globalSettings", "<init>", "(Landroid/app/Application;Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ChallengeResultError extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static short[] BuildConfig;
    private static byte[] ChallengeResult;
    private static int ChallengeResultCancelled;
    private static int ChallengeResultError;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;
    private final atd.t.getSDKReferenceNumber getSDKReferenceNumber;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/secure/SecureFrpMode$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKTransactionID {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int getDeviceData;
        private static int getSDKAppID;
        private static char[] getSDKReferenceNumber;
        private static char getSDKTransactionID;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static java.lang.String $$e(int r6, short r7, byte r8) {
            /*
                int r6 = r6 + 65
                int r7 = r7 * 3
                int r7 = 3 - r7
                byte[] r0 = atd.x.ChallengeResultError.getSDKTransactionID.$$c
                int r8 = r8 * 2
                int r8 = 1 - r8
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r8
                r4 = r2
                goto L26
            L14:
                r3 = r2
            L15:
                int r4 = r3 + 1
                byte r5 = (byte) r6
                r1[r3] = r5
                if (r4 != r8) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                int r7 = r7 + 1
                r3 = r0[r7]
            L26:
                int r6 = r6 + r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.x.ChallengeResultError.getSDKTransactionID.$$e(int, short, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            getDeviceData = 0;
            getSDKAppID = 1;
            getSDKReferenceNumber = new char[]{30895, 30882, 30885, 31577, 30899, 31582, 31581, 30897, 30911, 31578, 31583, 30902, 30890, 30901, 30880, 30967, 30886, 30873, 30848, 30887, 30893, 30898, 30884, 30889, 31580, 30952, 31576, 30883, 30850, 30891, 30881, 30953, 30888, 31579, 30900, 30853};
            getSDKTransactionID = (char) 19802;
        }

        private getSDKTransactionID() {
        }

        private static void a(String str, int i11, byte b11, Object[] objArr) throws Throwable {
            int i12;
            int i13;
            char c11;
            char c12;
            char c13;
            int i14;
            int i15;
            char[] charArray = str != null ? str.toCharArray() : str;
            atd.bb.ChallengeResultKt challengeResultKt = new atd.bb.ChallengeResultKt();
            char[] cArr = getSDKReferenceNumber;
            Class cls = Integer.TYPE;
            char c14 = '0';
            int i16 = -317146529;
            int i17 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i18 = 0;
                while (i18 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i18])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i16);
                        if (sDKTransactionID == null) {
                            i14 = i16;
                            byte b12 = (byte) i17;
                            byte b13 = b12;
                            i15 = i17;
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData(TextUtils.lastIndexOf("", c14) + 2159, (char) (Process.getGidForName("") + 1), 35 - ((byte) KeyEvent.getModifierMetaStateMask()), 829471823, false, $$e(b12, b13, b13), new Class[]{cls});
                        } else {
                            i14 = i16;
                            i15 = i17;
                        }
                        cArr2[i18] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                        i18++;
                        i16 = i14;
                        i17 = i15;
                        c14 = '0';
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
            int i19 = i16;
            int i21 = i17;
            Object[] objArr3 = {Integer.valueOf(getSDKTransactionID)};
            Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i19);
            if (sDKTransactionID2 == null) {
                byte b14 = (byte) i21;
                byte b15 = b14;
                sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(2158 - TextUtils.getTrimmedLength(""), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), (ExpandableListView.getPackedPositionForGroup(i21) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i21) == 0L ? 0 : -1)) + 36, 829471823, false, $$e(b14, b15, b15), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i11];
            int i22 = 2;
            if (i11 % 2 != 0) {
                int i23 = $10 + 41;
                $11 = i23 % 128;
                if (i23 % 2 == 0) {
                    i12 = i11 + 41;
                    cArr3[i12] = (char) (charArray[i12] / b11);
                } else {
                    i12 = i11 - 1;
                    cArr3[i12] = (char) (charArray[i12] - b11);
                }
            } else {
                i12 = i11;
            }
            if (i12 > 1) {
                challengeResultKt.getSDKReferenceNumber = 0;
                while (true) {
                    int i24 = challengeResultKt.getSDKReferenceNumber;
                    if (i24 >= i12) {
                        break;
                    }
                    char c15 = charArray[i24];
                    challengeResultKt.getDeviceData = c15;
                    char c16 = charArray[i24 + 1];
                    challengeResultKt.getSDKAppID = c16;
                    if (c15 == c16) {
                        $10 = ($11 + 89) % 128;
                        cArr3[i24] = (char) (c15 - b11);
                        cArr3[i24 + 1] = (char) (c16 - b11);
                        i13 = i22;
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = challengeResultKt;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = challengeResultKt;
                        objArr4[9] = challengeResultKt;
                        objArr4[8] = Integer.valueOf(cCharValue);
                        objArr4[7] = challengeResultKt;
                        objArr4[6] = challengeResultKt;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = challengeResultKt;
                        objArr4[3] = challengeResultKt;
                        objArr4[i22] = Integer.valueOf(cCharValue);
                        objArr4[1] = challengeResultKt;
                        objArr4[0] = challengeResultKt;
                        Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                        if (sDKTransactionID3 == null) {
                            c11 = '\t';
                            c12 = 7;
                            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 1259;
                            char fadingEdgeLength = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 34414);
                            int capsMode = 41 - TextUtils.getCapsMode("", 0, 0);
                            byte b16 = (byte) i22;
                            i13 = i22;
                            byte b17 = (byte) (b16 - 2);
                            c13 = '\b';
                            String str$$e = $$e(b16, b17, b17);
                            Class cls2 = Integer.TYPE;
                            sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(iIndexOf, fadingEdgeLength, capsMode, -307955329, false, str$$e, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        } else {
                            i13 = i22;
                            c11 = '\t';
                            c12 = 7;
                            c13 = '\b';
                        }
                        int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                        int i25 = challengeResultKt.ChallengeResultCancelled;
                        if (iIntValue == i25) {
                            $10 = ($11 + 27) % 128;
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = challengeResultKt;
                            objArr5[c11] = Integer.valueOf(cCharValue);
                            objArr5[c13] = challengeResultKt;
                            objArr5[c12] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = challengeResultKt;
                            objArr5[4] = challengeResultKt;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[i13] = Integer.valueOf(cCharValue);
                            objArr5[1] = challengeResultKt;
                            objArr5[0] = challengeResultKt;
                            Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                            if (sDKTransactionID4 == null) {
                                int fadingEdgeLength2 = 2223 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                char c17 = (char) (53071 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                                int iAxisFromString = MotionEvent.axisFromString("") + 22;
                                byte b18 = (byte) 0;
                                String str$$e2 = $$e((byte) 57, b18, b18);
                                Class cls3 = Integer.TYPE;
                                sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(fadingEdgeLength2, c17, iAxisFromString, 246098488, false, str$$e2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                            int i26 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                            int i27 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i27] = cArr[iIntValue2];
                            cArr3[i27 + 1] = cArr[i26];
                        } else {
                            int i28 = challengeResultKt.AuthenticationRequestParameters;
                            int i29 = challengeResultKt.getSDKTransactionID;
                            if (i28 == i29) {
                                int i31 = ((challengeResultKt.getMessageVersion + cCharValue) - 1) % cCharValue;
                                challengeResultKt.getMessageVersion = i31;
                                int i32 = ((i25 + cCharValue) - 1) % cCharValue;
                                challengeResultKt.ChallengeResultCancelled = i32;
                                int i33 = (i29 * cCharValue) + i32;
                                int i34 = challengeResultKt.getSDKReferenceNumber;
                                cArr3[i34] = cArr[(i28 * cCharValue) + i31];
                                cArr3[i34 + 1] = cArr[i33];
                            } else {
                                int i35 = (i28 * cCharValue) + i25;
                                int i36 = (i29 * cCharValue) + challengeResultKt.getMessageVersion;
                                int i37 = challengeResultKt.getSDKReferenceNumber;
                                cArr3[i37] = cArr[i35];
                                cArr3[i37 + 1] = cArr[i36];
                                challengeResultKt.getSDKReferenceNumber += 2;
                                i22 = i13;
                            }
                        }
                    }
                    challengeResultKt.getSDKReferenceNumber += 2;
                    i22 = i13;
                }
            }
            $11 = ($10 + R.styleable.AppCompatTheme_windowActionBar) % 128;
            for (int i38 = 0; i38 < i11; i38++) {
                cArr3[i38] = (char) (cArr3[i38] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0035). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static void b(int r6, int r7, short r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = atd.x.ChallengeResultError.getSDKTransactionID.$$a
                int r6 = r6 * 4
                int r6 = 3 - r6
                int r7 = r7 * 3
                int r1 = r7 + 4
                int r8 = r8 * 4
                int r8 = 104 - r8
                byte[] r1 = new byte[r1]
                int r7 = r7 + 3
                r2 = 0
                if (r0 != 0) goto L19
                r3 = r0
                r4 = r2
                r0 = r6
                goto L35
            L19:
                r3 = r8
                r8 = r6
                r6 = r3
                r3 = r2
            L1d:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r8 = r8 + 1
                if (r3 != r7) goto L2c
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L2c:
                r4 = r0[r8]
                int r3 = r3 + 1
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L35:
                int r8 = -r8
                int r6 = r6 + r8
                int r6 = r6 + (-2)
                r8 = r0
                r0 = r3
                r3 = r4
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.x.ChallengeResultError.getSDKTransactionID.b(int, int, short, java.lang.Object[]):void");
        }

        public static Object[] getSDKTransactionID(int i11, int i12) throws Throwable {
            long j11;
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            File file;
            FileReader fileReader;
            BufferedReader bufferedReader;
            File file2;
            File file3;
            getDeviceData = (getSDKAppID + 55) % 128;
            long j12 = 0;
            try {
                Object[] objArr3 = new Object[1];
                a("\u0001\f\u001d\u001c\u001c\n㘀㘀\u001c!\u0005\u001d㗷㗷\u001a\u0003\u001b!㘁", ExpandableListView.getPackedPositionType(0L) + 19, (byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 3), objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                a("\r\u0019\u0003\u0012\u0002\u001e\u0000\u0018\u0016#\u001d\u001c\u001c\n㙟㙟\u001c!", (ViewConfiguration.getEdgeSlop() >> 16) + 18, (byte) (99 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i13 = 0;
                while (true) {
                    if (i13 >= 2) {
                        j11 = j12;
                        objArr = new Object[]{new int[]{i11}, new int[1], new int[]{i11}, null};
                        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                        int i14 = ~iMaxMemory;
                        int i15 = i12 + 21606580 + ((~(885209024 | i14)) * (-560)) + ((~(iMaxMemory | 1038301131)) * (-560)) + (((~((-702682316) | i14)) | 549590208) * 560);
                        int i16 = (i15 << 13) ^ i15;
                        int i17 = i16 ^ (i16 >>> 17);
                        ((int[]) objArr[1])[0] = i17 ^ (i17 << 5);
                        break;
                    }
                    String str2 = strArr[i13];
                    j11 = j12;
                    try {
                        Object[] objArr5 = new Object[1];
                        a("\u0014\u001f\u0004\u001f\u0012\u0005\u0007\u001f\u0013\u0011\u001a\u001d\u001c\u0015\u0000\"", 16 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (byte) (View.getDefaultSize(0, 0) + 97), objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 1}, null};
                            int i18 = ~i11;
                            int i19 = i12 + ((((-320446080) + (((~((-1043896521) | i18)) | 861369811) * (-933))) + (((~(i18 | 861369811)) | (-1065352668)) * 933)) - 1456251313);
                            int i21 = (i19 << 13) ^ i19;
                            int i22 = i21 ^ (i21 >>> 17);
                            break;
                        }
                        i13++;
                        j12 = j11;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i11}, new int[1], new int[]{i11 ^ 2}, null};
                        int i23 = i12 + ((((~((-304562264) | r0)) | 33947714) * (-566)) - 2077903648) + ((~(((int) Process.getElapsedCpuTime()) | (-270614550))) * 566) + 16;
                        int i24 = (i23 << 13) ^ i23;
                        int i25 = i24 ^ (i24 >>> 17);
                        ((int[]) objArr[1])[0] = i25 ^ (i25 << 5);
                    }
                }
            } catch (Exception unused2) {
                j11 = j12;
            }
            if (i11 != ((int[]) objArr[2])[0]) {
                int i26 = getDeviceData + 73;
                getSDKAppID = i26 % 128;
                if (i26 % 2 != 0) {
                    return objArr;
                }
                throw null;
            }
            try {
                Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-1868852638);
                if (sDKTransactionID == null) {
                    int iAxisFromString = MotionEvent.axisFromString("") + 1030;
                    char maxKeyCode = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 19568);
                    int iAlpha = Color.alpha(0) + 36;
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    Object[] objArr6 = new Object[1];
                    b(b11, b12, b12, objArr6);
                    sDKTransactionID = atd.e.ChallengeResult.getDeviceData(iAxisFromString, maxKeyCode, iAlpha, 1291031666, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) sDKTransactionID).invoke(null, null)).longValue();
                long j13 = -427473181;
                long j14 = 503;
                long j15 = (j14 * j13) + (j14 * jLongValue);
                long j16 = -502;
                long j17 = j13 | jLongValue;
                long j18 = -1;
                long j19 = j13 ^ j18;
                long j21 = i11;
                long j22 = j19 | (j21 ^ j18);
                long j23 = (j17 | j21) ^ j18;
                long j24 = j15 + (j16 * j17) + (j16 * (((j19 | (jLongValue ^ j18)) ^ j18) | (j22 ^ j18) | j23)) + (((long) 502) * ((j18 ^ (j22 | jLongValue)) | j23)) + ((long) (-395243831));
                int i27 = (((~((-1241547051) | i11)) | 4786304) * 449) - 1969751552;
                int i28 = ~i11;
                if (((((int) (j24 >> 32)) & (i27 + (((~((-1241547051) | i28)) | 4786304) * 449))) | (((int) j24) & ((((~(1236387799 | i28)) | 38275072 | (~((-200838611) | i28))) * (-397)) + 1751271572 + ((1112099333 | i11) * 397)))) == 1) {
                    objArr2 = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 10}, null};
                    int i29 = ~(1073440767 | i11);
                    int i31 = i12 + 486531468 + ((9962762 | i29) * (-476)) + (i29 * 952) + ((~(1073440767 | i28)) * 476) + 16;
                    int i32 = (i31 << 13) ^ i31;
                    int i33 = i32 ^ (i32 >>> 17);
                } else {
                    objArr2 = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11}, null};
                    int i34 = ~(64385681 | i11);
                    int i35 = i12 + 150947659 + ((67666018 | i34) * (-814)) + ((i34 | (~((-118141028) | i28)) | 13910672) * 407) + (((~((-64385682) | i11)) | 13910672 | (~(118141027 | i11))) * 407);
                    int i36 = (i35 << 13) ^ i35;
                    int i37 = i36 ^ (i36 >>> 17);
                }
                if (i11 != ((int[]) objArr2[2])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    a("\u0001\u0013\u0007\u000e \u0013\u001c!!\u001a\r\u001e\u0003\u0019\u001c\n\u001f \u0016!\u0014\u0001\u0002\u001e\u001f \u0003\u0005㗲㗲\u001a!\u0017\u000f\u0016!\u0014\u0001\u001c!", 40 - Color.red(0), (byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 9), objArr7);
                    file3 = new File(((String) objArr7[0]).intern());
                } catch (Exception unused3) {
                }
                if (file3.canRead()) {
                    fileReader = new FileReader(file3);
                    bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        a("#\u0014㙚", Process.getGidForName("") + 4, (byte) ((Process.getElapsedCpuTime() > j11 ? 1 : (Process.getElapsedCpuTime() == j11 ? 0 : -1)) + 111), objArr8);
                        if (line.equals(((String) objArr8[0]).intern())) {
                            fileReader.close();
                            bufferedReader.close();
                            str = null;
                        } else {
                            fileReader.close();
                            bufferedReader.close();
                            str = line;
                        }
                    } finally {
                    }
                } else {
                    str = null;
                }
                try {
                    Object[] objArr9 = new Object[1];
                    a("#\u0007#\u0016\u0001 \u000e\u0007\u0013\u0001\u0015\u001a#!\u0018\u000f \r\u0016!\u0014\u0001\u001d\u000f\u001a!\u0014\u0017\u000f\u0018㙺", 31 - (ViewConfiguration.getEdgeSlop() >> 16), (byte) (TextUtils.indexOf("", "", 0, 0) + R.styleable.AppCompatTheme_windowMinWidthMajor), objArr9);
                    file2 = new File(((String) objArr9[0]).intern());
                } catch (Exception unused4) {
                    zEquals = false;
                }
                if (file2.canRead()) {
                    try {
                        String line2 = new BufferedReader(new FileReader(file2)).readLine();
                        Object[] objArr10 = new Object[1];
                        a("㗗", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1, (byte) (44 - (Process.myTid() >> 22)), objArr10);
                        zEquals = line2.equals(((String) objArr10[0]).intern());
                        getDeviceData = (getSDKAppID + 5) % 128;
                    } finally {
                    }
                } else {
                    zEquals = false;
                }
                if (zEquals) {
                    try {
                        Object[] objArr11 = new Object[1];
                        a("\u0001\u0013\u0007\u000e \u0013\u001c!!\u001a\r\u001e\u0003\u0019\u001c\n\u001f \u0016!\u0014\u0001\u0002\u001e\u001f \u0016!\u0014\u0001\u0002\u001e#\f\u0014#", 36 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) ((SystemClock.uptimeMillis() > j11 ? 1 : (SystemClock.uptimeMillis() == j11 ? 0 : -1)) + 21), objArr11);
                        file = new File(((String) objArr11[0]).intern());
                    } catch (Exception unused5) {
                        zEquals2 = false;
                    }
                    if (file.canRead()) {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line3 = bufferedReader.readLine();
                            Object[] objArr12 = new Object[1];
                            a("㗗", -(ExpandableListView.getPackedPositionForChild(0, 0) > j11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j11 ? 0 : -1)), (byte) (ExpandableListView.getPackedPositionType(j11) + 44), objArr12);
                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                            fileReader.close();
                            bufferedReader.close();
                        } finally {
                        }
                    } else {
                        getSDKAppID = (getDeviceData + 21) % 128;
                        zEquals2 = false;
                    }
                    if (zEquals2 && str != null) {
                        Object[] objArr13 = {new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 20}, str};
                        int i38 = i12 + (-1587278860) + (((~(i11 | (-438755878))) | 621282586) * (-756)) + (((-438755878) | i28) * 756) + 16;
                        int i39 = i38 ^ (i38 << 13);
                        int i41 = i39 ^ (i39 >>> 17);
                        return objArr13;
                    }
                }
                Object[] objArr14 = {new int[]{i11}, new int[1], new int[]{i11}, null};
                int i42 = ~Process.myTid();
                int i43 = i12 + 1234571014 + (((~((-200006928) | i42)) | 17480218) * (-933)) + (((~(i42 | 17480218)) | (-200015648)) * 933) + 8135760;
                int i44 = i43 ^ (i43 << 13);
                int i45 = i44 ^ (i44 >>> 17);
                ((int[]) objArr14[1])[0] = i45 ^ (i45 << 5);
                getSDKAppID = (getDeviceData + 39) % 128;
                return objArr14;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }

        static void init$0() {
            $$a = new byte[]{89, 27, 126, -16, -3, 3, -3};
            $$b = 43;
        }

        static void init$1() {
            $$c = new byte[]{62, -80, -102, 31};
            $$d = OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED;
        }

        public /* synthetic */ getSDKTransactionID(byte b11) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$d(int r6, byte r7, int r8) {
        /*
            byte[] r0 = atd.x.ChallengeResultError.$$a
            int r6 = r6 * 4
            int r6 = r6 + 101
            int r7 = r7 * 4
            int r7 = r7 + 1
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r7
            r6 = r8
            r3 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r8 = r8 + r4
            int r6 = r6 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.ChallengeResultError.$$d(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        ChallengeResultError = 1;
        getMessageVersion = 0;
        ChallengeResultCancelled = 1;
        getSDKTransactionID();
        View.getDefaultSize(0, 0);
        Color.rgb(0, 0, 0);
        KeyEvent.normalizeMetaState(0);
        ViewConfiguration.getFadingEdgeLength();
        TextUtils.indexOf("", "", 0, 0);
        new getSDKTransactionID((byte) 0);
        ChallengeResultError = (getSDKEphemeralPublicKey + 9) % 128;
    }

    public /* synthetic */ ChallengeResultError(Application application) {
        this(application, new atd.t.getSDKTransactionID(application), new atd.t.getSDKAppID(application));
    }

    private static void b(byte b11, int i11, int i12, short s11, int i13, Object[] objArr) throws Throwable {
        int i14;
        long j11;
        int i15;
        int i16;
        long j12;
        int i17;
        int i18;
        int i19;
        atd.bb.getTransactionStatus gettransactionstatus = new atd.bb.getTransactionStatus();
        StringBuilder sb2 = new StringBuilder();
        try {
            int i21 = 1;
            Object[] objArr2 = {Integer.valueOf(i11), Integer.valueOf(getSDKTransactionID)};
            int i22 = 0;
            Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-217286249);
            Class cls = Integer.TYPE;
            if (sDKTransactionID == null) {
                i14 = -217286249;
                byte b12 = (byte) 0;
                j11 = 0;
                byte b13 = b12;
                sDKTransactionID = atd.e.ChallengeResult.getDeviceData(1226 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), 33 - View.MeasureSpec.getSize(0), 795115399, false, $$d(b12, b13, b13), new Class[]{cls, cls});
            } else {
                i14 = -217286249;
                j11 = 0;
            }
            int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + R.styleable.AppCompatTheme_windowFixedHeightMinor) % 128;
                i15 = 1;
            } else {
                i15 = 0;
            }
            if (i15 != 0) {
                $10 = ($11 + 87) % 128;
                byte[] bArr = ChallengeResult;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i23 = 0;
                    j12 = 20070962823959587L;
                    while (i23 < length) {
                        int i24 = $11 + 89;
                        int i25 = i21;
                        $10 = i24 % 128;
                        if (i24 % 2 != 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i23])};
                            Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(1659653064);
                            if (sDKTransactionID2 == null) {
                                i19 = i22;
                                sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(3316 - (TypedValue.complexToFloat(i22) > 0.0f ? 1 : (TypedValue.complexToFloat(i22) == 0.0f ? 0 : -1)), (char) ExpandableListView.getPackedPositionType(j11), (SystemClock.elapsedRealtime() > j11 ? 1 : (SystemClock.elapsedRealtime() == j11 ? 0 : -1)) + 32, -1098625576, false, "f", new Class[]{cls});
                            } else {
                                i19 = i22;
                            }
                            bArr2[i23] = ((Byte) ((Method) sDKTransactionID2).invoke(null, objArr3)).byteValue();
                        } else {
                            i19 = i22;
                            Object[] objArr4 = {Integer.valueOf(bArr[i23])};
                            Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1659653064);
                            if (sDKTransactionID3 == null) {
                                sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getDoubleTapTimeout() >> 16) + 3316, (char) ('0' - AndroidCharacter.getMirror('0')), (ViewConfiguration.getScrollBarSize() >> 8) + 33, -1098625576, false, "f", new Class[]{cls});
                            }
                            bArr2[i23] = ((Byte) ((Method) sDKTransactionID3).invoke(null, objArr4)).byteValue();
                            i23++;
                        }
                        i21 = i25;
                        i22 = i19;
                    }
                    bArr = bArr2;
                } else {
                    j12 = 20070962823959587L;
                }
                i16 = i21;
                int i26 = i22;
                if (bArr != null) {
                    byte[] bArr3 = ChallengeResult;
                    Object[] objArr5 = new Object[2];
                    objArr5[i16] = Integer.valueOf(getSDKAppID);
                    objArr5[i26] = Integer.valueOf(i12);
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(i14);
                    if (sDKTransactionID4 == null) {
                        byte b14 = (byte) i26;
                        byte b15 = b14;
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(1226 - (SystemClock.elapsedRealtime() > j11 ? 1 : (SystemClock.elapsedRealtime() == j11 ? 0 : -1)), (char) KeyEvent.normalizeMetaState(i26), TextUtils.indexOf((CharSequence) "", '0', i26) + 34, 795115399, false, $$d(b14, b15, b15), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue()]) ^ j12)) + ((int) (((long) getSDKTransactionID) ^ j12)));
                } else {
                    iIntValue = (short) (((short) (((long) BuildConfig[i12 + ((int) (((long) getSDKAppID) ^ j12))]) ^ j12)) + ((int) (((long) getSDKTransactionID) ^ j12)));
                }
            } else {
                i16 = 1;
                j12 = 20070962823959587L;
            }
            if (iIntValue > 0) {
                gettransactionstatus.getDeviceData = ((i12 + iIntValue) - 2) + ((int) (((long) getSDKAppID) ^ j12)) + i15;
                int i27 = AuthenticationRequestParameters;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb2;
                objArr6[2] = Integer.valueOf(i27);
                objArr6[i16] = Integer.valueOf(i13);
                objArr6[0] = gettransactionstatus;
                Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(-488867474);
                if (sDKTransactionID5 == null) {
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(j11) + 2159;
                    char mode = (char) View.MeasureSpec.getMode(0);
                    int edgeSlop = 36 - (ViewConfiguration.getEdgeSlop() >> 16);
                    byte b16 = (byte) ($$b & 1);
                    byte b17 = (byte) (b16 - 1);
                    sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(packedPositionChild, mode, edgeSlop, 1052016510, false, $$d(b16, b17, b17), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) sDKTransactionID5).invoke(null, objArr6)).append(gettransactionstatus.getSDKAppID);
                gettransactionstatus.getSDKReferenceNumber = gettransactionstatus.getSDKAppID;
                byte[] bArr4 = ChallengeResult;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i28 = 0; i28 < length2; i28++) {
                        bArr5[i28] = (byte) (((long) bArr4[i28]) ^ j12);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i17 = i16;
                    i18 = i17;
                } else {
                    i17 = i16;
                    i18 = 0;
                }
                while (true) {
                    gettransactionstatus.AuthenticationRequestParameters = i17;
                    if (gettransactionstatus.AuthenticationRequestParameters >= iIntValue) {
                        break;
                    }
                    if (i18 != 0) {
                        byte[] bArr6 = ChallengeResult;
                        gettransactionstatus.getDeviceData = gettransactionstatus.getDeviceData - 1;
                        gettransactionstatus.getSDKAppID = (char) (gettransactionstatus.getSDKReferenceNumber + (((byte) (((byte) (((long) bArr6[r3]) ^ j12)) + s11)) ^ b11));
                    } else {
                        short[] sArr = BuildConfig;
                        gettransactionstatus.getDeviceData = gettransactionstatus.getDeviceData - 1;
                        gettransactionstatus.getSDKAppID = (char) (gettransactionstatus.getSDKReferenceNumber + (((short) (((short) (((long) sArr[r3]) ^ j12)) + s11)) ^ b11));
                        $10 = ($11 + 95) % 128;
                    }
                    sb2.append(gettransactionstatus.getSDKAppID);
                    gettransactionstatus.getSDKReferenceNumber = gettransactionstatus.getSDKAppID;
                    i17 = gettransactionstatus.AuthenticationRequestParameters + 1;
                }
            }
            objArr[0] = sb2.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void getSDKTransactionID() {
        getSDKAppID = -211942149;
        getSDKTransactionID = 829166691;
        AuthenticationRequestParameters = -1028822554;
        ChallengeResult = new byte[]{120, -116, 123, 119, -106, -121, 117, 126, -125, -118, -124, 107, -121, -117, 85, -83, 89, 35, 35};
    }

    static void init$0() {
        $$a = new byte[]{26, -110, -23, -5};
        $$b = 31;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0072, code lost:
    
        if (r0 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
    
        if (r0 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
    
        r2 = atd.x.ChallengeResultError.ChallengeResultCancelled + 41;
        atd.x.ChallengeResultError.getMessageVersion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0085, code lost:
    
        if ((r2 % 2) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0093, code lost:
    
        return com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m11boximpl(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m12constructorimpl(r0.booleanValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0094, code lost:
    
        com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m11boximpl(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m12constructorimpl(r0.booleanValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009f, code lost:
    
        throw null;
     */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.ChallengeResultError.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    private ChallengeResultError(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber, atd.t.getSDKReferenceNumber getsdkreferencenumber2) {
        s.i(application, "");
        s.i(getsdkreferencenumber, "");
        s.i(getsdkreferencenumber2, "");
        this.getSDKReferenceNumber = getsdkreferencenumber;
        this.getDeviceData = getsdkreferencenumber2;
    }
}
