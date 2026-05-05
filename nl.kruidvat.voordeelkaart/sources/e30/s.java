package e30;

import io.grpc.internal.s2;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes5.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f24877a = Logger.getLogger(s.class.getName());

    private s() {
    }

    public static io.grpc.r a(List<f30.d> list) {
        return io.grpc.k.c(b(list));
    }

    private static byte[][] b(List<f30.d> list) {
        byte[][] bArr = new byte[list.size() * 2][];
        int i11 = 0;
        for (f30.d dVar : list) {
            int i12 = i11 + 1;
            bArr[i11] = dVar.f27134a.L();
            i11 += 2;
            bArr[i12] = dVar.f27135b.L();
        }
        return s2.e(bArr);
    }

    public static io.grpc.r c(List<f30.d> list) {
        return io.grpc.k.c(b(list));
    }
}
