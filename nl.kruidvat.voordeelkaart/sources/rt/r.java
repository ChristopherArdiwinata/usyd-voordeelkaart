package rt;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import jt.u;
import jt.y;

/* JADX INFO: compiled from: SerializationRegistry.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<d, rt.c<?, ?>> f66290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<c, rt.b<?>> f66291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<d, k<?, ?>> f66292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<c, j<?>> f66293d;

    /* JADX INFO: compiled from: SerializationRegistry.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<? extends q> f66298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final yt.a f66299b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f66298a.equals(this.f66298a) && cVar.f66299b.equals(this.f66299b);
        }

        public int hashCode() {
            return Objects.hash(this.f66298a, this.f66299b);
        }

        public String toString() {
            return this.f66298a.getSimpleName() + ", object identifier: " + this.f66299b;
        }

        private c(Class<? extends q> cls, yt.a aVar) {
            this.f66298a = cls;
            this.f66299b = aVar;
        }
    }

    /* JADX INFO: compiled from: SerializationRegistry.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f66300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<? extends q> f66301b;

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.f66300a.equals(this.f66300a) && dVar.f66301b.equals(this.f66301b);
        }

        public int hashCode() {
            return Objects.hash(this.f66300a, this.f66301b);
        }

        public String toString() {
            return this.f66300a.getSimpleName() + " with serialization type: " + this.f66301b.getSimpleName();
        }

        private d(Class<?> cls, Class<? extends q> cls2) {
            this.f66300a = cls;
            this.f66301b = cls2;
        }
    }

    public <SerializationT extends q> boolean e(SerializationT serializationt) {
        return this.f66291b.containsKey(new c(serializationt.getClass(), serializationt.a()));
    }

    public <SerializationT extends q> jt.g f(SerializationT serializationt, y yVar) throws GeneralSecurityException {
        c cVar = new c(serializationt.getClass(), serializationt.a());
        if (this.f66291b.containsKey(cVar)) {
            return this.f66291b.get(cVar).d(serializationt, yVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    private r(b bVar) {
        this.f66290a = new HashMap(bVar.f66294a);
        this.f66291b = new HashMap(bVar.f66295b);
        this.f66292c = new HashMap(bVar.f66296c);
        this.f66293d = new HashMap(bVar.f66297d);
    }

    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<d, rt.c<?, ?>> f66294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<c, rt.b<?>> f66295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<d, k<?, ?>> f66296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map<c, j<?>> f66297d;

        public b() {
            this.f66294a = new HashMap();
            this.f66295b = new HashMap();
            this.f66296c = new HashMap();
            this.f66297d = new HashMap();
        }

        r e() {
            return new r(this);
        }

        public <SerializationT extends q> b f(rt.b<SerializationT> bVar) throws GeneralSecurityException {
            c cVar = new c(bVar.c(), bVar.b());
            if (!this.f66295b.containsKey(cVar)) {
                this.f66295b.put(cVar, bVar);
                return this;
            }
            rt.b<?> bVar2 = this.f66295b.get(cVar);
            if (bVar2.equals(bVar) && bVar.equals(bVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public <KeyT extends jt.g, SerializationT extends q> b g(rt.c<KeyT, SerializationT> cVar) throws GeneralSecurityException {
            d dVar = new d(cVar.b(), cVar.c());
            if (!this.f66294a.containsKey(dVar)) {
                this.f66294a.put(dVar, cVar);
                return this;
            }
            rt.c<?, ?> cVar2 = this.f66294a.get(dVar);
            if (cVar2.equals(cVar) && cVar.equals(cVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public <SerializationT extends q> b h(j<SerializationT> jVar) throws GeneralSecurityException {
            c cVar = new c(jVar.c(), jVar.b());
            if (!this.f66297d.containsKey(cVar)) {
                this.f66297d.put(cVar, jVar);
                return this;
            }
            j<?> jVar2 = this.f66297d.get(cVar);
            if (jVar2.equals(jVar) && jVar.equals(jVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public <ParametersT extends u, SerializationT extends q> b i(k<ParametersT, SerializationT> kVar) throws GeneralSecurityException {
            d dVar = new d(kVar.b(), kVar.c());
            if (!this.f66296c.containsKey(dVar)) {
                this.f66296c.put(dVar, kVar);
                return this;
            }
            k<?, ?> kVar2 = this.f66296c.get(dVar);
            if (kVar2.equals(kVar) && kVar.equals(kVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b(r rVar) {
            this.f66294a = new HashMap(rVar.f66290a);
            this.f66295b = new HashMap(rVar.f66291b);
            this.f66296c = new HashMap(rVar.f66292c);
            this.f66297d = new HashMap(rVar.f66293d);
        }
    }
}
