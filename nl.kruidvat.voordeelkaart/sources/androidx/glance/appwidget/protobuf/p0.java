package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public interface p0 extends q0 {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends q0, Cloneable {
        a X0(h hVar, n nVar) throws IOException;

        p0 build();

        p0 buildPartial();

        a p0(p0 p0Var);
    }

    void a(CodedOutputStream codedOutputStream) throws IOException;

    x0<? extends p0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    g toByteString();
}
