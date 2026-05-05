package atd.ae;

import atd.aj.getMessageVersion;

/* JADX INFO: loaded from: classes3.dex */
public final class getDeviceData extends getMessageVersion {
    public getDeviceData(byte[] bArr) {
        super(bArr);
    }

    getDeviceData(String str) throws atd.ac.getSDKAppID {
        super(str, atd.am.getSDKEphemeralPublicKey.JWE_AUTHENTICATION_TAG_NOT_BASE64URL_ENCODED);
    }
}
