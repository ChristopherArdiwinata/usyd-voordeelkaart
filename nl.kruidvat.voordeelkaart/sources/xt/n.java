package xt;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import ot.b;

/* JADX INFO: compiled from: PrfHmacJce.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements vt.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b.EnumC0911b f88373e = b.EnumC0911b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal<Mac> f88374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f88376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f88377d;

    /* JADX INFO: compiled from: PrfHmacJce.java */
    class a extends ThreadLocal<Mac> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() {
            try {
                Mac macA = i.f88359c.a(n.this.f88375b);
                macA.init(n.this.f88376c);
                return macA;
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public n(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f88374a = aVar;
        if (!f88373e.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f88375b = str;
        this.f88376c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.f88377d = 20;
                break;
            case "HMACSHA224":
                this.f88377d = 28;
                break;
            case "HMACSHA256":
                this.f88377d = 32;
                break;
            case "HMACSHA384":
                this.f88377d = 48;
                break;
            case "HMACSHA512":
                this.f88377d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // vt.a
    public byte[] a(byte[] bArr, int i11) throws GeneralSecurityException {
        if (i11 > this.f88377d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.f88374a.get().update(bArr);
        return Arrays.copyOf(this.f88374a.get().doFinal(), i11);
    }
}
