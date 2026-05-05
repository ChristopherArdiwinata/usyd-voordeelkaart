package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.b0;
import com.google.protobuf.f;
import com.google.protobuf.u;
import com.google.protobuf.u0;
import com.google.protobuf.y;
import com.google.protobuf.y.a;
import com.google.protobuf.z1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, y<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected u1 unknownFields = u1.c();

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class a<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0273a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f20556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f20557b;

        protected a(MessageType messagetype) {
            this.f20556a = messagetype;
            if (messagetype.G()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f20557b = (MessageType) z();
        }

        private static <MessageType> void y(MessageType messagetype, MessageType messagetype2) {
            h1.a().d(messagetype).mergeFrom(messagetype, messagetype2);
        }

        private MessageType z() {
            return (MessageType) this.f20556a.N();
        }

        @Override // com.google.protobuf.v0
        public final boolean isInitialized() {
            return y.F(this.f20557b, false);
        }

        @Override // com.google.protobuf.u0.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw a.AbstractC0273a.o(messagetype);
        }

        @Override // com.google.protobuf.u0.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public MessageType buildPartial() {
            if (!this.f20557b.G()) {
                return this.f20557b;
            }
            this.f20557b.H();
            return this.f20557b;
        }

        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.f20557b = (MessageType) buildPartial();
            return buildertype;
        }

        protected final void s() {
            if (this.f20557b.G()) {
                return;
            }
            t();
        }

        protected void t() {
            MessageType messagetype = (MessageType) z();
            y(messagetype, this.f20557b);
            this.f20557b = messagetype;
        }

        @Override // com.google.protobuf.v0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f20556a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.a.AbstractC0273a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public BuilderType m(MessageType messagetype) {
            return (BuilderType) x(messagetype);
        }

        @Override // com.google.protobuf.u0.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public BuilderType b0(j jVar, p pVar) throws IOException {
            s();
            try {
                h1.a().d(this.f20557b).b(this.f20557b, k.h(jVar), pVar);
                return this;
            } catch (RuntimeException e11) {
                if (e11.getCause() instanceof IOException) {
                    throw ((IOException) e11.getCause());
                }
                throw e11;
            }
        }

        public BuilderType x(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            s();
            y(this.f20557b, messagetype);
            return this;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static class b<T extends y<T, ?>> extends com.google.protobuf.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f20558b;

        public b(T t11) {
            this.f20558b = t11;
        }

        @Override // com.google.protobuf.e1
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public T c(j jVar, p pVar) throws InvalidProtocolBufferException {
            return (T) y.S(this.f20558b, jVar, pVar);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends y<MessageType, BuilderType> implements v0 {
        protected u<d> extensions = u.h();

        u<d> X() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.protobuf.y, com.google.protobuf.v0
        public /* bridge */ /* synthetic */ u0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.y, com.google.protobuf.u0
        public /* bridge */ /* synthetic */ u0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // com.google.protobuf.y, com.google.protobuf.u0
        public /* bridge */ /* synthetic */ u0.a toBuilder() {
            return super.toBuilder();
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class d implements u.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b0.d<?> f20559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f20560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final z1.b f20561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f20562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f20563e;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.u.b
        public u0.a A(u0.a aVar, u0 u0Var) {
            return ((a) aVar).x((y) u0Var);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f20560b - dVar.f20560b;
        }

        public b0.d<?> b() {
            return this.f20559a;
        }

        @Override // com.google.protobuf.u.b
        public z1.c getLiteJavaType() {
            return this.f20561c.a();
        }

        @Override // com.google.protobuf.u.b
        public z1.b getLiteType() {
            return this.f20561c;
        }

        @Override // com.google.protobuf.u.b
        public int getNumber() {
            return this.f20560b;
        }

        @Override // com.google.protobuf.u.b
        public boolean isPacked() {
            return this.f20563e;
        }

        @Override // com.google.protobuf.u.b
        public boolean isRepeated() {
            return this.f20562d;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class e<ContainingType extends u0, Type> extends n<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u0 f20564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f20565b;

        public z1.b a() {
            return this.f20565b.getLiteType();
        }

        public u0 b() {
            return this.f20564a;
        }

        public int c() {
            return this.f20565b.getNumber();
        }

        public boolean d() {
            return this.f20565b.f20562d;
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

    static <T extends y<?, ?>> T A(Class<T> cls) {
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
        T t12 = (T) ((y) x1.l(cls)).getDefaultInstanceForType();
        if (t12 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t12);
        return t12;
    }

    static Object E(Method method, Object obj, Object... objArr) {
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

    protected static final <T extends y<T, ?>> boolean F(T t11, boolean z11) {
        byte bByteValue = ((Byte) t11.v(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = h1.a().d(t11).isInitialized(t11);
        if (z11) {
            t11.w(f.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? t11 : null);
        }
        return zIsInitialized;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.b0$g] */
    protected static b0.g J(b0.g gVar) {
        int size = gVar.size();
        return gVar.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static <E> b0.i<E> K(b0.i<E> iVar) {
        int size = iVar.size();
        return iVar.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static Object M(u0 u0Var, String str, Object[] objArr) {
        return new j1(u0Var, str, objArr);
    }

    protected static <T extends y<T, ?>> T O(T t11, i iVar) throws InvalidProtocolBufferException {
        return (T) o(P(t11, iVar, p.b()));
    }

    protected static <T extends y<T, ?>> T P(T t11, i iVar, p pVar) throws InvalidProtocolBufferException {
        return (T) o(R(t11, iVar, pVar));
    }

    protected static <T extends y<T, ?>> T Q(T t11, byte[] bArr) throws InvalidProtocolBufferException {
        return (T) o(T(t11, bArr, 0, bArr.length, p.b()));
    }

    private static <T extends y<T, ?>> T R(T t11, i iVar, p pVar) throws InvalidProtocolBufferException {
        j jVarY = iVar.y();
        T t12 = (T) S(t11, jVarY, pVar);
        try {
            jVarY.a(0);
            return t12;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.k(t12);
        }
    }

    static <T extends y<T, ?>> T S(T t11, j jVar, p pVar) throws InvalidProtocolBufferException {
        T t12 = (T) t11.N();
        try {
            m1 m1VarD = h1.a().d(t12);
            m1VarD.b(t12, k.h(jVar), pVar);
            m1VarD.makeImmutable(t12);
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

    private static <T extends y<T, ?>> T T(T t11, byte[] bArr, int i11, int i12, p pVar) throws InvalidProtocolBufferException {
        T t12 = (T) t11.N();
        try {
            m1 m1VarD = h1.a().d(t12);
            m1VarD.c(t12, bArr, i11, i11 + i12, new f.b(pVar));
            m1VarD.makeImmutable(t12);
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

    protected static <T extends y<?, ?>> void U(Class<T> cls, T t11) {
        t11.I();
        defaultInstanceMap.put(cls, t11);
    }

    private static <T extends y<T, ?>> T o(T t11) throws InvalidProtocolBufferException {
        if (t11 == null || t11.isInitialized()) {
            return t11;
        }
        throw t11.l().a().k(t11);
    }

    private int s(m1<?> m1Var) {
        return m1Var == null ? h1.a().d(this).getSerializedSize(this) : m1Var.getSerializedSize(this);
    }

    protected static b0.g y() {
        return a0.f();
    }

    protected static <E> b0.i<E> z() {
        return i1.c();
    }

    @Override // com.google.protobuf.v0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) v(f.GET_DEFAULT_INSTANCE);
    }

    int C() {
        return this.memoizedHashCode;
    }

    boolean D() {
        return C() == 0;
    }

    boolean G() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    protected void H() {
        h1.a().d(this).makeImmutable(this);
        I();
    }

    void I() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.protobuf.u0
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) v(f.NEW_BUILDER);
    }

    MessageType N() {
        return (MessageType) v(f.NEW_MUTABLE_INSTANCE);
    }

    void V(int i11) {
        this.memoizedHashCode = i11;
    }

    @Override // com.google.protobuf.u0
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) v(f.NEW_BUILDER)).x(this);
    }

    @Override // com.google.protobuf.u0
    public void d(CodedOutputStream codedOutputStream) throws IOException {
        h1.a().d(this).a(this, l.g(codedOutputStream));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return h1.a().d(this).equals(this, (y) obj);
        }
        return false;
    }

    @Override // com.google.protobuf.a
    int g() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.protobuf.u0
    public final e1<MessageType> getParserForType() {
        return (e1) v(f.GET_PARSER);
    }

    @Override // com.google.protobuf.u0
    public int getSerializedSize() {
        return h(null);
    }

    @Override // com.google.protobuf.a
    int h(m1 m1Var) {
        if (!G()) {
            if (g() != Integer.MAX_VALUE) {
                return g();
            }
            int iS = s(m1Var);
            m(iS);
            return iS;
        }
        int iS2 = s(m1Var);
        if (iS2 >= 0) {
            return iS2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iS2);
    }

    public int hashCode() {
        if (G()) {
            return r();
        }
        if (D()) {
            V(r());
        }
        return C();
    }

    @Override // com.google.protobuf.v0
    public final boolean isInitialized() {
        return F(this, true);
    }

    @Override // com.google.protobuf.a
    void m(int i11) {
        if (i11 >= 0) {
            this.memoizedSerializedSize = (i11 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i11);
        }
    }

    Object n() throws Exception {
        return v(f.BUILD_MESSAGE_INFO);
    }

    void p() {
        this.memoizedHashCode = 0;
    }

    void q() {
        m(Integer.MAX_VALUE);
    }

    int r() {
        return h1.a().d(this).hashCode(this);
    }

    protected final <MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType t() {
        return (BuilderType) v(f.NEW_BUILDER);
    }

    public String toString() {
        return w0.f(this, super.toString());
    }

    protected final <MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType u(MessageType messagetype) {
        return (BuilderType) t().x(messagetype);
    }

    protected Object v(f fVar) {
        return x(fVar, null, null);
    }

    protected Object w(f fVar, Object obj) {
        return x(fVar, obj, null);
    }

    protected abstract Object x(f fVar, Object obj, Object obj2);
}
