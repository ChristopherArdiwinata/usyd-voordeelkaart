package atd.p;

import android.app.Application;
import android.graphics.Color;
import android.os.Process;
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
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/global/HttpProxy;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "settings", "<init>", "(Landroid/app/Application;Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ChallengeResultError extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int ChallengeResultCancelled;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int[] getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/global/HttpProxy$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b11) {
            this();
        }
    }

    private static String $$d(int i11, byte b11, int i12) {
        byte[] bArr = $$a;
        int i13 = 114 - b11;
        int i14 = (i11 * 2) + 4;
        int i15 = i12 * 4;
        byte[] bArr2 = new byte[1 - i15];
        int i16 = 0 - i15;
        int i17 = -1;
        if (bArr == null) {
            i13 = (-i14) + i13;
            i14++;
            bArr = bArr;
            i17 = -1;
        }
        while (true) {
            int i18 = i17 + 1;
            bArr2[i18] = (byte) i13;
            if (i18 == i16) {
                return new String(bArr2, 0);
            }
            int i19 = i13;
            byte[] bArr3 = bArr;
            i13 = (-bArr[i14]) + i19;
            i14++;
            bArr = bArr3;
            i17 = i18;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        ChallengeResultCancelled = 1;
        getSDKReferenceNumber = 0;
        AuthenticationRequestParameters = 1;
        getSDKTransactionID();
        ExpandableListView.getPackedPositionForChild(0, 0);
        new AuthenticationRequestParameters((byte) 0);
        ChallengeResultCancelled = (getSDKAppID + 49) % 128;
    }

    public /* synthetic */ ChallengeResultError(Application application) {
        this(application, new atd.t.getSDKAppID(application));
    }

    private static void b(int[] iArr, int i11, Object[] objArr) throws Throwable {
        int i12;
        char c11;
        char[] cArr;
        int[] iArr2;
        int i13;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr2 = new char[4];
        int i14 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr3 = getSDKTransactionID;
        Class cls = Integer.TYPE;
        int i15 = 16;
        int i16 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i17 = 0;
            i12 = 53070;
            while (i17 < length) {
                int i18 = $11 + 5;
                int i19 = i14;
                $10 = i18 % 128;
                if (i18 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr3[i17])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                        if (sDKTransactionID == null) {
                            i13 = i15;
                            byte b11 = (byte) i16;
                            byte b12 = b11;
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData(TextUtils.getTrimmedLength("") + 2223, (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 53070), 21 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1089703072, false, $$d(b11, b12, b12), new Class[]{cls});
                        } else {
                            i13 = i15;
                        }
                        iArr4[i17] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    i13 = i15;
                    int i21 = i16;
                    Object[] objArr3 = {Integer.valueOf(iArr3[i17])};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID2 == null) {
                        byte b13 = (byte) i21;
                        byte b14 = b13;
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(View.MeasureSpec.getMode(i21) + 2223, (char) (Color.red(i21) + 53070), (Process.myTid() >> 22) + 21, 1089703072, false, $$d(b13, b14, b14), new Class[]{cls});
                    }
                    iArr4[i17] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    i17++;
                }
                $11 = ($10 + 83) % 128;
                i14 = i19;
                i15 = i13;
                i16 = 0;
            }
            iArr3 = iArr4;
        } else {
            i12 = 53070;
        }
        int i22 = i14;
        int i23 = i15;
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = getSDKTransactionID;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i24 = 0;
            while (i24 < length3) {
                int i25 = $10 + 69;
                $11 = i25 % 128;
                if (i25 % 2 == 0) {
                    Object[] objArr4 = {Integer.valueOf(iArr6[i24])};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID3 == null) {
                        cArr = cArr2;
                        byte b15 = (byte) 0;
                        byte b16 = b15;
                        iArr2 = iArr6;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getLongPressTimeout() >> 16) + 2223, (char) (i12 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), TextUtils.getOffsetAfter("", 0) + 21, 1089703072, false, $$d(b15, b16, b16), new Class[]{cls});
                    } else {
                        cArr = cArr2;
                        iArr2 = iArr6;
                    }
                    iArr7[i24] = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    i24 <<= 1;
                } else {
                    cArr = cArr2;
                    iArr2 = iArr6;
                    Object[] objArr5 = {Integer.valueOf(iArr2[i24])};
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID4 == null) {
                        byte b17 = (byte) 0;
                        byte b18 = b17;
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2223 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (TextUtils.indexOf((CharSequence) "", '0') + 53071), 22 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 1089703072, false, $$d(b17, b18, b18), new Class[]{cls});
                    }
                    iArr7[i24] = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                    i24++;
                }
                cArr2 = cArr;
                iArr6 = iArr2;
            }
            iArr6 = iArr7;
        }
        char[] cArr4 = cArr2;
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i26 = getmessageversion.getSDKAppID;
            if (i26 >= iArr.length) {
                objArr[0] = new String(cArr3, 0, i11);
                return;
            }
            $11 = ($10 + 105) % 128;
            int i27 = iArr[i26];
            char c12 = (char) (i27 >> 16);
            cArr4[0] = c12;
            char c13 = (char) i27;
            char c14 = 1;
            cArr4[1] = c13;
            char c15 = (char) (iArr[i26 + 1] >> 16);
            cArr4[i22] = c15;
            char c16 = (char) iArr[i26 + 1];
            cArr4[3] = c16;
            getmessageversion.getDeviceData = (c12 << 16) + c13;
            getmessageversion.AuthenticationRequestParameters = (c15 << 16) + c16;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            $10 = ($11 + 111) % 128;
            int i28 = 0;
            while (i28 < i23) {
                int i29 = getmessageversion.getDeviceData ^ iArr5[i28];
                getmessageversion.getDeviceData = i29;
                int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i29);
                Object[] objArr6 = new Object[4];
                objArr6[3] = getmessageversion;
                objArr6[i22] = getmessageversion;
                objArr6[c14] = Integer.valueOf(sDKReferenceNumber);
                objArr6[0] = getmessageversion;
                Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID5 == null) {
                    c11 = c14;
                    byte b19 = (byte) 0;
                    byte b21 = (byte) (b19 + 2);
                    sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(2386 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), TextUtils.indexOf((CharSequence) "", '0', 0) + 20, -2040903174, false, $$d(b19, b21, (byte) (b21 - 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                } else {
                    c11 = c14;
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID5).invoke(null, objArr6)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
                i28++;
                c14 = c11;
                i23 = 16;
            }
            char c17 = c14;
            int i31 = getmessageversion.getDeviceData;
            int i32 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i32;
            getmessageversion.AuthenticationRequestParameters = i31;
            int i33 = i31 ^ iArr5[16];
            getmessageversion.AuthenticationRequestParameters = i33;
            int i34 = i32 ^ iArr5[17];
            getmessageversion.getDeviceData = i34;
            cArr4[0] = (char) (i34 >>> 16);
            cArr4[c17] = (char) i34;
            cArr4[i22] = (char) (i33 >>> 16);
            cArr4[3] = (char) i33;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            int i35 = getmessageversion.getSDKAppID;
            cArr3[i35 * 2] = cArr4[0];
            cArr3[(i35 * 2) + 1] = cArr4[c17];
            cArr3[(i35 * 2) + 2] = cArr4[i22];
            cArr3[(i35 * 2) + 3] = cArr4[3];
            int i36 = i22;
            Object[] objArr7 = new Object[i36];
            objArr7[c17] = getmessageversion;
            objArr7[0] = getmessageversion;
            Object sDKTransactionID6 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID6 == null) {
                i23 = 16;
                byte b22 = (byte) 0;
                byte b23 = (byte) (b22 + 1);
                sDKTransactionID6 = atd.e.ChallengeResult.getDeviceData(1861 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) KeyEvent.getDeadChar(0, 0), 39 - Process.getGidForName(""), -562771681, false, $$d(b22, b23, (byte) (b23 - 1)), new Class[]{Object.class, Object.class});
            } else {
                i23 = 16;
            }
            ((Method) sDKTransactionID6).invoke(null, objArr7);
            i22 = i36;
        }
    }

    static void getSDKTransactionID() {
        getSDKTransactionID = new int[]{-1307514216, 293594917, 1686470481, -1990625095, -169548852, 186135114, 369992620, -1150141835, 1377946562, 487480235, -1467610889, 515735991, -1416963950, 98920456, -383914253, -1886155694, 1321396791, -929015229};
    }

    static void init$0() {
        $$a = new byte[]{6, -26, -55, -87};
        $$b = 175;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        atd.t.getSDKReferenceNumber getsdkreferencenumber = this.getDeviceData;
        Object[] objArr = new Object[1];
        b(new int[]{149548009, 1020970703, 2053480278, -1816418065, -1055231003, 1934757472}, 10 - (KeyEvent.getMaxKeyCode() >> 16), objArr);
        String strAuthenticationRequestParameters = getsdkreferencenumber.AuthenticationRequestParameters(((String) objArr[0]).intern());
        if (strAuthenticationRequestParameters == null) {
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            int i11 = getSDKReferenceNumber + 81;
            AuthenticationRequestParameters = i11 % 128;
            if (i11 % 2 != 0) {
                return failure;
            }
            throw null;
        }
        int i12 = getSDKReferenceNumber + 59;
        AuthenticationRequestParameters = i12 % 128;
        int i13 = i12 % 2;
        DeviceParameterResult.Success.StringValue stringValueM46boximpl = DeviceParameterResult.Success.StringValue.m46boximpl(DeviceParameterResult.Success.StringValue.m47constructorimpl(strAuthenticationRequestParameters));
        if (i13 == 0) {
            int i14 = 80 / 0;
        }
        return stringValueM46boximpl;
    }

    private ChallengeResultError(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        s.i(application, "");
        s.i(getsdkreferencenumber, "");
        this.getDeviceData = getsdkreferencenumber;
    }
}
