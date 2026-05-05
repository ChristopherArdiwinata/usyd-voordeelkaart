package fp;

import gp.j0;
import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: FailingSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends j0<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final String f30566c;

    public c(String str) {
        super(Object.class);
        this.f30566c = str;
    }

    @Override // gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        a0Var.t0(this.f30566c, new Object[0]);
    }
}
