package atd.ae;

import atd.aj.getMessageVersion;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthenticationRequestParameters extends getMessageVersion {
    public AuthenticationRequestParameters(byte[] bArr) {
        super(bArr == null ? new byte[0] : bArr);
    }

    AuthenticationRequestParameters(String str) throws atd.ac.getSDKAppID {
        super(str == null ? "" : str, atd.am.getSDKEphemeralPublicKey.JWE_KEY_NOT_BASE64URL_ENCODED);
    }
}
