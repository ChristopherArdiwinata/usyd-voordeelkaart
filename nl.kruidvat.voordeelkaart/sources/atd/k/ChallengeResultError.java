package atd.k;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/OsName;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "<init>", "()V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ChallengeResultError extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static boolean getDeviceData;
    private static int getMessageVersion;
    private static boolean getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char[] getSDKReferenceNumber;
    private static int getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/OsName$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getDeviceData {
        public static int getSDKAppID;
        public static int getSDKReferenceNumber;

        private getDeviceData() {
        }

        public static int getSDKReferenceNumber() {
            int i11 = getSDKAppID;
            int i12 = i11 % 6407211;
            getSDKAppID = i11 + 1;
            if (i12 != 0) {
                return getSDKReferenceNumber;
            }
            int i13 = (int) Runtime.getRuntime().totalMemory();
            getSDKReferenceNumber = i13;
            return i13;
        }

        public /* synthetic */ getDeviceData(byte b11) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$d(int r6, short r7, short r8) {
        /*
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r6 = r6 + 4
            int r8 = r8 * 4
            int r8 = r8 + 111
            byte[] r0 = atd.k.ChallengeResultError.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r8 = r6
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            int r6 = r6 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r6 = -r6
            int r6 = r6 + r0
            r0 = r8
            r8 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.ChallengeResultError.$$d(int, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        getMessageVersion = 1;
        AuthenticationRequestParameters = 0;
        BuildConfig = 1;
        AuthenticationRequestParameters();
        View.MeasureSpec.makeMeasureSpec(0, 0);
        new getDeviceData((byte) 0);
        getMessageVersion = (getSDKEphemeralPublicKey + 111) % 128;
    }

    static void AuthenticationRequestParameters() {
        getSDKReferenceNumber = new char[]{21679, 21752, 21746, 21756, 21753, 21751, 21646, 21683, 21757, 21726, 21719, 21677, 21694, 21693};
        getSDKTransactionID = 1286296686;
        getDeviceData = true;
        getSDKAppID = true;
    }

    private static void b(String str, int[] iArr, int i11, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] cArr;
        int i12;
        int i13;
        int i14;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $10 = ($11 + 75) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        atd.bb.ChallengeResultTimeout challengeResultTimeout = new atd.bb.ChallengeResultTimeout();
        char[] cArr3 = getSDKReferenceNumber;
        Class cls = Integer.TYPE;
        int i15 = 0;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            $11 = ($10 + 91) % 128;
            int i16 = 0;
            while (i16 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i16])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID == null) {
                        int doubleTapTimeout = 2555 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        char packedPositionChild = (char) (48597 - ExpandableListView.getPackedPositionChild(0L));
                        int absoluteGravity = 31 - Gravity.getAbsoluteGravity(i15, i15);
                        i14 = i15;
                        byte b11 = (byte) ($$a[3] + 1);
                        byte b12 = (byte) (b11 + 1);
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(doubleTapTimeout, packedPositionChild, absoluteGravity, -390605202, false, $$d(b11, b12, b12), new Class[]{cls});
                    } else {
                        i14 = i15;
                    }
                    cArr4[i16] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i16++;
                    i15 = i14;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr4;
        }
        int i17 = i15;
        Object[] objArr3 = {Integer.valueOf(getSDKTransactionID)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        if (sDKTransactionID2 == null) {
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(147 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(i17) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i17) == 0.0d ? 0 : -1)), 32 - ((Process.getThreadPriority(i17) + 20) >> 6), 1738876895, false, "t", new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
        int i18 = 1124287645;
        if (getSDKAppID) {
            int i19 = $11 + 49;
            $10 = i19 % 128;
            if (i19 % 2 != 0) {
                int length2 = bArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length2;
                cArr = new char[length2];
                i12 = 1;
            } else {
                int length3 = bArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length3;
                cArr = new char[length3];
                i12 = i17;
            }
            challengeResultTimeout.getSDKAppID = i12;
            while (true) {
                int i21 = challengeResultTimeout.getSDKAppID;
                int i22 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i21 >= i22) {
                    objArr[0] = new String(cArr);
                    return;
                }
                cArr[i21] = (char) (cArr3[bArr[(i22 - 1) - i21] + i11] - iIntValue);
                Object[] objArr4 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(i18);
                if (sDKTransactionID3 == null) {
                    int iCombineMeasuredStates = 1697 - View.combineMeasuredStates(0, 0);
                    char c11 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    int iResolveOpacity = 29 - Drawable.resolveOpacity(0, 0);
                    byte b13 = (byte) ($$a[3] + 1);
                    byte b14 = (byte) (b13 + 1);
                    i13 = i18;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(iCombineMeasuredStates, c11, iResolveOpacity, -1620360563, false, $$d(b13, b14, (byte) (b14 + 1)), new Class[]{Object.class, Object.class});
                } else {
                    i13 = i18;
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                $11 = ($10 + 45) % 128;
                i18 = i13;
            }
        } else if (getDeviceData) {
            $11 = ($10 + 23) % 128;
            int length4 = cArr2.length;
            challengeResultTimeout.AuthenticationRequestParameters = length4;
            char[] cArr5 = new char[length4];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i23 = challengeResultTimeout.getSDKAppID;
                int i24 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i23 >= i24) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i23] = (char) (cArr3[cArr2[(i24 - 1) - i23] - i11] - iIntValue);
                Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID4 == null) {
                    int trimmedLength = TextUtils.getTrimmedLength("") + 29;
                    byte b15 = (byte) ($$a[3] + 1);
                    byte b16 = (byte) (b15 + 1);
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(TextUtils.indexOf("", "", 0) + 1697, (char) (AndroidCharacter.getMirror('0') - '0'), trimmedLength, -1620360563, false, $$d(b15, b16, (byte) (b16 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
            }
        } else {
            int i25 = 0;
            int length5 = iArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length5;
            char[] cArr6 = new char[length5];
            while (true) {
                challengeResultTimeout.getSDKAppID = i25;
                int i26 = challengeResultTimeout.getSDKAppID;
                int i27 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i26 >= i27) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    $10 = ($11 + 1) % 128;
                    cArr6[i26] = (char) (cArr3[iArr[(i27 - 1) - i26] - i11] - iIntValue);
                    i25 = i26 + 1;
                }
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{5, 67, -107, -2};
        $$b = 153;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[PHI: r8
      0x0034: PHI (r8v6 java.lang.reflect.Field) = (r8v5 java.lang.reflect.Field), (r8v9 java.lang.reflect.Field) binds: [B:11:0x0032, B:8:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e A[PHI: r8
      0x003e: PHI (r8v8 java.lang.reflect.Field) = (r8v5 java.lang.reflect.Field), (r8v9 java.lang.reflect.Field) binds: [B:11:0x0032, B:8:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r11 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Class<android.os.Build$VERSION_CODES> r1 = android.os.Build.VERSION_CODES.class
            java.lang.reflect.Field[] r1 = r1.getFields()
            java.lang.String r2 = ""
            kotlin.jvm.internal.s.h(r1, r2)
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L10:
            r6 = 1
            r7 = 0
            if (r5 >= r3) goto L45
            int r8 = atd.k.ChallengeResultError.BuildConfig
            int r8 = r8 + 121
            int r9 = r8 % 128
            atd.k.ChallengeResultError.AuthenticationRequestParameters = r9
            int r8 = r8 % 2
            if (r8 == 0) goto L2c
            r8 = r1[r5]
            int r9 = r8.getInt(r7)
            r10 = 94
            int r10 = r10 / r4
            if (r9 != r0) goto L3e
            goto L34
        L2c:
            r8 = r1[r5]
            int r9 = r8.getInt(r7)
            if (r9 != r0) goto L3e
        L34:
            int r9 = atd.k.ChallengeResultError.AuthenticationRequestParameters
            int r9 = r9 + 33
            int r9 = r9 % 128
            atd.k.ChallengeResultError.BuildConfig = r9
            r9 = r6
            goto L3f
        L3e:
            r9 = r4
        L3f:
            if (r9 == 0) goto L42
            goto L46
        L42:
            int r5 = r5 + 1
            goto L10
        L45:
            r8 = r7
        L46:
            if (r8 == 0) goto L4d
            java.lang.String r1 = r8.getName()
            goto L4e
        L4d:
            r1 = r7
        L4e:
            if (r1 == 0) goto L97
            int r3 = r1.length()
            if (r3 != 0) goto L57
            goto L97
        L57:
            int r3 = atd.k.ChallengeResultError.BuildConfig
            int r3 = r3 + 9
            int r3 = r3 % 128
            atd.k.ChallengeResultError.AuthenticationRequestParameters = r3
            kotlin.jvm.internal.t0 r3 = kotlin.jvm.internal.t0.f45130a
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()
            int r3 = r3 >> 16
            int r3 = r3 + 127
            java.lang.Object[] r5 = new java.lang.Object[r6]
            java.lang.String r6 = "\u0083\u0088\u0087\u008b\u008a\u0081\u0087\u0089\u0088\u0087\u0089\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081"
            b(r7, r7, r3, r6, r5)
            r3 = r5[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            java.lang.String r4 = android.os.Build.VERSION.RELEASE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r4, r0}
            r1 = 3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r0 = java.lang.String.format(r3, r0)
            kotlin.jvm.internal.s.h(r0, r2)
            java.lang.String r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m47constructorimpl(r0)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m46boximpl(r0)
            return r0
        L97:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r0 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r1 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.ChallengeResultError.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }
}
