package rt;

import jt.u;
import rt.q;

/* JADX INFO: compiled from: ParametersSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k<ParametersT extends u, SerializationT extends q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<ParametersT> f66270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<SerializationT> f66271b;

    /* JADX INFO: compiled from: ParametersSerializer.java */
    class a extends k<ParametersT, SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f66272c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f66272c = bVar;
        }
    }

    /* JADX INFO: compiled from: ParametersSerializer.java */
    public interface b<ParametersT extends u, SerializationT extends q> {
    }

    /* synthetic */ k(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <ParametersT extends u, SerializationT extends q> k<ParametersT, SerializationT> a(b<ParametersT, SerializationT> bVar, Class<ParametersT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    public Class<ParametersT> b() {
        return this.f66270a;
    }

    public Class<SerializationT> c() {
        return this.f66271b;
    }

    private k(Class<ParametersT> cls, Class<SerializationT> cls2) {
        this.f66270a = cls;
        this.f66271b = cls2;
    }
}
