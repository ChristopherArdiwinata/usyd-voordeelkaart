package fp;

import gp.j0;
import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: UnsupportedTypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class r extends j0<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.k f30617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final String f30618d;

    public r(ro.k kVar, String str) {
        super(Object.class);
        this.f30617c = kVar;
        this.f30618d = str;
    }

    @Override // gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        a0Var.q(this.f30617c, this.f30618d);
    }
}
