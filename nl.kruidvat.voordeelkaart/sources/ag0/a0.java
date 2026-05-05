package ag0;

import java.io.IOException;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected z f2207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected wf0.a f2208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected wf0.a f2209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected h f2210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c0 f2211e;

    a0(wf0.a aVar, wf0.a aVar2, h hVar, a aVar3) {
        this.f2208b = aVar;
        this.f2209c = aVar2;
        this.f2210d = hVar;
    }

    public byte[] a(y yVar) throws CMSException {
        try {
            return j.c(b(yVar).a());
        } catch (IOException e11) {
            throw new CMSException("unable to parse internal stream: " + e11.getMessage(), e11);
        }
    }

    public i b(y yVar) throws CMSException, IOException {
        this.f2211e = d(yVar);
        return new i(this.f2210d.getContentType(), this.f2211e.a(this.f2210d.a()));
    }

    public z c() {
        return this.f2207a;
    }

    protected abstract c0 d(y yVar) throws CMSException, IOException;
}
