package atd.bc;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lorg/json/JSONObject;", "Ll30/j0;", "destroy", "(Lorg/json/JSONObject;)V", "Lorg/json/JSONArray;", "(Lorg/json/JSONArray;)V", "", "destroyValue", "(Ljava/lang/Object;)V", "threeds2_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getDeviceData {
    public static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    public static int getSDKReferenceNumber;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        r1 = r15.length();
        atd.bc.getDeviceData.getSDKAppID = (atd.bc.getDeviceData.getDeviceData + 9) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        if (r0 >= r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        r2 = atd.bc.getDeviceData.getSDKAppID;
        atd.bc.getDeviceData.getDeviceData = ((((r2 & (-92)) | ((~r2) & 91)) - (~((r2 & 91) << 1))) - 1) % 128;
        r2 = r15.get(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        if (r2 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        r5 = atd.bc.getDeviceData.getSDKAppID;
        r6 = r5 & 1;
        r5 = -(-((r5 ^ 1) | r6));
        atd.bc.getDeviceData.getDeviceData = ((r6 & r5) + (r5 | r6)) % 128;
        r11 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), atd.ak.getDeviceData.getDeviceData(), atd.ak.getDeviceData.getDeviceData(), r11, -504907962, new java.lang.Object[]{r2}, 504907962);
        r2 = atd.bc.getDeviceData.getSDKAppID;
        r5 = ((r2 & (-20)) | ((~r2) & 19)) + ((r2 & 19) << 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009d, code lost:
    
        atd.bc.getDeviceData.getDeviceData = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a2, code lost:
    
        r2 = atd.bc.getDeviceData.getSDKAppID;
        r5 = ((r2 | 19) << 1) - (((~r2) & 19) | (r2 & (-20)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00af, code lost:
    
        r15.put(r0, (java.lang.Object) null);
        r0 = ((r0 & 1) << 1) + ((r0 & (-2)) | ((~r0) & 1));
        r2 = atd.bc.getDeviceData.getDeviceData;
        atd.bc.getDeviceData.getSDKAppID = (((r2 & 109) - (~(-(-(r2 | 109))))) - 1) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00cf, code lost:
    
        r15 = atd.bc.getDeviceData.getSDKAppID;
        r0 = r15 & com.adyen.threeds2.R.styleable.AppCompatTheme_windowActionBar;
        r15 = -(-(r15 | com.adyen.threeds2.R.styleable.AppCompatTheme_windowActionBar));
        atd.bc.getDeviceData.getDeviceData = ((r0 & r15) + (r15 | r0)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00df, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001f, code lost:
    
        if (r15 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r15 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        r0 = r2 & 61;
        r15 = (((r2 ^ 61) | r0) << 1) - ((~r0) & (r2 | 61));
        atd.bc.getDeviceData.getDeviceData = r15 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        if ((r15 % 2) != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object AuthenticationRequestParameters(java.lang.Object[] r15) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getDeviceData.AuthenticationRequestParameters(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        r0 = new java.util.LinkedHashSet();
        r1 = r12.keys();
        kotlin.jvm.internal.s.h(r1, "");
        atd.bc.getDeviceData.getSDKAppID = (atd.bc.getDeviceData.getDeviceData + 111) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
    
        if (r1.hasNext() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
    
        r3 = atd.bc.getDeviceData.getSDKAppID;
        atd.bc.getDeviceData.getDeviceData = ((-2) - ((((r3 | 16) << 1) - (r3 ^ 16)) ^ (-1))) % 128;
        r3 = r1.next();
        kotlin.jvm.internal.s.f(r3);
        r0.add(r3);
        atd.ak.getDeviceData.getDeviceData();
        atd.ak.getDeviceData.getDeviceData();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0082, code lost:
    
        r1 = r0.iterator();
        r3 = atd.bc.getDeviceData.getDeviceData;
        r4 = r3 & 101;
        r3 = (r3 | 101) & (~r4);
        r4 = r4 << 1;
        atd.bc.getDeviceData.getSDKAppID = ((r3 ^ r4) + ((r3 & r4) << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009e, code lost:
    
        if (r1.hasNext() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a0, code lost:
    
        r3 = atd.bc.getDeviceData.getSDKAppID;
        r4 = r3 ^ 67;
        r3 = -(-((r3 & 67) << 1));
        r5 = (r4 & r3) + (r3 | r4);
        atd.bc.getDeviceData.getDeviceData = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b4, code lost:
    
        if ((r5 % 2) != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b6, code lost:
    
        r3 = (java.lang.String) r1.next();
        r4 = r12.get(r3);
        kotlin.jvm.internal.s.f(r4);
        r8 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), atd.ak.getDeviceData.getDeviceData(), atd.ak.getDeviceData.getDeviceData(), r8, -504907962, new java.lang.Object[]{r4}, 504907962);
        r12.remove(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e4, code lost:
    
        r0 = (java.lang.String) r1.next();
        r1 = r12.get(r0);
        kotlin.jvm.internal.s.f(r1);
        r6 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), atd.ak.getDeviceData.getDeviceData(), atd.ak.getDeviceData.getDeviceData(), r6, -504907962, new java.lang.Object[]{r1}, 504907962);
        r12.remove(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0111, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0112, code lost:
    
        r0.clear();
        r0 = atd.bc.getDeviceData.getDeviceData & com.adyen.threeds2.R.styleable.AppCompatTheme_toolbarStyle;
        atd.bc.getDeviceData.getSDKAppID = ((((r12 | com.adyen.threeds2.R.styleable.AppCompatTheme_toolbarStyle) & (~r0)) - (~(-(-(r0 << 1))))) - 1) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0129, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0023, code lost:
    
        if (r12 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0026, code lost:
    
        if (r12 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        r12 = r1 & 17;
        r0 = (~r12) & (r1 | 17);
        r12 = -(-(r12 << 1));
        r1 = ((r0 | r12) << 1) - (r12 ^ r0);
        atd.bc.getDeviceData.getDeviceData = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003e, code lost:
    
        if ((r1 % 2) != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getSDKAppID(java.lang.Object[] r12) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getDeviceData.getSDKAppID(java.lang.Object[]):java.lang.Object");
    }

    public static /* synthetic */ Object getSDKTransactionID(int i11, int i12, int i13, int i14, int i15, Object[] objArr, int i16) {
        int i17 = ~i16;
        int i18 = ~i14;
        int i19 = ~(i17 | i18);
        int i21 = i17 | i15;
        int i22 = (~i21) | i19;
        int i23 = ~i15;
        int i24 = (~(i14 | i21)) | (~(i18 | i23)) | (~(i23 | i16));
        int i25 = i16 + i15 + i12 + ((-1017789379) * i11) + (461141949 * i13);
        int i26 = i25 * i25;
        int i27 = ((-551480932) * i16) + 431816704 + ((-1613042074) * i15) + ((-1061561142) * i22) + (i24 * (-1616703077)) + ((-1616703077) * i19) + (1065222144 * i12) + ((-1727660032) * i11) + (1912995840 * i13) + ((-1005256704) * i26);
        int i28 = ((i16 * (-1063000396)) - 360994079) + (i15 * (-1063001374)) + (i22 * (-978)) + (i24 * 489) + (i19 * 489) + (i12 * (-1063000885)) + (i11 * (-90181537)) + (i13 * (-1548859681)) + (i26 * 816250880);
        int i29 = i27 + (i28 * i28 * 1493368832);
        return i29 != 1 ? i29 != 2 ? getSDKTransactionID(objArr) : AuthenticationRequestParameters(objArr) : getSDKAppID(objArr);
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        Object obj = objArr[0];
        int i11 = (getSDKAppID + 83) % 128;
        getDeviceData = i11;
        if (!(obj instanceof JSONObject)) {
            if (obj instanceof JSONArray) {
                getSDKAppID = ((-2) - ((i11 + R.styleable.AppCompatTheme_viewInflaterClass) ^ (-1))) % 128;
                int deviceData = atd.ak.getDeviceData.getDeviceData();
                int deviceData2 = atd.ak.getDeviceData.getDeviceData();
                getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData2, atd.ak.getDeviceData.getDeviceData(), deviceData, -1662235184, new Object[]{(JSONArray) obj}, 1662235186);
                int i12 = getDeviceData;
                int i13 = i12 | 81;
                int i14 = i13 << 1;
                int i15 = -((~(i12 & 81)) & i13);
                getSDKAppID = ((i14 & i15) + (i15 | i14)) % 128;
            }
            int i16 = getDeviceData;
            int i17 = i16 & 89;
            int i18 = i17 + ((i16 ^ 89) | i17);
            getSDKAppID = i18 % 128;
            if (i18 % 2 != 0) {
                return null;
            }
            throw null;
        }
        int i19 = (i11 ^ 53) + ((i11 & 53) << 1);
        getSDKAppID = i19 % 128;
        if (i19 % 2 == 0) {
            int deviceData3 = atd.ak.getDeviceData.getDeviceData();
            int deviceData4 = atd.ak.getDeviceData.getDeviceData();
            getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData4, atd.ak.getDeviceData.getDeviceData(), deviceData3, -1676234569, new Object[]{(JSONObject) obj}, 1676234570);
            int i21 = 7 / 0;
        } else {
            int deviceData5 = atd.ak.getDeviceData.getDeviceData();
            int deviceData6 = atd.ak.getDeviceData.getDeviceData();
            getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData6, atd.ak.getDeviceData.getDeviceData(), deviceData5, -1676234569, new Object[]{(JSONObject) obj}, 1676234570);
        }
        int i22 = getSDKAppID;
        int i23 = i22 & 49;
        int i24 = (i22 | 49) & (~i23);
        int i25 = -(-(i23 << 1));
        getDeviceData = ((i24 & i25) + (i24 | i25)) % 128;
        return null;
    }

    public static final void getSDKTransactionID(JSONObject jSONObject) {
        int deviceData = atd.ak.getDeviceData.getDeviceData();
        int deviceData2 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData2, atd.ak.getDeviceData.getDeviceData(), deviceData, -1676234569, new Object[]{jSONObject}, 1676234570);
    }

    private static final void AuthenticationRequestParameters(Object obj) {
        int deviceData = atd.ak.getDeviceData.getDeviceData();
        int deviceData2 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData2, atd.ak.getDeviceData.getDeviceData(), deviceData, -504907962, new Object[]{obj}, 504907962);
    }

    private static void AuthenticationRequestParameters(JSONArray jSONArray) {
        int deviceData = atd.ak.getDeviceData.getDeviceData();
        int deviceData2 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData2, atd.ak.getDeviceData.getDeviceData(), deviceData, -1662235184, new Object[]{jSONArray}, 1662235186);
    }

    public static int getSDKAppID() {
        int i11 = getSDKReferenceNumber;
        int i12 = i11 % 6031423;
        getSDKReferenceNumber = i11 + 1;
        if (i12 != 0) {
            return AuthenticationRequestParameters;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        AuthenticationRequestParameters = iFreeMemory;
        return iFreeMemory;
    }
}
