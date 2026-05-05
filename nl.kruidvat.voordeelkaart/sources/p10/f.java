package p10;

import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import p10.i;

/* JADX INFO: compiled from: JsonAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f<T> {

    /* JADX INFO: compiled from: JsonAdapter.java */
    public interface a {
        f<?> a(Type type, Set<? extends Annotation> set, q qVar);
    }

    public final T a(String str) throws IOException {
        i iVarB0 = i.b0(new jf0.e().f0(str));
        T tB = b(iVarB0);
        if (c() || iVarB0.d0() == i.b.END_DOCUMENT) {
            return tB;
        }
        throw new JsonDataException("JSON document was not fully consumed.");
    }

    public abstract T b(i iVar) throws IOException;

    boolean c() {
        return false;
    }

    public final f<T> d() {
        return this instanceof q10.a ? this : new q10.a(this);
    }

    public final f<T> e() {
        return this instanceof q10.b ? this : new q10.b(this);
    }

    public final String f(T t11) {
        jf0.e eVar = new jf0.e();
        try {
            g(eVar, t11);
            return eVar.c1();
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    public final void g(jf0.f fVar, T t11) throws IOException {
        h(n.A(fVar), t11);
    }

    public abstract void h(n nVar, T t11) throws IOException;
}
