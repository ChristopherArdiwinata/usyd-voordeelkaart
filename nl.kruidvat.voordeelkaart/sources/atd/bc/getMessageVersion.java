package atd.bc;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.onCompletion;
import com.adyen.threeds2.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class getMessageVersion {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getDeviceData;
    private static long getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private static char getSDKTransactionID;

    private static String $$g(short s11, int i11, short s12) {
        int i12 = s11 * 3;
        int i13 = 4 - (s12 * 4);
        int i14 = i11 + 68;
        byte[] bArr = $$c;
        byte[] bArr2 = new byte[1 - i12];
        int i15 = 0 - i12;
        int i16 = -1;
        if (bArr == null) {
            i14 += -i15;
            i13++;
        }
        while (true) {
            i16++;
            bArr2[i16] = (byte) i14;
            if (i16 == i15) {
                return new String(bArr2, 0);
            }
            i14 += -bArr[i13];
            i13++;
        }
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        getDeviceData = 0;
        getSDKEphemeralPublicKey = 1;
        getSDKAppID();
        getSDKReferenceNumber = 711855262;
    }

    private static void a(int i11, String str, String str2, String str3, char c11, Object[] objArr) throws Throwable {
        long j11;
        int i12;
        int i13;
        char c12;
        char[] charArray = str3 != null ? str3.toCharArray() : str3;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        onCompletion oncompletion = new onCompletion();
        int length = charArray3.length;
        char[] cArr = new char[length];
        int length2 = charArray.length;
        char[] cArr2 = new char[length2];
        int i14 = 0;
        System.arraycopy(charArray3, 0, cArr, 0, length);
        System.arraycopy(charArray, 0, cArr2, 0, length2);
        cArr[0] = (char) (cArr[0] ^ c11);
        int i15 = 2;
        cArr2[2] = (char) (cArr2[2] + ((char) i11));
        int length3 = charArray2.length;
        char[] cArr3 = new char[length3];
        oncompletion.getDeviceData = 0;
        while (oncompletion.getDeviceData < length3) {
            try {
                Object[] objArr2 = {oncompletion};
                Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(874886523);
                if (sDKTransactionID == null) {
                    j11 = 0;
                    byte b11 = (byte) i14;
                    sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2070 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0', i14) + 44658), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 32, -397560981, false, $$g(b11, (byte) (b11 | 49), b11), new Class[]{Object.class});
                } else {
                    j11 = 0;
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {oncompletion};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(1806403515);
                if (sDKTransactionID2 == null) {
                    byte b12 = (byte) i14;
                    i12 = i15;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getJumpTapTimeout() >> 16) + 3095, (char) (14367 - (KeyEvent.getMaxKeyCode() >> 16)), 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), -1211924053, false, $$g(b12, (byte) (b12 | 50), b12), new Class[]{Object.class});
                } else {
                    i12 = i15;
                }
                int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                int i16 = cArr[oncompletion.getDeviceData % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i12] = Integer.valueOf(cArr2[iIntValue]);
                objArr4[1] = Integer.valueOf(i16);
                objArr4[i14] = oncompletion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1695612280);
                Class cls = Integer.TYPE;
                if (sDKTransactionID3 == null) {
                    c12 = 1;
                    byte b13 = (byte) i14;
                    i13 = i14;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(1428 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((-1) - Process.getGidForName("")), (Process.getElapsedCpuTime() > j11 ? 1 : (Process.getElapsedCpuTime() == j11 ? 0 : -1)) + 29, -1183253656, false, $$g(b13, (byte) (b13 | 51), b13), new Class[]{Object.class, cls, cls});
                } else {
                    i13 = i14;
                    c12 = 1;
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                int i17 = cArr[iIntValue2] * 32718;
                int i18 = i12;
                Object[] objArr5 = new Object[i18];
                objArr5[c12] = Integer.valueOf(cArr2[iIntValue]);
                objArr5[i13] = Integer.valueOf(i17);
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(814479823);
                if (sDKTransactionID4 == null) {
                    int i19 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2773;
                    int i21 = i13;
                    char cCombineMeasuredStates = (char) (13060 - View.combineMeasuredStates(i21, i21));
                    int iIndexOf = 24 - TextUtils.indexOf((CharSequence) "", '0', i21, i21);
                    byte b14 = (byte) i21;
                    byte b15 = b14;
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(i19, cCombineMeasuredStates, iIndexOf, -320602145, false, $$g(b14, b15, b15), new Class[]{cls, cls});
                }
                cArr2[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                cArr[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                int i22 = oncompletion.getDeviceData;
                cArr3[i22] = (char) (((((long) (r6 ^ charArray2[i22])) ^ (getSDKAppID ^ 1905653906042338631L)) ^ ((long) ((int) (((long) AuthenticationRequestParameters) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) getSDKTransactionID) ^ 1905653906042338631L))));
                oncompletion.getDeviceData = i22 + 1;
                i15 = i18;
                i14 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(short r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r0 = r7 + 18
            int r5 = r5 * 2
            int r5 = r5 + 4
            byte[] r1 = atd.bc.getMessageVersion.$$d
            int r6 = r6 * 6
            int r6 = 103 - r6
            byte[] r0 = new byte[r0]
            int r7 = r7 + 17
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            r3 = r1[r5]
        L28:
            int r5 = r5 + 1
            int r6 = r6 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getMessageVersion.b(short, byte, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void c(boolean r26, int r27, java.lang.String r28, int r29, int r30, java.lang.Object[] r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getMessageVersion.c(boolean, int, java.lang.String, int, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void d(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 104
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r0 = atd.bc.getMessageVersion.$$a
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r6]
        L28:
            int r6 = r6 + 1
            int r8 = r8 + r3
            int r8 = r8 + (-2)
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getMessageVersion.d(byte, short, int, java.lang.Object[]):void");
    }

    public static Signature[] getDeviceData(Context context) throws Throwable {
        Signature[] signingCertificateHistory;
        ArrayList arrayList = new ArrayList();
        getSDKEphemeralPublicKey = (getDeviceData + 93) % 128;
        try {
            byte[] bArr = $$d;
            Object[] objArr = new Object[1];
            b(bArr[29], bArr[54], (byte) (-bArr[45]), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            b((byte) (bArr[23] - 1), bArr[29], bArr[54], objArr2);
            int iIntValue = ((Integer) cls.getMethod((String) objArr2[0], List.class).invoke(null, arrayList)).intValue();
            if (iIntValue != 0) {
                try {
                    Object[] objArr3 = {Long.valueOf(8652141214688083968L ^ ((long) iIntValue)), 2014483609L};
                    Object[] objArr4 = new Object[1];
                    b((byte) 23, bArr[54], bArr[29], objArr4);
                    Class<?> cls2 = Class.forName((String) objArr4[0]);
                    Object[] objArr5 = new Object[1];
                    b((byte) (bArr[23] - 1), bArr[29], bArr[54], objArr5);
                    String str = (String) objArr5[0];
                    Class cls3 = Long.TYPE;
                    cls2.getMethod(str, cls3, cls3).invoke(null, objArr3);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            }
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                getSDKEphemeralPublicKey = (getDeviceData + 39) % 128;
                return null;
            }
            Signature[] signatureArr = new Signature[0];
            try {
                int i11 = Build.VERSION.SDK_INT;
                Class cls4 = Integer.TYPE;
                if (i11 >= 28) {
                    String packageName = context.getPackageName();
                    getDeviceData = (getSDKEphemeralPublicKey + 69) % 128;
                    try {
                        Object[] objArr6 = {packageName, 134217728};
                        Object[] objArr7 = new Object[1];
                        a(View.MeasureSpec.getMode(0) + 722820174, "临ᕜ\ue12b\ua97d", "\uf4e5䝀椕渶\uf079嗯獸\u001bཱྀꂴ恎棧\uefe5㦕♚鐿\ue527ᝋ㕁\ue3a0乪䞿鞓⛎㯕檁\ue27e瞉䪛\ue3ca⧜윇凱", "瑾ᒺ䏉硶", (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), objArr7);
                        Class<?> cls5 = Class.forName((String) objArr7[0]);
                        Object[] objArr8 = new Object[1];
                        a(ViewConfiguration.getEdgeSlop() >> 16, "돞쪗깷⏦", "쪉ᆉ骈\uf809읔㓏\ued1a㿯쥉㓤Ւ앝悖蕴", "瑾ᒺ䏉硶", (char) (59054 - View.MeasureSpec.makeMeasureSpec(0, 0)), objArr8);
                        SigningInfo signingInfo = ((PackageInfo) cls5.getMethod((String) objArr8[0], String.class, cls4).invoke(packageManager, objArr6)).signingInfo;
                        if (signingInfo.hasMultipleSigners()) {
                            int i12 = getSDKEphemeralPublicKey + 87;
                            getDeviceData = i12 % 128;
                            if (i12 % 2 != 0) {
                                signingCertificateHistory = signingInfo.getApkContentsSigners();
                                int i13 = 28 / 0;
                            } else {
                                signingCertificateHistory = signingInfo.getApkContentsSigners();
                            }
                        } else {
                            signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        }
                        signatureArr = signingCertificateHistory;
                    } catch (Throwable th3) {
                        Throwable cause2 = th3.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th3;
                    }
                } else {
                    String packageName2 = context.getPackageName();
                    getDeviceData = (getSDKEphemeralPublicKey + 19) % 128;
                    try {
                        Object[] objArr9 = {packageName2, 64};
                        Object[] objArr10 = new Object[1];
                        a((ViewConfiguration.getTapTimeout() >> 16) + 722820174, "临ᕜ\ue12b\ua97d", "\uf4e5䝀椕渶\uf079嗯獸\u001bཱྀꂴ恎棧\uefe5㦕♚鐿\ue527ᝋ㕁\ue3a0乪䞿鞓⛎㯕檁\ue27e瞉䪛\ue3ca⧜윇凱", "瑾ᒺ䏉硶", (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), objArr10);
                        Class<?> cls6 = Class.forName((String) objArr10[0]);
                        Object[] objArr11 = new Object[1];
                        a(KeyEvent.getMaxKeyCode() >> 16, "돞쪗깷⏦", "쪉ᆉ骈\uf809읔㓏\ued1a㿯쥉㓤Ւ앝悖蕴", "瑾ᒺ䏉硶", (char) (59054 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), objArr11);
                        signatureArr = ((PackageInfo) cls6.getMethod((String) objArr11[0], String.class, cls4).invoke(packageManager, objArr9)).signatures;
                    } catch (Throwable th4) {
                        Throwable cause3 = th4.getCause();
                        if (cause3 != null) {
                            throw cause3;
                        }
                        throw th4;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            getDeviceData = (getSDKEphemeralPublicKey + R.styleable.AppCompatTheme_windowActionBar) % 128;
            return signatureArr;
        } catch (Throwable th5) {
            Throwable cause4 = th5.getCause();
            if (cause4 != null) {
                throw cause4;
            }
            throw th5;
        }
    }

    public static boolean getSDKAppID(Context context, Collection<String> collection) throws Throwable {
        int i11;
        getSDKEphemeralPublicKey = (getDeviceData + 31) % 128;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                Object[] objArr = {context.getPackageName()};
                Object[] objArr2 = new Object[1];
                a(722820174 - Color.blue(0), "临ᕜ\ue12b\ua97d", "\uf4e5䝀椕渶\uf079嗯獸\u001bཱྀꂴ恎棧\uefe5㦕♚鐿\ue527ᝋ㕁\ue3a0乪䞿鞓⛎㯕檁\ue27e瞉䪛\ue3ca⧜윇凱", "瑾ᒺ䏉硶", (char) Color.red(0), objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                a((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1602659884, "ⷒ蚦ꡟ\ue438", "秊Ღ籫拝\ue77f鰮눌瘃\udc6c譙罡멓埵栚揳\ue2ceࠕՅ᚜篛⯯쒬킿", "瑾ᒺ䏉硶", (char) Drawable.resolveOpacity(0, 0), objArr3);
                String str = (String) cls.getMethod((String) objArr3[0], String.class).invoke(packageManager, objArr);
                if (str != null) {
                    int i12 = getSDKEphemeralPublicKey + 19;
                    getDeviceData = i12 % 128;
                    if (i12 % 2 != 0) {
                        str.isEmpty();
                        throw null;
                    }
                    if (!str.isEmpty()) {
                        Iterator<String> it = collection.iterator();
                        while (it.hasNext()) {
                            if (it.next().equals(str)) {
                                getDeviceData = (getSDKEphemeralPublicKey + 11) % 128;
                                return true;
                            }
                        }
                        i11 = getDeviceData + 9;
                    }
                }
                return false;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        i11 = getDeviceData + 95;
        getSDKEphemeralPublicKey = i11 % 128;
        return false;
    }

    public static Object[] getSDKTransactionID(int i11, int i12) throws Throwable {
        Object[] objArr;
        long j11;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        File file;
        FileReader fileReader;
        BufferedReader bufferedReader;
        File file2;
        File file3;
        getDeviceData = (getSDKEphemeralPublicKey + 97) % 128;
        try {
            Object[] objArr3 = new Object[1];
            c(false, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 191, "\uffff�\u000e\uffff\ufffe\u0003\r\uffde\uffff￼\u000f\u0001\u0001\uffff\f\uffdd\t\b\b", 5 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            c(true, (ViewConfiguration.getLongPressTimeout() >> 16) + 192, "\ufffe\u0000\u0000\u000e\ufffb\ufffe\uffdd\u000b\b\uffdf\u0000\u0007\u0002\r\u0002\ufffa\u0010\u000b", KeyEvent.keyCodeFromString("") + 17, 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i13 = 0;
            while (true) {
                if (i13 >= 2) {
                    objArr = new Object[]{new int[]{i11}, new int[1], new int[]{i11}, null};
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i14 = ~iFreeMemory;
                    int i15 = i12 + (-272677316) + (((~(803925048 | i14)) | (-986451758) | (~((-803925049) | iFreeMemory))) * (-564)) + ((~(iFreeMemory | (-717753385))) * 1128) + (((~((-986451758) | i14)) | 86171664) * 564);
                    int i16 = (i15 << 13) ^ i15;
                    int i17 = i16 ^ (i16 >>> 17);
                    ((int[]) objArr[1])[0] = i17 ^ (i17 << 5);
                    break;
                }
                getSDKEphemeralPublicKey = (getDeviceData + 31) % 128;
                String str2 = strArr[i13];
                Object[] objArr5 = new Object[1];
                c(true, TextUtils.indexOf((CharSequence) "", '0', 0) + 186, "\u0002\u0005￤ￎ\u0013\u000fￎ\u0004\t\u000f\u0012\u0004\u000e\u0001\u0007\u0015", 14 - (ViewConfiguration.getPressedStateDuration() >> 16), 16 - (ViewConfiguration.getTapTimeout() >> 16), objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                    getSDKEphemeralPublicKey = (getDeviceData + 37) % 128;
                    objArr = new Object[]{new int[]{i11}, new int[1], new int[]{i11 ^ 1}, null};
                    int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                    int i18 = i12 + (-56117444) + (((~((~iElapsedRealtime) | (-218238999))) | 35712289) * (-591)) + ((iElapsedRealtime | (-218238999)) * 591) + 16;
                    int i19 = (i18 << 13) ^ i18;
                    int i21 = i19 ^ (i19 >>> 17);
                    ((int[]) objArr[1])[0] = i21 ^ (i21 << 5);
                    break;
                }
                i13++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 2}, null};
            int i22 = i12 + ((((~((-97754042) | r0)) | 83985209) * (-241)) - 1241651781) + (((~((~i11) | (-13768833))) | 787458) * 241) + 16;
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
        }
        if (i11 != ((int[]) objArr[2])[0]) {
            int i25 = getDeviceData + 5;
            getSDKEphemeralPublicKey = i25 % 128;
            if (i25 % 2 != 0) {
                return objArr;
            }
            throw null;
        }
        try {
            Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-1868852638);
            if (sDKTransactionID == null) {
                int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 1029;
                char scrollBarFadeDuration = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19568);
                int i26 = 35 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                byte b11 = (byte) 0;
                byte b12 = b11;
                j11 = 0;
                Object[] objArr6 = new Object[1];
                d(b11, b12, b12, objArr6);
                sDKTransactionID = atd.e.ChallengeResult.getDeviceData(pressedStateDuration, scrollBarFadeDuration, i26, 1291031666, false, (String) objArr6[0], new Class[0]);
            } else {
                j11 = 0;
            }
            long jLongValue = ((Long) ((Method) sDKTransactionID).invoke(null, null)).longValue();
            long j12 = -275758460;
            long j13 = -167;
            long j14 = (j13 * j12) + (j13 * jLongValue);
            long j15 = 168;
            long j16 = -1;
            long j17 = j12 ^ j16;
            long j18 = jLongValue ^ j16;
            long j19 = j17 | j18;
            long jNextInt = new Random().nextInt();
            long j21 = jNextInt ^ j16;
            long j22 = ((long) (-546958552)) + j14 + (((j19 ^ j16) | ((j18 | j21) ^ j16)) * j15) + (((j19 | jNextInt) ^ j16) * j15) + (j15 * (((j17 | j21) ^ j16) | ((j17 | jLongValue) ^ j16) | ((jNextInt | (j18 | j12)) ^ j16)));
            int i27 = (int) (j22 >> 32);
            int i28 = ~((-1723423859) | i11);
            int i29 = ~i11;
            if (((i27 & (((1059984330 + ((1134317026 | i28) * (-220))) + ((i28 | 1117277282) * 220)) - 168981536)) | (((int) j22) & ((-1706982568) + (((~((-517101857) | i29)) | 1954328266) * (-983)) + (((~(1954328266 | i29)) | (-2130640875)) * 983)))) == 1) {
                objArr2 = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 10}, null};
                int i31 = i12 + 318245052 + (((~((-380549271) | i29)) | 563075979) * (-328)) + ((i11 | 563075979) * 164) + (((~(380549270 | i11)) | 553730825 | (~(i29 | (-371204117)))) * 164) + 16;
                int i32 = (i31 << 13) ^ i31;
                int i33 = i32 ^ (i32 >>> 17);
            } else {
                objArr2 = new Object[]{new int[]{i11}, new int[1], new int[]{i11}, null};
                int i34 = ~Process.myUid();
                int i35 = i12 + 658850323 + (((~(803489425 | i34)) | (-986016135)) * (-983)) + (((~(i34 | (-986016135))) | 717504640) * 983);
                int i36 = (i35 << 13) ^ i35;
                int i37 = i36 ^ (i36 >>> 17);
                ((int[]) objArr2[1])[0] = i37 ^ (i37 << 5);
            }
            if (i11 != ((int[]) objArr2[2])[0]) {
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                c(false, 189 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "\u0004ￌ\u0000\u0012\u000f\u000f\u0002\u000b\u0011￼\u0011\u000f\ufffe\u0000\u0002\u000fￌ\u0010\u0016\u0010ￌ\b\u0002\u000f\u000b\u0002\tￌ\u0001\u0002\uffff\u0012\u0004ￌ\u0011\u000f\ufffe\u0000\u0006\u000b", (ExpandableListView.getPackedPositionForChild(0, 0) > j11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j11 ? 0 : -1)) + 17, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 40, objArr7);
                file3 = new File(((String) objArr7[0]).intern());
            } catch (Exception unused2) {
            }
            if (file3.canRead()) {
                fileReader = new FileReader(file3);
                bufferedReader = new BufferedReader(fileReader);
                try {
                    String line = bufferedReader.readLine();
                    Object[] objArr8 = new Object[1];
                    c(false, 201 - (ViewConfiguration.getGlobalActionKeyTimeout() > j11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j11 ? 0 : -1)), "\u0001\uffff\u0000", 1 - (Process.myPid() >> 22), 4 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr8);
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
                c(true, (Process.getElapsedCpuTime() > j11 ? 1 : (Process.getElapsedCpuTime() == j11 ? 0 : -1)) + 186, "\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\u0001\r\u0010\u000eￍ\u0002\u0003\n\u0000\uffff\f\u0003�\u0003\u0001\uffff\u0010\u0012\u0004ￍ\n\u0003", Color.green(0) + 14, (ViewConfiguration.getTouchSlop() >> 8) + 31, objArr9);
                file2 = new File(((String) objArr9[0]).intern());
            } catch (Exception unused3) {
                zEquals = false;
            }
            if (file2.canRead()) {
                fileReader = new FileReader(file2);
                bufferedReader = new BufferedReader(fileReader);
                try {
                    String line2 = bufferedReader.readLine();
                    Object[] objArr10 = new Object[1];
                    c(false, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 138, "\u0000", 1 - View.MeasureSpec.makeMeasureSpec(0, 0), 1 - Color.argb(0, 0, 0, 0), objArr10);
                    zEquals = line2.equals(((String) objArr10[0]).intern());
                    fileReader.close();
                    bufferedReader.close();
                } finally {
                }
            } else {
                getDeviceData = (getSDKEphemeralPublicKey + 103) % 128;
                zEquals = false;
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    c(true, Color.blue(0) + 187, "\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\u0013\u0000\u0003\u0002ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\f\r�\u0005\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005", 24 - View.resolveSizeAndState(0, 0, 0), 36 - (KeyEvent.getMaxKeyCode() >> 16), objArr11);
                    file = new File(((String) objArr11[0]).intern());
                } catch (Exception unused4) {
                }
                if (file.canRead()) {
                    fileReader = new FileReader(file);
                    bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line3 = bufferedReader.readLine();
                        Object[] objArr12 = new Object[1];
                        c(false, 138 - Color.red(0), "\u0000", (Process.getElapsedCpuTime() > j11 ? 1 : (Process.getElapsedCpuTime() == j11 ? 0 : -1)), 1 - (ViewConfiguration.getScrollBarSize() >> 8), objArr12);
                        zEquals2 = line3.equals(((String) objArr12[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    } finally {
                    }
                } else {
                    zEquals2 = false;
                }
                if (zEquals2 && str != null) {
                    Object[] objArr13 = {new int[]{i11}, new int[1], new int[]{i11 ^ 20}, str};
                    int i38 = (int) Runtime.getRuntime().totalMemory();
                    int i39 = ~((-218178678) | i38);
                    int i41 = ~i38;
                    int i42 = i12 + (-238320108) + ((i39 | (~(268281343 | i41))) * 920) + (((~((-232629376) | i41)) | 218178677) * 920) + (((~(i38 | 268281343)) | (~((-218178678) | i41)) | (~((-14450699) | i38))) * 920) + 16;
                    int i43 = i42 ^ (i42 << 13);
                    int i44 = i43 ^ (i43 >>> 17);
                    ((int[]) objArr13[1])[0] = i44 ^ (i44 << 5);
                    return objArr13;
                }
            }
            Object[] objArr14 = {new int[]{i11}, new int[1], new int[]{i11}, null};
            int iMyUid = Process.myUid();
            int i45 = 689218284 + (((~((-821394109) | iMyUid)) | 638867399) * (-318));
            int i46 = ~(638867399 | iMyUid);
            int i47 = ~iMyUid;
            int i48 = i12 + i45 + ((i46 | (~((-100664644) | i47))) * 318) + (((~(iMyUid | (-100664644))) | (~(922058751 | i47))) * 318);
            int i49 = i48 ^ (i48 << 13);
            int i51 = i49 ^ (i49 >>> 17);
            ((int[]) objArr14[1])[0] = i51 ^ (i51 << 5);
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
        $$a = new byte[]{76, -80, -40, -9, 3, -3, 3};
        $$b = 251;
    }

    static void init$1() {
        $$d = new byte[]{66, -81, 60, 85, 19, -16, -54, 73, -73, 20, 51, -12, 3, -8, -33, 44, -1, -8, 3, -2, -67, 67, -2, 15, -33, -15, 7, -10, 47, 0, -39, -5, -2, 15, -33, -15, 7, 9, 30, -17, 13, 5, -18, 2, 17, -11, 6, -1, -37, -5, 19, -16, -54, 51, 1, -52, 57, -2, 15, -33, -15, 7, -10, 47, 0, -39, -5};
        $$e = R.styleable.AppCompatTheme_viewInflaterClass;
    }

    static void init$2() {
        $$c = new byte[]{27, 20, 100, 39};
        $$f = 95;
    }

    static void getSDKAppID() {
        getSDKAppID = 7062908553472198969L;
        AuthenticationRequestParameters = -2038612665;
        getSDKTransactionID = (char) 15687;
    }
}
