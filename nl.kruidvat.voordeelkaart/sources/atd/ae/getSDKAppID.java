package atd.ae;

import atd.aj.getMessageVersion;

/* JADX INFO: loaded from: classes3.dex */
public final class getSDKAppID extends getMessageVersion {
    public getSDKAppID(byte[] bArr) {
        super(bArr);
    }

    getSDKAppID(String str) throws atd.ac.getSDKAppID {
        super(str, atd.am.getSDKEphemeralPublicKey.JWE_PAYLOAD_NOT_BASE64URL_ENCODED);
    }
}
