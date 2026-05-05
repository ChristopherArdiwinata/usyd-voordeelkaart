package yo;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: TypeResolutionContext.java */
/* JADX INFO: loaded from: classes4.dex */
public interface j0 {

    /* JADX INFO: compiled from: TypeResolutionContext.java */
    public static class a implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final hp.p f91013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final hp.o f91014b;

        public a(hp.p pVar, hp.o oVar) {
            this.f91013a = pVar;
            this.f91014b = oVar;
        }

        @Override // yo.j0
        public ro.k a(Type type) {
            return this.f91013a.N(type, this.f91014b);
        }
    }

    ro.k a(Type type);
}
