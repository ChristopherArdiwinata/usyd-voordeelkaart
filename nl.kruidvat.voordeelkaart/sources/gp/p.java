package gp;

import java.io.IOException;
import java.net.InetAddress;

/* JADX INFO: compiled from: InetAddressSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class p extends i0<InetAddress> implements ep.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f32868c;

    public p() {
        this(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // ep.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.o<?> a(ro.a0 r2, ro.d r3) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r1 = this;
            java.lang.Class r0 = r1.c()
            io.k$d r2 = r1.p(r2, r3, r0)
            if (r2 == 0) goto L1a
            io.k$c r2 = r2.i()
            boolean r3 = r2.a()
            if (r3 != 0) goto L18
            io.k$c r3 = io.k.c.ARRAY
            if (r2 != r3) goto L1a
        L18:
            r2 = 1
            goto L1b
        L1a:
            r2 = 0
        L1b:
            boolean r3 = r1.f32868c
            if (r2 == r3) goto L25
            gp.p r3 = new gp.p
            r3.<init>(r2)
            return r3
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.p.a(ro.a0, ro.d):ro.o");
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void f(InetAddress inetAddress, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        String strTrim;
        if (this.f32868c) {
            strTrim = inetAddress.getHostAddress();
        } else {
            strTrim = inetAddress.toString().trim();
            int iIndexOf = strTrim.indexOf(47);
            if (iIndexOf >= 0) {
                strTrim = iIndexOf == 0 ? strTrim.substring(1) : strTrim.substring(0, iIndexOf);
            }
        }
        eVar.v2(strTrim);
    }

    @Override // gp.i0, ro.o
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void g(InetAddress inetAddress, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.f(inetAddress, InetAddress.class, com.fasterxml.jackson.core.i.VALUE_STRING));
        f(inetAddress, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    public p(boolean z11) {
        super(InetAddress.class);
        this.f32868c = z11;
    }
}
