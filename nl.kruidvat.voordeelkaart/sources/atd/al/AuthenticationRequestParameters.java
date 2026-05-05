package atd.al;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.telephony.cdma.CdmaCellLocation;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import atd.aj.getMessageVersion;
import atd.am.getSDKEphemeralPublicKey;
import atd.bc.ChallengeResultTimeout;
import atd.e.ChallengeResult;
import java.lang.reflect.Method;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthenticationRequestParameters extends getMessageVersion {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int getSDKAppID;
    private static int[] getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private atd.ai.getSDKAppID AuthenticationRequestParameters;
    private List<X509Certificate> getDeviceData;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(byte r6, int r7, int r8) {
        /*
            int r7 = r7 + 112
            int r8 = r8 + 4
            byte[] r0 = atd.al.AuthenticationRequestParameters.$$a
            int r6 = r6 * 3
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2d
        L15:
            r3 = r2
        L16:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r7 = -r7
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.al.AuthenticationRequestParameters.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKTransactionID = 0;
        getSDKAppID = 1;
        getSDKReferenceNumber = new int[]{573404796, -1478785467, 1516023186, 220803106, -503585148, -749108427, 340750905, 1002512240, -589953732, -540032092, -1407458295, 383960140, -19639300, -74385662, 510517974, 613623136, -1711875114, 2077837418};
    }

    AuthenticationRequestParameters(String str, List<atd.ai.getSDKAppID> list) throws atd.ac.getSDKAppID {
        super(str, getSDKEphemeralPublicKey.JWS_HEADER_NOT_BASE64URL_ENCODED);
        try {
            JSONObject messageVersion = getMessageVersion();
            Object[] objArr = new Object[1];
            a(new int[]{-234465509, -365772506}, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3, objArr);
            this.AuthenticationRequestParameters = atd.ai.AuthenticationRequestParameters.getDeviceData(messageVersion.getString(((String) objArr[0]).intern()), list);
            this.getDeviceData = new ArrayList();
            Object[] objArr2 = new Object[1];
            a(new int[]{-359732830, -1463853065}, 3 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr2);
            JSONArray jSONArray = messageVersion.getJSONArray(((String) objArr2[0]).intern());
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                this.getDeviceData.add(atd.aj.getSDKEphemeralPublicKey.getSDKTransactionID(jSONArray.getString(i11)));
            }
        } catch (CertificateException | JSONException unused) {
            throw atd.aa.getSDKReferenceNumber.CRYPTO_FAILURE.AuthenticationRequestParameters();
        }
    }

    private static void a(int[] iArr, int i11, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        int i12;
        char[] cArr;
        int i13;
        int i14;
        int i15;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr2 = new char[4];
        int i16 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr3 = getSDKReferenceNumber;
        Class cls = Integer.TYPE;
        int i17 = 16;
        int i18 = 0;
        if (iArr3 != null) {
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            $10 = ($11 + 111) % 128;
            int i19 = 0;
            while (i19 < length2) {
                int i21 = $11 + 91;
                $10 = i21 % 128;
                if (i21 % i16 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr3[i19])};
                        Object sDKTransactionID = ChallengeResult.getSDKTransactionID(-1667528016);
                        if (sDKTransactionID == null) {
                            i13 = i16;
                            byte b11 = (byte) i18;
                            i14 = i17;
                            byte b12 = (byte) (b11 + 2);
                            i15 = i18;
                            sDKTransactionID = ChallengeResult.getDeviceData(2223 - (ViewConfiguration.getTapTimeout() >> i17), (char) (53070 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), ((byte) KeyEvent.getModifierMetaStateMask()) + 22, 1089703072, false, $$c(b11, b12, (byte) (b12 - 3)), new Class[]{cls});
                        } else {
                            i13 = i16;
                            i14 = i17;
                            i15 = i18;
                        }
                        iArr4[i19] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                        i19 <<= 1;
                        i16 = i13;
                        i17 = i14;
                        i18 = i15;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    int i22 = i16;
                    int i23 = i17;
                    int i24 = i18;
                    Object[] objArr3 = {Integer.valueOf(iArr3[i19])};
                    Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID2 == null) {
                        byte b13 = (byte) i24;
                        byte b14 = (byte) (b13 + 2);
                        sDKTransactionID2 = ChallengeResult.getDeviceData(KeyEvent.keyCodeFromString("") + 2223, (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(i24) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i24) == 0.0d ? 0 : -1)) + 53070), 21 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 1089703072, false, $$c(b13, b14, (byte) (b14 - 3)), new Class[]{cls});
                    }
                    iArr4[i19] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    i19++;
                    i16 = i22;
                    i17 = i23;
                    i18 = 0;
                }
            }
            iArr3 = iArr4;
        }
        int i25 = i16;
        int i26 = i17;
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = getSDKReferenceNumber;
        if (iArr6 != null) {
            int i27 = $11 + 55;
            $10 = i27 % 128;
            if (i27 % 2 != 0) {
                length = iArr6.length;
                iArr2 = new int[length];
                i12 = 1;
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
                i12 = 0;
            }
            while (i12 < length) {
                Object[] objArr4 = {Integer.valueOf(iArr6[i12])};
                Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(-1667528016);
                if (sDKTransactionID3 == null) {
                    byte b15 = (byte) 0;
                    byte b16 = (byte) (b15 + 2);
                    cArr = cArr2;
                    sDKTransactionID3 = ChallengeResult.getDeviceData(2223 - Color.argb(0, 0, 0, 0), (char) (53070 - (ViewConfiguration.getWindowTouchSlop() >> 8)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 20, 1089703072, false, $$c(b15, b16, (byte) (b16 - 3)), new Class[]{cls});
                } else {
                    cArr = cArr2;
                }
                iArr2[i12] = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                i12++;
                cArr2 = cArr;
            }
            iArr6 = iArr2;
        }
        char[] cArr4 = cArr2;
        System.arraycopy(iArr6, 0, iArr5, 0, length3);
        getmessageversion.getSDKAppID = 0;
        $10 = ($11 + 101) % 128;
        while (true) {
            int i28 = getmessageversion.getSDKAppID;
            if (i28 >= iArr.length) {
                objArr[0] = new String(cArr3, 0, i11);
                return;
            }
            int i29 = iArr[i28];
            char c11 = (char) (i29 >> 16);
            cArr4[0] = c11;
            char c12 = (char) i29;
            cArr4[1] = c12;
            char c13 = (char) (iArr[i28 + 1] >> 16);
            cArr4[i25] = c13;
            char c14 = (char) iArr[i28 + 1];
            cArr4[3] = c14;
            getmessageversion.getDeviceData = (c11 << 16) + c12;
            getmessageversion.AuthenticationRequestParameters = (c13 << 16) + c14;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            int i31 = 0;
            while (i31 < i26) {
                int i32 = getmessageversion.getDeviceData ^ iArr5[i31];
                getmessageversion.getDeviceData = i32;
                int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i32);
                Object[] objArr5 = new Object[4];
                objArr5[3] = getmessageversion;
                objArr5[i25] = getmessageversion;
                objArr5[1] = Integer.valueOf(sDKReferenceNumber);
                objArr5[0] = getmessageversion;
                Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID4 == null) {
                    byte b17 = (byte) 0;
                    byte b18 = b17;
                    sDKTransactionID4 = ChallengeResult.getDeviceData((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2386, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), View.resolveSizeAndState(0, 0, 0) + 19, -2040903174, false, $$c(b17, b18, (byte) (b18 - 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
                i31++;
                i26 = 16;
            }
            int i33 = getmessageversion.getDeviceData;
            int i34 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i34;
            getmessageversion.AuthenticationRequestParameters = i33;
            i26 = 16;
            int i35 = i33 ^ iArr5[16];
            getmessageversion.AuthenticationRequestParameters = i35;
            int i36 = i34 ^ iArr5[17];
            getmessageversion.getDeviceData = i36;
            cArr4[0] = (char) (i36 >>> 16);
            cArr4[1] = (char) i36;
            cArr4[i25] = (char) (i35 >>> 16);
            cArr4[3] = (char) i35;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            int i37 = getmessageversion.getSDKAppID;
            cArr3[i37 * 2] = cArr4[0];
            cArr3[(i37 * 2) + 1] = cArr4[1];
            cArr3[(i37 * 2) + 2] = cArr4[i25];
            cArr3[(i37 * 2) + 3] = cArr4[3];
            int i38 = i25;
            Object[] objArr6 = new Object[i38];
            objArr6[1] = getmessageversion;
            objArr6[0] = getmessageversion;
            Object sDKTransactionID5 = ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID5 == null) {
                byte b19 = (byte) 0;
                byte b21 = (byte) (b19 + 1);
                sDKTransactionID5 = ChallengeResult.getDeviceData(1861 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 39 - ImageFormat.getBitsPerPixel(0), -562771681, false, $$c(b19, b21, (byte) (-b21)), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID5).invoke(null, objArr6);
            i25 = i38;
        }
    }

    static void init$0() {
        $$a = new byte[]{88, -124, -103, 69};
        $$b = 86;
    }

    public final atd.ai.getSDKAppID AuthenticationRequestParameters() {
        int i11 = getSDKTransactionID;
        atd.ai.getSDKAppID getsdkappid = this.AuthenticationRequestParameters;
        int i12 = i11 + 45;
        getSDKAppID = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 64 / 0;
        }
        return getsdkappid;
    }

    public final List<X509Certificate> getDeviceData() {
        ArrayList arrayList = new ArrayList(this.getDeviceData);
        getSDKTransactionID = (getSDKAppID + 11) % 128;
        return arrayList;
    }

    @Override // atd.aj.getMessageVersion
    public final void getSDKReferenceNumber() {
        Iterator<X509Certificate> it;
        int i11 = getSDKTransactionID + 41;
        getSDKAppID = i11 % 128;
        if (i11 % 2 == 0) {
            super.getSDKReferenceNumber();
            this.AuthenticationRequestParameters = null;
            throw null;
        }
        super.getSDKReferenceNumber();
        this.AuthenticationRequestParameters = null;
        List<X509Certificate> list = this.getDeviceData;
        if (list != null) {
            int i12 = getSDKTransactionID + 29;
            getSDKAppID = i12 % 128;
            if (i12 % 2 == 0) {
                it = list.iterator();
                int i13 = 25 / 0;
            } else {
                it = list.iterator();
            }
            while (it.hasNext()) {
                ChallengeResultTimeout.getSDKTransactionID(it.next());
            }
            this.getDeviceData.clear();
            this.getDeviceData = null;
        }
        getSDKAppID = (getSDKTransactionID + 109) % 128;
    }
}
