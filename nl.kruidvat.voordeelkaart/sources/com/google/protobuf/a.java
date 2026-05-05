package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0273a;
import com.google.protobuf.i;
import com.google.protobuf.u0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0273a<MessageType, BuilderType>> implements u0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0273a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0273a<MessageType, BuilderType>> implements u0.a {
        protected static <T> void k(Iterable<T> iterable, List<? super T> list) {
            b0.a(iterable);
            if (!(iterable instanceof j0)) {
                if (iterable instanceof f1) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    l(iterable, list);
                    return;
                }
            }
            List<?> underlyingElements = ((j0) iterable).getUnderlyingElements();
            j0 j0Var = (j0) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (j0Var.size() - size) + " is null.";
                    for (int size2 = j0Var.size() - 1; size2 >= size; size2--) {
                        j0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof i) {
                    j0Var.z((i) obj);
                } else {
                    j0Var.add((String) obj);
                }
            }
        }

        private static <T> void l(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t11 : iterable) {
                if (t11 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t11);
            }
        }

        protected static UninitializedMessageException o(u0 u0Var) {
            return new UninitializedMessageException(u0Var);
        }

        protected abstract BuilderType m(MessageType messagetype);

        @Override // com.google.protobuf.u0.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public BuilderType a0(u0 u0Var) {
            if (getDefaultInstanceForType().getClass().isInstance(u0Var)) {
                return (BuilderType) m((a) u0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    protected static <T> void f(Iterable<T> iterable, List<? super T> list) {
        AbstractC0273a.k(iterable, list);
    }

    private String k(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    int g() {
        throw new UnsupportedOperationException();
    }

    int h(m1 m1Var) {
        int iG = g();
        if (iG != -1) {
            return iG;
        }
        int serializedSize = m1Var.getSerializedSize(this);
        m(serializedSize);
        return serializedSize;
    }

    UninitializedMessageException l() {
        return new UninitializedMessageException(this);
    }

    void m(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.u0
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamG0 = CodedOutputStream.g0(bArr);
            d(codedOutputStreamG0);
            codedOutputStreamG0.d();
            return bArr;
        } catch (IOException e11) {
            throw new RuntimeException(k("byte array"), e11);
        }
    }

    @Override // com.google.protobuf.u0
    public i toByteString() {
        try {
            i.h hVarX = i.x(getSerializedSize());
            d(hVarX.b());
            return hVarX.a();
        } catch (IOException e11) {
            throw new RuntimeException(k("ByteString"), e11);
        }
    }

    @Override // com.google.protobuf.u0
    public void writeTo(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamF0 = CodedOutputStream.f0(outputStream, CodedOutputStream.J(getSerializedSize()));
        d(codedOutputStreamF0);
        codedOutputStreamF0.c0();
    }
}
