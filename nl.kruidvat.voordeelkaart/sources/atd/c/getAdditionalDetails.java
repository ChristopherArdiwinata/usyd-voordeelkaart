package atd.c;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import atd.x.getTransactionStatus;
import atd.y.BuildConfig;
import com.adyen.threeds2.R;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import x70.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class getAdditionalDetails extends ChallengeResultError {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int[] AuthenticationRequestParameters;
    public static final Parcelable.Creator<getAdditionalDetails> CREATOR;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private List<ChallengeResultTimeout> getDeviceData;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$d(byte r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r8 = r8 * 2
            int r0 = r8 + 1
            int r7 = 114 - r7
            byte[] r1 = atd.c.getAdditionalDetails.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r7 = r6
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r6 = r6 + r1
            int r7 = r7 + 1
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.c.getAdditionalDetails.$$d(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKTransactionID = 0;
        getMessageVersion = 1;
        getSDKReferenceNumber = 0;
        getSDKAppID = 1;
        ChallengeStatusHandler();
        CREATOR = new Parcelable.Creator<getAdditionalDetails>() { // from class: atd.c.getAdditionalDetails.2
            private static int AuthenticationRequestParameters = 1;
            private static int getSDKAppID;

            private static getAdditionalDetails getDeviceData(Parcel parcel) {
                int sDKTransactionID = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID2 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID3 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                return (getAdditionalDetails) getSDKReferenceNumber(-302097691, getTransactionStatus.getSDKTransactionID.getSDKTransactionID(), 302097693, sDKTransactionID, sDKTransactionID3, new Object[]{parcel}, sDKTransactionID2);
            }

            public static /* synthetic */ Object getSDKReferenceNumber(int i11, int i12, int i13, int i14, int i15, Object[] objArr, int i16) {
                int i17 = i11 | i13 | (~i14);
                int i18 = (~((~i11) | i13)) | (~(i11 | i14));
                int i19 = (~(i14 | (~i13))) | i11;
                int i21 = i11 + i13 + i16 + ((-1069702238) * i15) + (1645725337 * i12);
                int i22 = i21 * i21;
                int i23 = ((i11 * 2084108943) - 1824784384) + (2084108943 * i13) + (i17 * (-929364622)) + (929364622 * i18) + ((-929364622) * i19) + (1154744320 * i16) + ((-1977090048) * i15) + (448004096 * i12) + (1807155200 * i22);
                int i24 = (i11 * (-999696423)) + 1136243370 + (i13 * (-999696423)) + (i17 * 830) + (i18 * (-830)) + (i19 * 830) + (i16 * (-999695593)) + (i15 * 636963214) + (i12 * (-1077364033)) + (i22 * 980484096);
                int i25 = i23 + (i24 * i24 * 1287192576);
                if (i25 == 1) {
                    int iIntValue = ((Number) objArr[0]).intValue();
                    int i26 = AuthenticationRequestParameters;
                    int i27 = i26 & 99;
                    int i28 = (i26 ^ 99) | i27;
                    int i29 = ((i27 & i28) + (i28 | i27)) % 128;
                    getSDKAppID = i29;
                    getAdditionalDetails[] getadditionaldetailsArr = new getAdditionalDetails[iIntValue];
                    int i31 = i29 & R.styleable.AppCompatTheme_windowActionModeOverlay;
                    AuthenticationRequestParameters = ((((~i31) & (i29 | R.styleable.AppCompatTheme_windowActionModeOverlay)) - (~(-(-(i31 << 1))))) - 1) % 128;
                    return getadditionaldetailsArr;
                }
                if (i25 == 2) {
                    getAdditionalDetails getadditionaldetails = new getAdditionalDetails((Parcel) objArr[0]);
                    int i32 = getSDKAppID;
                    AuthenticationRequestParameters = ((i32 ^ 63) + ((i32 & 63) << 1)) % 128;
                    return getadditionaldetails;
                }
                if (i25 == 3) {
                    return getSDKReferenceNumber(objArr);
                }
                Parcel parcel = (Parcel) objArr[1];
                AuthenticationRequestParameters = (getSDKAppID + 33) % 128;
                int sDKTransactionID = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID2 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                getAdditionalDetails getadditionaldetails2 = (getAdditionalDetails) getSDKReferenceNumber(-302097691, getTransactionStatus.getSDKTransactionID.getSDKTransactionID(), 302097693, sDKTransactionID, getTransactionStatus.getSDKTransactionID.getSDKTransactionID(), new Object[]{parcel}, sDKTransactionID2);
                int i33 = AuthenticationRequestParameters;
                getSDKAppID = (((i33 | 95) << 1) - (i33 ^ 95)) % 128;
                return getadditionaldetails2;
            }

            private static getAdditionalDetails[] getSDKTransactionID(int i11) {
                Object[] objArr = {Integer.valueOf(i11)};
                int sDKTransactionID = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID2 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                return (getAdditionalDetails[]) getSDKReferenceNumber(1121197381, getTransactionStatus.getSDKTransactionID.getSDKTransactionID(), -1121197380, sDKTransactionID, getTransactionStatus.getSDKTransactionID.getSDKTransactionID(), objArr, sDKTransactionID2);
            }

            /* JADX WARN: Type inference failed for: r8v1, types: [atd.c.getAdditionalDetails, java.lang.Object] */
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ getAdditionalDetails createFromParcel(Parcel parcel) {
                int sDKTransactionID = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID2 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID3 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                return getSDKReferenceNumber(-1522515025, getTransactionStatus.getSDKTransactionID.getSDKTransactionID(), 1522515025, sDKTransactionID, sDKTransactionID3, new Object[]{this, parcel}, sDKTransactionID2);
            }

            /* JADX WARN: Type inference failed for: r8v3, types: [atd.c.getAdditionalDetails[], java.lang.Object[]] */
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ getAdditionalDetails[] newArray(int i11) {
                Object[] objArr = {this, Integer.valueOf(i11)};
                int sDKTransactionID = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID2 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                return (Object[]) getSDKReferenceNumber(-586287672, getTransactionStatus.getSDKTransactionID.getSDKTransactionID(), 586287675, sDKTransactionID, getTransactionStatus.getSDKTransactionID.getSDKTransactionID(), objArr, sDKTransactionID2);
            }

            private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
                int iIntValue = ((Number) objArr[1]).intValue();
                int i11 = getSDKAppID;
                int i12 = i11 & 59;
                int i13 = (((i11 ^ 59) | i12) << 1) - ((i11 | 59) & (~i12));
                AuthenticationRequestParameters = i13 % 128;
                int i14 = i13 % 2;
                Object[] objArr2 = {Integer.valueOf(iIntValue)};
                int sDKTransactionID = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID2 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID3 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                int sDKTransactionID4 = getTransactionStatus.getSDKTransactionID.getSDKTransactionID();
                if (i14 != 0) {
                    return (getAdditionalDetails[]) getSDKReferenceNumber(1121197381, sDKTransactionID4, -1121197380, sDKTransactionID, sDKTransactionID3, objArr2, sDKTransactionID2);
                }
                throw null;
            }
        };
        int i11 = getMessageVersion + 53;
        getSDKTransactionID = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    getAdditionalDetails(b0 b0Var) throws Throwable {
        super(b0Var);
        int sDKReferenceNumber = BuildConfig.AuthenticationRequestParameters.getSDKReferenceNumber();
        int sDKReferenceNumber2 = BuildConfig.AuthenticationRequestParameters.getSDKReferenceNumber();
        int sDKReferenceNumber3 = BuildConfig.AuthenticationRequestParameters.getSDKReferenceNumber();
        List<ChallengeResultTimeout> list = (List) ChallengeResultTimeout.getSDKAppID(sDKReferenceNumber2, sDKReferenceNumber, -596518101, BuildConfig.AuthenticationRequestParameters.getSDKReferenceNumber(), new Object[]{b0Var}, 596518107, sDKReferenceNumber3);
        this.getDeviceData = list;
        if (list.isEmpty()) {
            Object[] objArr = new Object[1];
            c(new int[]{-1562790246, -1580200447, -691486174, 383528913, -816197183, 1391770018, -412884226, 347669002, -1539079823, -1124831572}, 20 - Color.red(0), objArr);
            throw new atd.ac.getSDKAppID(((String) objArr[0]).intern(), atd.h.getSDKReferenceNumber.DATA_ELEMENT_MISSING, atd.am.getSDKEphemeralPublicKey.MESSAGE_FIELD_EMPTY, atd.am.getSDKReferenceNumber.CHALLENGE_SELECT_INFO);
        }
    }

    static void ChallengeStatusHandler() {
        AuthenticationRequestParameters = new int[]{-631375984, -1302684389, 2081272666, -919271301, -1055608505, 190149720, -2125761110, 455240832, -1751748076, 1947161671, -2136705780, -650510512, 2079089228, -1445632032, -213856995, 1932499972, -865868700, -2053537114};
    }

    private static void c(int[] iArr, int i11, Object[] objArr) throws Throwable {
        char[] cArr;
        int i12;
        long j11;
        char c11;
        char[] cArr2;
        int[] iArr2;
        int i13;
        int i14;
        int i15;
        int i16;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr3 = new char[4];
        int i17 = 2;
        char[] cArr4 = new char[iArr.length * 2];
        int[] iArr3 = AuthenticationRequestParameters;
        int i18 = -1667528016;
        Class cls = Integer.TYPE;
        int i19 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i21 = 0;
            while (i21 < length) {
                $11 = ($10 + 79) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i21])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i18);
                    if (sDKTransactionID == null) {
                        i15 = i18;
                        int maximumDrawingCacheSize = 2223 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        i14 = i17;
                        char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 53070);
                        int capsMode = 21 - TextUtils.getCapsMode("", i19, i19);
                        byte b11 = (byte) i19;
                        i16 = i19;
                        byte b12 = b11;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(maximumDrawingCacheSize, touchSlop, capsMode, 1089703072, false, $$d(b11, b12, b12), new Class[]{cls});
                    } else {
                        i14 = i17;
                        i15 = i18;
                        i16 = i19;
                    }
                    iArr4[i21] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    i21++;
                    i18 = i15;
                    i17 = i14;
                    i19 = i16;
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
        int i22 = i17;
        int i23 = i18;
        int i24 = i19;
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = AuthenticationRequestParameters;
        int i25 = 16;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i26 = i24;
            while (i26 < length3) {
                int i27 = $11 + 77;
                $10 = i27 % 128;
                if (i27 % 2 != 0) {
                    Object[] objArr3 = {Integer.valueOf(iArr6[i26])};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i23);
                    if (sDKTransactionID2 == null) {
                        cArr2 = cArr3;
                        i13 = i25;
                        byte b13 = (byte) i24;
                        byte b14 = b13;
                        iArr2 = iArr6;
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2223, (char) (53070 - (CdmaCellLocation.convertQuartSecToDecDegrees(i24) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i24) == 0.0d ? 0 : -1))), 21 - (ViewConfiguration.getJumpTapTimeout() >> 16), 1089703072, false, $$d(b13, b14, b14), new Class[]{cls});
                    } else {
                        cArr2 = cArr3;
                        iArr2 = iArr6;
                        i13 = i25;
                    }
                    iArr7[i26] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    i26 >>>= 1;
                } else {
                    cArr2 = cArr3;
                    iArr2 = iArr6;
                    i13 = i25;
                    Object[] objArr4 = {Integer.valueOf(iArr2[i26])};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(i23);
                    if (sDKTransactionID3 == null) {
                        byte b15 = (byte) 0;
                        byte b16 = b15;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(2223 - Color.red(0), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 53069), 21 - View.resolveSize(0, 0), 1089703072, false, $$d(b15, b16, b16), new Class[]{cls});
                    }
                    iArr7[i26] = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    i26++;
                }
                i25 = i13;
                cArr3 = cArr2;
                iArr6 = iArr2;
                i24 = 0;
            }
            cArr = cArr3;
            i12 = i25;
            j11 = 0;
            $10 = ($11 + 21) % 128;
            iArr6 = iArr7;
        } else {
            cArr = cArr3;
            i12 = 16;
            j11 = 0;
        }
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i28 = getmessageversion.getSDKAppID;
            if (i28 >= iArr.length) {
                objArr[0] = new String(cArr4, 0, i11);
                return;
            }
            $10 = ($11 + 71) % 128;
            int i29 = iArr[i28];
            char c12 = (char) (i29 >> 16);
            cArr[0] = c12;
            char c13 = (char) i29;
            char c14 = 1;
            cArr[1] = c13;
            char c15 = (char) (iArr[i28 + 1] >> 16);
            cArr[i22] = c15;
            char c16 = (char) iArr[i28 + 1];
            cArr[3] = c16;
            getmessageversion.getDeviceData = (c12 << 16) + c13;
            getmessageversion.AuthenticationRequestParameters = (c15 << 16) + c16;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            int i31 = 0;
            while (i31 < i12) {
                int i32 = getmessageversion.getDeviceData ^ iArr5[i31];
                getmessageversion.getDeviceData = i32;
                int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i32);
                Object[] objArr5 = new Object[4];
                objArr5[3] = getmessageversion;
                objArr5[i22] = getmessageversion;
                objArr5[c14] = Integer.valueOf(sDKReferenceNumber);
                objArr5[0] = getmessageversion;
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID4 == null) {
                    byte b17 = (byte) 0;
                    byte b18 = (byte) (b17 + 2);
                    c11 = c14;
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2387 - (ViewConfiguration.getGlobalActionKeyTimeout() > j11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j11 ? 0 : -1)), (char) TextUtils.getTrimmedLength(""), 19 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), -2040903174, false, $$d(b17, b18, (byte) (b18 - 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                } else {
                    c11 = c14;
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
                i31++;
                c14 = c11;
                i12 = 16;
            }
            char c17 = c14;
            int i33 = getmessageversion.getDeviceData;
            int i34 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i34;
            getmessageversion.AuthenticationRequestParameters = i33;
            i12 = 16;
            int i35 = i33 ^ iArr5[16];
            getmessageversion.AuthenticationRequestParameters = i35;
            int i36 = i34 ^ iArr5[17];
            getmessageversion.getDeviceData = i36;
            cArr[0] = (char) (i36 >>> 16);
            cArr[c17] = (char) i36;
            cArr[i22] = (char) (i35 >>> 16);
            cArr[3] = (char) i35;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            int i37 = getmessageversion.getSDKAppID;
            cArr4[i37 * 2] = cArr[0];
            cArr4[(i37 * 2) + 1] = cArr[c17];
            cArr4[(i37 * 2) + 2] = cArr[i22];
            cArr4[(i37 * 2) + 3] = cArr[3];
            int i38 = i22;
            Object[] objArr6 = new Object[i38];
            objArr6[c17] = getmessageversion;
            objArr6[0] = getmessageversion;
            Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID5 == null) {
                byte b19 = (byte) 0;
                byte b21 = (byte) (b19 + 1);
                sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(1861 - View.resolveSizeAndState(0, 0, 0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 39 - ImageFormat.getBitsPerPixel(0), -562771681, false, $$d(b19, b21, (byte) (b21 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID5).invoke(null, objArr6);
            i22 = i38;
        }
    }

    static void init$0() {
        $$a = new byte[]{116, -8, -122, 111};
        $$b = 183;
    }

    public final List<ChallengeResultTimeout> completed() {
        int i11 = getSDKAppID + 103;
        getSDKReferenceNumber = i11 % 128;
        if (i11 % 2 == 0) {
            return this.getDeviceData;
        }
        int i12 = 66 / 0;
        return this.getDeviceData;
    }

    @Override // atd.c.ChallengeResultError, atd.c.getTransactionStatus, atd.c.getSDKTransactionID, android.os.Parcelable
    public final int describeContents() {
        int i11 = getSDKAppID + 85;
        int i12 = i11 % 128;
        getSDKReferenceNumber = i12;
        int i13 = i11 % 2 != 0 ? 1 : 0;
        getSDKAppID = (i12 + 47) % 128;
        return i13;
    }

    @Override // atd.c.ChallengeResultError, atd.c.getTransactionStatus, atd.c.getSDKTransactionID
    public final boolean equals(Object obj) {
        boolean zEquals;
        int i11;
        int i12 = getSDKAppID + 101;
        int i13 = i12 % 128;
        getSDKReferenceNumber = i13;
        if (i12 % 2 != 0) {
            throw null;
        }
        if (this == obj) {
            int i14 = i13 + 105;
            getSDKAppID = i14 % 128;
            zEquals = true;
            i11 = i14 % 2 == 0 ? 85 : 63;
            return zEquals;
        }
        if (obj != null) {
            getSDKAppID = (i13 + 95) % 128;
            if (getAdditionalDetails.class != obj.getClass() || !super.equals(obj)) {
                return false;
            }
            zEquals = Objects.equals(this.getDeviceData, ((getAdditionalDetails) obj).getDeviceData);
            int i15 = getSDKReferenceNumber + 59;
            getSDKAppID = i15 % 128;
            if (i15 % 2 != 0) {
                return zEquals;
            }
        }
        return false;
        int i16 = i11 / 0;
        return zEquals;
    }

    @Override // atd.c.ChallengeResultError, atd.c.getTransactionStatus, atd.c.getSDKTransactionID
    public final void getDeviceData() {
        super.getDeviceData();
        List<ChallengeResultTimeout> list = this.getDeviceData;
        if (list != null) {
            for (ChallengeResultTimeout challengeResultTimeout : list) {
                getSDKAppID = (getSDKReferenceNumber + 11) % 128;
                if (challengeResultTimeout != null) {
                    getSDKReferenceNumber = (getSDKAppID + 49) % 128;
                    int sDKReferenceNumber = BuildConfig.AuthenticationRequestParameters.getSDKReferenceNumber();
                    int sDKReferenceNumber2 = BuildConfig.AuthenticationRequestParameters.getSDKReferenceNumber();
                    int sDKReferenceNumber3 = BuildConfig.AuthenticationRequestParameters.getSDKReferenceNumber();
                    ChallengeResultTimeout.getSDKAppID(sDKReferenceNumber2, sDKReferenceNumber, 1767082952, BuildConfig.AuthenticationRequestParameters.getSDKReferenceNumber(), new Object[]{challengeResultTimeout}, -1767082949, sDKReferenceNumber3);
                }
                getSDKAppID = (getSDKReferenceNumber + R.styleable.AppCompatTheme_tooltipFrameBackground) % 128;
            }
            this.getDeviceData.clear();
            this.getDeviceData = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[PHI: r0
      0x0030: PHI (r0v8 int) = (r0v4 int), (r0v10 int) binds: [B:8:0x001f, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r0
      0x0021: PHI (r0v5 int) = (r0v4 int), (r0v10 int) binds: [B:8:0x001f, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // atd.c.ChallengeResultError, atd.c.getTransactionStatus, atd.c.getSDKTransactionID
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int hashCode() {
        /*
            r2 = this;
            int r0 = atd.c.getAdditionalDetails.getSDKAppID
            int r0 = r0 + 79
            int r1 = r0 % 128
            atd.c.getAdditionalDetails.getSDKReferenceNumber = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L17
            int r0 = super.hashCode()
            int r0 = r0 / 33
            java.util.List<atd.c.ChallengeResultTimeout> r1 = r2.getDeviceData
            if (r1 == 0) goto L30
            goto L21
        L17:
            int r0 = super.hashCode()
            int r0 = r0 * 31
            java.util.List<atd.c.ChallengeResultTimeout> r1 = r2.getDeviceData
            if (r1 == 0) goto L30
        L21:
            int r1 = atd.c.getAdditionalDetails.getSDKReferenceNumber
            int r1 = r1 + 57
            int r1 = r1 % 128
            atd.c.getAdditionalDetails.getSDKAppID = r1
            java.util.List<atd.c.ChallengeResultTimeout> r1 = r2.getDeviceData
            int r1 = r1.hashCode()
            goto L31
        L30:
            r1 = 0
        L31:
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.c.getAdditionalDetails.hashCode():int");
    }

    @Override // atd.c.ChallengeResultError, atd.c.getTransactionStatus, atd.c.getSDKTransactionID, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        getSDKReferenceNumber = (getSDKAppID + 33) % 128;
        super.writeToParcel(parcel, i11);
        parcel.writeTypedList(this.getDeviceData);
        int i12 = getSDKReferenceNumber + 49;
        getSDKAppID = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    protected getAdditionalDetails(Parcel parcel) {
        super(parcel);
        this.getDeviceData = parcel.createTypedArrayList(ChallengeResultTimeout.CREATOR);
    }
}
