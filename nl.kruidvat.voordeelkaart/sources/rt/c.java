package rt;

import jt.g;
import rt.q;

/* JADX INFO: compiled from: KeySerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c<KeyT extends jt.g, SerializationT extends q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<KeyT> f66246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<SerializationT> f66247b;

    /* JADX INFO: compiled from: KeySerializer.java */
    class a extends c<KeyT, SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f66248c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f66248c = bVar;
        }
    }

    /* JADX INFO: compiled from: KeySerializer.java */
    public interface b<KeyT extends jt.g, SerializationT extends q> {
    }

    /* synthetic */ c(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <KeyT extends jt.g, SerializationT extends q> c<KeyT, SerializationT> a(b<KeyT, SerializationT> bVar, Class<KeyT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    public Class<KeyT> b() {
        return this.f66246a;
    }

    public Class<SerializationT> c() {
        return this.f66247b;
    }

    private c(Class<KeyT> cls, Class<SerializationT> cls2) {
        this.f66246a = cls;
        this.f66247b = cls2;
    }
}
