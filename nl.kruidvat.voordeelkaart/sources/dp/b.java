package dp;

import java.io.IOException;
import java.io.Serializable;
import ro.a0;

/* JADX INFO: compiled from: BaseJsonNode.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends ro.m implements Serializable {
    protected b() {
    }

    @Override // ro.n
    public abstract void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException;

    public String toString() {
        return k.b(this);
    }
}
