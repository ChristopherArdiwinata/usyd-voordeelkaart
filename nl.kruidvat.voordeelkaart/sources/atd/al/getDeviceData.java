package atd.al;

import atd.aj.getMessageVersion;
import atd.am.getSDKEphemeralPublicKey;

/* JADX INFO: loaded from: classes3.dex */
public final class getDeviceData extends getMessageVersion {
    getDeviceData(String str) throws atd.ac.getSDKAppID {
        super(str, getSDKEphemeralPublicKey.JWS_PAYLOAD_NOT_BASE64URL_ENCODED);
    }
}
