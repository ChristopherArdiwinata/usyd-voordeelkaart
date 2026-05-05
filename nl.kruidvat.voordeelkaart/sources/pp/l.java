package pp;

/* JADX INFO: compiled from: ForcedSender.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public static void a(np.i<?> iVar, np.f fVar) {
        if (!(iVar instanceof s)) {
            tp.a.g("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", iVar);
        } else {
            u.c().e().l(((s) iVar).d().f(fVar), 1);
        }
    }
}
