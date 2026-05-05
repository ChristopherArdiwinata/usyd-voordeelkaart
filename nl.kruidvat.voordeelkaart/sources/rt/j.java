package rt;

import rt.q;

/* JADX INFO: compiled from: ParametersParser.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j<SerializationT extends q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yt.a f66267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<SerializationT> f66268b;

    /* JADX INFO: compiled from: ParametersParser.java */
    class a extends j<SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f66269c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(yt.a aVar, Class cls, b bVar) {
            super(aVar, cls, null);
            this.f66269c = bVar;
        }
    }

    /* JADX INFO: compiled from: ParametersParser.java */
    public interface b<SerializationT extends q> {
    }

    /* synthetic */ j(yt.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static <SerializationT extends q> j<SerializationT> a(b<SerializationT> bVar, yt.a aVar, Class<SerializationT> cls) {
        return new a(aVar, cls, bVar);
    }

    public final yt.a b() {
        return this.f66267a;
    }

    public final Class<SerializationT> c() {
        return this.f66268b;
    }

    private j(yt.a aVar, Class<SerializationT> cls) {
        this.f66267a = aVar;
        this.f66268b = cls;
    }
}
