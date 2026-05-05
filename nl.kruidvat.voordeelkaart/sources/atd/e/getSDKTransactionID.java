package atd.e;

import atd.w.ProgressDialog;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class getSDKTransactionID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private ArrayList<Object> getSDKAppID = new ArrayList<>();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$g(int r7, short r8, byte r9) {
        /*
            int r9 = r9 * 4
            int r9 = 3 - r9
            int r7 = r7 * 2
            int r7 = r7 + 98
            byte[] r0 = atd.e.getSDKTransactionID.$$c
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L18
            r7 = r8
            r3 = r0
            r5 = r2
            r0 = r9
            goto L2e
        L18:
            r3 = r2
        L19:
            int r9 = r9 + 1
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L28:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2e:
            int r9 = -r9
            int r7 = r7 + r9
            r9 = r0
            r0 = r3
            r3 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.getSDKTransactionID.$$g(int, short, byte):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        getSDKTransactionID = 0;
        getSDKReferenceNumber = 1;
        AuthenticationRequestParameters = 711855255;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x1b80  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x1baf A[Catch: GeneralSecurityException | JSONException -> 0x2245, GeneralSecurityException | JSONException -> 0x2245, TRY_ENTER, TRY_LEAVE, TryCatch #11 {GeneralSecurityException | JSONException -> 0x2245, blocks: (B:74:0x0c71, B:76:0x0c88, B:77:0x0cc6, B:79:0x0ce9, B:81:0x0d2e, B:85:0x0d52, B:85:0x0d52, B:87:0x0d58, B:87:0x0d58, B:88:0x0d93, B:88:0x0d93, B:108:0x1273, B:108:0x1273, B:111:0x1290, B:111:0x1290, B:118:0x1548, B:118:0x1548, B:127:0x16c0, B:127:0x16c0, B:128:0x16c3, B:128:0x16c3, B:130:0x16cc, B:130:0x16cc, B:131:0x1707, B:131:0x1707, B:133:0x1729, B:133:0x1729, B:134:0x176f, B:134:0x176f, B:138:0x179c, B:138:0x179c, B:140:0x17a2, B:140:0x17a2, B:141:0x17e6, B:141:0x17e6, B:202:0x1fa2, B:202:0x1fa2, B:205:0x1fb9, B:205:0x1fb9, B:210:0x20ec, B:210:0x20ec, B:214:0x2213, B:214:0x2213, B:216:0x2219, B:216:0x2219, B:217:0x221a, B:217:0x221a, B:143:0x1917, B:143:0x1917, B:147:0x1b6f, B:147:0x1b6f, B:149:0x1b75, B:149:0x1b75, B:166:0x1baf, B:166:0x1baf, B:158:0x1b9a, B:158:0x1b9a, B:163:0x1ba7, B:163:0x1ba7, B:154:0x1b7c, B:154:0x1b7c, B:168:0x1bc8, B:168:0x1bc8, B:175:0x1d7a, B:175:0x1d7a, B:177:0x1d80, B:177:0x1d80, B:178:0x1dc1, B:178:0x1dc1, B:180:0x1dde, B:180:0x1dde, B:182:0x1deb, B:182:0x1deb, B:183:0x1e2c, B:183:0x1e2c, B:185:0x1e42, B:185:0x1e42, B:186:0x1e83, B:186:0x1e83, B:200:0x1f9c, B:200:0x1f9c, B:201:0x1fa1, B:201:0x1fa1, B:187:0x1e8b, B:187:0x1e8b, B:189:0x1e94, B:189:0x1e94, B:190:0x1ecd, B:190:0x1ecd, B:192:0x1ee5, B:192:0x1ee5, B:194:0x1ef2, B:194:0x1ef2, B:195:0x1f2e, B:195:0x1f2e, B:197:0x1f43, B:197:0x1f43, B:219:0x221c, B:219:0x221c, B:221:0x2222, B:221:0x2222, B:222:0x2223, B:222:0x2223, B:224:0x2225, B:224:0x2225, B:226:0x222b, B:226:0x222b, B:227:0x222c, B:227:0x222c, B:113:0x1336, B:113:0x1336, B:117:0x13b7, B:117:0x13b7, B:229:0x222e, B:229:0x222e, B:231:0x2234, B:231:0x2234, B:232:0x2235, B:232:0x2235, B:91:0x0e90, B:91:0x0e90, B:95:0x116e, B:95:0x116e, B:97:0x1174, B:97:0x1174, B:98:0x11ad, B:98:0x11ad, B:100:0x11c5, B:100:0x11c5, B:102:0x11d2, B:102:0x11d2, B:103:0x1212, B:103:0x1212, B:105:0x1227, B:105:0x1227, B:106:0x1265, B:106:0x1265, B:233:0x2236, B:233:0x2236, B:234:0x223b, B:234:0x223b, B:236:0x223d, B:236:0x223d, B:238:0x2243, B:238:0x2243, B:239:0x2244, B:239:0x2244), top: B:275:0x0c71 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0638  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object AuthenticationRequestParameters(java.lang.Object[] r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 8798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.getSDKTransactionID.AuthenticationRequestParameters(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(int r23, java.lang.String r24, boolean r25, int r26, int r27, java.lang.Object[] r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.getSDKTransactionID.a(int, java.lang.String, boolean, int, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 65
            byte[] r0 = atd.e.getSDKTransactionID.$$a
            int r1 = 31 - r8
            int r7 = 151 - r7
            byte[] r1 = new byte[r1]
            int r8 = 30 - r8
            r2 = 0
            if (r0 != 0) goto L16
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2f
        L16:
            r3 = r2
        L17:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2f:
            int r6 = r6 + r7
            int r6 = r6 + 1
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.getSDKTransactionID.b(short, int, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void c(int r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r9 = 60 - r9
            byte[] r0 = atd.e.getSDKTransactionID.$$d
            int r7 = r7 + 4
            int r8 = r8 * 2
            int r8 = r8 + 65
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2b
        L13:
            r3 = r2
        L14:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L23:
            int r7 = r7 + 1
            r3 = r0[r7]
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r6
        L2b:
            int r8 = -r8
            int r0 = r0 + r8
            int r8 = r0 + (-2)
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.getSDKTransactionID.c(int, short, short, java.lang.Object[]):void");
    }

    public static /* synthetic */ Object getDeviceData(int i11, int i12, int i13, int i14, Object[] objArr, int i15, int i16) {
        int i17 = ~i16;
        int i18 = i11 | i17;
        int i19 = (~(i15 | i16)) | i11;
        int i21 = ~i15;
        int i22 = (~(i16 | i15 | i11)) | (~(i17 | i21)) | (~((~i11) | i21));
        int i23 = i15 + i11 + i13 + (1609234610 * i14) + (1307081305 * i12);
        int i24 = i23 * i23;
        int i25 = (((-490261092) * i15) - 1772093440) + (1576585830 * i11) + (i18 * 1033423461) + ((-2066846922) * i19) + (1033423461 * i22) + (543162368 * i13) + ((-2101346304) * i14) + (23068672 * i12) + ((-2103967744) * i24);
        int i26 = (i15 * 273352028) + 245730370 + (i11 * 273352646) + (i18 * 309) + (i19 * (-618)) + (i22 * 309) + (i13 * 273352337) + (i14 * (-770635566)) + (i12 * (-73506199)) + (i24 * (-2011693056));
        return i25 + ((i26 * i26) * 1080557568) != 1 ? AuthenticationRequestParameters(objArr) : getSDKReferenceNumber(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getSDKReferenceNumber(java.lang.Object[] r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.getSDKTransactionID.getSDKReferenceNumber(java.lang.Object[]):java.lang.Object");
    }

    static void init$0() {
        $$a = new byte[]{101, -112, -32, 38, -3, 14, -49, 32, 16, -14, -7, 1, -34, 28, 18, -20, -3, 14, -34, -16, 6, -11, 46, -1, -40, -6, 36, -8, 10, -1, -8, 8, -8, -3, -20, 18, 13, 1, -10, 7, -3, 14, -34, -16, 6, -7, 42, -9, -4, 7, -9, 12, -18, 10, -29, 36, -20, 9, -4, -7, -25, 25, 19, -3, 14, -40, 23, 13, -1, -19, 5, -3, -16, 14, 12, 0, -11, 5, -2, 36, -8, 10, -1, -8, 8, -8, -3, -20, 18, 13, 1, -10, 7, -50, 29, 12, -12, 1, 6, -1, -8, -2, -3, 14, -34, -16, 6, 6, 18, 0, -2, 12, -14, 8, -12, 1, -24, 38, -9, -12, 2, 12, 51, -2, -13, -4, 8, 5, -12, -7, -3, 18, -12, 5, -2, -29, 18, 11, 3, -17, 13, 0, -37, 16, 16, -18, 11, -9, 14, -16, 12, 0, -3, 14, -34, -16, 6, 8, 29, -18, 12, 4, -19, 1, 16, -12, 5, -2, -38, -6};
        $$b = ModuleDescriptor.MODULE_VERSION;
    }

    static void init$1() {
        $$d = new byte[]{125, 105, -35, 39, -21, 14, 52, -54, -3, 51, -59, 0, -17, 31, 13, -9, 4, -45, 6, 1, -10, 6, -15, 15, -13, 26, -39, 17, -12, 1, 4, 22, -28, -22, 0, -17, 31, 13, -9, -9, -21, -3, -1, -15, 11, -11, 9, -4, 21, -41, 6, 9, -5, -15, -21, 14, 52, -75, 71, -29, -39, 3, -13, 9, 6, -13, 1, -19, 19, 17, -21, -16, -4, 7, -10, 78, -31, -54, -1, 10, 1, -11, -8, 9, 4, 0, -21, 9, -8, -1, 26, -21, -14, -6, 14, -16, -3, 34, -19, -19, 15, -14, 6, -17, 13, -15, -3, 0, -17, 31, 13, -9, 8, -49, -2, 37, 3, -21, 14, 52, -76, 72, -23, -39, 5, -13, -2, 5, -11, 5, 0, 17, -21, -16, -4, 7, -10, 45, -47, -2, 1, -5, 76, -69, 0, -17, 31, 13, -9, -11, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 35, 3, 0, -17, 31, 13, -9, -11, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 35, 3, -21, 14, 52, -53, -19, 66, -59, 0, -17, 46, -35, -19, 11, 4, -4, 31, -31, -21, 17, -21, 14, 52, -63, 59, -23, -39, 5, -13, -2, 5, -11, 5, 0, 17, -21, -16, -4, 7, -10, 30, -23, -6, 6, -12, -8, -1, 78, -31, -54, -1, 10, 1, -11, -8, 9, 4, 0, -21, 9, -8, -1, 26, -21, -14, -6, 14, -16, -3, 34, -19, -19, 15, -14, 6, -17, 13, -15, -3, -54, -1, 10, 1, -11, -8, 9, 4, 0, -21, 9, -8, -1, 26, -21, -14, -6, 14, -16, -3, 34, -19, -19, 15, -14, 6, -17, 13, -15, -3, -21, 14, 52, -77, 73, -59, 0, -17, 30, -32, 15, -15, -7, 16, -4, -19, 9, -8, -1, 25, -35, 17, -21, -3, 0, 77, -69, 0, -17, 31, 13, -9, 8, -49, -2, 37, 3, 0, -17, 46, -35, -19, 11, 4, -4, 31, -31, -21, 17};
        $$e = 40;
    }

    static void init$2() {
        $$c = new byte[]{64, 105, 71, -25};
        $$f = 86;
    }

    final void getSDKTransactionID() {
        int deviceData = ProgressDialog.getSDKReferenceNumber.getDeviceData();
        int deviceData2 = ProgressDialog.getSDKReferenceNumber.getDeviceData();
        int deviceData3 = ProgressDialog.getSDKReferenceNumber.getDeviceData();
        getDeviceData(1382795071, ProgressDialog.getSDKReferenceNumber.getDeviceData(), deviceData2, deviceData3, new Object[]{this}, -1382795070, deviceData);
    }

    public final atd.ae.getSDKEphemeralPublicKey AuthenticationRequestParameters(atd.ae.getSDKReferenceNumber getsdkreferencenumber, JSONObject jSONObject) {
        int deviceData = ProgressDialog.getSDKReferenceNumber.getDeviceData();
        int deviceData2 = ProgressDialog.getSDKReferenceNumber.getDeviceData();
        int deviceData3 = ProgressDialog.getSDKReferenceNumber.getDeviceData();
        return (atd.ae.getSDKEphemeralPublicKey) getDeviceData(200606345, ProgressDialog.getSDKReferenceNumber.getDeviceData(), deviceData2, deviceData3, new Object[]{this, getsdkreferencenumber, jSONObject}, -200606345, deviceData);
    }
}
