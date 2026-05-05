package com.tom_roush.pdfbox.pdmodel.encryption;

import ag0.a0;
import ag0.r;
import ag0.z;
import com.adyen.checkout.components.core.Address;
import g20.i;
import g20.o;
import java.io.IOException;
import java.math.BigInteger;
import java.security.KeyStoreException;
import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import n20.g;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: compiled from: PublicKeySecurityHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends e {
    public b() {
    }

    private void B(StringBuilder sb2, r rVar, X509Certificate x509Certificate, yf0.b bVar) {
        BigInteger bigIntegerB = rVar.b();
        if (bigIntegerB != null) {
            BigInteger serialNumber = x509Certificate.getSerialNumber();
            String string = serialNumber != null ? serialNumber.toString(16) : "unknown";
            sb2.append("serial-#: rid ");
            sb2.append(bigIntegerB.toString(16));
            sb2.append(" vs. cert ");
            sb2.append(string);
            sb2.append(" issuer: rid '");
            sb2.append(rVar.a());
            sb2.append("' vs. cert '");
            sb2.append(bVar == null ? Address.ADDRESS_NULL_PLACEHOLDER : bVar.b());
            sb2.append("' ");
        }
    }

    @Override // com.tom_roush.pdfbox.pdmodel.encryption.e
    public void s(n20.d dVar, g20.a aVar, n20.b bVar) throws IOException {
        byte[] bArrDigest;
        n20.f fVar;
        n20.c cVar;
        if (!(bVar instanceof n20.f)) {
            throw new IOException("Provided decryption material is not compatible with the document - did you pass a null keyStore?");
        }
        n20.c cVarC = dVar.c();
        if (cVarC != null && cVarC.c() != 0) {
            x(cVarC.c());
            v(cVarC.d());
        } else if (dVar.e() != 0) {
            x(dVar.e());
            v(dVar.r());
        }
        n20.f fVar2 = (n20.f) bVar;
        try {
            X509Certificate x509CertificateA = fVar2.a();
            byte[] bArrA = null;
            yf0.b bVar2 = x509CertificateA != null ? new yf0.b(x509CertificateA.getEncoded()) : null;
            g20.d dVarA = dVar.d0();
            i iVar = i.f30922d9;
            g20.a aVarB1 = dVarA.b1(iVar);
            if (aVarB1 == null && cVarC != null) {
                aVarB1 = cVarC.d0().b1(iVar);
            }
            if (aVarB1 == null) {
                throw new IOException("/Recipients entry is missing in encryption dictionary");
            }
            int size = aVarB1.size();
            byte[][] bArr = new byte[size][];
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            boolean z11 = false;
            int length = 0;
            while (i11 < aVarB1.size()) {
                byte[] bArrR0 = ((o) aVarB1.R1(i11)).r0();
                Iterator<a0> it = new ag0.c(bArrR0).a().a().iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        fVar = fVar2;
                        break;
                    }
                    a0 next = it.next();
                    fVar = fVar2;
                    z zVarC = next.c();
                    if (!z11 && zVarC.W0(bVar2)) {
                        z11 = true;
                        bArrA = next.a(new bg0.e((PrivateKey) fVar.b()));
                        break;
                    }
                    int i13 = i12 + 1;
                    if (x509CertificateA != null) {
                        cVar = cVarC;
                        sb2.append('\n');
                        sb2.append(i13);
                        sb2.append(": ");
                        if (zVarC instanceof r) {
                            B(sb2, (r) zVarC, x509CertificateA, bVar2);
                        }
                    } else {
                        cVar = cVarC;
                    }
                    cVarC = cVar;
                    fVar2 = fVar;
                    i12 = i13;
                }
                n20.c cVar2 = cVarC;
                bArr[i11] = bArrR0;
                length += bArrR0.length;
                i11++;
                cVarC = cVar2;
                fVar2 = fVar;
            }
            n20.c cVar3 = cVarC;
            if (!z11 || bArrA == null) {
                throw new IOException("The certificate matches none of " + aVarB1.size() + " recipient entries" + sb2.toString());
            }
            if (bArrA.length != 24) {
                throw new IOException("The enveloped data does not contain 24 bytes");
            }
            byte[] bArr2 = new byte[4];
            int length2 = 20;
            System.arraycopy(bArrA, 20, bArr2, 0, 4);
            n20.a aVar2 = new n20.a(bArr2);
            aVar2.k();
            u(aVar2);
            byte[] bArrL = new byte[length + 20];
            int i14 = 0;
            System.arraycopy(bArrA, 0, bArrL, 0, 20);
            int i15 = 0;
            while (i15 < size) {
                byte[] bArr3 = bArr[i15];
                System.arraycopy(bArr3, i14, bArrL, length2, bArr3.length);
                length2 += bArr3.length;
                i15++;
                i14 = 0;
            }
            if (dVar.q() == 4 || dVar.q() == 5) {
                if (!q()) {
                    bArrL = ti0.a.l(bArrL, length + 24);
                    System.arraycopy(new byte[]{-1, -1, -1, -1}, 0, bArrL, bArrL.length - 4, 4);
                }
                bArrDigest = dVar.q() == 4 ? a.b().digest(bArrL) : a.c().digest(bArrL);
                if (cVar3 != null) {
                    i iVarB = cVar3.b();
                    t(i.f31046p.equals(iVarB) || i.f31057q.equals(iVarB));
                }
            } else {
                bArrDigest = a.b().digest(bArrL);
            }
            w(new byte[o() / 8]);
            System.arraycopy(bArrDigest, 0, n(), 0, o() / 8);
        } catch (KeyStoreException e11) {
            throw new IOException(e11);
        } catch (CertificateEncodingException e12) {
            throw new IOException(e12);
        } catch (CMSException e13) {
            throw new IOException(e13);
        }
    }

    public b(g gVar) {
        y(gVar);
        x(gVar.a());
    }
}
