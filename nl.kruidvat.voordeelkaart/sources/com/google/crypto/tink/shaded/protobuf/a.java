package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.a.AbstractC0262a;
import com.google.crypto.tink.shaded.protobuf.h;
import com.google.crypto.tink.shaded.protobuf.p0;
import java.io.IOException;

/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0262a<MessageType, BuilderType>> implements p0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0262a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0262a<MessageType, BuilderType>> implements p0.a {
        protected static UninitializedMessageException d(p0 p0Var) {
            return new UninitializedMessageException(p0Var);
        }

        protected abstract BuilderType b(MessageType messagetype);

        @Override // com.google.crypto.tink.shaded.protobuf.p0.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BuilderType A0(p0 p0Var) {
            if (getDefaultInstanceForType().getClass().isInstance(p0Var)) {
                return (BuilderType) b((a) p0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    private String d(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    int b() {
        throw new UnsupportedOperationException();
    }

    int c(e1 e1Var) {
        int iB = b();
        if (iB != -1) {
            return iB;
        }
        int serializedSize = e1Var.getSerializedSize(this);
        f(serializedSize);
        return serializedSize;
    }

    UninitializedMessageException e() {
        return new UninitializedMessageException(this);
    }

    void f(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamC0 = CodedOutputStream.c0(bArr);
            a(codedOutputStreamC0);
            codedOutputStreamC0.c();
            return bArr;
        } catch (IOException e11) {
            throw new RuntimeException(d("byte array"), e11);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public h toByteString() {
        try {
            h.C0263h c0263hN = h.n(getSerializedSize());
            a(c0263hN.b());
            return c0263hN.a();
        } catch (IOException e11) {
            throw new RuntimeException(d("ByteString"), e11);
        }
    }
}
