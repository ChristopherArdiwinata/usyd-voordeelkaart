package atd.y;

import android.app.Application;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/system/ScreenOffTimeout;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "settings", "<init>", "(Landroid/app/Application;Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class onCompletion extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static long getSDKReferenceNumber;
    private final atd.t.getSDKReferenceNumber getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/system/ScreenOffTimeout$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKReferenceNumber {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int AuthenticationRequestParameters;
        private static int BuildConfig;
        private static char getDeviceData;
        private static char getSDKAppID;
        private static char getSDKReferenceNumber;
        private static char getSDKTransactionID;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static java.lang.String $$e(short r6, byte r7, int r8) {
            /*
                int r6 = r6 * 3
                int r6 = r6 + 66
                byte[] r0 = atd.y.onCompletion.getSDKReferenceNumber.$$c
                int r7 = r7 + 4
                int r8 = r8 * 2
                int r8 = r8 + 1
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2d
            L15:
                r3 = r2
            L16:
                int r7 = r7 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                r4 = r0[r7]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L2d:
                int r6 = r6 + r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.y.onCompletion.getSDKReferenceNumber.$$e(short, byte, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            AuthenticationRequestParameters = 0;
            BuildConfig = 1;
            getSDKTransactionID = (char) 25266;
            getSDKAppID = (char) 16302;
            getDeviceData = (char) 15016;
            getSDKReferenceNumber = (char) 55452;
        }

        private getSDKReferenceNumber() {
        }

        private static void a(String str, int i11, Object[] objArr) throws Throwable {
            int i12;
            int i13;
            int i14;
            char[] charArray = str != null ? str.toCharArray() : str;
            atd.bb.ChallengeResultCompleted challengeResultCompleted = new atd.bb.ChallengeResultCompleted();
            char[] cArr = new char[charArray.length];
            int i15 = 0;
            challengeResultCompleted.getDeviceData = 0;
            int i16 = 2;
            char[] cArr2 = new char[2];
            while (true) {
                int i17 = challengeResultCompleted.getDeviceData;
                Object obj = null;
                if (i17 >= charArray.length) {
                    break;
                }
                int i18 = $11 + 89;
                $10 = i18 % 128;
                int i19 = 58224;
                char c11 = 1;
                if (i18 % i16 != 0) {
                    cArr2[i15] = charArray[i17];
                    cArr2[i15] = charArray[i17];
                } else {
                    cArr2[i15] = charArray[i17];
                    cArr2[1] = charArray[i17 + 1];
                }
                int i21 = i15;
                while (i21 < 16) {
                    $11 = ($10 + 69) % 128;
                    char c12 = cArr2[c11];
                    char c13 = cArr2[i15];
                    char c14 = c11;
                    int i22 = (c13 + i19) ^ ((c13 << 4) + ((char) (((long) getDeviceData) ^ 5320350835299930193L)));
                    int i23 = c13 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(getSDKReferenceNumber);
                        objArr2[i16] = Integer.valueOf(i23);
                        objArr2[c14] = Integer.valueOf(i22);
                        objArr2[i15] = Integer.valueOf(c12);
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                        Class cls = Integer.TYPE;
                        if (sDKTransactionID == null) {
                            i14 = 906025703;
                            byte b11 = (byte) i15;
                            i13 = i16;
                            byte b12 = (byte) (b11 - 1);
                            i12 = i15;
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2828, (char) View.getDefaultSize(i15, i15), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 27, -362226441, false, $$e(b11, b12, (byte) (b12 + 1)), new Class[]{cls, cls, cls, cls});
                        } else {
                            i12 = i15;
                            i13 = i16;
                            i14 = 906025703;
                        }
                        char cCharValue = ((Character) ((Method) sDKTransactionID).invoke(obj, objArr2)).charValue();
                        cArr2[c14] = cCharValue;
                        char c15 = cArr2[i12];
                        int i24 = i19;
                        int i25 = (cCharValue + i19) ^ ((cCharValue << 4) + ((char) (((long) getSDKTransactionID) ^ 5320350835299930193L)));
                        int i26 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(getSDKAppID);
                        objArr3[i13] = Integer.valueOf(i26);
                        objArr3[c14] = Integer.valueOf(i25);
                        objArr3[i12] = Integer.valueOf(c15);
                        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i14);
                        if (sDKTransactionID2 == null) {
                            int i27 = 2829 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                            int i28 = i12;
                            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', i28, i28) + 1);
                            int absoluteGravity = Gravity.getAbsoluteGravity(i28, i28) + 27;
                            byte b13 = (byte) i28;
                            byte b14 = (byte) (b13 - 1);
                            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(i27, cLastIndexOf, absoluteGravity, -362226441, false, $$e(b13, b14, (byte) (b14 + 1)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                        i19 = i24 - 40503;
                        i21++;
                        c11 = c14;
                        i16 = i13;
                        i15 = 0;
                        obj = null;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i29 = i16;
                char c16 = c11;
                int i31 = challengeResultCompleted.getDeviceData;
                cArr[i31] = cArr2[0];
                cArr[i31 + 1] = cArr2[c16];
                Object[] objArr4 = new Object[i29];
                objArr4[c16] = challengeResultCompleted;
                objArr4[0] = challengeResultCompleted;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1859796622);
                if (sDKTransactionID3 == null) {
                    int size = View.MeasureSpec.getSize(0) + 3156;
                    char pressedStateDuration = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 25797);
                    int iResolveOpacity = 27 - Drawable.resolveOpacity(0, 0);
                    byte b15 = (byte) ($$d & 3);
                    byte b16 = (byte) (-b15);
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(size, pressedStateDuration, iResolveOpacity, 1296942946, false, $$e(b15, b16, (byte) (b16 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                i15 = 0;
                i16 = 2;
            }
            String str2 = new String(cArr, 0, i11);
            int i32 = $11 + 61;
            $10 = i32 % 128;
            if (i32 % 2 != 0) {
                throw null;
            }
            objArr[0] = str2;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static void b(int r6, byte r7, int r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = atd.y.onCompletion.getSDKReferenceNumber.$$a
                int r7 = r7 * 2
                int r7 = r7 + 104
                int r6 = r6 * 4
                int r6 = 4 - r6
                int r8 = r8 * 3
                int r8 = r8 + 4
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r7
                r4 = r2
                r7 = r6
                goto L29
            L17:
                r3 = r2
            L18:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r6) goto L27
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L27:
                r3 = r0[r8]
            L29:
                int r7 = r7 + r3
                int r7 = r7 + (-2)
                int r8 = r8 + 1
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.y.onCompletion.getSDKReferenceNumber.b(int, byte, int, java.lang.Object[]):void");
        }

        public static Object[] getDeviceData(int i11, int i12) throws Throwable {
            Object[] objArr;
            float f11;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            File file;
            FileReader fileReader;
            BufferedReader bufferedReader;
            File file2;
            File file3;
            try {
                Object[] objArr3 = new Object[1];
                a("쉲\udfd0酘횭즂幯䔶愦畚㒉䖢\uf4ad鸅篓ﷹ⫃壶\uf3d5낃ꢨ", Drawable.resolveOpacity(0, 0) + 19, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                a("逥㔦ﶸ鈯\uda25窔錒嬮쵚뙲酘횭즂幯䔶愦畚㒉", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17, objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i13 = 0;
                while (true) {
                    if (i13 >= 2) {
                        objArr = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11}, null};
                        int i14 = i12 + ((((~((-269633605) | i11)) | (-456355168)) * 501) - 759250240) + ((~((-269633605) | (~i11))) * 501);
                        int i15 = (i14 << 13) ^ i14;
                        int i16 = i15 ^ (i15 >>> 17);
                        break;
                    }
                    String str2 = strArr[i13];
                    Object[] objArr5 = new Object[1];
                    a("揟ｂ햞ٚ₭\udaf7叛\uf635峍Ⱡ㚶묲Ეဝㅼ鵕", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 15, objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        objArr = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 1}, null};
                        int i17 = ~i11;
                        int i18 = i12 + 510065984 + (((-68833281) | i17) * 494) + (((~(i17 | (-77222466))) | 199305079) * 494) + 16;
                        int i19 = (i18 << 13) ^ i18;
                        int i21 = i19 ^ (i19 >>> 17);
                        break;
                    }
                    i13++;
                }
            } catch (Exception unused) {
                objArr = new Object[]{new int[]{i11}, new int[1], new int[]{i11 ^ 2}, null};
                int iNextInt = new Random().nextInt();
                int i22 = i12 + 271961236 + ((186736637 | iNextInt) * 376) + (((~((~iNextInt) | 725737849)) | 2104964) * (-376)) + (((~(iNextInt | (-725737850))) | (-543211141)) * 376) + 16;
                int i23 = (i22 << 13) ^ i22;
                int i24 = i23 ^ (i23 >>> 17);
                ((int[]) objArr[1])[0] = i24 ^ (i24 << 5);
            }
            if (i11 != ((int[]) objArr[2])[0]) {
                return objArr;
            }
            try {
                Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-1868852638);
                if (sDKTransactionID == null) {
                    int i25 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1028;
                    char cArgb = (char) (19568 - Color.argb(0, 0, 0, 0));
                    int i26 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 36;
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    f11 = 0.0f;
                    Object[] objArr6 = new Object[1];
                    b(b11, b12, b12, objArr6);
                    sDKTransactionID = atd.e.ChallengeResult.getDeviceData(i25, cArgb, i26, 1291031666, false, (String) objArr6[0], new Class[0]);
                } else {
                    f11 = 0.0f;
                }
                long jLongValue = ((Long) ((Method) sDKTransactionID).invoke(null, null)).longValue();
                long j11 = 80831694;
                long j12 = i11;
                long j13 = -1;
                long j14 = j12 ^ j13;
                long j15 = jLongValue ^ j13;
                long j16 = (((long) 758) * j11) + (((long) (-756)) * jLongValue) + (((long) (-757)) * (j11 | j14)) + (((long) 1514) * (((j15 | j11) | j12) ^ j13)) + (((long) 757) * ((((j11 ^ j13) | j15) ^ j13) | ((j15 | j14) ^ j13) | ((j12 | (j11 | jLongValue)) ^ j13))) + ((long) (-903548706));
                int i27 = ~i11;
                int i28 = ((int) (j16 >> 32)) & ((-617997478) + (((~(899766066 | i27)) | 567368) * 184) + ((362873090 | i11) * (-184)) + ((~((-537460345) | i27)) * 184));
                int i29 = (int) j16;
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i31 = (-581556177) + (((~(1615429211 | iFreeMemory)) | (-178202802)) * (-318));
                int i32 = ~((-178202802) | iFreeMemory);
                int i33 = ~iFreeMemory;
                if ((i28 | (i29 & (i31 + ((i32 | (~(i33 | (-1614829131)))) * 318) + (((~(iFreeMemory | (-1614829131))) | (~((-600082) | i33))) * 318)))) == 1) {
                    objArr2 = new Object[]{new int[]{i11}, new int[1], new int[]{i11 ^ 10}, null};
                    int i34 = ~((int) Runtime.getRuntime().freeMemory());
                    int i35 = i12 + (-1685907158) + (((~(749052974 | i34)) | (-931579684)) * (-983)) + (((~(i34 | (-931579684))) | 612664354) * 983) + 16;
                    int i36 = (i35 << 13) ^ i35;
                    int i37 = i36 ^ (i36 >>> 17);
                    ((int[]) objArr2[1])[0] = i37 ^ (i37 << 5);
                } else {
                    objArr2 = new Object[]{new int[]{i11}, new int[1], new int[]{i11}, null};
                    int iMyPid = Process.myPid();
                    int i38 = i12 + (-1346827388) + (((~(71508974 | iMyPid)) | 43834368) * (-140)) + ((~(115343342 | iMyPid)) * 70) + (((~(iMyPid | 111017734)) | 48159976) * 70);
                    int i39 = (i38 << 13) ^ i38;
                    int i41 = i39 ^ (i39 >>> 17);
                    ((int[]) objArr2[1])[0] = i41 ^ (i41 << 5);
                }
                if (i11 != ((int[]) objArr2[2])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    a("\uab1aꩴ饣ꤾ퇛㙾畚㒉ᓜᦉ䟶䒙쎎⠐즂幯㟒繘༡\ue2f9\uf4b2絠\uda25窔㟒繘롇ࢃ፦\uf2f2\uf62e昸\uf5cd婌༡\ue2f9\uf4b2絠畚㒉", 40 - Color.blue(0), objArr7);
                    file3 = new File(((String) objArr7[0]).intern());
                } catch (Exception unused2) {
                }
                if (file3.canRead()) {
                    fileReader = new FileReader(file3);
                    bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        a("鎏鉃쐬\udf9d", 4 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr8);
                        if (line.equals(((String) objArr8[0]).intern())) {
                            fileReader.close();
                            bufferedReader.close();
                            AuthenticationRequestParameters = (BuildConfig + 57) % 128;
                            str = null;
                        } else {
                            BuildConfig = (AuthenticationRequestParameters + 33) % 128;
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
                    a("搮ꥤ唢ⵞ솼쪹ᡢ\u0c51ῃ㡑䳊梛潖㓮䷴힕ጼ뎊༡\ue2f9\uf4b2絠龁鷔\uf62e昸鍖ꆌ옦࣪낃ꢨ", 31 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr9);
                    file2 = new File(((String) objArr9[0]).intern());
                } catch (Exception unused3) {
                }
                if (file2.canRead()) {
                    try {
                        String line2 = new BufferedReader(new FileReader(file2)).readLine();
                        Object[] objArr10 = new Object[1];
                        a("넡꤃", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr10);
                        zEquals = line2.equals(((String) objArr10[0]).intern());
                        AuthenticationRequestParameters = (BuildConfig + 59) % 128;
                    } finally {
                    }
                } else {
                    zEquals = false;
                }
                if (zEquals) {
                    try {
                        Object[] objArr11 = new Object[1];
                        a("\uab1aꩴ饣ꤾ퇛㙾畚㒉ᓜᦉ䟶䒙쎎⠐즂幯㟒繘༡\ue2f9\uf4b2絠\uda25窔㟒繘༡\ue2f9\uf4b2絠\uda25窔ᩨ嶸븎薺", (ViewConfiguration.getScrollFriction() > f11 ? 1 : (ViewConfiguration.getScrollFriction() == f11 ? 0 : -1)) + 35, objArr11);
                        file = new File(((String) objArr11[0]).intern());
                    } catch (Exception unused4) {
                        zEquals2 = false;
                    }
                    if (file.canRead()) {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line3 = bufferedReader.readLine();
                            Object[] objArr12 = new Object[1];
                            a("넡꤃", KeyEvent.keyCodeFromString("") + 1, objArr12);
                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                            fileReader.close();
                            bufferedReader.close();
                        } finally {
                        }
                    } else {
                        zEquals2 = false;
                    }
                    if (zEquals2 && str != null) {
                        BuildConfig = (AuthenticationRequestParameters + 57) % 128;
                        Object[] objArr13 = {new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 20}, str};
                        int i42 = (~((-586314379) | i27)) | 1065600;
                        int i43 = ~(i11 | 989036447);
                        int i44 = i12 + 1750650388 + ((i42 | i43) * (-713)) + (i43 * 1426) + ((~(403787669 | i27)) * 713) + 16;
                        int i45 = i44 ^ (i44 << 13);
                        int i46 = i45 ^ (i45 >>> 17);
                        return objArr13;
                    }
                }
                Object[] objArr14 = {new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11}, null};
                int i47 = i12 + ((((~(i11 | (-814653505))) | (-1034944352)) * 501) - 1120908140) + ((~(i27 | (-814653505))) * 501);
                int i48 = i47 ^ (i47 << 13);
                int i49 = i48 ^ (i48 >>> 17);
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
            $$a = new byte[]{62, -80, -102, 31, 3, -3, 3};
            $$b = R.styleable.AppCompatTheme_windowActionBarOverlay;
        }

        static void init$1() {
            $$c = new byte[]{88, -124, -103, 69};
            $$d = 181;
        }

        public /* synthetic */ getSDKReferenceNumber(byte b11) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$d(byte r6, short r7, short r8) {
        /*
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r8 = r8 * 3
            int r8 = r8 + 120
            int r7 = r7 * 3
            int r0 = 1 - r7
            byte[] r1 = atd.y.onCompletion.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L19
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2e
        L19:
            r3 = r2
        L1a:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L27:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2e:
            int r6 = r6 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.y.onCompletion.$$d(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        getMessageVersion = 1;
        AuthenticationRequestParameters = 0;
        getDeviceData = 1;
        getSDKTransactionID();
        ViewConfiguration.getTouchSlop();
        new getSDKReferenceNumber((byte) 0);
        int i11 = getMessageVersion + 69;
        getSDKAppID = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 15 / 0;
        }
    }

    public /* synthetic */ onCompletion(Application application) {
        this(application, new atd.t.AuthenticationRequestParameters(application));
    }

    private static void b(String str, int i11, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 77) % 128;
        } else {
            charArray = str;
        }
        atd.bb.completed completedVar = new atd.bb.completed();
        char[] sDKTransactionID = atd.bb.completed.getSDKTransactionID(getSDKReferenceNumber ^ 2436480605514729170L, charArray, i11);
        completedVar.getSDKTransactionID = 4;
        while (true) {
            int i12 = completedVar.getSDKTransactionID;
            if (i12 >= sDKTransactionID.length) {
                objArr[0] = new String(sDKTransactionID, 4, sDKTransactionID.length - 4);
                return;
            }
            $10 = ($11 + 79) % 128;
            int i13 = i12 - 4;
            completedVar.getSDKAppID = i13;
            try {
                Object[] objArr2 = {Long.valueOf(sDKTransactionID[i12] ^ sDKTransactionID[i12 % 4]), Long.valueOf(i13), Long.valueOf(getSDKReferenceNumber)};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(2011691457);
                if (sDKTransactionID2 == null) {
                    int iIndexOf = TextUtils.indexOf("", "", 0, 0) + 2774;
                    char jumpTapTimeout = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 13060);
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 25;
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    String str$$d = $$d(b11, b12, b12);
                    Class cls = Long.TYPE;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(iIndexOf, jumpTapTimeout, edgeSlop, -1416626223, false, str$$d, new Class[]{cls, cls, cls});
                }
                sDKTransactionID[i12] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {completedVar, completedVar};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-721583866);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 407, (char) TextUtils.indexOf("", "", 0, 0), TextUtils.indexOf("", "", 0) + 30, 144017174, false, "y", new Class[]{Object.class, Object.class});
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

    static void getSDKTransactionID() {
        getSDKReferenceNumber = 6026607276067598044L;
    }

    static void init$0() {
        $$a = new byte[]{49, -90, -82, 29};
        $$b = 87;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0043 A[PHI: r0
      0x0043: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v14 java.lang.String) binds: [B:8:0x0041, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = atd.y.onCompletion.getDeviceData
            int r0 = r0 + 3
            int r1 = r0 % 128
            atd.y.onCompletion.AuthenticationRequestParameters = r1
            int r0 = r0 % 2
            java.lang.String r1 = "ⒽⓎ膚层⧷బ뺛䛔蓠懟ﰧ⚖撫쇯鳿虵쑼ꄬ㲍昦ꐨŭ"
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L2a
            atd.t.getSDKReferenceNumber r0 = r5.getSDKTransactionID
            int r4 = android.graphics.Color.argb(r2, r2, r3, r2)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            b(r1, r4, r2)
            r1 = r2[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r0 = r0.AuthenticationRequestParameters(r1)
            if (r0 == 0) goto L70
            goto L43
        L2a:
            atd.t.getSDKReferenceNumber r0 = r5.getSDKTransactionID
            int r4 = android.graphics.Color.argb(r3, r3, r3, r3)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            b(r1, r4, r2)
            r1 = r2[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r0 = r0.AuthenticationRequestParameters(r1)
            if (r0 == 0) goto L70
        L43:
            int r1 = atd.y.onCompletion.getDeviceData
            int r1 = r1 + 79
            int r1 = r1 % 128
            atd.y.onCompletion.AuthenticationRequestParameters = r1
            java.lang.Integer r0 = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKAppID.getSDKReferenceNumber(r0)
            r1 = 0
            if (r0 == 0) goto L5f
            int r0 = r0.intValue()
            int r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.m33constructorimpl(r0)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$IntValue r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.m32boximpl(r0)
            goto L60
        L5f:
            r0 = r1
        L60:
            if (r0 == 0) goto L70
            int r2 = atd.y.onCompletion.getDeviceData
            int r2 = r2 + 19
            int r3 = r2 % 128
            atd.y.onCompletion.AuthenticationRequestParameters = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L6f
            return r0
        L6f:
            throw r1
        L70:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r0 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r1 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.y.onCompletion.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    private onCompletion(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        s.i(application, "");
        s.i(getsdkreferencenumber, "");
        this.getSDKTransactionID = getsdkreferencenumber;
    }
}
