package atd.k;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/SdkVersion;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "<init>", "()V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Success$StringValue;", "getDeviceParameterResult-GaL_DrQ", "()Ljava/lang/String;", "getDeviceParameterResult", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class timedout extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char AuthenticationRequestParameters;
    private static int BuildConfig;
    private static char[] getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/SdkVersion$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b11) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$d(byte r7, short r8, byte r9) {
        /*
            byte[] r0 = atd.k.timedout.$$a
            int r9 = 122 - r9
            int r8 = r8 + 4
            int r7 = r7 * 4
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r7
            goto L29
        L13:
            r3 = r2
        L14:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r8]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L29:
            int r9 = -r9
            int r9 = r9 + r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.timedout.$$d(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKTransactionID = 0;
        BuildConfig = 1;
        getSDKReferenceNumber = 0;
        getSDKAppID = 1;
        AuthenticationRequestParameters();
        View.MeasureSpec.getMode(0);
        ViewConfiguration.getKeyRepeatDelay();
        new getSDKAppID((byte) 0);
        BuildConfig = (getSDKTransactionID + 83) % 128;
    }

    static void AuthenticationRequestParameters() {
        getDeviceData = new char[]{19805, 19806, 30964, 30963, 30853, 30952, 30966, 30967, 30960};
        AuthenticationRequestParameters = (char) 19807;
    }

    private static void b(int i11, byte b11, String str, Object[] objArr) throws Throwable {
        int i12;
        int i13;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        int i14;
        char[] charArray = str != null ? str.toCharArray() : str;
        atd.bb.ChallengeResultKt challengeResultKt = new atd.bb.ChallengeResultKt();
        char[] cArr = getDeviceData;
        Class cls = Integer.TYPE;
        int i15 = -317146529;
        int i16 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i17 = 0;
            while (i17 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i17])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i15);
                    if (sDKTransactionID == null) {
                        byte b12 = (byte) i16;
                        i14 = i15;
                        byte b13 = (byte) (b12 - 1);
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2158 - View.resolveSize(i16, i16), (char) ExpandableListView.getPackedPositionType(0L), 36 - View.MeasureSpec.getMode(i16), 829471823, false, $$d(b12, b13, (byte) (b13 & 57)), new Class[]{cls});
                    } else {
                        i14 = i15;
                    }
                    cArr2[i17] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i17++;
                    i15 = i14;
                    i16 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            i12 = i15;
            $10 = ($11 + 49) % 128;
            cArr = cArr2;
        } else {
            i12 = -317146529;
        }
        Object[] objArr3 = {Integer.valueOf(AuthenticationRequestParameters)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i12);
        if (sDKTransactionID2 == null) {
            byte b14 = (byte) 0;
            byte b15 = (byte) (b14 - 1);
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(TextUtils.lastIndexOf("", '0') + 2159, (char) View.MeasureSpec.makeMeasureSpec(0, 0), Color.rgb(0, 0, 0) + 16777252, 829471823, false, $$d(b14, b15, (byte) (b15 & 57)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i11];
        if (i11 % 2 != 0) {
            $11 = ($10 + 91) % 128;
            i13 = i11 - 1;
            cArr3[i13] = (char) (charArray[i13] - b11);
        } else {
            i13 = i11;
        }
        char c16 = 1;
        if (i13 > 1) {
            challengeResultKt.getSDKReferenceNumber = 0;
            while (true) {
                int i18 = challengeResultKt.getSDKReferenceNumber;
                if (i18 >= i13) {
                    break;
                }
                int i19 = ($11 + 33) % 128;
                $10 = i19;
                char c17 = charArray[i18];
                challengeResultKt.getDeviceData = c17;
                char c18 = charArray[i18 + 1];
                challengeResultKt.getSDKAppID = c18;
                if (c17 == c18) {
                    $11 = (i19 + 25) % 128;
                    cArr3[i18] = (char) (c17 - b11);
                    cArr3[i18 + 1] = (char) (c18 - b11);
                    c11 = c16;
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
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[c16] = challengeResultKt;
                    c11 = c16;
                    objArr4[0] = challengeResultKt;
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                    if (sDKTransactionID3 == null) {
                        c12 = '\n';
                        int iIndexOf = 1258 - TextUtils.indexOf("", "");
                        c13 = '\t';
                        char cGreen = (char) (34414 - Color.green(0));
                        int i21 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 41;
                        c14 = 2;
                        byte b16 = (byte) 0;
                        byte b17 = (byte) (b16 - 1);
                        c15 = 7;
                        String str$$d = $$d(b16, b17, (byte) (b17 & 55));
                        Class cls2 = Integer.TYPE;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(iIndexOf, cGreen, i21, -307955329, false, str$$d, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    } else {
                        c12 = '\n';
                        c13 = '\t';
                        c14 = 2;
                        c15 = 7;
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    int i22 = challengeResultKt.ChallengeResultCancelled;
                    if (iIntValue == i22) {
                        Object[] objArr5 = new Object[11];
                        objArr5[c12] = challengeResultKt;
                        objArr5[c13] = Integer.valueOf(cCharValue);
                        objArr5[8] = challengeResultKt;
                        objArr5[c15] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = challengeResultKt;
                        objArr5[4] = challengeResultKt;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c14] = Integer.valueOf(cCharValue);
                        objArr5[c11] = challengeResultKt;
                        objArr5[0] = challengeResultKt;
                        Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                        if (sDKTransactionID4 == null) {
                            int i23 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2222;
                            char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 53070);
                            int iAlpha = 21 - Color.alpha(0);
                            byte b18 = (byte) 0;
                            byte b19 = (byte) (b18 - 1);
                            String str$$d2 = $$d(b18, b19, (byte) (b19 + 1));
                            Class cls3 = Integer.TYPE;
                            sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(i23, deadChar, iAlpha, 246098488, false, str$$d2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                        int i24 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                        int i25 = challengeResultKt.getSDKReferenceNumber;
                        cArr3[i25] = cArr[iIntValue2];
                        cArr3[i25 + 1] = cArr[i24];
                    } else {
                        int i26 = challengeResultKt.AuthenticationRequestParameters;
                        int i27 = challengeResultKt.getSDKTransactionID;
                        if (i26 == i27) {
                            int i28 = ((challengeResultKt.getMessageVersion + cCharValue) - 1) % cCharValue;
                            challengeResultKt.getMessageVersion = i28;
                            int i29 = ((i22 + cCharValue) - 1) % cCharValue;
                            challengeResultKt.ChallengeResultCancelled = i29;
                            int i31 = (i27 * cCharValue) + i29;
                            int i32 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i32] = cArr[(i26 * cCharValue) + i28];
                            cArr3[i32 + 1] = cArr[i31];
                        } else {
                            int i33 = (i26 * cCharValue) + i22;
                            int i34 = (i27 * cCharValue) + challengeResultKt.getMessageVersion;
                            int i35 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i35] = cArr[i33];
                            cArr3[i35 + 1] = cArr[i34];
                        }
                    }
                }
                challengeResultKt.getSDKReferenceNumber += 2;
                c16 = c11;
            }
        }
        for (int i36 = 0; i36 < i11; i36++) {
            cArr3[i36] = (char) (cArr3[i36] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    private static String getSDKTransactionID() throws Throwable {
        Object obj;
        int i11 = getSDKAppID + 75;
        getSDKReferenceNumber = i11 % 128;
        if (i11 % 2 != 0) {
            Object[] objArr = new Object[1];
            b(4 >>> TextUtils.indexOf((CharSequence) "", 'D', 0), (byte) (85 % (ViewConfiguration.getTapTimeout() + 51)), "\u0005\b\u0005\b\u0005\u0002", objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            b(5 - TextUtils.indexOf((CharSequence) "", '0', 0), (byte) (111 - (ViewConfiguration.getTapTimeout() >> 16)), "\u0005\b\u0005\b\u0005\u0002", objArr2);
            obj = objArr2[0];
        }
        String strM47constructorimpl = DeviceParameterResult.Success.StringValue.m47constructorimpl(((String) obj).intern());
        int i12 = getSDKReferenceNumber + 71;
        getSDKAppID = i12 % 128;
        if (i12 % 2 != 0) {
            return strM47constructorimpl;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{11, -110, -81, 44};
        $$b = 184;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getSDKReferenceNumber = (getSDKAppID + R.styleable.AppCompatTheme_toolbarStyle) % 128;
        DeviceParameterResult.Success.StringValue stringValueM46boximpl = DeviceParameterResult.Success.StringValue.m46boximpl(getSDKTransactionID());
        getSDKAppID = (getSDKReferenceNumber + R.styleable.AppCompatTheme_windowActionModeOverlay) % 128;
        return stringValueM46boximpl;
    }
}
