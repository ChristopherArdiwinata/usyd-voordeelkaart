package qo;

import com.fasterxml.jackson.core.exc.StreamConstraintsException;

/* JADX INFO: compiled from: ReadConstrainedTextBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public final class m extends p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.fasterxml.jackson.core.n f63544m;

    public m(com.fasterxml.jackson.core.n nVar, a aVar) {
        super(aVar);
        this.f63544m = nVar;
    }

    @Override // qo.p
    protected void C(int i11) throws StreamConstraintsException {
        this.f63544m.f(i11);
    }
}
