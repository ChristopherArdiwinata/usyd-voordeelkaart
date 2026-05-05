package atd.d;

import atd.n.ChallengeResultError;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x70.b;
import x70.b0;
import x70.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "Lx70/b0;", "decodeToJsonObject", "(Ljava/lang/String;)Lx70/b0;", "Lorg/json/JSONObject;", "toJSONObject", "(Lx70/b0;)Lorg/json/JSONObject;", "Lx70/c;", "Lorg/json/JSONArray;", "toJSONArray", "(Lx70/c;)Lorg/json/JSONArray;", "threeds2_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ChallengeResultCancelled {
    private static int AuthenticationRequestParameters = 1;
    private static int getSDKAppID;

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        String str = (String) objArr[0];
        int i11 = AuthenticationRequestParameters;
        int i12 = (i11 & (-78)) | ((~i11) & 77);
        int i13 = -(-((i11 & 77) << 1));
        int i14 = (i12 ^ i13) + ((i13 & i12) << 1);
        getSDKAppID = i14 % 128;
        if (i14 % 2 == 0) {
            s.i(str, "");
            b.Companion aVar = x70.b.INSTANCE;
            aVar.getSerializersModule();
            return (b0) aVar.a(b0.INSTANCE.serializer(), str);
        }
        s.i(str, "");
        b.Companion aVar2 = x70.b.INSTANCE;
        aVar2.getSerializersModule();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007e A[PHI: r4 r7 r8
      0x007e: PHI (r4v15 java.util.Map$Entry) = (r4v14 java.util.Map$Entry), (r4v56 java.util.Map$Entry) binds: [B:11:0x007c, B:8:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r7v2 java.lang.Object) = (r7v1 java.lang.Object), (r7v5 java.lang.Object) binds: [B:11:0x007c, B:8:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r8v1 java.lang.Object) = (r8v0 java.lang.Object), (r8v46 java.lang.Object) binds: [B:11:0x007c, B:8:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0093 A[PHI: r4 r7
      0x0093: PHI (r4v54 java.util.Map$Entry) = (r4v14 java.util.Map$Entry), (r4v56 java.util.Map$Entry) binds: [B:11:0x007c, B:8:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r7v4 java.lang.Object) = (r7v1 java.lang.Object), (r7v5 java.lang.Object) binds: [B:11:0x007c, B:8:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getSDKReferenceNumber(java.lang.Object[] r19) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.d.ChallengeResultCancelled.getSDKReferenceNumber(java.lang.Object[]):java.lang.Object");
    }

    public static /* synthetic */ Object getSDKTransactionID(int i11, int i12, Object[] objArr, int i13, int i14, int i15, int i16) {
        int i17 = ~i13;
        int i18 = ~i12;
        int i19 = ~(i17 | i18);
        int i21 = ~(i17 | i11);
        int i22 = i19 | i21 | (~(i18 | i11));
        int i23 = i21 | i12;
        int i24 = ~i11;
        int i25 = (~(i12 | i24 | i13)) | (~(i17 | i24 | i18)) | (~(i18 | i13 | i11));
        int i26 = i13 + i11 + i16 + ((-1329026341) * i15) + ((-1277752516) * i14);
        int i27 = i26 * i26;
        int i28 = ((1212708917 * i13) - 1912602624) + ((-659060787) * i11) + ((-1871769704) * i22) + (i23 * 935884852) + (935884852 * i25) + (276824064 * i16) + (494927872 * i15) + (1577058304 * i14) + ((-1783103488) * i27);
        int i29 = (i13 * 595972471) + 129777640 + (i11 * 595971967) + (i22 * (-504)) + (i23 * 252) + (i25 * 252) + (i16 * 595972219) + (i15 * (-1341978823)) + (i14 * 731850196) + (i27 * 1869086720);
        int i31 = i28 + (i29 * i29 * (-846725120));
        return i31 != 1 ? i31 != 2 ? getSDKReferenceNumber(objArr) : AuthenticationRequestParameters(objArr) : getSDKTransactionID(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getSDKTransactionID(java.lang.Object[] r14) {
        /*
            Method dump skipped, instruction units count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.d.ChallengeResultCancelled.getSDKTransactionID(java.lang.Object[]):java.lang.Object");
    }

    private static final JSONArray AuthenticationRequestParameters(c cVar) throws JSONException {
        int sDKAppID = ChallengeResultError.getDeviceData.getSDKAppID();
        int sDKAppID2 = ChallengeResultError.getDeviceData.getSDKAppID();
        return (JSONArray) getSDKTransactionID(-202086970, sDKAppID, new Object[]{cVar}, 202086971, ChallengeResultError.getDeviceData.getSDKAppID(), ChallengeResultError.getDeviceData.getSDKAppID(), sDKAppID2);
    }

    public static final JSONObject AuthenticationRequestParameters(b0 b0Var) throws JSONException {
        int sDKAppID = ChallengeResultError.getDeviceData.getSDKAppID();
        int sDKAppID2 = ChallengeResultError.getDeviceData.getSDKAppID();
        return (JSONObject) getSDKTransactionID(13061488, sDKAppID, new Object[]{b0Var}, -13061488, ChallengeResultError.getDeviceData.getSDKAppID(), ChallengeResultError.getDeviceData.getSDKAppID(), sDKAppID2);
    }

    public static final b0 getSDKReferenceNumber(String str) throws IllegalArgumentException {
        int sDKAppID = ChallengeResultError.getDeviceData.getSDKAppID();
        int sDKAppID2 = ChallengeResultError.getDeviceData.getSDKAppID();
        return (b0) getSDKTransactionID(-526590508, sDKAppID, new Object[]{str}, 526590510, ChallengeResultError.getDeviceData.getSDKAppID(), ChallengeResultError.getDeviceData.getSDKAppID(), sDKAppID2);
    }
}
