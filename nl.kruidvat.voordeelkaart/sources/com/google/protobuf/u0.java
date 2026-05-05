package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes4.dex */
public interface u0 extends v0 {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends v0, Cloneable {
        a a0(u0 u0Var);

        a b0(j jVar, p pVar) throws IOException;

        u0 build();

        u0 buildPartial();
    }

    void d(CodedOutputStream codedOutputStream) throws IOException;

    e1<? extends u0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    i toByteString();

    void writeTo(OutputStream outputStream) throws IOException;
}
