package wo;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends g0<ByteBuffer> {
    protected h() {
        super((Class<?>) ByteBuffer.class);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public ByteBuffer e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return ByteBuffer.wrap(gVar.I());
    }

    @Override // wo.g0, ro.l
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public ByteBuffer f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, ByteBuffer byteBuffer) throws IOException {
        ip.g gVar3 = new ip.g(byteBuffer);
        gVar.s2(gVar2.R(), gVar3);
        gVar3.close();
        return byteBuffer;
    }

    @Override // wo.g0, ro.l
    public hp.g q() {
        return hp.g.Binary;
    }
}
