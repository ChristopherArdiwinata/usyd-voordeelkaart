package g60;

import k60.e1;

/* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface x {

    /* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
    public static final class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f31450a = new a();

        private a() {
        }

        @Override // g60.x
        public k60.t0 a(o50.r proto, String flexibleId, e1 lowerBound, e1 upperBound) {
            kotlin.jvm.internal.s.i(proto, "proto");
            kotlin.jvm.internal.s.i(flexibleId, "flexibleId");
            kotlin.jvm.internal.s.i(lowerBound, "lowerBound");
            kotlin.jvm.internal.s.i(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    k60.t0 a(o50.r rVar, String str, e1 e1Var, e1 e1Var2);
}
