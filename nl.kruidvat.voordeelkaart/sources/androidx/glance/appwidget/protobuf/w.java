package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.a;
import androidx.glance.appwidget.protobuf.p0;
import androidx.glance.appwidget.protobuf.p1;
import androidx.glance.appwidget.protobuf.s;
import androidx.glance.appwidget.protobuf.w;
import androidx.glance.appwidget.protobuf.w.a;
import androidx.glance.appwidget.protobuf.y;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w<MessageType extends w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends androidx.glance.appwidget.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, w<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected l1 unknownFields = l1.c();

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class a<MessageType extends w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0087a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f7526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f7527b;

        protected a(MessageType messagetype) {
            this.f7526a = messagetype;
            if (messagetype.z()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f7527b = (MessageType) t();
        }

        private static <MessageType> void s(MessageType messagetype, MessageType messagetype2) {
            a1.a().d(messagetype).mergeFrom(messagetype, messagetype2);
        }

        private MessageType t() {
            return (MessageType) this.f7526a.F();
        }

        @Override // androidx.glance.appwidget.protobuf.q0
        public final boolean isInitialized() {
            return w.y(this.f7527b, false);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw a.AbstractC0087a.i(messagetype);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public MessageType buildPartial() {
            if (!this.f7527b.z()) {
                return this.f7527b;
            }
            this.f7527b.A();
            return this.f7527b;
        }

        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.f7527b = (MessageType) buildPartial();
            return buildertype;
        }

        protected final void m() {
            if (this.f7527b.z()) {
                return;
            }
            n();
        }

        protected void n() {
            MessageType messagetype = (MessageType) t();
            s(messagetype, this.f7527b);
            this.f7527b = messagetype;
        }

        @Override // androidx.glance.appwidget.protobuf.q0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f7526a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.glance.appwidget.protobuf.a.AbstractC0087a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public BuilderType d(MessageType messagetype) {
            return (BuilderType) r(messagetype);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public BuilderType X0(h hVar, n nVar) throws IOException {
            m();
            try {
                a1.a().d(this.f7527b).b(this.f7527b, i.h(hVar), nVar);
                return this;
            } catch (RuntimeException e11) {
                if (e11.getCause() instanceof IOException) {
                    throw ((IOException) e11.getCause());
                }
                throw e11;
            }
        }

        public BuilderType r(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            m();
            s(this.f7527b, messagetype);
            return this;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static class b<T extends w<T, ?>> extends androidx.glance.appwidget.protobuf.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f7528b;

        public b(T t11) {
            this.f7528b = t11;
        }

        @Override // androidx.glance.appwidget.protobuf.x0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T a(h hVar, n nVar) throws InvalidProtocolBufferException {
            return (T) w.H(this.f7528b, hVar, nVar);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends w<MessageType, BuilderType> implements q0 {
        protected s<d> extensions = s.h();

        s<d> L() {
            if (this.extensions.n()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // androidx.glance.appwidget.protobuf.w, androidx.glance.appwidget.protobuf.q0
        public /* bridge */ /* synthetic */ p0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // androidx.glance.appwidget.protobuf.w, androidx.glance.appwidget.protobuf.p0
        public /* bridge */ /* synthetic */ p0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // androidx.glance.appwidget.protobuf.w, androidx.glance.appwidget.protobuf.p0
        public /* bridge */ /* synthetic */ p0.a toBuilder() {
            return super.toBuilder();
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class d implements s.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final y.b<?> f7529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p1.b f7531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f7532d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f7533e;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f7530b - dVar.f7530b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.glance.appwidget.protobuf.s.b
        public p0.a a0(p0.a aVar, p0 p0Var) {
            return ((a) aVar).r((w) p0Var);
        }

        public y.b<?> b() {
            return this.f7529a;
        }

        @Override // androidx.glance.appwidget.protobuf.s.b
        public p1.c getLiteJavaType() {
            return this.f7531c.a();
        }

        @Override // androidx.glance.appwidget.protobuf.s.b
        public p1.b getLiteType() {
            return this.f7531c;
        }

        @Override // androidx.glance.appwidget.protobuf.s.b
        public int getNumber() {
            return this.f7530b;
        }

        @Override // androidx.glance.appwidget.protobuf.s.b
        public boolean isPacked() {
            return this.f7533e;
        }

        @Override // androidx.glance.appwidget.protobuf.s.b
        public boolean isRepeated() {
            return this.f7532d;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class e<ContainingType extends p0, Type> extends l<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p0 f7534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f7535b;

        public p1.b a() {
            return this.f7535b.getLiteType();
        }

        public p0 b() {
            return this.f7534a;
        }

        public int c() {
            return this.f7535b.getNumber();
        }

        public boolean d() {
            return this.f7535b.f7532d;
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

    protected static <E> y.f<E> C(y.f<E> fVar) {
        int size = fVar.size();
        return fVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static Object E(p0 p0Var, String str, Object[] objArr) {
        return new c1(p0Var, str, objArr);
    }

    protected static <T extends w<T, ?>> T G(T t11, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) j(H(t11, h.g(inputStream), n.b()));
    }

    static <T extends w<T, ?>> T H(T t11, h hVar, n nVar) throws InvalidProtocolBufferException {
        T t12 = (T) t11.F();
        try {
            e1 e1VarD = a1.a().d(t12);
            e1VarD.b(t12, i.h(hVar), nVar);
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

    protected static <T extends w<?, ?>> void I(Class<T> cls, T t11) {
        t11.B();
        defaultInstanceMap.put(cls, t11);
    }

    private static <T extends w<T, ?>> T j(T t11) throws InvalidProtocolBufferException {
        if (t11 == null || t11.isInitialized()) {
            return t11;
        }
        throw t11.f().a().k(t11);
    }

    private int n(e1<?> e1Var) {
        return e1Var == null ? a1.a().d(this).getSerializedSize(this) : e1Var.getSerializedSize(this);
    }

    protected static <E> y.f<E> s() {
        return b1.c();
    }

    static <T extends w<?, ?>> T t(Class<T> cls) {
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
        T t12 = (T) ((w) n1.i(cls)).getDefaultInstanceForType();
        if (t12 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t12);
        return t12;
    }

    static Object x(Method method, Object obj, Object... objArr) {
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

    protected static final <T extends w<T, ?>> boolean y(T t11, boolean z11) {
        byte bByteValue = ((Byte) t11.p(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = a1.a().d(t11).isInitialized(t11);
        if (z11) {
            t11.q(f.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? t11 : null);
        }
        return zIsInitialized;
    }

    protected void A() {
        a1.a().d(this).makeImmutable(this);
        B();
    }

    void B() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // androidx.glance.appwidget.protobuf.p0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) p(f.NEW_BUILDER);
    }

    MessageType F() {
        return (MessageType) p(f.NEW_MUTABLE_INSTANCE);
    }

    void J(int i11) {
        this.memoizedHashCode = i11;
    }

    @Override // androidx.glance.appwidget.protobuf.p0
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) p(f.NEW_BUILDER)).r(this);
    }

    @Override // androidx.glance.appwidget.protobuf.p0
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        a1.a().d(this).a(this, j.g(codedOutputStream));
    }

    @Override // androidx.glance.appwidget.protobuf.a
    int c() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // androidx.glance.appwidget.protobuf.a
    int d(e1 e1Var) {
        if (!z()) {
            if (c() != Integer.MAX_VALUE) {
                return c();
            }
            int iN = n(e1Var);
            g(iN);
            return iN;
        }
        int iN2 = n(e1Var);
        if (iN2 >= 0) {
            return iN2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iN2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return a1.a().d(this).equals(this, (w) obj);
        }
        return false;
    }

    @Override // androidx.glance.appwidget.protobuf.a
    void g(int i11) {
        if (i11 >= 0) {
            this.memoizedSerializedSize = (i11 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.p0
    public final x0<MessageType> getParserForType() {
        return (x0) p(f.GET_PARSER);
    }

    @Override // androidx.glance.appwidget.protobuf.p0
    public int getSerializedSize() {
        return d(null);
    }

    public int hashCode() {
        if (z()) {
            return m();
        }
        if (w()) {
            J(m());
        }
        return v();
    }

    Object i() throws Exception {
        return p(f.BUILD_MESSAGE_INFO);
    }

    @Override // androidx.glance.appwidget.protobuf.q0
    public final boolean isInitialized() {
        return y(this, true);
    }

    void k() {
        this.memoizedHashCode = 0;
    }

    void l() {
        g(Integer.MAX_VALUE);
    }

    int m() {
        return a1.a().d(this).hashCode(this);
    }

    protected final <MessageType extends w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType o() {
        return (BuilderType) p(f.NEW_BUILDER);
    }

    protected Object p(f fVar) {
        return r(fVar, null, null);
    }

    protected Object q(f fVar, Object obj) {
        return r(fVar, obj, null);
    }

    protected abstract Object r(f fVar, Object obj, Object obj2);

    public String toString() {
        return r0.f(this, super.toString());
    }

    @Override // androidx.glance.appwidget.protobuf.q0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) p(f.GET_DEFAULT_INSTANCE);
    }

    int v() {
        return this.memoizedHashCode;
    }

    boolean w() {
        return v() == 0;
    }

    boolean z() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }
}
