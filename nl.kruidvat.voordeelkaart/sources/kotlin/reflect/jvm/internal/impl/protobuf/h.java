package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.o;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends kotlin.reflect.jvm.internal.impl.protobuf.a implements Serializable {

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45186a;

        static {
            int[] iArr = new int[w.c.values().length];
            f45186a = iArr;
            try {
                iArr[w.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45186a[w.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class b<MessageType extends h, BuilderType extends b> extends a.AbstractC0646a<BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private kotlin.reflect.jvm.internal.impl.protobuf.d f45187a = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;

        protected b() {
        }

        @Override // 
        public BuilderType d() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public final kotlin.reflect.jvm.internal.impl.protobuf.d e() {
            return this.f45187a;
        }

        public abstract BuilderType i(MessageType messagetype);

        public final BuilderType j(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            this.f45187a = dVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g<e> f45188b = g.g();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f45189c;

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public g<e> l() {
            this.f45188b.q();
            this.f45189c = false;
            return this.f45188b;
        }

        private void m() {
            if (this.f45189c) {
                return;
            }
            this.f45188b = this.f45188b.clone();
            this.f45189c = true;
        }

        protected final void n(MessageType messagetype) {
            m();
            this.f45188b.r(((d) messagetype).f45190b);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class e implements g.b<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i.b<?> f45195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f45196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final w.b f45197c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f45198d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f45199e;

        e(i.b<?> bVar, int i11, w.b bVar2, boolean z11, boolean z12) {
            this.f45195a = bVar;
            this.f45196b = i11;
            this.f45197c = bVar2;
            this.f45198d = z11;
            this.f45199e = z12;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.f45196b - eVar.f45196b;
        }

        public i.b<?> b() {
            return this.f45195a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public w.c getLiteJavaType() {
            return this.f45197c.a();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public w.b getLiteType() {
            return this.f45197c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public int getNumber() {
            return this.f45196b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public boolean isPacked() {
            return this.f45199e;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public boolean isRepeated() {
            return this.f45198d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public o.a o0(o.a aVar, o oVar) {
            return ((b) aVar).i((h) oVar);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class f<ContainingType extends o, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ContainingType f45200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Type f45201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o f45202c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final e f45203d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Class f45204e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Method f45205f;

        f(ContainingType containingtype, Type type, o oVar, e eVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.getLiteType() == w.b.MESSAGE && oVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f45200a = containingtype;
            this.f45201b = type;
            this.f45202c = oVar;
            this.f45203d = eVar;
            this.f45204e = cls;
            if (i.a.class.isAssignableFrom(cls)) {
                this.f45205f = h.e(cls, "valueOf", Integer.TYPE);
            } else {
                this.f45205f = null;
            }
        }

        Object a(Object obj) {
            if (!this.f45203d.isRepeated()) {
                return e(obj);
            }
            if (this.f45203d.getLiteJavaType() != w.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next()));
            }
            return arrayList;
        }

        public ContainingType b() {
            return this.f45200a;
        }

        public o c() {
            return this.f45202c;
        }

        public int d() {
            return this.f45203d.getNumber();
        }

        Object e(Object obj) {
            return this.f45203d.getLiteJavaType() == w.c.ENUM ? h.f(this.f45205f, null, (Integer) obj) : obj;
        }

        Object f(Object obj) {
            return this.f45203d.getLiteJavaType() == w.c.ENUM ? Integer.valueOf(((i.a) obj).getNumber()) : obj;
        }
    }

    protected h() {
    }

    static Method e(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e11) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb2.append("Generated message class \"");
            sb2.append(name);
            sb2.append("\" missing method \"");
            sb2.append(strValueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e11);
        }
    }

    static Object f(Method method, Object obj, Object... objArr) {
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

    public static <ContainingType extends o, Type> f<ContainingType, Type> h(ContainingType containingtype, o oVar, i.b<?> bVar, int i11, w.b bVar2, boolean z11, Class cls) {
        return new f<>(containingtype, Collections.EMPTY_LIST, oVar, new e(bVar, i11, bVar2, true, z11), cls);
    }

    public static <ContainingType extends o, Type> f<ContainingType, Type> i(ContainingType containingtype, Type type, o oVar, i.b<?> bVar, int i11, w.b bVar2, Class cls) {
        return new f<>(containingtype, type, oVar, new e(bVar, i11, bVar2, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <MessageType extends kotlin.reflect.jvm.internal.impl.protobuf.o> boolean k(kotlin.reflect.jvm.internal.impl.protobuf.g<kotlin.reflect.jvm.internal.impl.protobuf.h.e> r5, MessageType r6, kotlin.reflect.jvm.internal.impl.protobuf.e r7, kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.f r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.h.k(kotlin.reflect.jvm.internal.impl.protobuf.g, kotlin.reflect.jvm.internal.impl.protobuf.o, kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.f, int):boolean");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public q<? extends o> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    protected boolean j(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, CodedOutputStream codedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar, int i11) throws IOException {
        return eVar.P(i11, codedOutputStream);
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class d<MessageType extends d<MessageType>> extends h implements p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<e> f45190b;

        /* JADX INFO: compiled from: GeneratedMessageLite.java */
        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<e, Object>> f45191a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry<e, Object> f45192b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f45193c;

            /* synthetic */ a(d dVar, boolean z11, a aVar) {
                this(z11);
            }

            public void a(int i11, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<e, Object> entry = this.f45192b;
                    if (entry == null || entry.getKey().getNumber() >= i11) {
                        return;
                    }
                    e key = this.f45192b.getKey();
                    if (this.f45193c && key.getLiteJavaType() == w.c.MESSAGE && !key.isRepeated()) {
                        codedOutputStream.f0(key.getNumber(), (o) this.f45192b.getValue());
                    } else {
                        g.z(key, this.f45192b.getValue(), codedOutputStream);
                    }
                    if (this.f45191a.hasNext()) {
                        this.f45192b = this.f45191a.next();
                    } else {
                        this.f45192b = null;
                    }
                }
            }

            private a(boolean z11) {
                Iterator<Map.Entry<e, Object>> itP = d.this.f45190b.p();
                this.f45191a = itP;
                if (itP.hasNext()) {
                    this.f45192b = itP.next();
                }
                this.f45193c = z11;
            }
        }

        protected d() {
            this.f45190b = g.t();
        }

        private void t(f<MessageType, ?> fVar) {
            if (fVar.b() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h
        protected void g() {
            this.f45190b.q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h
        protected boolean j(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, CodedOutputStream codedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar, int i11) throws IOException {
            return h.k(this.f45190b, getDefaultInstanceForType(), eVar, codedOutputStream, fVar, i11);
        }

        protected boolean m() {
            return this.f45190b.n();
        }

        protected int n() {
            return this.f45190b.k();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> Type o(f<MessageType, Type> fVar) {
            t(fVar);
            Object objH = this.f45190b.h(fVar.f45203d);
            return objH == null ? fVar.f45201b : (Type) fVar.a(objH);
        }

        public final <Type> Type p(f<MessageType, List<Type>> fVar, int i11) {
            t(fVar);
            return (Type) fVar.e(this.f45190b.i(fVar.f45203d, i11));
        }

        public final <Type> int q(f<MessageType, List<Type>> fVar) {
            t(fVar);
            return this.f45190b.j(fVar.f45203d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean r(f<MessageType, Type> fVar) {
            t(fVar);
            return this.f45190b.m(fVar.f45203d);
        }

        protected d<MessageType>.a s() {
            return new a(this, false, null);
        }

        protected d(c<MessageType, ?> cVar) {
            this.f45190b = cVar.l();
        }
    }

    protected h(b bVar) {
    }

    protected void g() {
    }
}
