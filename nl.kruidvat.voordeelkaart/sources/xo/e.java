package xo;

import java.beans.ConstructorProperties;
import java.beans.Transient;
import ro.w;
import yo.o;
import yo.p;

/* JADX INFO: compiled from: Java7SupportImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class e extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f87705b = ConstructorProperties.class;

    @Override // xo.d
    public w a(o oVar) {
        ConstructorProperties constructorPropertiesC;
        p pVarR = oVar.r();
        if (pVarR == null || (constructorPropertiesC = pVarR.c(ConstructorProperties.class)) == null) {
            return null;
        }
        String[] strArrValue = constructorPropertiesC.value();
        int iQ = oVar.q();
        if (iQ < strArrValue.length) {
            return w.a(strArrValue[iQ]);
        }
        return null;
    }

    @Override // xo.d
    public Boolean b(yo.b bVar) {
        Transient transientC = bVar.c(Transient.class);
        if (transientC != null) {
            return Boolean.valueOf(transientC.value());
        }
        return null;
    }

    @Override // xo.d
    public Boolean c(yo.b bVar) {
        if (bVar.c(ConstructorProperties.class) != null) {
            return Boolean.TRUE;
        }
        return null;
    }
}
