package atd.d;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.onCompletion;
import atd.p.ChallengeResultTimeout;
import com.adyen.threeds2.R;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class getTransactionStatus {
    private static int getSDKEphemeralPublicKey = 1;
    private static int getSDKReferenceNumber;
    private final byte[] AuthenticationRequestParameters;
    private final String getDeviceData;
    private final getMessageVersion getSDKAppID;
    private final Map<String, List<String>> getSDKTransactionID;

    getTransactionStatus(getDeviceData getdevicedata) {
        this.getDeviceData = getdevicedata.getDeviceData;
        this.getSDKAppID = getdevicedata.getSDKTransactionID;
        this.getSDKTransactionID = getdevicedata.AuthenticationRequestParameters;
        this.AuthenticationRequestParameters = getdevicedata.getSDKReferenceNumber;
    }

    public static /* synthetic */ Object AuthenticationRequestParameters(int i11, int i12, int i13, int i14, int i15, Object[] objArr, int i16) {
        int i17 = ~i11;
        int i18 = ~(i17 | i15);
        int i19 = ~i16;
        int i21 = ~i15;
        int i22 = i18 | (~(i19 | i21 | i11));
        int i23 = (~(i15 | i19 | i11)) | (~(i21 | i17));
        int i24 = ~(i17 | i19);
        int i25 = i16 + i11 + i13 + (762713021 * i14) + (1579510587 * i12);
        int i26 = i25 * i25;
        int i27 = ((i16 * (-1846875272)) - 1480523776) + ((-1846875272) * i11) + (i22 * (-1613556599)) + (i23 * (-1613556599)) + ((-1613556599) * i24) + (834535424 * i13) + ((-750387200) * i14) + ((-523632640) * i12) + ((-1971257344) * i26);
        int i28 = ((i16 * (-1364308824)) - 1074288667) + (i11 * (-1364308824)) + (i22 * 659) + (i23 * 659) + (i24 * 659) + (i13 * (-1364308165)) + (i14 * (-893132913)) + (i12 * 986770329) + (i26 * (-1162149888));
        int i29 = i27 + (i28 * i28 * (-1529413632));
        if (i29 == 1) {
            return AuthenticationRequestParameters(objArr);
        }
        if (i29 == 2) {
            return getDeviceData(objArr);
        }
        if (i29 == 3) {
            return getSDKAppID(objArr);
        }
        getTransactionStatus gettransactionstatus = (getTransactionStatus) objArr[0];
        int i31 = getSDKReferenceNumber;
        int i32 = ((i31 & 41) + (i31 | 41)) % 128;
        getSDKEphemeralPublicKey = i32;
        getMessageVersion getmessageversion = gettransactionstatus.getSDKAppID;
        getSDKReferenceNumber = ((i32 & 85) + (i32 | 85)) % 128;
        return getmessageversion;
    }

    private static /* synthetic */ Object getDeviceData(Object[] objArr) {
        getTransactionStatus gettransactionstatus = (getTransactionStatus) objArr[0];
        int i11 = getSDKEphemeralPublicKey;
        getSDKReferenceNumber = (((i11 & 42) + (i11 | 42)) - 1) % 128;
        Map<String, List<String>> map = gettransactionstatus.getSDKTransactionID;
        int i12 = i11 + R.styleable.AppCompatTheme_windowFixedHeightMinor;
        getSDKReferenceNumber = i12 % 128;
        if (i12 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        getTransactionStatus gettransactionstatus = (getTransactionStatus) objArr[0];
        int i11 = getSDKReferenceNumber;
        int i12 = (((i11 | 85) << 1) - (i11 ^ 85)) % 128;
        getSDKEphemeralPublicKey = i12;
        byte[] bArr = gettransactionstatus.AuthenticationRequestParameters;
        if (bArr == null) {
            int i13 = i12 + 91;
            getSDKReferenceNumber = i13 % 128;
            if (i13 % 2 != 0) {
                int i14 = 29 / 0;
            }
            return null;
        }
        getSDKReferenceNumber = (((i12 & 6) + (i12 | 6)) - 1) % 128;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i15 = getSDKReferenceNumber;
        int i16 = (i15 & 1) + (i15 | 1);
        getSDKEphemeralPublicKey = i16 % 128;
        if (i16 % 2 != 0) {
            return bArrCopyOf;
        }
        throw null;
    }

    public final Map<String, List<String>> getSDKReferenceNumber() {
        int sDKTransactionID = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        int sDKTransactionID2 = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        int sDKTransactionID3 = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        return (Map) AuthenticationRequestParameters(-60421338, ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID(), sDKTransactionID2, sDKTransactionID3, sDKTransactionID, new Object[]{this}, 60421340);
    }

    public final byte[] getSDKTransactionID() {
        int sDKTransactionID = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        int sDKTransactionID2 = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        int sDKTransactionID3 = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        return (byte[]) AuthenticationRequestParameters(-1495701711, ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID(), sDKTransactionID2, sDKTransactionID3, sDKTransactionID, new Object[]{this}, 1495701714);
    }

    public final String getDeviceData() {
        int sDKTransactionID = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        int sDKTransactionID2 = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        int sDKTransactionID3 = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        return (String) AuthenticationRequestParameters(-1137934808, ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID(), sDKTransactionID2, sDKTransactionID3, sDKTransactionID, new Object[]{this}, 1137934809);
    }

    public static final class getDeviceData {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int BuildConfig;
        private static int ChallengeResult;
        private static long ChallengeResultCancelled;
        private static char getMessageVersion;
        private static int getSDKAppID;
        private static int getSDKEphemeralPublicKey;
        String getDeviceData;
        byte[] getSDKReferenceNumber;
        getMessageVersion getSDKTransactionID = getMessageVersion.GET;
        Map<String, List<String>> AuthenticationRequestParameters = new HashMap();

        private static String $$c(short s11, short s12, int i11) {
            byte[] bArr = $$a;
            int i12 = s11 * 3;
            int i13 = 119 - s12;
            int i14 = 3 - (i11 * 2);
            byte[] bArr2 = new byte[1 - i12];
            int i15 = 0 - i12;
            int i16 = -1;
            if (bArr == null) {
                i13 += -i14;
                i14 = i14;
                bArr = bArr;
                i16 = -1;
            }
            while (true) {
                int i17 = i16 + 1;
                bArr2[i17] = (byte) i13;
                if (i17 == i15) {
                    return new String(bArr2, 0);
                }
                int i18 = i14 + 1;
                byte[] bArr3 = bArr;
                i13 += -bArr[i18];
                i14 = i18;
                bArr = bArr3;
                i16 = i17;
            }
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            getSDKEphemeralPublicKey = 0;
            BuildConfig = 1;
            getSDKAppID = 711855217;
            ChallengeResultCancelled = 1905653906042338631L;
            ChallengeResult = 805139812;
            getMessageVersion = (char) 15687;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x015d  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x015e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static void a(boolean r22, int r23, java.lang.String r24, int r25, int r26, java.lang.Object[] r27) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 361
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.d.getTransactionStatus.getDeviceData.a(boolean, int, java.lang.String, int, int, java.lang.Object[]):void");
        }

        private static void b(int i11, String str, String str2, char c11, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            int i12;
            float f11;
            int i13;
            char c12;
            int i14 = ($10 + 3) % 128;
            $11 = i14;
            if (str3 != null) {
                $10 = (i14 + 111) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
            int i15 = 2;
            int i16 = 0;
            if (str != null) {
                int i17 = $10 + 93;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    charArray2 = str.toCharArray();
                    int i18 = 72 / 0;
                } else {
                    charArray2 = str.toCharArray();
                }
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            onCompletion oncompletion = new onCompletion();
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int length2 = cArr.length;
            char[] cArr4 = new char[length2];
            System.arraycopy(cArr2, 0, cArr3, 0, length);
            System.arraycopy(cArr, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c11);
            cArr4[2] = (char) (cArr4[2] + ((char) i11));
            int length3 = charArray3.length;
            char[] cArr5 = new char[length3];
            oncompletion.getDeviceData = 0;
            while (oncompletion.getDeviceData < length3) {
                $10 = ($11 + 33) % 128;
                try {
                    Object[] objArr2 = {oncompletion};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(874886523);
                    if (sDKTransactionID == null) {
                        byte b11 = (byte) i16;
                        i12 = i15;
                        byte b12 = (byte) (b11 + 2);
                        f11 = 0.0f;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2069 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (TextUtils.getCapsMode("", i16, i16) + 44657), Color.argb(i16, i16, i16, i16) + 32, -397560981, false, $$c(b11, b12, (byte) (b12 - 2)), new Class[]{Object.class});
                    } else {
                        i12 = i15;
                        f11 = 0.0f;
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {oncompletion};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(1806403515);
                    if (sDKTransactionID2 == null) {
                        int scrollBarFadeDuration = 3095 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        char c13 = (char) (14368 - (AudioTrack.getMaxVolume() > f11 ? 1 : (AudioTrack.getMaxVolume() == f11 ? 0 : -1)));
                        int offsetAfter = 18 - TextUtils.getOffsetAfter("", i16);
                        byte b13 = (byte) i16;
                        i13 = i16;
                        byte b14 = (byte) (b13 + 1);
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(scrollBarFadeDuration, c13, offsetAfter, -1211924053, false, $$c(b13, b14, (byte) (b14 - 1)), new Class[]{Object.class});
                    } else {
                        i13 = i16;
                    }
                    int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    int i19 = cArr3[oncompletion.getDeviceData % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i12] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i19);
                    objArr4[i13] = oncompletion;
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1695612280);
                    Class cls = Integer.TYPE;
                    if (sDKTransactionID3 == null) {
                        int i21 = i13;
                        c12 = 1;
                        float f12 = f11;
                        byte b15 = (byte) i21;
                        byte b16 = b15;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((TypedValue.complexToFraction(i21, f12, f12) > f12 ? 1 : (TypedValue.complexToFraction(i21, f12, f12) == f12 ? 0 : -1)) + 1428, (char) TextUtils.indexOf("", "", i21, i21), TextUtils.indexOf((CharSequence) "", '0', i21, i21) + 31, -1183253656, false, $$c(b15, b16, b16), new Class[]{Object.class, cls, cls});
                    } else {
                        c12 = 1;
                    }
                    ((Method) sDKTransactionID3).invoke(null, objArr4);
                    int i22 = cArr3[iIntValue2] * 32718;
                    char c14 = cArr4[iIntValue];
                    int i23 = i12;
                    Object[] objArr5 = new Object[i23];
                    objArr5[c12] = Integer.valueOf(c14);
                    objArr5[0] = Integer.valueOf(i22);
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(814479823);
                    if (sDKTransactionID4 == null) {
                        byte b17 = (byte) 0;
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2775 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (Drawable.resolveOpacity(0, 0) + 13060), 25 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -320602145, false, $$c(b17, (byte) (b17 | 51), b17), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                    cArr3[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                    int i24 = oncompletion.getDeviceData;
                    cArr5[i24] = (char) (((((long) (r3 ^ charArray3[i24])) ^ (ChallengeResultCancelled ^ 1905653906042338631L)) ^ ((long) ((int) (((long) ChallengeResult) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) getMessageVersion) ^ 1905653906042338631L))));
                    oncompletion.getDeviceData = i24 + 1;
                    i15 = i23;
                    i16 = 0;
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v27 */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1 */
        /* JADX WARN: Type inference failed for: r16v10, types: [int] */
        /* JADX WARN: Type inference failed for: r16v13, types: [java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r16v17 */
        /* JADX WARN: Type inference failed for: r16v18 */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r16v21 */
        /* JADX WARN: Type inference failed for: r16v22 */
        /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r16v7, types: [int] */
        /* JADX WARN: Type inference failed for: r16v8, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v29 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1638)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:310)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] getSDKReferenceNumber(android.content.Context r27, int r28, int r29) {
            /*
                Method dump skipped, instruction units count: 1522
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.d.getTransactionStatus.getDeviceData.getSDKReferenceNumber(android.content.Context, int, int):java.lang.Object[]");
        }

        static void init$0() {
            $$a = new byte[]{116, 6, -52, -64};
            $$b = 253;
        }

        public final getDeviceData AuthenticationRequestParameters(String str) throws Throwable {
            int i11 = getSDKEphemeralPublicKey + R.styleable.AppCompatTheme_tooltipFrameBackground;
            BuildConfig = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            if (str == null) {
                Object[] objArr = new Object[1];
                a(true, (ViewConfiguration.getFadingEdgeLength() >> 16) + 274, "ￄ\u0017\rￄ\u0010\u0016\u0019ￒ\u0010\u0010\u0019\u0012", 7 - KeyEvent.normalizeMetaState(0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 13, objArr);
                throw new NullPointerException(((String) objArr[0]).intern());
            }
            if (str.isEmpty()) {
                Object[] objArr2 = new Object[1];
                a(false, ExpandableListView.getPackedPositionChild(0L) + 277, "\u0017\u0014\u000eￂ\u000b\u0015ￂ\u0007\u000f\u0012\u0016\u001b\uffd0", 13 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 13 - View.MeasureSpec.getSize(0), objArr2);
                throw new NullPointerException(((String) objArr2[0]).intern());
            }
            this.getDeviceData = str;
            BuildConfig = (getSDKEphemeralPublicKey + 33) % 128;
            return this;
        }

        public final getDeviceData getSDKAppID(Map<String, List<String>> map) {
            int i11 = (getSDKEphemeralPublicKey + 5) % 128;
            BuildConfig = i11;
            this.AuthenticationRequestParameters = map;
            getSDKEphemeralPublicKey = (i11 + 19) % 128;
            return this;
        }

        public final getDeviceData getSDKAppID() throws Throwable {
            int i11 = BuildConfig + 19;
            getSDKEphemeralPublicKey = i11 % 128;
            if (i11 % 2 == 0) {
                return getSDKAppID(getMessageVersion.GET, null);
            }
            getSDKAppID(getMessageVersion.GET, null);
            throw null;
        }

        public final getDeviceData getSDKAppID(byte[] bArr) throws Throwable {
            getSDKEphemeralPublicKey = (BuildConfig + R.styleable.AppCompatTheme_windowFixedWidthMinor) % 128;
            getDeviceData sDKAppID = getSDKAppID(getMessageVersion.POST, bArr);
            BuildConfig = (getSDKEphemeralPublicKey + 31) % 128;
            return sDKAppID;
        }

        private getDeviceData getSDKAppID(getMessageVersion getmessageversion, byte[] bArr) throws Throwable {
            byte[] bArrCopyOf;
            int i11 = (getSDKEphemeralPublicKey + R.styleable.AppCompatTheme_windowFixedWidthMinor) % 128;
            BuildConfig = i11;
            if (getmessageversion == null) {
                Object[] objArr = new Object[1];
                b((ViewConfiguration.getTouchSlop() >> 8) + 1511564100, "䓏ᢣ꽚甦", "헯뺴Ń姇\udfdc攁康鹌\u0fe0꿔ﰊ曩廕辣ꇋ", (char) (9902 - Process.getGidForName("")), "\u0000\u0000\u0000\u0000", objArr);
                throw new NullPointerException(((String) objArr[0]).intern());
            }
            if (bArr != null) {
                getSDKEphemeralPublicKey = (i11 + 69) % 128;
                if (!getMessageVersion.getDeviceData(getmessageversion)) {
                    StringBuilder sb2 = new StringBuilder();
                    Object[] objArr2 = new Object[1];
                    b((-338779701) - (ViewConfiguration.getMinimumFlingVelocity() >> 16), "쯐캡䛫︠", "炢䋐朔ⴰ弩オ귯", (char) ((-1) - Process.getGidForName("")), "\u0000\u0000\u0000\u0000", objArr2);
                    sb2.append(((String) objArr2[0]).intern());
                    sb2.append(getmessageversion);
                    Object[] objArr3 = new Object[1];
                    b(ViewConfiguration.getScrollBarFadeDuration() >> 16, "꩘诗䡚\u0ae4", "꿛㌏懕㤏蚢ꓡ駙\ud87d⋯꤈峥趺\u0c64緘惃\u128e䲽ࢲ쐆懈椵ꮤ嵅ᤍ䱥㕖ﺂ碋ト\ue134", (char) (58441 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", objArr3);
                    sb2.append(((String) objArr3[0]).intern());
                    throw new IllegalArgumentException(sb2.toString());
                }
            }
            if (bArr == null && getMessageVersion.getSDKAppID(getmessageversion)) {
                StringBuilder sb3 = new StringBuilder();
                Object[] objArr4 = new Object[1];
                b(Color.green(0) - 338779701, "쯐캡䛫︠", "炢䋐朔ⴰ弩オ귯", (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\u0000\u0000\u0000\u0000", objArr4);
                sb3.append(((String) objArr4[0]).intern());
                sb3.append(getmessageversion);
                Object[] objArr5 = new Object[1];
                a(false, 273 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "\u0014\t\u001eￓￅ\u0012\u001a\u0018\u0019ￅ\r\u0006\u001b\nￅ\u0006ￅ\u0017\n\u0016\u001a\n\u0018\u0019ￅ\u0007", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 4, 26 - (Process.myPid() >> 22), objArr5);
                sb3.append(((String) objArr5[0]).intern());
                throw new IllegalArgumentException(sb3.toString());
            }
            this.getSDKTransactionID = getmessageversion;
            if (bArr != null) {
                getSDKEphemeralPublicKey = (BuildConfig + 21) % 128;
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                getSDKEphemeralPublicKey = (BuildConfig + 53) % 128;
            } else {
                BuildConfig = (getSDKEphemeralPublicKey + 45) % 128;
                bArrCopyOf = null;
            }
            this.getSDKReferenceNumber = bArrCopyOf;
            return this;
        }

        public final getTransactionStatus AuthenticationRequestParameters() throws Throwable {
            int i11 = BuildConfig + 17;
            getSDKEphemeralPublicKey = i11 % 128;
            if (i11 % 2 == 0) {
                if (this.getDeviceData != null) {
                    getTransactionStatus gettransactionstatus = new getTransactionStatus(this);
                    getSDKEphemeralPublicKey = (BuildConfig + 27) % 128;
                    return gettransactionstatus;
                }
                Object[] objArr = new Object[1];
                a(true, 273 - TextUtils.lastIndexOf("", '0'), "ￄ\u0017\rￄ\u0010\u0016\u0019ￒ\u0010\u0010\u0019\u0012", 6 - TextUtils.lastIndexOf("", '0', 0, 0), 12 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr);
                throw new IllegalStateException(((String) objArr[0]).intern());
            }
            throw null;
        }
    }

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        getTransactionStatus gettransactionstatus = (getTransactionStatus) objArr[0];
        int i11 = getSDKReferenceNumber;
        int i12 = i11 & 7;
        int i13 = i12 + ((i11 ^ 7) | i12);
        int i14 = i13 % 128;
        getSDKEphemeralPublicKey = i14;
        int i15 = i13 % 2;
        String str = gettransactionstatus.getDeviceData;
        if (i15 == 0) {
            throw null;
        }
        int i16 = i14 & 33;
        getSDKReferenceNumber = (((i14 | 33) & (~i16)) + (i16 << 1)) % 128;
        return str;
    }

    public final getMessageVersion AuthenticationRequestParameters() {
        int sDKTransactionID = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        int sDKTransactionID2 = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        int sDKTransactionID3 = ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID();
        return (getMessageVersion) AuthenticationRequestParameters(-1508914177, ChallengeResultTimeout.getSDKReferenceNumber.getSDKTransactionID(), sDKTransactionID2, sDKTransactionID3, sDKTransactionID, new Object[]{this}, 1508914177);
    }
}
