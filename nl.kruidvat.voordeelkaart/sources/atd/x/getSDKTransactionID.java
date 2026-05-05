package atd.x;

import android.app.Application;
import android.view.ViewConfiguration;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.o;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/secure/AndroidId;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "settings", "<init>", "(Landroid/app/Application;Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "getDeviceParameterResult", "()Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult;", "", "", "isHexadecimalWith8bytes", "(Ljava/lang/String;)Z", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/Settings;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKTransactionID extends DeviceParameter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResult;
    private static int getMessageVersion;
    private static char getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    /* JADX INFO: renamed from: atd.x.getSDKTransactionID$getSDKTransactionID, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/settings/secure/AndroidId$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0145getSDKTransactionID {
        private C0145getSDKTransactionID() {
        }

        public /* synthetic */ C0145getSDKTransactionID(byte b11) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$d(short r5, int r6, int r7) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 4
            int r7 = r7 * 3
            int r7 = r7 + 66
            byte[] r0 = atd.x.getSDKTransactionID.$$a
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r0[r5]
        L26:
            int r4 = -r4
            int r5 = r5 + 1
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.getSDKTransactionID.$$d(short, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        BuildConfig = 1;
        getMessageVersion = 0;
        ChallengeResult = 1;
        getSDKTransactionID();
        ViewConfiguration.getDoubleTapTimeout();
        new C0145getSDKTransactionID((byte) 0);
        getSDKEphemeralPublicKey = (BuildConfig + 103) % 128;
    }

    public /* synthetic */ getSDKTransactionID(Application application) {
        this(application, new atd.t.getSDKTransactionID(application));
    }

    private static boolean AuthenticationRequestParameters(String str) throws Throwable {
        Object[] objArr = new Object[1];
        b("빾⾷胦鑣組셠᠄\uf518⬗呜淳⍼", (ViewConfiguration.getFadingEdgeLength() >> 16) + 12, objArr);
        if (new o(((String) objArr[0]).intern()).j(str)) {
            int i11 = ChallengeResult + 111;
            getMessageVersion = i11 % 128;
            int i12 = i11 % 2;
            int length = str.length();
            if (i12 == 0 ? length == 16 : length == 26) {
                getMessageVersion = (ChallengeResult + 73) % 128;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(java.lang.String r31, int r32, java.lang.Object[] r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.getSDKTransactionID.b(java.lang.String, int, java.lang.Object[]):void");
    }

    static void getSDKTransactionID() {
        getSDKAppID = (char) 57160;
        getSDKReferenceNumber = (char) 36619;
        getSDKTransactionID = (char) 34722;
        AuthenticationRequestParameters = (char) 30189;
    }

    static void init$0() {
        $$a = new byte[]{77, -47, 38, 84};
        $$b = 24;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0051 A[PHI: r0
      0x0051: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v15 java.lang.String) binds: [B:8:0x004f, B:5:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = atd.x.getSDKTransactionID.ChallengeResult
            int r0 = r0 + 113
            int r1 = r0 % 128
            atd.x.getSDKTransactionID.getMessageVersion = r1
            int r0 = r0 % 2
            r1 = 1
            java.lang.String r2 = "⏣꽯꿗뤐髏鄗恔\ue0fb欽毘"
            r3 = 0
            if (r0 == 0) goto L32
            atd.t.getSDKReferenceNumber r0 = r6.getDeviceData
            int r4 = android.os.Process.getThreadPriority(r3)
            int r4 = r4 + 72
            int r4 = r4 >>> 29
            r5 = 116(0x74, float:1.63E-43)
            int r4 = r5 >> r4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            b(r2, r4, r1)
            r1 = r1[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r0 = r0.AuthenticationRequestParameters(r1)
            if (r0 == 0) goto L74
            goto L51
        L32:
            atd.t.getSDKReferenceNumber r0 = r6.getDeviceData
            int r4 = android.os.Process.getThreadPriority(r3)
            int r4 = r4 + 20
            int r4 = r4 >> 6
            int r4 = 10 - r4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            b(r2, r4, r1)
            r1 = r1[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r0 = r0.AuthenticationRequestParameters(r1)
            if (r0 == 0) goto L74
        L51:
            boolean r1 = AuthenticationRequestParameters(r0)
            if (r1 == 0) goto L60
            int r1 = atd.x.getSDKTransactionID.ChallengeResult
            int r1 = r1 + 43
            int r1 = r1 % 128
            atd.x.getSDKTransactionID.getMessageVersion = r1
            goto L69
        L60:
            int r0 = atd.x.getSDKTransactionID.ChallengeResult
            int r0 = r0 + 71
            int r0 = r0 % 128
            atd.x.getSDKTransactionID.getMessageVersion = r0
            r0 = 0
        L69:
            if (r0 == 0) goto L74
            java.lang.String r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m47constructorimpl(r0)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m46boximpl(r0)
            return r0
        L74:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r0 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r1 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.getSDKTransactionID.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    private getSDKTransactionID(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        s.i(application, "");
        s.i(getsdkreferencenumber, "");
        this.getDeviceData = getsdkreferencenumber;
    }
}
