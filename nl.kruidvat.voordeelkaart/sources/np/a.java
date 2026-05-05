package np;

/* JADX INFO: compiled from: AutoValue_Event.java */
/* JADX INFO: loaded from: classes4.dex */
final class a<T> extends d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f54996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f54997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f54998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f54999d;

    a(Integer num, T t11, f fVar, g gVar, e eVar) {
        this.f54996a = num;
        if (t11 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f54997b = t11;
        if (fVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f54998c = fVar;
        this.f54999d = gVar;
    }

    @Override // np.d
    public Integer a() {
        return this.f54996a;
    }

    @Override // np.d
    public e b() {
        return null;
    }

    @Override // np.d
    public T c() {
        return this.f54997b;
    }

    @Override // np.d
    public f d() {
        return this.f54998c;
    }

    @Override // np.d
    public g e() {
        return this.f54999d;
    }

    public boolean equals(Object obj) {
        g gVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.f54996a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.f54997b.equals(dVar.c()) && this.f54998c.equals(dVar.d()) && ((gVar = this.f54999d) != null ? gVar.equals(dVar.e()) : dVar.e() == null)) {
                    dVar.b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f54996a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f54997b.hashCode()) * 1000003) ^ this.f54998c.hashCode()) * 1000003;
        g gVar = this.f54999d;
        return (iHashCode ^ (gVar != null ? gVar.hashCode() : 0)) * 1000003;
    }

    public String toString() {
        return "Event{code=" + this.f54996a + ", payload=" + this.f54997b + ", priority=" + this.f54998c + ", productData=" + this.f54999d + ", eventContext=" + ((Object) null) + "}";
    }
}
