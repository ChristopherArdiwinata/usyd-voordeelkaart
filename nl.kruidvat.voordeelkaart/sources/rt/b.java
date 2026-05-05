package rt;

import java.security.GeneralSecurityException;
import jt.y;
import rt.q;

/* JADX INFO: compiled from: KeyParser.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<SerializationT extends q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yt.a f66243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<SerializationT> f66244b;

    /* JADX INFO: compiled from: KeyParser.java */
    class a extends b<SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1034b f66245c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(yt.a aVar, Class cls, InterfaceC1034b interfaceC1034b) {
            super(aVar, cls, null);
            this.f66245c = interfaceC1034b;
        }

        @Override // rt.b
        public jt.g d(SerializationT serializationt, y yVar) throws GeneralSecurityException {
            return this.f66245c.a(serializationt, yVar);
        }
    }

    /* JADX INFO: renamed from: rt.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KeyParser.java */
    public interface InterfaceC1034b<SerializationT extends q> {
        jt.g a(SerializationT serializationt, y yVar) throws GeneralSecurityException;
    }

    /* synthetic */ b(yt.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static <SerializationT extends q> b<SerializationT> a(InterfaceC1034b<SerializationT> interfaceC1034b, yt.a aVar, Class<SerializationT> cls) {
        return new a(aVar, cls, interfaceC1034b);
    }

    public final yt.a b() {
        return this.f66243a;
    }

    public final Class<SerializationT> c() {
        return this.f66244b;
    }

    public abstract jt.g d(SerializationT serializationt, y yVar) throws GeneralSecurityException;

    private b(yt.a aVar, Class<SerializationT> cls) {
        this.f66243a = aVar;
        this.f66244b = cls;
    }
}
