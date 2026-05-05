package atd.p;

import android.app.Application;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/global/DevelopmentSettingsEnabled;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "settings", "<init>", "(Landroid/app/Application;Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ChallengeResult extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int getDeviceData;
    private static int getSDKAppID;
    private static long getSDKReferenceNumber;
    private final atd.t.getSDKReferenceNumber getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/global/DevelopmentSettingsEnabled$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKAppID {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char[] AuthenticationRequestParameters;
        private static int getDeviceData;
        private static char getSDKAppID;
        private static int getSDKReferenceNumber;
        private static char[] getSDKTransactionID;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static java.lang.String $$e(byte r7, int r8, int r9) {
            /*
                int r7 = r7 * 3
                int r7 = r7 + 1
                int r8 = r8 + 4
                byte[] r0 = atd.p.ChallengeResult.getSDKAppID.$$c
                int r9 = 122 - r9
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r9 = r8
                r3 = r0
                r5 = r2
                r0 = r7
                goto L2b
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r9
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r7) goto L22
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L22:
                int r8 = r8 + 1
                r3 = r0[r8]
                r6 = r9
                r9 = r8
                r8 = r3
                r3 = r0
                r0 = r6
            L2b:
                int r8 = r8 + r0
                r0 = r9
                r9 = r8
                r8 = r0
                r0 = r3
                r3 = r5
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.p.ChallengeResult.getSDKAppID.$$e(byte, int, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            getSDKReferenceNumber = 0;
            getDeviceData = 1;
            AuthenticationRequestParameters = new char[]{30895, 30884, 30911, 30883, 30899, 30967, 30898, 30882, 30887, 30896, 30891, 30908, 30880, 30892, 30885, 30900, 30910, 30890, 30897, 30902, 30888, 30952, 30881, 30886, 30903, 30866, 30894, 30955, 31580, 30893, 30889, 30873, 30901, 30965, 30953, 30960};
            getSDKAppID = (char) 19802;
            getSDKTransactionID = new char[]{63466, 63324, 63314, 63319, 63296, 63325, 63421, 63460, 63485, 63487, 63425, 63424, 63486, 63487, 63462, 63459, 63459, 63460, 63454, 63455, 63481, 63481, 63484, 63459, 63462, 63426, 63426, 63464, 63464, 63486, 63458, 63468, 63469, 63460, 63483, 63484, 63235, 63124, 63125, 63131, 63128, 63125, 63150, 63121, 63129, 63128, 63347, 63118, 63148, 63420, 63461, 63460, 63459, 63486, 63462, 63261, 63139, 63163, 63166, 63143, 63147, 63140, 63420, 63466, 63468, 63461, 63459, 63460, 63483, 63458, 63460, 63419, 63460, 63460, 63465, 63461, 63455, 63429, 63457, 63460, 63468, 63467, 63431, 63455, 63415, 63456, 63486, 63486, 63459, 63486, 63339, 63341, 63339, 63342, 63316, 63315, 63311, 63304, 63342, 63413, 63484, 63460, 63462, 63457, 63485, 63486, 63408, 63476, 63484, 63487, 63457, 63487, 63486, 63484, 63480, 63456, 63458, 63479, 63479, 63477, 63482, 63484, 63474, 63484, 63483, 63474, 63465, 63297, 63327, 63319, 63312, 63312, 63419, 63457, 63461, 63463, 63461, 63467, 63469, 63462, 63484, 63482, 63338, 63305, 63299, 63333, 63343, 63318, 63316, 63342, 63312, 63416, 63461, 63461, 63460, 63467, 63468, 63465, 63460, 63463, 63470, 63462, 63460, 63487, 63485, 63486, 63421, 63459, 63454, 63454, 63459, 63429, 63454, 63481, 63481, 63454, 63429, 63467, 63461, 63487, 63461, 63461, 63462, 63429, 63452, 63481, 63486, 63460, 63461, 63244, 63118, 63342, 63334, 63115, 63119, 63118, 63341, 63334, 63108, 63117, 63117, 63107, 63107, 63334, 63336, 63110, 63432, 63236, 63239, 63246, 63473, 63468, 63465, 63416, 63460, 63466, 63461, 63454, 63425, 63462, 63459, 63484, 63481, 63481, 63454, 63460, 63350, 63121, 63121, 63124, 63131, 63134, 63353, 63348, 63130, 63106, 63132, 63384, 63455, 63487, 63462, 63462, 63462, 63458, 63453, 63425, 63460, 63466, 63310, 63293, 63475, 63295, 63414, 63487, 63425, 63431, 63460, 63456, 63461, 63463, 63430, 63428, 63460, 63486, 63484, 63414, 63484, 63486, 63457, 63460, 63460, 63461, 63414, 63455, 63454, 63484, 63457, 63457, 63485, 63460, 63461, 63486, 63484, 63459, 63467, 63468, 63469, 63471, 63462, 63486, 63456, 63487, 63455, 63455, 63481, 63384, 63426, 63465, 63469, 63462, 63458, 63426, 63431, 63461, 63461, 63469, 63430, 63422, 63431, 63426, 63465, 63469, 63462, 63458, 63426, 63431, 63461, 63461, 63469, 63430, 63392, 63425, 63460, 63482, 63332, 63325, 63287, 63320, 63355, 63329, 63353, 63315, 63321, 63328, 63332, 63357, 63353, 63321, 63326, 63356, 63413, 63459, 63462, 63425, 63431, 63466, 63460, 63425, 63393, 63430, 63457, 63481, 63454, 63392, 63454, 63481, 63481, 63384, 63454, 63481, 63481, 63484, 63459, 63462, 63425, 63431, 63466, 63460, 63425, 63429, 63468, 63466, 63461, 63456, 63461, 63468, 63466, 63429, 63414, 63481, 63481, 63484, 63459, 63462, 63425, 63452, 63458, 63466, 63460, 63425, 63392, 63462, 63324, 63326, 63326, 63325, 63297, 63265, 63269, 63302, 63303, 63299, 63294, 63270, 63302, 63327, 63326, 63264, 63386, 63435, 63428, 63420, 63393, 63434, 63384, 63454, 63484, 63486, 63486, 63485, 63457, 63411, 63457, 63465, 63461, 63458, 63456, 63424, 63452, 63481, 63486, 63460, 63461, 63463, 63459, 63454, 63454, 63459, 63429, 63454, 63481, 63481, 63454};
        }

        private getSDKAppID() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static void a(byte r6, int r7, short r8, java.lang.Object[] r9) {
            /*
                int r8 = 8 - r8
                int r6 = r6 * 2
                int r6 = 4 - r6
                byte[] r0 = atd.p.ChallengeResult.getSDKAppID.$$a
                int r7 = r7 + 101
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L13
                r3 = r7
                r4 = r2
                r7 = r6
                goto L25
            L13:
                r3 = r2
            L14:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r6) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L23:
                r3 = r0[r8]
            L25:
                int r7 = r7 + r3
                int r7 = r7 + (-22)
                int r8 = r8 + 1
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.p.ChallengeResult.getSDKAppID.a(byte, int, short, java.lang.Object[]):void");
        }

        private static void b(String str, int i11, byte b11, Object[] objArr) throws Throwable {
            int i12;
            long j11;
            char c11;
            char c12;
            char c13;
            int i13;
            int i14;
            char[] charArray = str != null ? str.toCharArray() : str;
            atd.bb.ChallengeResultKt challengeResultKt = new atd.bb.ChallengeResultKt();
            char[] cArr = AuthenticationRequestParameters;
            Class cls = Integer.TYPE;
            int i15 = -317146529;
            int i16 = 6;
            int i17 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i18 = 0;
                while (i18 < length) {
                    $10 = ($11 + R.styleable.AppCompatTheme_windowActionBar) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i18])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i15);
                        if (sDKTransactionID == null) {
                            int threadPriority = ((Process.getThreadPriority(i17) + 20) >> i16) + 2158;
                            i13 = i15;
                            char gidForName = (char) (Process.getGidForName("") + 1);
                            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 36;
                            i14 = i16;
                            byte b12 = (byte) $$d;
                            byte b13 = (byte) (b12 - 1);
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData(threadPriority, gidForName, keyRepeatTimeout, 829471823, false, $$e(b12, b13, (byte) (b13 & 57)), new Class[]{cls});
                        } else {
                            i13 = i15;
                            i14 = i16;
                        }
                        cArr2[i18] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                        i18++;
                        $10 = ($11 + 63) % 128;
                        i15 = i13;
                        i16 = i14;
                        i17 = 0;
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
            int i19 = i15;
            int i21 = i16;
            Object[] objArr3 = {Integer.valueOf(getSDKAppID)};
            Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i19);
            long j12 = 0;
            if (sDKTransactionID2 == null) {
                int packedPositionChild = 2157 - ExpandableListView.getPackedPositionChild(0L);
                char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int i22 = 35 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                byte b14 = (byte) $$d;
                byte b15 = (byte) (b14 - 1);
                sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(packedPositionChild, scrollDefaultDelay, i22, 829471823, false, $$e(b14, b15, (byte) (b15 & 57)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i11];
            if (i11 % 2 != 0) {
                i12 = i11 - 1;
                cArr3[i12] = (char) (charArray[i12] - b11);
            } else {
                i12 = i11;
            }
            if (i12 > 1) {
                $11 = ($10 + 87) % 128;
                challengeResultKt.getSDKReferenceNumber = 0;
                while (true) {
                    int i23 = challengeResultKt.getSDKReferenceNumber;
                    if (i23 >= i12) {
                        break;
                    }
                    char c14 = charArray[i23];
                    challengeResultKt.getDeviceData = c14;
                    char c15 = charArray[i23 + 1];
                    challengeResultKt.getSDKAppID = c15;
                    if (c14 == c15) {
                        $11 = ($10 + 83) % 128;
                        cArr3[i23] = (char) (c14 - b11);
                        cArr3[i23 + 1] = (char) (c15 - b11);
                        j11 = j12;
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = challengeResultKt;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = challengeResultKt;
                        objArr4[9] = challengeResultKt;
                        objArr4[8] = Integer.valueOf(cCharValue);
                        objArr4[7] = challengeResultKt;
                        objArr4[i21] = challengeResultKt;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = challengeResultKt;
                        objArr4[3] = challengeResultKt;
                        objArr4[2] = Integer.valueOf(cCharValue);
                        objArr4[1] = challengeResultKt;
                        j11 = j12;
                        objArr4[0] = challengeResultKt;
                        Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                        if (sDKTransactionID3 == null) {
                            int edgeSlop = 1258 - (ViewConfiguration.getEdgeSlop() >> 16);
                            c11 = '\n';
                            char c16 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > j11 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j11 ? 0 : -1)) + 34414);
                            int iResolveSize = View.resolveSize(0, 0) + 41;
                            byte b16 = (byte) $$d;
                            c12 = 2;
                            byte b17 = (byte) (b16 - 1);
                            c13 = '\t';
                            String str$$e = $$e(b16, b17, (byte) (b17 & 55));
                            Class cls2 = Integer.TYPE;
                            sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(edgeSlop, c16, iResolveSize, -307955329, false, str$$e, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        } else {
                            c11 = '\n';
                            c12 = 2;
                            c13 = '\t';
                        }
                        int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                        int i24 = challengeResultKt.ChallengeResultCancelled;
                        if (iIntValue == i24) {
                            Object[] objArr5 = new Object[11];
                            objArr5[c11] = challengeResultKt;
                            objArr5[c13] = Integer.valueOf(cCharValue);
                            objArr5[8] = challengeResultKt;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[i21] = Integer.valueOf(cCharValue);
                            objArr5[5] = challengeResultKt;
                            objArr5[4] = challengeResultKt;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c12] = Integer.valueOf(cCharValue);
                            objArr5[1] = challengeResultKt;
                            objArr5[0] = challengeResultKt;
                            Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                            if (sDKTransactionID4 == null) {
                                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 2224;
                                char keyRepeatTimeout2 = (char) (53070 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                                int i25 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 20;
                                int i26 = $$d;
                                byte b18 = (byte) i26;
                                String str$$e2 = $$e(b18, (byte) (b18 - 1), (byte) i26);
                                Class cls3 = Integer.TYPE;
                                sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(iIndexOf, keyRepeatTimeout2, i25, 246098488, false, str$$e2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                            int i27 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                            int i28 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i28] = cArr[iIntValue2];
                            cArr3[i28 + 1] = cArr[i27];
                        } else {
                            int i29 = challengeResultKt.AuthenticationRequestParameters;
                            int i31 = challengeResultKt.getSDKTransactionID;
                            if (i29 == i31) {
                                int i32 = ((challengeResultKt.getMessageVersion + cCharValue) - 1) % cCharValue;
                                challengeResultKt.getMessageVersion = i32;
                                int i33 = ((i24 + cCharValue) - 1) % cCharValue;
                                challengeResultKt.ChallengeResultCancelled = i33;
                                int i34 = (i31 * cCharValue) + i33;
                                int i35 = challengeResultKt.getSDKReferenceNumber;
                                cArr3[i35] = cArr[(i29 * cCharValue) + i32];
                                cArr3[i35 + 1] = cArr[i34];
                            } else {
                                int i36 = (i29 * cCharValue) + i24;
                                int i37 = (i31 * cCharValue) + challengeResultKt.getMessageVersion;
                                int i38 = challengeResultKt.getSDKReferenceNumber;
                                cArr3[i38] = cArr[i36];
                                cArr3[i38 + 1] = cArr[i37];
                                challengeResultKt.getSDKReferenceNumber += 2;
                                j12 = j11;
                            }
                        }
                    }
                    challengeResultKt.getSDKReferenceNumber += 2;
                    j12 = j11;
                }
            }
            for (int i39 = 0; i39 < i11; i39++) {
                cArr3[i39] = (char) (cArr3[i39] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00f3 A[PHI: r7
          0x00f3: PHI (r7v4 char) = (r7v3 char), (r7v17 char) binds: [B:34:0x00f1, B:31:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0157  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static void c(java.lang.String r28, boolean r29, int[] r30, java.lang.Object[] r31) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 616
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.p.ChallengeResult.getSDKAppID.c(java.lang.String, boolean, int[], java.lang.Object[]):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:138:0x10d0 A[PHI: r53
          0x10d0: PHI (r53v7 long) = (r53v6 long), (r53v8 long) binds: [B:137:0x10ce, B:127:0x0fc3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:153:0x1213  */
        /* JADX WARN: Removed duplicated region for block: B:202:0x1720  */
        /* JADX WARN: Removed duplicated region for block: B:240:0x1a72  */
        /* JADX WARN: Removed duplicated region for block: B:241:0x1a75 A[Catch: Exception -> 0x1a72, TRY_LEAVE, TryCatch #7 {Exception -> 0x1a72, blocks: (B:224:0x19cb, B:232:0x1a3b, B:234:0x1a62, B:237:0x1a6c, B:241:0x1a75, B:249:0x1af5, B:252:0x1b15, B:260:0x1b87, B:262:0x1b8d, B:263:0x1b90, B:265:0x1b96, B:266:0x1b97, B:267:0x1b98, B:269:0x1b9e, B:270:0x1b9f, B:271:0x1ba0, B:273:0x1ba6, B:274:0x1ba7, B:242:0x1a9a, B:244:0x1aa4, B:247:0x1aec, B:225:0x19e3, B:227:0x19ed, B:230:0x1a30, B:253:0x1b30, B:255:0x1b3a, B:258:0x1b7c), top: B:510:0x19cb, inners: #5, #6, #11 }] */
        /* JADX WARN: Removed duplicated region for block: B:303:0x2045  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x041d A[PHI: r48
          0x041d: PHI (r48v10 long) = (r48v8 long), (r48v8 long), (r48v11 long) binds: [B:60:0x0606, B:54:0x0521, B:44:0x041a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0523  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x070b  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0813  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x08a5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object[] getSDKAppID$712102a0(int r82, java.lang.Object r83) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 13065
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.p.ChallengeResult.getSDKAppID.getSDKAppID$712102a0(int, java.lang.Object):java.lang.Object[]");
        }

        static void init$0() {
            $$a = new byte[]{127, -77, -86, -36, 11, 29, 30, -30, 23, 17, 23};
            $$b = 58;
        }

        static void init$1() {
            $$c = new byte[]{78, 97, 15, -120};
            $$d = 0;
        }

        public /* synthetic */ getSDKAppID(byte b11) {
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
    private static java.lang.String $$d(short r7, int r8, int r9) {
        /*
            byte[] r0 = atd.p.ChallengeResult.$$a
            int r9 = r9 * 3
            int r9 = 1 - r9
            int r8 = r8 * 3
            int r8 = r8 + 120
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r7
            r3 = r9
            r4 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r6
        L2a:
            int r3 = -r3
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.p.ChallengeResult.$$d(short, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        AuthenticationRequestParameters = 0;
        BuildConfig = 1;
        getDeviceData = 0;
        getSDKAppID = 1;
        getSDKAppID();
        TextUtils.getOffsetBefore("", 0);
        new getSDKAppID((byte) 0);
        AuthenticationRequestParameters = (BuildConfig + 27) % 128;
    }

    public /* synthetic */ ChallengeResult(Application application) {
        this(application, new atd.t.getSDKAppID(application));
    }

    private static void b(String str, int i11, Object[] objArr) throws Throwable {
        long j11;
        int i12 = $11 + 61;
        $10 = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        atd.bb.completed completedVar = new atd.bb.completed();
        char[] sDKTransactionID = atd.bb.completed.getSDKTransactionID(getSDKReferenceNumber ^ 2436480605514729170L, charArray, i11);
        completedVar.getSDKTransactionID = 4;
        while (true) {
            int i13 = completedVar.getSDKTransactionID;
            if (i13 >= sDKTransactionID.length) {
                objArr[0] = new String(sDKTransactionID, 4, sDKTransactionID.length - 4);
                return;
            }
            $10 = ($11 + 93) % 128;
            int i14 = i13 - 4;
            completedVar.getSDKAppID = i14;
            try {
                Object[] objArr2 = {Long.valueOf(sDKTransactionID[i13] ^ sDKTransactionID[i13 % 4]), Long.valueOf(i14), Long.valueOf(getSDKReferenceNumber)};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(2011691457);
                if (sDKTransactionID2 == null) {
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 2774;
                    char scrollBarFadeDuration = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 13060);
                    int i15 = 24 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    byte b11 = (byte) 0;
                    j11 = 0;
                    byte b12 = b11;
                    String str$$d = $$d(b11, b12, b12);
                    Class cls = Long.TYPE;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(pressedStateDuration, scrollBarFadeDuration, i15, -1416626223, false, str$$d, new Class[]{cls, cls, cls});
                } else {
                    j11 = 0;
                }
                sDKTransactionID[i13] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {completedVar, completedVar};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-721583866);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(408 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) View.combineMeasuredStates(0, 0), 29 - ExpandableListView.getPackedPositionChild(j11), 144017174, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    static void getSDKAppID() {
        getSDKReferenceNumber = -1408773218186851886L;
    }

    static void init$0() {
        $$a = new byte[]{127, -77, -86, -36};
        $$b = 227;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0043 A[PHI: r0
      0x0043: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v15 java.lang.String) binds: [B:8:0x0041, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = atd.p.ChallengeResult.getSDKAppID
            int r0 = r0 + 3
            int r1 = r0 % 128
            atd.p.ChallengeResult.getDeviceData = r1
            int r0 = r0 % 2
            java.lang.String r1 = "⏐靏춻\uec07⎴頪폍셢ᾼ\udc20韋蕪宵အ寏䥘鞣吪῏൳펹校쏜\uf174ྏ갪蟕땦䮲\ue023䯞祣"
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L2a
            atd.t.getSDKReferenceNumber r0 = r5.getSDKTransactionID
            int r4 = android.view.View.resolveSizeAndState(r2, r2, r3)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            b(r1, r4, r2)
            r1 = r2[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r0 = r0.AuthenticationRequestParameters(r1)
            if (r0 == 0) goto L72
            goto L43
        L2a:
            atd.t.getSDKReferenceNumber r0 = r5.getSDKTransactionID
            int r4 = android.view.View.resolveSizeAndState(r3, r3, r3)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            b(r1, r4, r2)
            r1 = r2[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r0 = r0.AuthenticationRequestParameters(r1)
            if (r0 == 0) goto L72
        L43:
            java.lang.Boolean r0 = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKAppID.getSDKTransactionID(r0)
            if (r0 == 0) goto L72
            int r1 = atd.p.ChallengeResult.getDeviceData
            int r1 = r1 + 95
            int r2 = r1 % 128
            atd.p.ChallengeResult.getSDKAppID = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L65
            boolean r0 = r0.booleanValue()
            boolean r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m12constructorimpl(r0)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$BooleanValue r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m11boximpl(r0)
            r1 = 74
            int r1 = r1 / r3
            return r0
        L65:
            boolean r0 = r0.booleanValue()
            boolean r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m12constructorimpl(r0)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$BooleanValue r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m11boximpl(r0)
            return r0
        L72:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r0 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r1 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.p.ChallengeResult.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    private ChallengeResult(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        s.i(application, "");
        s.i(getsdkreferencenumber, "");
        this.getSDKTransactionID = getsdkreferencenumber;
    }
}
