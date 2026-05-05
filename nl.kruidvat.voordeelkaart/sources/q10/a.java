package q10;

import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import p10.f;
import p10.i;
import p10.n;

/* JADX INFO: compiled from: NonNullJsonAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a<T> extends f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<T> f62316a;

    public a(f<T> fVar) {
        this.f62316a = fVar;
    }

    @Override // p10.f
    public T b(i iVar) throws IOException {
        if (iVar.d0() != i.b.NULL) {
            return this.f62316a.b(iVar);
        }
        throw new JsonDataException("Unexpected null at " + iVar.getPath());
    }

    @Override // p10.f
    public void h(n nVar, T t11) throws IOException {
        if (t11 != null) {
            this.f62316a.h(nVar, t11);
            return;
        }
        throw new JsonDataException("Unexpected null at " + nVar.getPath());
    }

    public String toString() {
        return this.f62316a + ".nonNull()";
    }
}
