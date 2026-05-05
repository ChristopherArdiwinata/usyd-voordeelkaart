package yo;

import io.r;
import java.util.Iterator;
import ro.b;

/* JADX INFO: compiled from: BeanPropertyDefinition.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u implements ip.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final r.b f91069a = r.b.c();

    public abstract boolean B();

    public abstract boolean C();

    public boolean D(ro.w wVar) {
        return getFullName().equals(wVar);
    }

    public abstract boolean E();

    public abstract boolean F();

    public boolean G() {
        return F();
    }

    public boolean H() {
        return false;
    }

    public boolean d() {
        return t() != null;
    }

    public abstract ro.w getFullName();

    @Override // ip.t
    public abstract String getName();

    public boolean h() {
        return o() != null;
    }

    public abstract ro.v i();

    public abstract r.b j();

    public e0 k() {
        return null;
    }

    public String l() {
        b.a aVarM = m();
        if (aVarM == null) {
            return null;
        }
        return aVarM.b();
    }

    public b.a m() {
        return null;
    }

    public Class<?>[] n() {
        return null;
    }

    public k o() {
        l lVarS = s();
        return lVarS == null ? r() : lVarS;
    }

    public abstract o p();

    public Iterator<o> q() {
        return ip.h.n();
    }

    public abstract i r();

    public abstract l s();

    public k t() {
        o oVarP = p();
        if (oVarP != null) {
            return oVarP;
        }
        l lVarY = y();
        return lVarY == null ? r() : lVarY;
    }

    public k u() {
        l lVarY = y();
        return lVarY == null ? r() : lVarY;
    }

    public abstract k v();

    public abstract ro.k w();

    public abstract Class<?> x();

    public abstract l y();

    public abstract ro.w z();
}
