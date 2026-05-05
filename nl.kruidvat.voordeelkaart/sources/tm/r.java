package tm;

import java.io.IOException;

/* JADX INFO: compiled from: IntegerParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class r implements n0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f73945a = new r();

    private r() {
    }

    @Override // tm.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(um.c cVar, float f11) throws IOException {
        return Integer.valueOf(Math.round(s.g(cVar) * f11));
    }
}
