package vg0;

import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes6.dex */
public class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Provider f81035a;

    public f(Provider provider) {
        this.f81035a = provider;
    }

    @Override // vg0.e
    public Cipher a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance(str, this.f81035a);
    }

    @Override // vg0.e
    public AlgorithmParameters e(String str) throws NoSuchAlgorithmException {
        return AlgorithmParameters.getInstance(str, this.f81035a);
    }
}
