package atd.ai;

import java.security.GeneralSecurityException;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes3.dex */
public abstract class getSDKAppID extends atd.ad.AuthenticationRequestParameters {
    getSDKAppID() {
    }

    public abstract boolean getDeviceData(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws GeneralSecurityException;
}
