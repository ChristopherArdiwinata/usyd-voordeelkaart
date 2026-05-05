package gp;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class g extends i0<ByteBuffer> {
    public g() {
        super(ByteBuffer.class);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void f(ByteBuffer byteBuffer, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        if (byteBuffer.hasArray()) {
            int iPosition = byteBuffer.position();
            eVar.X0(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, byteBuffer.limit() - iPosition);
            return;
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        if (byteBufferAsReadOnlyBuffer.position() > 0) {
            byteBufferAsReadOnlyBuffer.rewind();
        }
        ip.f fVar = new ip.f(byteBufferAsReadOnlyBuffer);
        eVar.P0(fVar, byteBufferAsReadOnlyBuffer.remaining());
        fVar.close();
    }
}
