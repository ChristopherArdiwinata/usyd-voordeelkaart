package f30;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: FrameReader.java */
/* JADX INFO: loaded from: classes5.dex */
public interface b extends Closeable {

    /* JADX INFO: compiled from: FrameReader.java */
    public interface a {
        void l(int i11, long j11);

        void m(boolean z11, int i11, int i12);

        void n(int i11, int i12, List<d> list) throws IOException;

        void o();

        void p(int i11, int i12, int i13, boolean z11);

        void r(int i11, f30.a aVar);

        void s(int i11, f30.a aVar, jf0.h hVar);

        void t(boolean z11, int i11, jf0.g gVar, int i12, int i13) throws IOException;

        void u(boolean z11, boolean z12, int i11, int i12, List<d> list, e eVar);

        void v(boolean z11, i iVar);
    }

    boolean z0(a aVar) throws IOException;
}
