package xp;

/* JADX INFO: compiled from: EventStoreModule_SchemaVersionFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements rp.b<Integer> {

    /* JADX INFO: compiled from: EventStoreModule_SchemaVersionFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f87735a = new i();
    }

    public static i a() {
        return a.f87735a;
    }

    public static int c() {
        return f.c();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
