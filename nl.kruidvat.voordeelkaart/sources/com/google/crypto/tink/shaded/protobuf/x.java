package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.e;
import com.google.crypto.tink.shaded.protobuf.p0;
import com.google.crypto.tink.shaded.protobuf.q1;
import com.google.crypto.tink.shaded.protobuf.t;
import com.google.crypto.tink.shaded.protobuf.x;
import com.google.crypto.tink.shaded.protobuf.x.a;
import com.google.crypto.tink.shaded.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x<MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected l1 unknownFields = l1.c();

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class a<MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0262a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f18924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f18925b;

        protected a(MessageType messagetype) {
            this.f18924a = messagetype;
            if (messagetype.x()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f18925b = (MessageType) r();
        }

        private static <MessageType> void q(MessageType messagetype, MessageType messagetype2) {
            a1.a().d(messagetype).mergeFrom(messagetype, messagetype2);
        }

        private MessageType r() {
            return (MessageType) this.f18924a.D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw a.AbstractC0262a.d(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public MessageType buildPartial() {
            if (!this.f18925b.x()) {
                return this.f18925b;
            }
            this.f18925b.y();
            return this.f18925b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0
        public final boolean isInitialized() {
            return x.w(this.f18925b, false);
        }

        @Override // 
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.f18925b = (MessageType) buildPartial();
            return buildertype;
        }

        protected final void k() {
            if (this.f18925b.x()) {
                return;
            }
            l();
        }

        protected void l() {
            MessageType messagetype = (MessageType) r();
            q(messagetype, this.f18925b);
            this.f18925b = messagetype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f18924a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0262a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public BuilderType b(MessageType messagetype) {
            return (BuilderType) p(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public BuilderType o0(i iVar, o oVar) throws IOException {
            k();
            try {
                a1.a().d(this.f18925b).b(this.f18925b, j.h(iVar), oVar);
                return this;
            } catch (RuntimeException e11) {
                if (e11.getCause() instanceof IOException) {
                    throw ((IOException) e11.getCause());
                }
                throw e11;
            }
        }

        public BuilderType p(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            k();
            q(this.f18925b, messagetype);
            return this;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static class b<T extends x<T, ?>> extends com.google.crypto.tink.shaded.protobuf.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f18926b;

        public b(T t11) {
            this.f18926b = t11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T a(i iVar, o oVar) throws InvalidProtocolBufferException {
            return (T) x.I(this.f18926b, iVar, oVar);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends x<MessageType, BuilderType> implements q0 {
        protected t<d> extensions = t.h();

        t<d> N() {
            if (this.extensions.n()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x, com.google.crypto.tink.shaded.protobuf.q0
        public /* bridge */ /* synthetic */ p0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x, com.google.crypto.tink.shaded.protobuf.p0
        public /* bridge */ /* synthetic */ p0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x, com.google.crypto.tink.shaded.protobuf.p0
        public /* bridge */ /* synthetic */ p0.a toBuilder() {
            return super.toBuilder();
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class d implements t.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z.d<?> f18927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f18928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final q1.b f18929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f18930d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f18931e;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.t.b
        public p0.a I(p0.a aVar, p0 p0Var) {
            return ((a) aVar).p((x) p0Var);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f18928b - dVar.f18928b;
        }

        public z.d<?> b() {
            return this.f18927a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t.b
        public q1.c getLiteJavaType() {
            return this.f18929c.a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t.b
        public q1.b getLiteType() {
            return this.f18929c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t.b
        public int getNumber() {
            return this.f18928b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t.b
        public boolean isPacked() {
            return this.f18931e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t.b
        public boolean isRepeated() {
            return this.f18930d;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class e<ContainingType extends p0, Type> extends m<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p0 f18932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f18933b;

        public q1.b a() {
            return this.f18933b.getLiteType();
        }

        public p0 b() {
            return this.f18932a;
        }

        public int c() {
            return this.f18933b.getNumber();
        }

        public boolean d() {
            return this.f18933b.f18930d;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static <E> z.i<E> A(z.i<E> iVar) {
        int size = iVar.size();
        return iVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static Object C(p0 p0Var, String str, Object[] objArr) {
        return new c1(p0Var, str, objArr);
    }

    protected static <T extends x<T, ?>> T E(T t11, h hVar, o oVar) throws InvalidProtocolBufferException {
        return (T) h(H(t11, hVar, oVar));
    }

    protected static <T extends x<T, ?>> T F(T t11, InputStream inputStream, o oVar) throws InvalidProtocolBufferException {
        return (T) h(I(t11, i.f(inputStream), oVar));
    }

    protected static <T extends x<T, ?>> T G(T t11, byte[] bArr, o oVar) throws InvalidProtocolBufferException {
        return (T) h(J(t11, bArr, 0, bArr.length, oVar));
    }

    private static <T extends x<T, ?>> T H(T t11, h hVar, o oVar) throws InvalidProtocolBufferException {
        i iVarO = hVar.o();
        T t12 = (T) I(t11, iVarO, oVar);
        try {
            iVarO.a(0);
            return t12;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.k(t12);
        }
    }

    static <T extends x<T, ?>> T I(T t11, i iVar, o oVar) throws InvalidProtocolBufferException {
        T t12 = (T) t11.D();
        try {
            e1 e1VarD = a1.a().d(t12);
            e1VarD.b(t12, j.h(iVar), oVar);
            e1VarD.makeImmutable(t12);
            return t12;
        } catch (InvalidProtocolBufferException e11) {
            e = e11;
            if (e.a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.k(t12);
        } catch (UninitializedMessageException e12) {
            throw e12.a().k(t12);
        } catch (IOException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw new InvalidProtocolBufferException(e13).k(t12);
        } catch (RuntimeException e14) {
            if (e14.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e14.getCause());
            }
            throw e14;
        }
    }

    private static <T extends x<T, ?>> T J(T t11, byte[] bArr, int i11, int i12, o oVar) throws InvalidProtocolBufferException {
        T t12 = (T) t11.D();
        try {
            e1 e1VarD = a1.a().d(t12);
            e1VarD.a(t12, bArr, i11, i11 + i12, new e.b(oVar));
            e1VarD.makeImmutable(t12);
            return t12;
        } catch (InvalidProtocolBufferException e11) {
            InvalidProtocolBufferException invalidProtocolBufferException = e11;
            if (invalidProtocolBufferException.a()) {
                invalidProtocolBufferException = new InvalidProtocolBufferException(invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.k(t12);
        } catch (UninitializedMessageException e12) {
            throw e12.a().k(t12);
        } catch (IOException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw new InvalidProtocolBufferException(e13).k(t12);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m().k(t12);
        }
    }

    protected static <T extends x<?, ?>> void K(Class<T> cls, T t11) {
        t11.z();
        defaultInstanceMap.put(cls, t11);
    }

    private static <T extends x<T, ?>> T h(T t11) throws InvalidProtocolBufferException {
        if (t11 == null || t11.isInitialized()) {
            return t11;
        }
        throw t11.e().a().k(t11);
    }

    private int l(e1<?> e1Var) {
        return e1Var == null ? a1.a().d(this).getSerializedSize(this) : e1Var.getSerializedSize(this);
    }

    protected static <E> z.i<E> q() {
        return b1.c();
    }

    static <T extends x<?, ?>> T r(Class<T> cls) {
        T t11 = (T) defaultInstanceMap.get(cls);
        if (t11 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t11 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e11) {
                throw new IllegalStateException("Class initialization cannot fail.", e11);
            }
        }
        if (t11 != null) {
            return t11;
        }
        T t12 = (T) ((x) o1.k(cls)).getDefaultInstanceForType();
        if (t12 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t12);
        return t12;
    }

    static Object v(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e11);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends x<T, ?>> boolean w(T t11, boolean z11) {
        byte bByteValue = ((Byte) t11.n(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = a1.a().d(t11).isInitialized(t11);
        if (z11) {
            t11.o(f.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? t11 : null);
        }
        return zIsInitialized;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) n(f.NEW_BUILDER);
    }

    MessageType D() {
        return (MessageType) n(f.NEW_MUTABLE_INSTANCE);
    }

    void L(int i11) {
        this.memoizedHashCode = i11;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) n(f.NEW_BUILDER)).p(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        a1.a().d(this).c(this, k.g(codedOutputStream));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    int b() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    int c(e1 e1Var) {
        if (!x()) {
            if (b() != Integer.MAX_VALUE) {
                return b();
            }
            int iL = l(e1Var);
            f(iL);
            return iL;
        }
        int iL2 = l(e1Var);
        if (iL2 >= 0) {
            return iL2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iL2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return a1.a().d(this).equals(this, (x) obj);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    void f(int i11) {
        if (i11 >= 0) {
            this.memoizedSerializedSize = (i11 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i11);
        }
    }

    Object g() throws Exception {
        return n(f.BUILD_MESSAGE_INFO);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final x0<MessageType> getParserForType() {
        return (x0) n(f.GET_PARSER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public int getSerializedSize() {
        return c(null);
    }

    public int hashCode() {
        if (x()) {
            return k();
        }
        if (u()) {
            L(k());
        }
        return t();
    }

    void i() {
        this.memoizedHashCode = 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public final boolean isInitialized() {
        return w(this, true);
    }

    void j() {
        f(Integer.MAX_VALUE);
    }

    int k() {
        return a1.a().d(this).hashCode(this);
    }

    protected final <MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m() {
        return (BuilderType) n(f.NEW_BUILDER);
    }

    protected Object n(f fVar) {
        return p(fVar, null, null);
    }

    protected Object o(f fVar, Object obj) {
        return p(fVar, obj, null);
    }

    protected abstract Object p(f fVar, Object obj, Object obj2);

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) n(f.GET_DEFAULT_INSTANCE);
    }

    int t() {
        return this.memoizedHashCode;
    }

    public String toString() {
        return r0.f(this, super.toString());
    }

    boolean u() {
        return t() == 0;
    }

    boolean x() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    protected void y() {
        a1.a().d(this).makeImmutable(this);
        z();
    }

    void z() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }
}
