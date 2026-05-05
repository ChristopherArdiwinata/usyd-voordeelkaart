package f30;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: FrameWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public interface c extends Closeable {
    void F0(i iVar) throws IOException;

    void I1(boolean z11, boolean z12, int i11, int i12, List<d> list) throws IOException;

    int J0();

    void P() throws IOException;

    void Z(boolean z11, int i11, jf0.e eVar, int i12) throws IOException;

    void e1(int i11, a aVar, byte[] bArr) throws IOException;

    void flush() throws IOException;

    void g1(i iVar) throws IOException;

    void l(int i11, long j11) throws IOException;

    void m(boolean z11, int i11, int i12) throws IOException;

    void r(int i11, a aVar) throws IOException;
}
