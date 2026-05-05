package atd.x;

import android.app.Application;
import android.graphics.Color;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/secure/RttCallingMode;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "settings", "<init>", "(Landroid/app/Application;Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getTransactionStatus extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char AuthenticationRequestParameters;
    private static int ChallengeResultCancelled;
    private static char[] getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getSDKReferenceNumber;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/secure/RttCallingMode$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKTransactionID {
        public static int getDeviceData;
        public static int getSDKAppID;

        private getSDKTransactionID() {
        }

        public static int getSDKTransactionID() {
            int i11 = getSDKAppID;
            int i12 = i11 % 5232821;
            getSDKAppID = i11 + 1;
            if (i12 != 0) {
                return getDeviceData;
            }
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            getDeviceData = iFreeMemory;
            return iFreeMemory;
        }

        public /* synthetic */ getSDKTransactionID(byte b11) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$d(int r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 4
            int r0 = r6 + 1
            byte[] r1 = atd.x.getTransactionStatus.$$a
            int r7 = r7 + 65
            int r8 = r8 * 3
            int r8 = 3 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2b
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r8 = r8 + 1
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r3
            r3 = r5
        L2b:
            int r7 = r7 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.getTransactionStatus.$$d(int, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        ChallengeResultCancelled = 0;
        getMessageVersion = 1;
        getSDKAppID = 0;
        getSDKTransactionID = 1;
        getSDKTransactionID();
        ViewConfiguration.getFadingEdgeLength();
        KeyEvent.getMaxKeyCode();
        new getSDKTransactionID((byte) 0);
        getMessageVersion = (ChallengeResultCancelled + 31) % 128;
    }

    public /* synthetic */ getTransactionStatus(Application application) {
        this(application, new atd.t.getSDKTransactionID(application));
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
        int i15 = ($11 + R.styleable.AppCompatTheme_tooltipFrameBackground) % 128;
        $10 = i15;
        char c16 = 2;
        if (str != null) {
            int i16 = i15 + 99;
            $11 = i16 % 128;
            if (i16 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        atd.bb.ChallengeResultKt challengeResultKt = new atd.bb.ChallengeResultKt();
        char[] cArr2 = getDeviceData;
        Class cls = Integer.TYPE;
        int i17 = -317146529;
        char c17 = '0';
        int i18 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            $10 = ($11 + 45) % 128;
            int i19 = 0;
            while (i19 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i19])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i17);
                    if (sDKTransactionID == null) {
                        c15 = c16;
                        byte b12 = (byte) 0;
                        i14 = i17;
                        byte b13 = b12;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData((-16775058) - Color.rgb(0, 0, 0), (char) (ViewConfiguration.getPressedStateDuration() >> 16), 35 - TextUtils.indexOf("", c17, 0), 829471823, false, $$d(b12, b13, b13), new Class[]{cls});
                    } else {
                        c15 = c16;
                        i14 = i17;
                    }
                    cArr3[i19] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i19++;
                    i17 = i14;
                    c16 = c15;
                    c17 = '0';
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
        char c18 = c16;
        int i21 = i17;
        Object[] objArr3 = {Integer.valueOf(AuthenticationRequestParameters)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i21);
        if (sDKTransactionID2 == null) {
            byte b14 = (byte) 0;
            byte b15 = b14;
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 2158, (char) View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 36, 829471823, false, $$d(b14, b15, b15), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i11];
        if (i11 % 2 != 0) {
            int i22 = $11 + 95;
            $10 = i22 % 128;
            if (i22 % 2 != 0) {
                i12 = i11 + 127;
                cArr4[i12] = (char) (cArr[i12] + b11);
            } else {
                i12 = i11 - 1;
                cArr4[i12] = (char) (cArr[i12] - b11);
            }
        } else {
            i12 = i11;
        }
        char c19 = 1;
        if (i12 > 1) {
            challengeResultKt.getSDKReferenceNumber = 0;
            while (true) {
                int i23 = challengeResultKt.getSDKReferenceNumber;
                if (i23 >= i12) {
                    break;
                }
                char c21 = cArr[i23];
                challengeResultKt.getDeviceData = c21;
                char c22 = cArr[i23 + 1];
                challengeResultKt.getSDKAppID = c22;
                if (c21 == c22) {
                    cArr4[i23] = (char) (c21 - b11);
                    cArr4[i23 + 1] = (char) (c22 - b11);
                    c11 = c19;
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
                    objArr4[c19] = challengeResultKt;
                    objArr4[i18] = challengeResultKt;
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                    if (sDKTransactionID3 == null) {
                        c11 = c19;
                        int i24 = 1257 - (ExpandableListView.getPackedPositionForChild(i18, i18) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i18, i18) == 0L ? 0 : -1));
                        c12 = '\n';
                        c13 = '\t';
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', i18, i18) + 34415);
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0', i18, i18) + 42;
                        byte b16 = (byte) i18;
                        c14 = 7;
                        byte b17 = (byte) (b16 + 2);
                        i13 = i18;
                        String str$$d = $$d(b16, b17, (byte) (b17 - 2));
                        Class cls2 = Integer.TYPE;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(i24, cIndexOf, iLastIndexOf, -307955329, false, str$$d, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    } else {
                        c11 = c19;
                        i13 = i18;
                        c12 = '\n';
                        c13 = '\t';
                        c14 = 7;
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    int i25 = challengeResultKt.ChallengeResultCancelled;
                    if (iIntValue == i25) {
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
                        objArr5[i13] = challengeResultKt;
                        Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                        if (sDKTransactionID4 == null) {
                            int i26 = 2224 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                            int i27 = i13;
                            char c23 = (char) (53069 - (ExpandableListView.getPackedPositionForChild(i27, i27) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i27, i27) == 0L ? 0 : -1)));
                            int iLastIndexOf2 = TextUtils.lastIndexOf("", '0', i27, i27) + 22;
                            byte b18 = (byte) i27;
                            String str$$d2 = $$d(b18, (byte) (b18 | 57), b18);
                            Class cls3 = Integer.TYPE;
                            sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(i26, c23, iLastIndexOf2, 246098488, false, str$$d2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                        int i28 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                        int i29 = challengeResultKt.getSDKReferenceNumber;
                        cArr4[i29] = cArr2[iIntValue2];
                        cArr4[i29 + 1] = cArr2[i28];
                    } else {
                        int i31 = challengeResultKt.AuthenticationRequestParameters;
                        int i32 = challengeResultKt.getSDKTransactionID;
                        if (i31 == i32) {
                            int i33 = ((challengeResultKt.getMessageVersion + cCharValue) - 1) % cCharValue;
                            challengeResultKt.getMessageVersion = i33;
                            int i34 = ((i25 + cCharValue) - 1) % cCharValue;
                            challengeResultKt.ChallengeResultCancelled = i34;
                            int i35 = (i32 * cCharValue) + i34;
                            int i36 = challengeResultKt.getSDKReferenceNumber;
                            cArr4[i36] = cArr2[(i31 * cCharValue) + i33];
                            cArr4[i36 + 1] = cArr2[i35];
                        } else {
                            int i37 = (i31 * cCharValue) + i25;
                            int i38 = (i32 * cCharValue) + challengeResultKt.getMessageVersion;
                            int i39 = challengeResultKt.getSDKReferenceNumber;
                            cArr4[i39] = cArr2[i37];
                            cArr4[i39 + 1] = cArr2[i38];
                        }
                    }
                }
                challengeResultKt.getSDKReferenceNumber += 2;
                c19 = c11;
                i18 = 0;
            }
        }
        for (int i41 = 0; i41 < i11; i41++) {
            cArr4[i41] = (char) (cArr4[i41] ^ 13722);
        }
        String str2 = new String(cArr4);
        $10 = ($11 + 95) % 128;
        objArr[0] = str2;
    }

    static void getSDKTransactionID() {
        getDeviceData = new char[]{30887, 31582, 31583, 30881, 30895, 30967, 30900, 30873, 30963, 30966, 31581, 30888, 30882, 30891, 31580, 30880, 30890, 31576, 31577, 30898, 30883, 31578, 30885, 30855, 30889};
        AuthenticationRequestParameters = (char) 19801;
    }

    static void init$0() {
        $$a = new byte[]{46, -100, -124, -10};
        $$b = R.styleable.AppCompatTheme_windowActionBar;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        Boolean sDKTransactionID;
        getSDKAppID = (getSDKTransactionID + 79) % 128;
        if (Build.VERSION.SDK_INT >= 28) {
            atd.t.getSDKReferenceNumber getsdkreferencenumber = this.getSDKReferenceNumber;
            Object[] objArr = new Object[1];
            b(16 - (ViewConfiguration.getJumpTapTimeout() >> 16), (byte) (99 - Gravity.getAbsoluteGravity(0, 0)), "\t\u0010\u0011\t\u0014\u0002㙙㙙\u0001\u000e\u0002\b\u000e\u0017\n\u0016", objArr);
            String strAuthenticationRequestParameters = getsdkreferencenumber.AuthenticationRequestParameters(((String) objArr[0]).intern());
            return (strAuthenticationRequestParameters == null || (sDKTransactionID = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKAppID.getSDKTransactionID(strAuthenticationRequestParameters)) == null) ? new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK) : DeviceParameterResult.Success.BooleanValue.m11boximpl(DeviceParameterResult.Success.BooleanValue.m12constructorimpl(sDKTransactionID.booleanValue()));
        }
        DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        int i11 = getSDKTransactionID + 13;
        getSDKAppID = i11 % 128;
        if (i11 % 2 == 0) {
            return failure;
        }
        throw null;
    }

    private getTransactionStatus(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        s.i(application, "");
        s.i(getsdkreferencenumber, "");
        this.getSDKReferenceNumber = getsdkreferencenumber;
    }
}
