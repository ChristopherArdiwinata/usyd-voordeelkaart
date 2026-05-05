package bg0;

import ag0.q;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.t;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.OperatorException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PrivateKey f10385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected c f10386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f10387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Map f10388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f10389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f10390f;

    public f(PrivateKey privateKey) {
        c cVar = new c(new b());
        this.f10386b = cVar;
        this.f10387c = cVar;
        this.f10388d = new HashMap();
        this.f10389e = false;
        this.f10385a = a.a(privateKey);
    }

    protected Key g(wf0.a aVar, wf0.a aVar2, byte[] bArr) throws CMSException {
        if (!a.b(aVar.h())) {
            ah0.a aVarD = this.f10386b.b(aVar, this.f10385a).d(this.f10390f);
            if (!this.f10388d.isEmpty()) {
                for (t tVar : this.f10388d.keySet()) {
                    aVarD.c(tVar, (String) this.f10388d.get(tVar));
                }
            }
            try {
                Key keyI = this.f10386b.i(aVar2.h(), aVarD.b(aVar2, bArr));
                if (!this.f10389e) {
                    return keyI;
                }
                this.f10386b.j(aVar2, keyI);
                return keyI;
            } catch (OperatorException e11) {
                throw new CMSException("exception unwrapping key: " + e11.getMessage(), e11);
            }
        }
        try {
            of0.c cVarH = of0.c.h(bArr);
            of0.d dVarJ = cVarH.j();
            PublicKey publicKeyGeneratePublic = this.f10386b.f(aVar.h()).generatePublic(new X509EncodedKeySpec(dVarJ.i().getEncoded()));
            KeyAgreement keyAgreementE = this.f10386b.e(aVar.h());
            keyAgreementE.init(this.f10385a, new ug0.e(dVarJ.l()));
            keyAgreementE.doPhase(publicKeyGeneratePublic, true);
            t tVar2 = of0.a.f58009e;
            SecretKey secretKeyGenerateSecret = keyAgreementE.generateSecret(tVar2.y());
            Cipher cipherC = this.f10386b.c(tVar2);
            cipherC.init(4, secretKeyGenerateSecret, new ug0.a(dVarJ.h(), dVarJ.l()));
            of0.b bVarI = cVarH.i();
            return cipherC.unwrap(ti0.a.h(bVarI.h(), bVarI.j()), this.f10386b.h(aVar2.h()), 3);
        } catch (Exception e12) {
            throw new CMSException("exception unwrapping key: " + e12.getMessage(), e12);
        }
    }
}
