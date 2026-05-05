package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import hg0.i;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import org.bouncycastle.asn1.t;
import wf0.j;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t[] f58697a = {rf0.a.f65733b, j.f84181n, rf0.a.f65753h, rf0.a.f65762k};

    static i a(RSAPrivateKey rSAPrivateKey) {
        if (rSAPrivateKey instanceof a) {
            return ((a) rSAPrivateKey).a();
        }
        if (!(rSAPrivateKey instanceof RSAPrivateCrtKey)) {
            return new i(true, rSAPrivateKey.getModulus(), rSAPrivateKey.getPrivateExponent());
        }
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKey;
        return new hg0.j(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent(), rSAPrivateCrtKey.getPrivateExponent(), rSAPrivateCrtKey.getPrimeP(), rSAPrivateCrtKey.getPrimeQ(), rSAPrivateCrtKey.getPrimeExponentP(), rSAPrivateCrtKey.getPrimeExponentQ(), rSAPrivateCrtKey.getCrtCoefficient());
    }

    static i b(RSAPublicKey rSAPublicKey) {
        return rSAPublicKey instanceof b ? ((b) rSAPublicKey).a() : new i(false, rSAPublicKey.getModulus(), rSAPublicKey.getPublicExponent());
    }
}
