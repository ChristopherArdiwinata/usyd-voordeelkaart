package ag0;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
interface h {
    InputStream a() throws CMSException, IOException;

    org.bouncycastle.asn1.t getContentType();
}
