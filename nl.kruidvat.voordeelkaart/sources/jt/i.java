package jt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.p0;
import java.security.GeneralSecurityException;
import rt.d;

/* JADX INFO: compiled from: KeyManagerImpl.java */
/* JADX INFO: loaded from: classes4.dex */
class i<PrimitiveT, KeyProtoT extends p0> implements h<PrimitiveT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rt.d<KeyProtoT> f42680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<PrimitiveT> f42681b;

    /* JADX INFO: compiled from: KeyManagerImpl.java */
    private static class a<KeyFormatProtoT extends p0, KeyProtoT extends p0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d.a<KeyFormatProtoT, KeyProtoT> f42682a;

        a(d.a<KeyFormatProtoT, KeyProtoT> aVar) {
            this.f42682a = aVar;
        }

        private KeyProtoT b(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException {
            this.f42682a.e(keyformatprotot);
            return (KeyProtoT) this.f42682a.a(keyformatprotot);
        }

        KeyProtoT a(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException, GeneralSecurityException {
            return (KeyProtoT) b(this.f42682a.d(hVar));
        }
    }

    public i(rt.d<KeyProtoT> dVar, Class<PrimitiveT> cls) {
        if (!dVar.i().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", dVar.toString(), cls.getName()));
        }
        this.f42680a = dVar;
        this.f42681b = cls;
    }

    private a<?, KeyProtoT> e() {
        return new a<>(this.f42680a.f());
    }

    private PrimitiveT f(KeyProtoT keyprotot) throws GeneralSecurityException {
        if (Void.class.equals(this.f42681b)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f42680a.j(keyprotot);
        return (PrimitiveT) this.f42680a.e(keyprotot, this.f42681b);
    }

    @Override // jt.h
    public final wt.y a(com.google.crypto.tink.shaded.protobuf.h hVar) throws GeneralSecurityException {
        try {
            return wt.y.V().t(b()).u(e().a(hVar).toByteString()).s(this.f42680a.g()).build();
        } catch (InvalidProtocolBufferException e11) {
            throw new GeneralSecurityException("Unexpected proto", e11);
        }
    }

    @Override // jt.h
    public final String b() {
        return this.f42680a.d();
    }

    @Override // jt.h
    public final PrimitiveT c(com.google.crypto.tink.shaded.protobuf.h hVar) throws GeneralSecurityException {
        try {
            return f(this.f42680a.h(hVar));
        } catch (InvalidProtocolBufferException e11) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f42680a.c().getName(), e11);
        }
    }

    @Override // jt.h
    public final p0 d(com.google.crypto.tink.shaded.protobuf.h hVar) throws GeneralSecurityException {
        try {
            return e().a(hVar);
        } catch (InvalidProtocolBufferException e11) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f42680a.f().b().getName(), e11);
        }
    }
}
