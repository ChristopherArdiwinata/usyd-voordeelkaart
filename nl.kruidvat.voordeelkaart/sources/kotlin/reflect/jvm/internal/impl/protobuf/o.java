package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes5.dex */
public interface o extends p {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends Cloneable, p {
        a A(e eVar, f fVar) throws IOException;

        o build();
    }

    void a(CodedOutputStream codedOutputStream) throws IOException;

    q<? extends o> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();
}
