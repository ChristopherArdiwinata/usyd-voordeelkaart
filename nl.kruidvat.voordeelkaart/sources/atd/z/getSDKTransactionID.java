package atd.z;

import android.app.Application;
import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/wifi/FiveGhzBandWifiFeatureSupport;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/wifi/WifiFeatureSupport;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "isSupported", "", "()Ljava/lang/Boolean;", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKTransactionID implements getTransactionID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long AuthenticationRequestParameters;
    private static int ChallengeResultCancelled;
    private static char getDeviceData;
    private static char getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char[] getSDKReferenceNumber;
    private final Application getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$e(int r5, int r6, short r7) {
        /*
            int r5 = r5 + 4
            int r6 = r6 * 3
            int r0 = 1 - r6
            int r7 = r7 + 65
            byte[] r1 = atd.z.getSDKTransactionID.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L20:
            int r5 = r5 + 1
            int r3 = r3 + 1
            r4 = r1[r5]
        L26:
            int r4 = -r4
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.z.getSDKTransactionID.$$e(int, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        ChallengeResultCancelled = 0;
        getSDKEphemeralPublicKey = 1;
        AuthenticationRequestParameters = 7947593148309753643L;
        getSDKAppID = -2038612665;
        getDeviceData = (char) 15687;
        getSDKReferenceNumber = new char[]{30884, 30873, 30901, 30848, 30885, 30850, 30902, 30893, 30895, 30881, 30898, 30889, 30953, 30890, 30883, 30888, 30886, 30967, 30911, 30887, 30897, 30882, 30900, 30899, 30880};
        getMessageVersion = (char) 19801;
    }

    public getSDKTransactionID(Application application) {
        s.i(application, "");
        this.getSDKTransactionID = application;
    }

    private static void a(String str, String str2, String str3, int i11, char c11, Object[] objArr) throws Throwable {
        char[] charArray;
        int i12;
        int i13;
        int i14;
        long j11;
        char[] cArr;
        char c12;
        $11 = ($10 + R.styleable.AppCompatTheme_toolbarStyle) % 128;
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            $10 = ($11 + 27) % 128;
            charArray = str2.toCharArray();
        } else {
            charArray = str2;
        }
        char[] cArr2 = charArray;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        atd.bb.onCompletion oncompletion = new atd.bb.onCompletion();
        int length = cArr2.length;
        char[] cArr3 = new char[length];
        int length2 = charArray3.length;
        char[] cArr4 = new char[length2];
        int i15 = 0;
        System.arraycopy(cArr2, 0, cArr3, 0, length);
        System.arraycopy(charArray3, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c11);
        int i16 = 2;
        cArr4[2] = (char) (cArr4[2] + ((char) i11));
        int length3 = charArray2.length;
        char[] cArr5 = new char[length3];
        oncompletion.getDeviceData = 0;
        while (oncompletion.getDeviceData < length3) {
            $11 = ($10 + 69) % 128;
            try {
                Object[] objArr2 = {oncompletion};
                Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(874886523);
                if (sDKTransactionID == null) {
                    int capsMode = TextUtils.getCapsMode("", i15, i15) + 2069;
                    char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 44657);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', i15) + 33;
                    byte b11 = (byte) (-1);
                    i13 = i15;
                    byte b12 = (byte) (b11 + 1);
                    i12 = i16;
                    sDKTransactionID = atd.e.ChallengeResult.getDeviceData(capsMode, touchSlop, iIndexOf, -397560981, false, $$e(b11, b12, (byte) (b12 | 52)), new Class[]{Object.class});
                } else {
                    i12 = i16;
                    i13 = i15;
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {oncompletion};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(1806403515);
                if (sDKTransactionID2 == null) {
                    j11 = 0;
                    byte b13 = (byte) (-1);
                    byte b14 = (byte) (b13 + 1);
                    i14 = -1;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(3096 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 14367), 18 - View.MeasureSpec.getSize(i13), -1211924053, false, $$e(b13, b14, (byte) (b14 | 53)), new Class[]{Object.class});
                } else {
                    i14 = -1;
                    j11 = 0;
                }
                int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                int i17 = cArr3[oncompletion.getDeviceData % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i12] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i17);
                objArr4[i13] = oncompletion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1695612280);
                Class cls = Integer.TYPE;
                if (sDKTransactionID3 == null) {
                    c12 = 1;
                    byte b15 = (byte) i14;
                    byte b16 = (byte) (b15 + 1);
                    cArr = charArray2;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(Color.blue(i13) + 1428, (char) ((-1) - Process.getGidForName("")), (ViewConfiguration.getTouchSlop() >> 8) + 30, -1183253656, false, $$e(b15, b16, (byte) (b16 | 54)), new Class[]{Object.class, cls, cls});
                } else {
                    cArr = charArray2;
                    c12 = 1;
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                int i18 = cArr3[iIntValue2] * 32718;
                char c13 = cArr4[iIntValue];
                int i19 = i12;
                Object[] objArr5 = new Object[i19];
                objArr5[c12] = Integer.valueOf(c13);
                objArr5[i13] = Integer.valueOf(i18);
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(814479823);
                if (sDKTransactionID4 == null) {
                    int i21 = i13;
                    byte b17 = (byte) (-1);
                    byte b18 = (byte) (b17 + 1);
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2774 - TextUtils.getOffsetBefore("", i21), (char) (13060 - TextUtils.getCapsMode("", i21, i21)), 26 - (SystemClock.elapsedRealtime() > j11 ? 1 : (SystemClock.elapsedRealtime() == j11 ? 0 : -1)), -320602145, false, $$e(b17, b18, (byte) (b18 + 3)), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                cArr3[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                int i22 = oncompletion.getDeviceData;
                cArr5[i22] = (char) (((((long) (r0 ^ cArr[i22])) ^ (AuthenticationRequestParameters ^ 1905653906042338631L)) ^ ((long) ((int) (((long) getSDKAppID) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) getDeviceData) ^ 1905653906042338631L))));
                oncompletion.getDeviceData = i22 + 1;
                i16 = i19;
                charArray2 = cArr;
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

    private static void b(int i11, byte b11, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i12;
        char c11;
        int i13;
        char c12;
        char c13;
        char c14;
        char c15;
        int i14;
        long j11;
        int i15 = $10 + 99;
        $11 = i15 % 128;
        char c16 = 2;
        if (i15 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 77) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        atd.bb.ChallengeResultKt challengeResultKt = new atd.bb.ChallengeResultKt();
        char[] cArr2 = getSDKReferenceNumber;
        Class cls = Integer.TYPE;
        int i16 = -317146529;
        long j12 = 0;
        int i17 = -1;
        int i18 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i19 = 0;
            while (i19 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i19])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i16);
                    if (sDKTransactionID == null) {
                        c15 = c16;
                        i14 = i16;
                        j11 = j12;
                        byte b12 = (byte) i17;
                        byte b13 = (byte) (b12 + 1);
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData((SystemClock.uptimeMillis() > j12 ? 1 : (SystemClock.uptimeMillis() == j12 ? 0 : -1)) + 2157, (char) ((SystemClock.uptimeMillis() > j12 ? 1 : (SystemClock.uptimeMillis() == j12 ? 0 : -1)) - 1), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 36, 829471823, false, $$e(b12, b13, b13), new Class[]{cls});
                    } else {
                        c15 = c16;
                        i14 = i16;
                        j11 = j12;
                    }
                    cArr3[i19] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i19++;
                    i16 = i14;
                    c16 = c15;
                    j12 = j11;
                    i17 = -1;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        char c17 = c16;
        int i21 = i16;
        long j13 = j12;
        Object[] objArr3 = {Integer.valueOf(getMessageVersion)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i21);
        if (sDKTransactionID2 == null) {
            byte b14 = (byte) (-1);
            byte b15 = (byte) (b14 + 1);
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(ExpandableListView.getPackedPositionChild(j13) + 2159, (char) TextUtils.getOffsetBefore("", 0), 36 - KeyEvent.getDeadChar(0, 0), 829471823, false, $$e(b14, b15, b15), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i11];
        if (i11 % 2 != 0) {
            i12 = i11 - 1;
            cArr4[i12] = (char) (cArr[i12] - b11);
        } else {
            i12 = i11;
        }
        char c18 = 1;
        if (i12 > 1) {
            challengeResultKt.getSDKReferenceNumber = 0;
            while (true) {
                int i22 = challengeResultKt.getSDKReferenceNumber;
                if (i22 >= i12) {
                    break;
                }
                char c19 = cArr[i22];
                challengeResultKt.getDeviceData = c19;
                char c21 = cArr[i22 + 1];
                challengeResultKt.getSDKAppID = c21;
                if (c19 == c21) {
                    cArr4[i22] = (char) (c19 - b11);
                    cArr4[i22 + 1] = (char) (c21 - b11);
                    c11 = c18;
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
                    objArr4[c17] = Integer.valueOf(cCharValue);
                    objArr4[c18] = challengeResultKt;
                    objArr4[i18] = challengeResultKt;
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                    if (sDKTransactionID3 == null) {
                        c11 = c18;
                        int iKeyCodeFromString = 1258 - KeyEvent.keyCodeFromString("");
                        c12 = '\n';
                        char cIndexOf = (char) (34414 - TextUtils.indexOf("", "", i18, i18));
                        int packedPositionGroup = 41 - ExpandableListView.getPackedPositionGroup(j13);
                        c13 = '\t';
                        c14 = 7;
                        byte b16 = (byte) (-1);
                        byte b17 = (byte) (b16 + 1);
                        i13 = i18;
                        String str$$e = $$e(b16, b17, (byte) (b17 + 2));
                        Class cls2 = Integer.TYPE;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(iKeyCodeFromString, cIndexOf, packedPositionGroup, -307955329, false, str$$e, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    } else {
                        c11 = c18;
                        i13 = i18;
                        c12 = '\n';
                        c13 = '\t';
                        c14 = 7;
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    int i23 = challengeResultKt.ChallengeResultCancelled;
                    if (iIntValue == i23) {
                        $10 = ($11 + 77) % 128;
                        Object[] objArr5 = new Object[11];
                        objArr5[c12] = challengeResultKt;
                        objArr5[c13] = Integer.valueOf(cCharValue);
                        objArr5[8] = challengeResultKt;
                        objArr5[c14] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = challengeResultKt;
                        objArr5[4] = challengeResultKt;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c17] = Integer.valueOf(cCharValue);
                        objArr5[c11] = challengeResultKt;
                        objArr5[i13] = challengeResultKt;
                        Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                        if (sDKTransactionID4 == null) {
                            int i24 = i13;
                            int iRgb = (-16774993) - Color.rgb(i24, i24, i24);
                            char c22 = (char) (53071 - (ViewConfiguration.getZoomControlsTimeout() > j13 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j13 ? 0 : -1)));
                            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 21;
                            byte b18 = (byte) (-1);
                            byte b19 = (byte) (b18 + 1);
                            String str$$e2 = $$e(b18, b19, (byte) (b19 | 57));
                            Class cls3 = Integer.TYPE;
                            sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(iRgb, c22, doubleTapTimeout, 246098488, false, str$$e2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                        int i25 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                        int i26 = challengeResultKt.getSDKReferenceNumber;
                        cArr4[i26] = cArr2[iIntValue2];
                        cArr4[i26 + 1] = cArr2[i25];
                    } else {
                        int i27 = challengeResultKt.AuthenticationRequestParameters;
                        int i28 = challengeResultKt.getSDKTransactionID;
                        if (i27 == i28) {
                            int i29 = ((challengeResultKt.getMessageVersion + cCharValue) - 1) % cCharValue;
                            challengeResultKt.getMessageVersion = i29;
                            int i31 = ((i23 + cCharValue) - 1) % cCharValue;
                            challengeResultKt.ChallengeResultCancelled = i31;
                            int i32 = (i28 * cCharValue) + i31;
                            int i33 = challengeResultKt.getSDKReferenceNumber;
                            cArr4[i33] = cArr2[(i27 * cCharValue) + i29];
                            cArr4[i33 + 1] = cArr2[i32];
                        } else {
                            int i34 = (i27 * cCharValue) + i23;
                            int i35 = (i28 * cCharValue) + challengeResultKt.getMessageVersion;
                            int i36 = challengeResultKt.getSDKReferenceNumber;
                            cArr4[i36] = cArr2[i34];
                            cArr4[i36 + 1] = cArr2[i35];
                        }
                    }
                }
                challengeResultKt.getSDKReferenceNumber += 2;
                c18 = c11;
                i18 = 0;
            }
        }
        for (int i37 = 0; i37 < i11; i37++) {
            cArr4[i37] = (char) (cArr4[i37] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void c(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 4
            int r0 = r6 + 4
            int r8 = r8 * 2
            int r8 = r8 + 4
            byte[] r1 = atd.z.getSDKTransactionID.$$a
            int r7 = r7 * 3
            int r7 = 104 - r7
            byte[] r0 = new byte[r0]
            int r6 = r6 + 3
            r2 = 0
            if (r1 != 0) goto L19
            r3 = r1
            r4 = r2
            r1 = r8
            goto L30
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L30:
            int r7 = r7 + r8
            int r7 = r7 + (-2)
            int r8 = r1 + 1
            r1 = r3
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.z.getSDKTransactionID.c(short, int, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{11, -110, -81, 44, 3, -3, 3};
        $$b = 192;
    }

    static void init$1() {
        $$c = new byte[]{72, -76, 14, -8};
        $$d = 156;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0067 A[PHI: r0
      0x0067: PHI (r0v5 java.lang.Object) = (r0v4 java.lang.Object), (r0v12 java.lang.Object) binds: [B:8:0x0065, B:5:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // atd.z.getTransactionID
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean getDeviceData() throws java.lang.Throwable {
        /*
            r12 = this;
            int r0 = atd.z.getSDKTransactionID.ChallengeResultCancelled
            int r0 = r0 + 43
            int r1 = r0 % 128
            atd.z.getSDKTransactionID.getSDKEphemeralPublicKey = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            r3 = 39991(0x9c37, float:5.604E-41)
            java.lang.String r4 = ""
            r5 = 0
            if (r0 != 0) goto L3e
            android.app.Application r0 = r12.getSDKTransactionID
            int r9 = android.text.TextUtils.getTrimmedLength(r4)
            int r4 = android.os.Process.myTid()
            int r4 = r4 >> 5
            int r3 = r3 >> r4
            char r10 = (char) r3
            java.lang.Object[] r11 = new java.lang.Object[r2]
            java.lang.String r6 = "\uf26c븩믽琹"
            java.lang.String r7 = "툂핀㟡䦜"
            java.lang.String r8 = "\ueeb4᪳⫴겟"
            a(r6, r7, r8, r9, r10, r11)
            r2 = r11[r5]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.Object r0 = r0.getSystemService(r2)
            boolean r2 = r0 instanceof android.net.wifi.WifiManager
            if (r2 == 0) goto L6a
            goto L67
        L3e:
            android.app.Application r0 = r12.getSDKTransactionID
            int r9 = android.text.TextUtils.getTrimmedLength(r4)
            int r4 = android.os.Process.myTid()
            int r4 = r4 >> 22
            int r3 = r3 - r4
            char r10 = (char) r3
            java.lang.Object[] r11 = new java.lang.Object[r2]
            java.lang.String r6 = "\uf26c븩믽琹"
            java.lang.String r7 = "툂핀㟡䦜"
            java.lang.String r8 = "\ueeb4᪳⫴겟"
            a(r6, r7, r8, r9, r10, r11)
            r2 = r11[r5]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.Object r0 = r0.getSystemService(r2)
            boolean r2 = r0 instanceof android.net.wifi.WifiManager
            if (r2 == 0) goto L6a
        L67:
            android.net.wifi.WifiManager r0 = (android.net.wifi.WifiManager) r0
            goto L6b
        L6a:
            r0 = r1
        L6b:
            if (r0 == 0) goto L85
            boolean r0 = r0.is5GHzBandSupported()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            int r1 = atd.z.getSDKTransactionID.getSDKEphemeralPublicKey
            int r1 = r1 + 41
            int r2 = r1 % 128
            atd.z.getSDKTransactionID.ChallengeResultCancelled = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L84
            r1 = 55
            int r1 = r1 / r5
        L84:
            return r0
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.z.getSDKTransactionID.getDeviceData():java.lang.Boolean");
    }

    public static Object[] getDeviceData(int i11, int i12) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String line;
        boolean zEquals;
        boolean zEquals2;
        File file;
        FileReader fileReader;
        BufferedReader bufferedReader;
        File file2;
        File file3;
        try {
            Object[] objArr3 = new Object[1];
            a("\uf26c븩믽琹", "⍵䂨釠\uda94", "❣Ẉ퓊⻭ﭽ៖䷖䶡貝饉鄘ᐑ\uec4b緹䫧⑫\ue9a0뻿Ⅹ", TextUtils.lastIndexOf("", '0') - 532633564, (char) (38033 - KeyEvent.getDeadChar(0, 0)), objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            b(KeyEvent.normalizeMetaState(0) + 18, (byte) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 12), "\u0018\u000f\u0005\r\u0005\u0012\b\u0004\f\u0015\t\n\u0003\u0014㘉㘉\f\u0018", objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i13 = 0;
            while (true) {
                if (i13 >= 2) {
                    objArr = new Object[]{new int[]{i11}, new int[1], new int[]{i11}, null};
                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                    int i14 = ~iUptimeMillis;
                    int i15 = ~(186421020 | i14);
                    int i16 = i12 + 2116963796 + (((-188739392) | i15) * (-712)) + (((~(iUptimeMillis | (-2318372))) | (~(i14 | 188739391))) * (-712)) + ((3894311 | i15) * 712);
                    int i17 = (i16 << 13) ^ i16;
                    int i18 = i17 ^ (i17 >>> 17);
                    ((int[]) objArr[1])[0] = i18 ^ (i18 << 5);
                    break;
                }
                getSDKEphemeralPublicKey = (ChallengeResultCancelled + 45) % 128;
                String str = strArr[i13];
                Object[] objArr5 = new Object[1];
                a("\uf26c븩믽琹", "＞䖾듹븵", "秺Ⴉᓭ恭\uf41e퉩淘㛫\uf636\uee29笙චιè圎㾊", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) "", '0') + 13749), objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str, null).invoke(cls, null)).booleanValue()) {
                    getSDKEphemeralPublicKey = (ChallengeResultCancelled + 13) % 128;
                    objArr = new Object[]{new int[]{i11}, new int[1], new int[]{i11 ^ 1}, null};
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i19 = (~((-734373587) | iFreeMemory)) | 184624130;
                    int i21 = i12 + (-156407244) + (i19 * 992) + ((i19 | (~((~iFreeMemory) | (-2097422)))) * (-496)) + ((iFreeMemory | (-551846878)) * 496) + 16;
                    int i22 = (i21 << 13) ^ i21;
                    int i23 = i22 ^ (i22 >>> 17);
                    ((int[]) objArr[1])[0] = i23 ^ (i23 << 5);
                    break;
                }
                i13++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 2}, null};
            int i24 = i12 + (-1476093102) + ((~((-138469905) | i11)) * (-301)) + (((~(146930234 | i11)) | (~((~i11) | 329456943))) * (-301)) + ((146930234 | (~((-329456944) | i11))) * 301) + 16;
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
        }
        if (i11 != ((int[]) objArr[2])[0]) {
            ChallengeResultCancelled = (getSDKEphemeralPublicKey + 93) % 128;
            return objArr;
        }
        try {
            Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-1868852638);
            if (sDKTransactionID == null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1029;
                char gidForName = (char) (Process.getGidForName("") + 19569);
                int iResolveSize = View.resolveSize(0, 0) + 36;
                byte b11 = (byte) 0;
                byte b12 = b11;
                Object[] objArr6 = new Object[1];
                c(b11, b12, b12, objArr6);
                sDKTransactionID = atd.e.ChallengeResult.getDeviceData(iMakeMeasureSpec, gidForName, iResolveSize, 1291031666, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) sDKTransactionID).invoke(null, null)).longValue();
            long j11 = -644846694;
            long j12 = 628;
            long j13 = (j12 * j11) + (j12 * jLongValue);
            long j14 = -627;
            long j15 = i11;
            long j16 = -1;
            long j17 = ((long) (-177870318)) + j13 + ((jLongValue | j15 | (j11 ^ j16)) * j14) + (j14 * (j11 | (((jLongValue ^ j16) | j15) ^ j16))) + (((long) 627) * ((((j15 ^ j16) | jLongValue) ^ j16) | ((j15 | j11) ^ j16)));
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i27 = ~iMaxMemory;
            int i28 = ((int) (j17 >> 32)) & (902628165 + (((~((-1711543756) | i27)) | (~((-136315413) | iMaxMemory)) | (~(2122176511 | iMaxMemory))) * 765) + (((~((-1847859168) | i27)) | 1711543755) * 1530) + (((~(iMaxMemory | (-1847859168))) | (~(i27 | 2122176511))) * 765));
            int i29 = ~i11;
            if ((i28 | (((int) j17) & (347452173 + (((~((-715145347) | i29)) | (~((-68485138) | i11)) | (~((-1358965057) | i11))) * 765) + (((~((-783630484) | i29)) | 715145346) * 1530) + (((~((-783630484) | i11)) | (~((-1358965057) | i29))) * 765)))) == 1) {
                getSDKEphemeralPublicKey = (ChallengeResultCancelled + 93) % 128;
                objArr2 = new Object[]{new int[]{i11}, new int[1], new int[]{i11 ^ 10}, null};
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i31 = ~elapsedCpuTime;
                int i32 = i12 + (-487208530) + (((~(i31 | (-831388219))) | 1013914927) * (-1042)) + (((-831388219) | elapsedCpuTime) * 521) + (((~(elapsedCpuTime | (-1013914928))) | 207750405 | (~(i31 | (-25223697)))) * 521) + 16;
                int i33 = (i32 << 13) ^ i32;
                int i34 = i33 ^ (i33 >>> 17);
                ((int[]) objArr2[1])[0] = i34 ^ (i34 << 5);
            } else {
                objArr2 = new Object[]{new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11}, null};
                int i35 = i12 + 1056668942 + (((~((-845966593) | i29)) | 810290432) * (-108)) + (((~((-1028493302) | i11)) | (-1064169462) | (~(1028493301 | i29))) * 54) + ((i11 | (-1064169462)) * 54);
                int i36 = (i35 << 13) ^ i35;
                int i37 = i36 ^ (i36 >>> 17);
            }
            if (i11 != ((int[]) objArr2[2])[0]) {
                getSDKEphemeralPublicKey = (ChallengeResultCancelled + 49) % 128;
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                a("\uf26c븩믽琹", "徽薏顣虥", "ྉ᷇ퟐ\uddf2᧢䌒䅨\uf112꠹됶㎕镗Ṁ첞욮䊒欼몿踤ࠚ쥖듃㹼뇠㹚\ue656\uf117陝䷎㻂哄\u18af杄泌瞽菁쒱Ā㢥彍", View.MeasureSpec.getMode(0), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 26008), objArr7);
                file3 = new File(((String) objArr7[0]).intern());
            } catch (Exception unused2) {
            }
            if (file3.canRead()) {
                fileReader = new FileReader(file3);
                bufferedReader = new BufferedReader(fileReader);
                try {
                    line = bufferedReader.readLine();
                    Object[] objArr8 = new Object[1];
                    a("\uf26c븩믽琹", "屣饭\ue277쥢", "慙쯚✙", 2006543708 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (25315 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), objArr8);
                    if (line.equals(((String) objArr8[0]).intern())) {
                        fileReader.close();
                        bufferedReader.close();
                        line = null;
                    } else {
                        fileReader.close();
                        bufferedReader.close();
                    }
                } finally {
                }
            } else {
                line = null;
            }
            try {
                Object[] objArr9 = new Object[1];
                b(31 - ((Process.getThreadPriority(0) + 20) >> 6), (byte) ((ViewConfiguration.getScrollBarSize() >> 8) + 100), "\u000b\u0007\u0015\f\u0002\u000e\u0003\u0011\u0007\u0011\t\f\u0014\u0011\n\u000e\u000e\u0016\f\u0014\u0018\t\u000b\u0004\n\u0013\u000f\u0004\u000e\n㙢", objArr9);
                file2 = new File(((String) objArr9[0]).intern());
            } catch (Exception unused3) {
            }
            if (file2.canRead()) {
                fileReader = new FileReader(file2);
                bufferedReader = new BufferedReader(fileReader);
                try {
                    String line2 = bufferedReader.readLine();
                    Object[] objArr10 = new Object[1];
                    b((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1, (byte) (TextUtils.getOffsetBefore("", 0) + 51), "㗞", objArr10);
                    zEquals = line2.equals(((String) objArr10[0]).intern());
                    fileReader.close();
                    bufferedReader.close();
                } finally {
                }
            } else {
                zEquals = false;
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    b(MotionEvent.axisFromString("") + 37, (byte) (View.MeasureSpec.getSize(0) + 59), "\u0011\u0007\u0011\u0003\u0011\f\f\u0018\u0013\n\u000e\r\u0018\u000b\u0003\u0014\u0007\u000e\f\u0014\u0018\t\u0005\u0012\u0007\u000e\f\u0014\u0018\t\u0005\u0012\u0006\u0004\n\u0010", objArr11);
                    file = new File(((String) objArr11[0]).intern());
                } catch (Exception unused4) {
                }
                if (file.canRead()) {
                    fileReader = new FileReader(file);
                    bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line3 = bufferedReader.readLine();
                        Object[] objArr12 = new Object[1];
                        b(1 - View.resolveSizeAndState(0, 0, 0), (byte) (View.MeasureSpec.getSize(0) + 51), "㗞", objArr12);
                        zEquals2 = line3.equals(((String) objArr12[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    } finally {
                    }
                } else {
                    int i38 = getSDKEphemeralPublicKey + 73;
                    ChallengeResultCancelled = i38 % 128;
                    zEquals2 = i38 % 2 != 0;
                }
                if (zEquals2 && line != null) {
                    getSDKEphemeralPublicKey = (ChallengeResultCancelled + 99) % 128;
                    Object[] objArr13 = {new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11 ^ 20}, line};
                    int i39 = i12 + (-255367308) + (((~((-37945878) | i29)) | 220472586) * 220) + (((~((-844825206) | i29)) | 1027351914) * (-440)) + (((-37945878) | i11) * 220) + 16;
                    int i41 = i39 ^ (i39 << 13);
                    int i42 = i41 ^ (i41 >>> 17);
                    return objArr13;
                }
            }
            Object[] objArr14 = {new int[]{i11}, new int[]{i ^ (i << 5)}, new int[]{i11}, null};
            int i43 = i12 + 1903558900 + (((~((-843686982) | i29)) | 1026213690) * (-328)) + ((i11 | 1026213690) * 164) + (((~(i11 | 843686981)) | 220349242 | (~((-37822534) | i29))) * 164);
            int i44 = i43 ^ (i43 << 13);
            int i45 = i44 ^ (i44 >>> 17);
            return objArr14;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
