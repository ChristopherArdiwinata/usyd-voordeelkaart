package fp;

import io.r;
import ro.a0;

/* JADX INFO: compiled from: AttributePropertyWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends ep.s {
    protected final String A;

    protected a(String str, yo.u uVar, ip.b bVar, ro.k kVar) {
        this(str, uVar, bVar, kVar, uVar.j());
    }

    public static a H(String str, yo.u uVar, ip.b bVar, ro.k kVar) {
        return new a(str, uVar, bVar, kVar);
    }

    @Override // ep.s
    protected Object F(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        return a0Var.Y(this.A);
    }

    @Override // ep.s
    public ep.s G(to.q<?> qVar, yo.d dVar, yo.u uVar, ro.k kVar) {
        throw new IllegalStateException("Should not be called on this type");
    }

    protected a(String str, yo.u uVar, ip.b bVar, ro.k kVar, r.b bVar2) {
        super(uVar, bVar, kVar, null, null, null, bVar2, null);
        this.A = str;
    }
}
