package w60;

import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _SequencesJvm.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\u0006\u0012\u0002\b\u00030\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"R", "Lw60/h;", "Ljava/lang/Class;", "klass", "v", "(Lw60/h;Ljava/lang/Class;)Lw60/h;", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/sequences/SequencesKt")
public class t extends r {
    public static <R> h<R> v(h<?> hVar, final Class<R> klass) {
        kotlin.jvm.internal.s.i(hVar, "<this>");
        kotlin.jvm.internal.s.i(klass, "klass");
        h<R> hVarG = w.G(hVar, new z30.l() { // from class: w60.s
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(t.w(klass, obj));
            }
        });
        kotlin.jvm.internal.s.g(hVarG, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesJvmKt.filterIsInstance>");
        return hVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(Class cls, Object obj) {
        return cls.isInstance(obj);
    }
}
