package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes4.dex */
public interface p0 extends q0 {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends q0, Cloneable {
        a A0(p0 p0Var);

        p0 build();

        p0 buildPartial();

        a o0(i iVar, o oVar) throws IOException;
    }

    void a(CodedOutputStream codedOutputStream) throws IOException;

    x0<? extends p0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    h toByteString();
}
