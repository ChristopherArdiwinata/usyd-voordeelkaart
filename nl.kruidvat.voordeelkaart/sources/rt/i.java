package rt;

import com.google.crypto.tink.internal.TinkBugException;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;
import jt.u;
import jt.y;
import rt.r;

/* JADX INFO: compiled from: MutableSerializationRegistry.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i f66265b = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<r> f66266a = new AtomicReference<>(new r.b().e());

    public static i a() {
        return f66265b;
    }

    public <SerializationT extends q> boolean b(SerializationT serializationt) {
        return this.f66266a.get().e(serializationt);
    }

    public <SerializationT extends q> jt.g c(SerializationT serializationt, y yVar) throws GeneralSecurityException {
        return this.f66266a.get().f(serializationt, yVar);
    }

    public jt.g d(o oVar, y yVar) throws GeneralSecurityException {
        if (yVar == null) {
            throw new NullPointerException("access cannot be null");
        }
        if (b(oVar)) {
            return c(oVar, yVar);
        }
        try {
            return new e(oVar, yVar);
        } catch (GeneralSecurityException e11) {
            throw new TinkBugException("Creating a LegacyProtoKey failed", e11);
        }
    }

    public synchronized <SerializationT extends q> void e(b<SerializationT> bVar) throws GeneralSecurityException {
        this.f66266a.set(new r.b(this.f66266a.get()).f(bVar).e());
    }

    public synchronized <KeyT extends jt.g, SerializationT extends q> void f(c<KeyT, SerializationT> cVar) throws GeneralSecurityException {
        this.f66266a.set(new r.b(this.f66266a.get()).g(cVar).e());
    }

    public synchronized <SerializationT extends q> void g(j<SerializationT> jVar) throws GeneralSecurityException {
        this.f66266a.set(new r.b(this.f66266a.get()).h(jVar).e());
    }

    public synchronized <ParametersT extends u, SerializationT extends q> void h(k<ParametersT, SerializationT> kVar) throws GeneralSecurityException {
        this.f66266a.set(new r.b(this.f66266a.get()).i(kVar).e());
    }
}
