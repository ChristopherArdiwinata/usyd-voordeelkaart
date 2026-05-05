package bg0;

import ag0.c0;
import java.io.InputStream;
import java.security.PrivateKey;
import javax.crypto.Cipher;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
public class e extends f {

    class a implements zg0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wf0.a f10382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Cipher f10383b;

        a(wf0.a aVar, Cipher cipher) {
            this.f10382a = aVar;
            this.f10383b = cipher;
        }

        @Override // zg0.e
        public InputStream a(InputStream inputStream) {
            return new pg0.a(inputStream, this.f10383b);
        }
    }

    public e(PrivateKey privateKey) {
        super(privateKey);
    }

    @Override // ag0.q
    public c0 a(wf0.a aVar, wf0.a aVar2, byte[] bArr) throws CMSException {
        return new c0(new a(aVar2, this.f10387c.d(g(aVar, aVar2, bArr), aVar2)));
    }
}
