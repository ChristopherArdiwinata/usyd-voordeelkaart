package rt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.p0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import jt.l;
import ot.b;
import wt.y;

/* JADX INFO: compiled from: KeyTypeManager.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<KeyProtoT extends p0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<KeyProtoT> f66249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, m<?, KeyProtoT>> f66250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f66251c;

    /* JADX INFO: compiled from: KeyTypeManager.java */
    public static abstract class a<KeyFormatProtoT extends p0, KeyProtoT extends p0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<KeyFormatProtoT> f66252a;

        /* JADX INFO: renamed from: rt.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KeyTypeManager.java */
        public static final class C1035a<KeyFormatProtoT> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public KeyFormatProtoT f66253a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public l.b f66254b;

            public C1035a(KeyFormatProtoT keyformatprotot, l.b bVar) {
                this.f66253a = keyformatprotot;
                this.f66254b = bVar;
            }
        }

        public a(Class<KeyFormatProtoT> cls) {
            this.f66252a = cls;
        }

        public abstract KeyProtoT a(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;

        public final Class<KeyFormatProtoT> b() {
            return this.f66252a;
        }

        public Map<String, C1035a<KeyFormatProtoT>> c() throws GeneralSecurityException {
            return Collections.EMPTY_MAP;
        }

        public abstract KeyFormatProtoT d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException;

        public abstract void e(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;
    }

    @SafeVarargs
    protected d(Class<KeyProtoT> cls, m<?, KeyProtoT>... mVarArr) {
        this.f66249a = cls;
        HashMap map = new HashMap();
        for (m<?, KeyProtoT> mVar : mVarArr) {
            if (map.containsKey(mVar.b())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + mVar.b().getCanonicalName());
            }
            map.put(mVar.b(), mVar);
        }
        if (mVarArr.length > 0) {
            this.f66251c = mVarArr[0].b();
        } else {
            this.f66251c = Void.class;
        }
        this.f66250b = Collections.unmodifiableMap(map);
    }

    public b.EnumC0911b a() {
        return b.EnumC0911b.ALGORITHM_NOT_FIPS;
    }

    public final Class<?> b() {
        return this.f66251c;
    }

    public final Class<KeyProtoT> c() {
        return this.f66249a;
    }

    public abstract String d();

    public final <P> P e(KeyProtoT keyprotot, Class<P> cls) throws GeneralSecurityException {
        m<?, KeyProtoT> mVar = this.f66250b.get(cls);
        if (mVar != null) {
            return (P) mVar.a(keyprotot);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract a<?, KeyProtoT> f();

    public abstract y.c g();

    public abstract KeyProtoT h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException;

    public final Set<Class<?>> i() {
        return this.f66250b.keySet();
    }

    public abstract void j(KeyProtoT keyprotot) throws GeneralSecurityException;
}
