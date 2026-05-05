package atd.ae;

import atd.aj.getMessageVersion;

/* JADX INFO: loaded from: classes3.dex */
public final class ChallengeResult extends getMessageVersion {
    public ChallengeResult(byte[] bArr) {
        super(bArr);
    }

    ChallengeResult(String str) throws atd.ac.getSDKAppID {
        super(str, atd.am.getSDKEphemeralPublicKey.JWE_INITIALIZATION_VECTOR_NOT_BASE64URL_ENCODED);
    }
}
