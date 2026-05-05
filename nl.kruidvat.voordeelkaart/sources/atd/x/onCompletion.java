package atd.x;

import android.app.Application;
import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/secure/TtsDefaultSynth;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "settings", "<init>", "(Landroid/app/Application;Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class onCompletion extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResult;
    private static char[] getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/secure/TtsDefaultSynth$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b11) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$d(byte r6, int r7, int r8) {
        /*
            int r8 = 122 - r8
            int r7 = r7 + 4
            int r6 = r6 * 4
            int r0 = 1 - r6
            byte[] r1 = atd.x.onCompletion.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r7
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            int r7 = r7 + 1
            r0[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            r4 = r1[r7]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.onCompletion.$$d(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        BuildConfig = 0;
        ChallengeResult = 1;
        getSDKTransactionID = 0;
        getSDKReferenceNumber = 1;
        AuthenticationRequestParameters();
        TextUtils.lastIndexOf("", '0', 0);
        ViewConfiguration.getScrollFriction();
        new getDeviceData((byte) 0);
        BuildConfig = (ChallengeResult + 7) % 128;
    }

    public /* synthetic */ onCompletion(Application application) {
        this(application, new atd.t.getSDKTransactionID(application));
    }

    static void AuthenticationRequestParameters() {
        getSDKAppID = new char[]{30899, 30880, 30901, 30974, 30898, 30873, 30887, 30855, 30964, 30966, 30882, 30911, 30890, 30883, 30894, 30888};
        AuthenticationRequestParameters = (char) 19800;
    }

    private static void b(int i11, byte b11, String str, Object[] objArr) throws Throwable {
        int i12;
        char c11;
        char c12;
        char c13;
        char c14;
        int length;
        char[] cArr;
        int i13;
        int i14;
        char c15;
        char[] charArray = str != null ? str.toCharArray() : str;
        atd.bb.ChallengeResultKt challengeResultKt = new atd.bb.ChallengeResultKt();
        char[] cArr2 = getSDKAppID;
        Class cls = Integer.TYPE;
        int i15 = -317146529;
        char c16 = 2;
        char c17 = 1;
        if (cArr2 != null) {
            int i16 = $10 + 103;
            $11 = i16 % 128;
            if (i16 % 2 == 0) {
                length = cArr2.length;
                cArr = new char[length];
                i13 = 1;
            } else {
                length = cArr2.length;
                cArr = new char[length];
                i13 = 0;
            }
            while (i13 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i15);
                    if (sDKTransactionID == null) {
                        byte b12 = (byte) 0;
                        i14 = i15;
                        byte b13 = (byte) (b12 - 1);
                        c15 = c16;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(Color.rgb(0, 0, 0) + 16779374, (char) (Process.myTid() >> 22), View.combineMeasuredStates(0, 0) + 36, 829471823, false, $$d(b12, b13, (byte) (b13 & 57)), new Class[]{cls});
                    } else {
                        i14 = i15;
                        c15 = c16;
                    }
                    cArr[i13] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i13++;
                    i15 = i14;
                    c16 = c15;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        }
        int i17 = i15;
        char c18 = c16;
        Object[] objArr3 = {Integer.valueOf(AuthenticationRequestParameters)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i17);
        if (sDKTransactionID2 == null) {
            byte b14 = (byte) 0;
            byte b15 = (byte) (b14 - 1);
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 2158, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), 37 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 829471823, false, $$d(b14, b15, (byte) (b15 & 57)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i11];
        if (i11 % 2 != 0) {
            int i18 = $11 + 41;
            $10 = i18 % 128;
            if (i18 % 2 != 0) {
                i12 = i11 + 22;
                cArr3[i12] = (char) (charArray[i12] >>> b11);
            } else {
                i12 = i11 - 1;
                cArr3[i12] = (char) (charArray[i12] - b11);
            }
        } else {
            i12 = i11;
        }
        if (i12 > 1) {
            int i19 = $11 + 21;
            $10 = i19 % 128;
            int i21 = i19 % 2;
            challengeResultKt.getSDKReferenceNumber = 0;
            while (true) {
                int i22 = challengeResultKt.getSDKReferenceNumber;
                if (i22 >= i12) {
                    break;
                }
                char c19 = charArray[i22];
                challengeResultKt.getDeviceData = c19;
                char c21 = charArray[i22 + 1];
                challengeResultKt.getSDKAppID = c21;
                if (c19 == c21) {
                    $10 = ($11 + 97) % 128;
                    cArr3[i22] = (char) (c19 - b11);
                    cArr3[i22 + 1] = (char) (c21 - b11);
                    c11 = c17;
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
                    objArr4[c18] = Integer.valueOf(cCharValue);
                    objArr4[c17] = challengeResultKt;
                    objArr4[0] = challengeResultKt;
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                    if (sDKTransactionID3 == null) {
                        c11 = c17;
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 1258;
                        char cAlpha = (char) (Color.alpha(0) + 34414);
                        int doubleTapTimeout = 41 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        c12 = '\n';
                        byte b16 = (byte) 0;
                        c13 = '\t';
                        byte b17 = (byte) (b16 - 1);
                        c14 = 7;
                        String str$$d = $$d(b16, b17, (byte) (b17 & 55));
                        Class cls2 = Integer.TYPE;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(iResolveSizeAndState, cAlpha, doubleTapTimeout, -307955329, false, str$$d, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    } else {
                        c11 = c17;
                        c12 = '\n';
                        c13 = '\t';
                        c14 = 7;
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    int i23 = challengeResultKt.ChallengeResultCancelled;
                    if (iIntValue == i23) {
                        Object[] objArr5 = new Object[11];
                        objArr5[c12] = challengeResultKt;
                        objArr5[c13] = Integer.valueOf(cCharValue);
                        objArr5[8] = challengeResultKt;
                        objArr5[c14] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = challengeResultKt;
                        objArr5[4] = challengeResultKt;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c18] = Integer.valueOf(cCharValue);
                        objArr5[c11] = challengeResultKt;
                        objArr5[0] = challengeResultKt;
                        Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                        if (sDKTransactionID4 == null) {
                            int iResolveSize = View.resolveSize(0, 0) + 2223;
                            char maximumDrawingCacheSize = (char) (53070 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                            int i24 = 21 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                            byte b18 = (byte) 0;
                            byte b19 = (byte) (b18 - 1);
                            String str$$d2 = $$d(b18, b19, (byte) (b19 + 1));
                            Class cls3 = Integer.TYPE;
                            sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(iResolveSize, maximumDrawingCacheSize, i24, 246098488, false, str$$d2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                        int i25 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                        int i26 = challengeResultKt.getSDKReferenceNumber;
                        cArr3[i26] = cArr2[iIntValue2];
                        cArr3[i26 + 1] = cArr2[i25];
                    } else {
                        int i27 = challengeResultKt.AuthenticationRequestParameters;
                        int i28 = challengeResultKt.getSDKTransactionID;
                        if (i27 == i28) {
                            $11 = ($10 + 13) % 128;
                            int i29 = ((challengeResultKt.getMessageVersion + cCharValue) - 1) % cCharValue;
                            challengeResultKt.getMessageVersion = i29;
                            int i31 = ((i23 + cCharValue) - 1) % cCharValue;
                            challengeResultKt.ChallengeResultCancelled = i31;
                            int i32 = (i28 * cCharValue) + i31;
                            int i33 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i33] = cArr2[(i27 * cCharValue) + i29];
                            cArr3[i33 + 1] = cArr2[i32];
                        } else {
                            int i34 = (i27 * cCharValue) + i23;
                            int i35 = (i28 * cCharValue) + challengeResultKt.getMessageVersion;
                            int i36 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i36] = cArr2[i34];
                            cArr3[i36 + 1] = cArr2[i35];
                        }
                    }
                }
                challengeResultKt.getSDKReferenceNumber += 2;
                c17 = c11;
            }
        }
        for (int i37 = 0; i37 < i11; i37++) {
            cArr3[i37] = (char) (cArr3[i37] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{16, 15, -73, -127};
        $$b = 215;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        getSDKTransactionID = (getSDKReferenceNumber + 87) % 128;
        atd.t.getSDKReferenceNumber getsdkreferencenumber = this.getDeviceData;
        Object[] objArr = new Object[1];
        b('A' - AndroidCharacter.getMirror('0'), (byte) (97 - (ViewConfiguration.getFadingEdgeLength() >> 16)), "㙏㙏\u0001\u0006\t\u000e\u0002\u0005\u0004\u0000\u0005\u0006\u0003\n\f\u0007㙓", objArr);
        String strAuthenticationRequestParameters = getsdkreferencenumber.AuthenticationRequestParameters(((String) objArr[0]).intern());
        if (strAuthenticationRequestParameters != null) {
            getSDKTransactionID = (getSDKReferenceNumber + 1) % 128;
            Integer sDKReferenceNumber = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKAppID.getSDKReferenceNumber(strAuthenticationRequestParameters);
            if (sDKReferenceNumber != null) {
                int i11 = getSDKTransactionID + 69;
                getSDKReferenceNumber = i11 % 128;
                if (i11 % 2 == 0) {
                    DeviceParameterResult.Success.IntValue.m32boximpl(DeviceParameterResult.Success.IntValue.m33constructorimpl(sDKReferenceNumber.intValue()));
                    throw null;
                }
                DeviceParameterResult.Success.IntValue intValueM32boximpl = DeviceParameterResult.Success.IntValue.m32boximpl(DeviceParameterResult.Success.IntValue.m33constructorimpl(sDKReferenceNumber.intValue()));
                int i12 = getSDKReferenceNumber + 61;
                getSDKTransactionID = i12 % 128;
                if (i12 % 2 == 0) {
                    return intValueM32boximpl;
                }
                throw null;
            }
        }
        return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
    }

    private onCompletion(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        s.i(application, "");
        s.i(getsdkreferencenumber, "");
        this.getDeviceData = getsdkreferencenumber;
    }
}
