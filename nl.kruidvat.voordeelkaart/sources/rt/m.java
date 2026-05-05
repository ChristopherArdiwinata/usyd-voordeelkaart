package rt;

import com.google.crypto.tink.shaded.protobuf.p0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PrimitiveFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m<PrimitiveT, KeyProtoT extends p0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<PrimitiveT> f66276a;

    public m(Class<PrimitiveT> cls) {
        this.f66276a = cls;
    }

    public abstract PrimitiveT a(KeyProtoT keyprotot) throws GeneralSecurityException;

    final Class<PrimitiveT> b() {
        return this.f66276a;
    }
}
