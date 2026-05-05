package atd.ag;

import java.security.interfaces.RSAPublicKey;

/* JADX INFO: loaded from: classes3.dex */
public abstract class getDeviceData extends BuildConfig {
    getDeviceData() {
    }

    public abstract byte[] getSDKReferenceNumber(atd.ah.AuthenticationRequestParameters authenticationRequestParameters, RSAPublicKey rSAPublicKey);
}
