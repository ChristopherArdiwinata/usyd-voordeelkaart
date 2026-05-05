package atd.c;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import atd.n.getSDKReferenceNumber;
import atd.z.getSDKAppID;
import com.adyen.threeds2.R;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\b \u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/adyen/threeds2/internal/api/challenge/model/MessageRequest;", "Lcom/adyen/threeds2/internal/api/json/JsonSerializable;", "Lcom/adyen/threeds2/internal/api/challenge/model/type/MessageType;", "messageType", "Lcom/adyen/threeds2/internal/result/models/TransactionIdentifiers;", "transactionIdentifiers", "Lcom/adyen/threeds2/internal/util/DestroyableString;", "messageVersion", "threeDSRequestorAppURL", "<init>", "(Lcom/adyen/threeds2/internal/api/challenge/model/type/MessageType;Lcom/adyen/threeds2/internal/result/models/TransactionIdentifiers;Lcom/adyen/threeds2/internal/util/DestroyableString;Lcom/adyen/threeds2/internal/util/DestroyableString;)V", "", "requiresEncryption", "()Z", "Lorg/json/JSONObject;", "serialize", "()Lorg/json/JSONObject;", "Ll30/j0;", "clear", "()V", "Lcom/adyen/threeds2/internal/api/challenge/model/type/MessageType;", "getMessageType", "()Lcom/adyen/threeds2/internal/api/challenge/model/type/MessageType;", "setMessageType", "(Lcom/adyen/threeds2/internal/api/challenge/model/type/MessageType;)V", "Lcom/adyen/threeds2/internal/result/models/TransactionIdentifiers;", "getTransactionIdentifiers", "()Lcom/adyen/threeds2/internal/result/models/TransactionIdentifiers;", "Lcom/adyen/threeds2/internal/util/DestroyableString;", "getMessageVersion", "()Lcom/adyen/threeds2/internal/util/DestroyableString;", "getThreeDSRequestorAppURL", "", "sdkCounterStoA", "I", "getSdkCounterStoA", "()I", "setSdkCounterStoA", "(I)V", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class ChallengeResultCancelled implements atd.i.getDeviceData {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static int ChallengeResult;
    private static int getMessageVersion;
    private static int[] getSDKEphemeralPublicKey;
    private final atd.bc.AuthenticationRequestParameters AuthenticationRequestParameters;
    private atd.h.getSDKAppID getDeviceData;
    private int getSDKAppID;
    private final atd.bc.AuthenticationRequestParameters getSDKReferenceNumber;
    private final atd.ao.getSDKReferenceNumber getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$f(short r7, short r8, byte r9) {
        /*
            int r9 = r9 + 112
            byte[] r0 = atd.c.ChallengeResultCancelled.$$d
            int r7 = r7 * 4
            int r7 = 1 - r7
            int r8 = r8 * 2
            int r8 = r8 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r9 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2b
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r8 = -r8
            int r8 = r8 + r0
            int r9 = r9 + 1
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.c.ChallengeResultCancelled.$$f(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getMessageVersion = 0;
        ChallengeResult = 1;
        getSDKEphemeralPublicKey = new int[]{1428262614, -918067173, -161292594, -588669186, -1963730902, -795845218, -1333095275, -1596608351, -831339296, -951796196, -984841863, -1291973625, -306297129, -1786734918, 2018769163, -527524798, -1227368839, -948817615};
    }

    public ChallengeResultCancelled(atd.h.getSDKAppID getsdkappid, atd.ao.getSDKReferenceNumber getsdkreferencenumber, atd.bc.AuthenticationRequestParameters authenticationRequestParameters, atd.bc.AuthenticationRequestParameters authenticationRequestParameters2) {
        s.i(getsdkreferencenumber, "");
        s.i(authenticationRequestParameters, "");
        this.getDeviceData = getsdkappid;
        this.getSDKTransactionID = getsdkreferencenumber;
        this.getSDKReferenceNumber = authenticationRequestParameters;
        this.AuthenticationRequestParameters = authenticationRequestParameters2;
    }

    private static void c(int[] iArr, int i11, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        int i12;
        char[] cArr;
        int i13;
        int i14;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr2 = new char[4];
        int i15 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr3 = getSDKEphemeralPublicKey;
        int i16 = -1667528016;
        Class cls = Integer.TYPE;
        int i17 = 0;
        if (iArr3 != null) {
            $10 = ($11 + R.styleable.AppCompatTheme_windowActionModeOverlay) % 128;
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            int i18 = 0;
            while (i18 < length2) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i18])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i16);
                    if (sDKTransactionID == null) {
                        i14 = i16;
                        i13 = i15;
                        byte b11 = (byte) i17;
                        byte b12 = b11;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(View.getDefaultSize(i17, i17) + 2223, (char) (53071 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 21 - Color.argb(i17, i17, i17, i17), 1089703072, false, $$f(b11, b12, (byte) (b12 + 2)), new Class[]{cls});
                    } else {
                        i13 = i15;
                        i14 = i16;
                    }
                    iArr4[i18] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    i18++;
                    $11 = ($10 + 87) % 128;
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
            iArr3 = iArr4;
        }
        int i19 = i15;
        int i21 = i16;
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = getSDKEphemeralPublicKey;
        if (iArr6 != null) {
            int i22 = $11;
            int i23 = i22 + 39;
            $10 = i23 % 128;
            if (i23 % 2 != 0) {
                length = iArr6.length;
                iArr2 = new int[length];
                i12 = 1;
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
                i12 = 0;
            }
            $10 = (i22 + R.styleable.AppCompatTheme_windowActionModeOverlay) % 128;
            while (i12 < length) {
                $11 = ($10 + R.styleable.AppCompatTheme_windowFixedWidthMinor) % 128;
                Object[] objArr3 = {Integer.valueOf(iArr6[i12])};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i21);
                if (sDKTransactionID2 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    cArr = cArr2;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2223, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 53069), 21 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 1089703072, false, $$f(b13, b14, (byte) (b14 + 2)), new Class[]{cls});
                } else {
                    cArr = cArr2;
                }
                iArr2[i12] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                i12++;
                cArr2 = cArr;
            }
            iArr6 = iArr2;
        }
        char[] cArr4 = cArr2;
        char c11 = 0;
        System.arraycopy(iArr6, 0, iArr5, 0, length3);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i24 = getmessageversion.getSDKAppID;
            if (i24 >= iArr.length) {
                objArr[0] = new String(cArr3, 0, i11);
                return;
            }
            int i25 = iArr[i24];
            char c12 = (char) (i25 >> 16);
            cArr4[c11] = c12;
            char c13 = (char) i25;
            cArr4[1] = c13;
            char c14 = (char) (iArr[i24 + 1] >> 16);
            cArr4[i19] = c14;
            char c15 = (char) iArr[i24 + 1];
            cArr4[3] = c15;
            getmessageversion.getDeviceData = (c12 << 16) + c13;
            getmessageversion.AuthenticationRequestParameters = (c14 << 16) + c15;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            for (int i26 = 0; i26 < 16; i26++) {
                int i27 = getmessageversion.getDeviceData ^ iArr5[i26];
                getmessageversion.getDeviceData = i27;
                int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i27);
                Object[] objArr4 = new Object[4];
                objArr4[3] = getmessageversion;
                objArr4[i19] = getmessageversion;
                objArr4[1] = Integer.valueOf(sDKReferenceNumber);
                objArr4[0] = getmessageversion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID3 == null) {
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(2386 - Color.blue(0), (char) KeyEvent.normalizeMetaState(0), 19 - View.getDefaultSize(0, 0), -2040903174, false, $$f(b15, b16, b16), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
            }
            int i28 = getmessageversion.getDeviceData;
            int i29 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i29;
            getmessageversion.AuthenticationRequestParameters = i28;
            int i31 = i28 ^ iArr5[16];
            getmessageversion.AuthenticationRequestParameters = i31;
            int i32 = i29 ^ iArr5[17];
            getmessageversion.getDeviceData = i32;
            cArr4[0] = (char) (i32 >>> 16);
            cArr4[1] = (char) i32;
            cArr4[i19] = (char) (i31 >>> 16);
            cArr4[3] = (char) i31;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            int i33 = getmessageversion.getSDKAppID;
            cArr3[i33 * 2] = cArr4[0];
            cArr3[(i33 * 2) + 1] = cArr4[1];
            cArr3[(i33 * 2) + 2] = cArr4[i19];
            cArr3[(i33 * 2) + 3] = cArr4[3];
            int i34 = i19;
            Object[] objArr5 = new Object[i34];
            objArr5[1] = getmessageversion;
            objArr5[0] = getmessageversion;
            Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID4 == null) {
                byte b17 = (byte) 0;
                byte b18 = b17;
                sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(1861 - (KeyEvent.getMaxKeyCode() >> 16), (char) (ViewConfiguration.getPressedStateDuration() >> 16), View.MeasureSpec.makeMeasureSpec(0, 0) + 40, -562771681, false, $$f(b17, b18, (byte) (b18 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID4).invoke(null, objArr5);
            i19 = i34;
            c11 = 0;
        }
    }

    static void init$0() {
        $$d = new byte[]{7, 12, 52, -54};
        $$e = 105;
    }

    @Override // atd.i.getDeviceData
    public JSONObject AuthenticationRequestParameters() throws Throwable {
        String strAuthenticationRequestParameters;
        JSONObject jSONObject = new JSONObject();
        String sDKReferenceNumber = atd.am.getSDKReferenceNumber.MESSAGE_TYPE.getSDKReferenceNumber();
        atd.h.getSDKAppID getsdkappid = this.getDeviceData;
        String str = null;
        if (getsdkappid != null) {
            getMessageVersion = (ChallengeResult + 5) % 128;
            strAuthenticationRequestParameters = getsdkappid.AuthenticationRequestParameters();
        } else {
            strAuthenticationRequestParameters = null;
        }
        jSONObject.put(sDKReferenceNumber, strAuthenticationRequestParameters);
        jSONObject.put(atd.am.getSDKReferenceNumber.MESSAGE_VERSION.getSDKReferenceNumber(), (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{this.getSDKReferenceNumber}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID()));
        String sDKReferenceNumber2 = atd.am.getSDKReferenceNumber.THREEDS_SERVER_TRANSACTION_ID.getSDKReferenceNumber();
        Object[] objArr = {this.getSDKTransactionID};
        jSONObject.put(sDKReferenceNumber2, (String) atd.ao.getSDKReferenceNumber.getSDKAppID(getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), -1801278926, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), 1801278928, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), objArr));
        String sDKReferenceNumber3 = atd.am.getSDKReferenceNumber.ACS_TRANSACTION_ID.getSDKReferenceNumber();
        Object[] objArr2 = {this.getSDKTransactionID};
        jSONObject.put(sDKReferenceNumber3, (String) atd.ao.getSDKReferenceNumber.getSDKAppID(getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), 284769600, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), -284769596, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), objArr2));
        String sDKReferenceNumber4 = atd.am.getSDKReferenceNumber.SDK_TRANSACTION_ID.getSDKReferenceNumber();
        Object[] objArr3 = {this.getSDKTransactionID};
        jSONObject.put(sDKReferenceNumber4, (String) atd.ao.getSDKReferenceNumber.getSDKAppID(getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), 2021838210, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), -2021838209, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), objArr3));
        String sDKReferenceNumber5 = atd.am.getSDKReferenceNumber.SDK_COUNTER_A_TO_S.getSDKReferenceNumber();
        t0 t0Var = t0.f45130a;
        Locale locale = Locale.ROOT;
        Object[] objArr4 = new Object[1];
        c(new int[]{54745605, -1705145450}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 3, objArr4);
        String str2 = String.format(locale, ((String) objArr4[0]).intern(), Arrays.copyOf(new Object[]{Integer.valueOf(this.getSDKAppID)}, 1));
        s.h(str2, "");
        jSONObject.put(sDKReferenceNumber5, str2);
        String sDKReferenceNumber6 = atd.am.getSDKReferenceNumber.THREEDS_REQUESTOR_APP_URL.getSDKReferenceNumber();
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters = this.AuthenticationRequestParameters;
        if (authenticationRequestParameters != null) {
            ChallengeResult = (getMessageVersion + 81) % 128;
            str = (String) atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, getSDKAppID.getSDKTransactionID.getSDKAppID(), new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        }
        jSONObject.putOpt(sDKReferenceNumber6, str);
        return jSONObject;
    }

    public final int BuildConfig() {
        int i11;
        int i12 = getMessageVersion + 75;
        int i13 = i12 % 128;
        ChallengeResult = i13;
        if (i12 % 2 == 0) {
            i11 = this.getSDKAppID;
            int i14 = 35 / 0;
        } else {
            i11 = this.getSDKAppID;
        }
        int i15 = i13 + 111;
        getMessageVersion = i15 % 128;
        if (i15 % 2 != 0) {
            int i16 = 89 / 0;
        }
        return i11;
    }

    public final atd.ao.getSDKReferenceNumber ChallengeResultCancelled() {
        atd.ao.getSDKReferenceNumber getsdkreferencenumber;
        int i11 = ChallengeResult;
        int i12 = i11 + 77;
        getMessageVersion = i12 % 128;
        if (i12 % 2 != 0) {
            getsdkreferencenumber = this.getSDKTransactionID;
            int i13 = 2 / 0;
        } else {
            getsdkreferencenumber = this.getSDKTransactionID;
        }
        getMessageVersion = (i11 + 25) % 128;
        return getsdkreferencenumber;
    }

    public final atd.bc.AuthenticationRequestParameters getMessageVersion() {
        int i11 = ChallengeResult;
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters = this.getSDKReferenceNumber;
        int i12 = i11 + 9;
        getMessageVersion = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 41 / 0;
        }
        return authenticationRequestParameters;
    }

    public final atd.h.getSDKAppID getSDKAppID() {
        atd.h.getSDKAppID getsdkappid;
        int i11 = ChallengeResult + R.styleable.AppCompatTheme_windowActionBar;
        int i12 = i11 % 128;
        getMessageVersion = i12;
        if (i11 % 2 != 0) {
            getsdkappid = this.getDeviceData;
            int i13 = 99 / 0;
        } else {
            getsdkappid = this.getDeviceData;
        }
        ChallengeResult = (i12 + 109) % 128;
        return getsdkappid;
    }

    public final atd.bc.AuthenticationRequestParameters getSDKEphemeralPublicKey() {
        int i11 = (ChallengeResult + 37) % 128;
        getMessageVersion = i11;
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters = this.AuthenticationRequestParameters;
        int i12 = i11 + 33;
        ChallengeResult = i12 % 128;
        if (i12 % 2 != 0) {
            return authenticationRequestParameters;
        }
        throw null;
    }

    public void getSDKReferenceNumber() throws atd.bc.getSDKTransactionID {
        getMessageVersion = (ChallengeResult + 1) % 128;
        this.getDeviceData = null;
        Object[] objArr = {this.getSDKTransactionID};
        int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
        atd.ao.getSDKReferenceNumber.getSDKAppID(sDKReferenceNumber, 1724941056, getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), -1724941056, sDKReferenceNumber2, objArr);
        Object[] objArr2 = {this.getSDKReferenceNumber};
        atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, getSDKAppID.getSDKTransactionID.getSDKAppID(), objArr2, getSDKAppID.getSDKTransactionID.getSDKAppID(), getSDKAppID.getSDKTransactionID.getSDKAppID());
        this.getSDKAppID = 0;
        atd.bc.AuthenticationRequestParameters authenticationRequestParameters = this.AuthenticationRequestParameters;
        if (authenticationRequestParameters != null) {
            ChallengeResult = (getMessageVersion + 43) % 128;
            int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
            int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
            atd.bc.AuthenticationRequestParameters.getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, sDKAppID, new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
            int i11 = getMessageVersion + 45;
            ChallengeResult = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
        }
    }

    public final void getSDKTransactionID(int i11) {
        int i12 = getMessageVersion + 105;
        ChallengeResult = i12 % 128;
        int i13 = i12 % 2;
        this.getSDKAppID = i11;
        if (i13 == 0) {
            int i14 = 86 / 0;
        }
    }

    public abstract boolean getSDKTransactionID();
}
