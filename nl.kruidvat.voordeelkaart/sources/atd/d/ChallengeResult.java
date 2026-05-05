package atd.d;

import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes3.dex */
final class ChallengeResult extends getSDKAppID {
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    ChallengeResult() {
    }

    @Override // atd.d.getSDKAppID
    final HttpURLConnection getSDKAppID(HttpURLConnection httpURLConnection) {
        int i11 = getSDKReferenceNumber;
        int i12 = ((((i11 | 85) << 1) - (~(-(((~i11) & 85) | (i11 & (-86)))))) - 1) % 128;
        getSDKTransactionID = i12;
        int i13 = i12 + 95;
        getSDKReferenceNumber = i13 % 128;
        if (i13 % 2 != 0) {
            return httpURLConnection;
        }
        throw null;
    }
}
