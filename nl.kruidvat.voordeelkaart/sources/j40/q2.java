package j40;

import com.adyen.threeds2.R;
import g40.h;
import g40.l;
import j40.l3;
import j40.p;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.full.IllegalPropertyDelegateAccessException;
import q40.h;
import r50.a;
import s50.d;

/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b \u0018\u0000 P*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004QRSTB5\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010#R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010#R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u00108\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\t0\t048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0013\u0010@\u001a\u0004\u0018\u0001008F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0006\u0012\u0002\b\u00030E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010K\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010<R\u0014\u0010L\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010<R\u0014\u0010M\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010<R\u0014\u0010\u000f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006U"}, d2 = {"Lj40/q2;", "V", "Lj40/c0;", "Lg40/l;", "Lj40/g1;", "container", "", "name", "signature", "Lp40/y0;", "descriptorInitialValue", "", "rawBoundReceiver", "<init>", "(Lj40/g1;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ljava/lang/Object;)V", "descriptor", "(Lj40/g1;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "boundReceiver", "(Lj40/g1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/reflect/Member;", "j0", "()Ljava/lang/reflect/Member;", "fieldOrMethod", "receiver1", "receiver2", "l0", "(Ljava/lang/reflect/Member;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "h", "Lj40/g1;", "X", "()Lj40/g1;", "i", "Ljava/lang/String;", "getName", "j", "p0", "k", "Ljava/lang/Object;", "Ll30/m;", "Ljava/lang/reflect/Field;", "l", "Ll30/m;", "_javaField", "Lj40/l3$a;", "kotlin.jvm.PlatformType", "m", "Lj40/l3$a;", "_descriptor", "k0", "()Ljava/lang/Object;", "d0", "()Z", "isBound", "o0", "()Ljava/lang/reflect/Field;", "javaField", "Lj40/q2$c;", "n0", "()Lj40/q2$c;", "getter", "Lk40/h;", "W", "()Lk40/h;", "caller", "Y", "defaultCaller", "isLateinit", "isConst", "isSuspend", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "n", "a", "c", "d", "b", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class q2<V> extends c0<V> implements g40.l<V> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f41333o = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g1 container;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String signature;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Object rawBoundReceiver;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l30.m<Field> _javaField;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final l3.a<p40.y0> _descriptor;

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0001*\u0006\b\u0002\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lj40/q2$a;", "PropertyType", "ReturnType", "Lj40/c0;", "Lg40/l$a;", "Lg40/g;", "<init>", "()V", "Lj40/q2;", "g0", "()Lj40/q2;", "property", "Lj40/g1;", "X", "()Lj40/g1;", "container", "Lk40/h;", "Y", "()Lk40/h;", "defaultCaller", "", "d0", "()Z", "isBound", "isSuspend", "Lp40/x0;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "descriptor", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class a<PropertyType, ReturnType> extends c0<ReturnType> implements g40.g<ReturnType>, l.a<PropertyType> {
        @Override // j40.c0
        /* JADX INFO: renamed from: X */
        public g1 getContainer() {
            return g0().getContainer();
        }

        @Override // j40.c0
        public k40.h<?> Y() {
            return null;
        }

        @Override // j40.c0
        public boolean d0() {
            return g0().d0();
        }

        public abstract p40.x0 f0();

        public abstract q2<PropertyType> g0();

        @Override // g40.c
        public boolean isSuspend() {
            return f0().isSuspend();
        }
    }

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, d2 = {"Lj40/q2$c;", "V", "Lj40/q2$a;", "Lg40/l$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lp40/z0;", "h", "Lj40/l3$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", "descriptor", "Lk40/h;", "i", "Ll30/m;", "W", "()Lk40/h;", "caller", "getName", "name", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class c<V> extends a<V, V> implements l.b<V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ g40.l<Object>[] f41340j = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(c.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final l3.a descriptor = l3.c(new r2(this));

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final l30.m caller = l30.n.a(l30.q.PUBLICATION, new s2(this));

        /* JADX INFO: Access modifiers changed from: private */
        public static final k40.h j0(c cVar) {
            return v2.b(cVar, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p40.z0 k0(c cVar) {
            p40.z0 getter = cVar.g0().f0().getGetter();
            if (getter != null) {
                return getter;
            }
            s40.l0 l0VarD = w50.h.d(cVar.g0().f0(), q40.h.f62446x0.b());
            kotlin.jvm.internal.s.h(l0VarD, "createDefaultGetter(...)");
            return l0VarD;
        }

        @Override // j40.c0
        public k40.h<?> W() {
            return (k40.h) this.caller.getValue();
        }

        public boolean equals(Object other) {
            return (other instanceof c) && kotlin.jvm.internal.s.e(g0(), ((c) other).g0());
        }

        @Override // g40.c
        public String getName() {
            return "<get-" + g0().getName() + '>';
        }

        public int hashCode() {
            return g0().hashCode();
        }

        @Override // j40.q2.a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public p40.z0 f0() {
            T tB = this.descriptor.b(this, f41340j[0]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (p40.z0) tB;
        }

        public String toString() {
            return "getter of " + g0();
        }
    }

    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\t¨\u0006 "}, d2 = {"Lj40/q2$d;", "V", "Lj40/q2$a;", "Ll30/j0;", "Lg40/h$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lp40/a1;", "h", "Lj40/l3$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", "descriptor", "Lk40/h;", "i", "Ll30/m;", "W", "()Lk40/h;", "caller", "getName", "name", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class d<V> extends a<V, l30.j0> implements h.a<V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ g40.l<Object>[] f41343j = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(d.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final l3.a descriptor = l3.c(new t2(this));

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final l30.m caller = l30.n.a(l30.q.PUBLICATION, new u2(this));

        /* JADX INFO: Access modifiers changed from: private */
        public static final k40.h j0(d dVar) {
            return v2.b(dVar, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p40.a1 k0(d dVar) {
            p40.a1 setter = dVar.g0().f0().getSetter();
            if (setter != null) {
                return setter;
            }
            p40.y0 y0VarF0 = dVar.g0().f0();
            h.a aVar = q40.h.f62446x0;
            s40.m0 m0VarE = w50.h.e(y0VarF0, aVar.b(), aVar.b());
            kotlin.jvm.internal.s.h(m0VarE, "createDefaultSetter(...)");
            return m0VarE;
        }

        @Override // j40.c0
        public k40.h<?> W() {
            return (k40.h) this.caller.getValue();
        }

        public boolean equals(Object other) {
            return (other instanceof d) && kotlin.jvm.internal.s.e(g0(), ((d) other).g0());
        }

        @Override // g40.c
        public String getName() {
            return "<set-" + g0().getName() + '>';
        }

        public int hashCode() {
            return g0().hashCode();
        }

        @Override // j40.q2.a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public p40.a1 f0() {
            T tB = this.descriptor.b(this, f41343j[0]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (p40.a1) tB;
        }

        public String toString() {
            return "setter of " + g0();
        }
    }

    private q2(g1 g1Var, String str, String str2, p40.y0 y0Var, Object obj) {
        this.container = g1Var;
        this.name = str;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this._javaField = l30.n.a(l30.q.PUBLICATION, new o2(this));
        l3.a<p40.y0> aVarB = l3.b(y0Var, new p2(this));
        kotlin.jvm.internal.s.h(aVarB, "lazySoft(...)");
        this._descriptor = aVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.y0 f0(q2 q2Var) {
        return q2Var.getContainer().B(q2Var.getName(), q2Var.signature);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field g0(q2 q2Var) {
        Class<?> enclosingClass;
        p pVarF = u3.f41371a.f(q2Var.f0());
        if (!(pVarF instanceof p.c)) {
            if (pVarF instanceof p.a) {
                return ((p.a) pVarF).getField();
            }
            if ((pVarF instanceof p.b) || (pVarF instanceof p.d)) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        p.c cVar = (p.c) pVarF;
        p40.y0 y0VarB = cVar.getDescriptor();
        d.a aVarD = s50.h.d(s50.h.f67334a, cVar.getProto(), cVar.getNameResolver(), cVar.getTypeTable(), false, 8, null);
        if (aVarD == null) {
            return null;
        }
        if (d50.o.e(y0VarB) || s50.h.f(cVar.getProto())) {
            enclosingClass = q2Var.getContainer().f().getEnclosingClass();
        } else {
            p40.m mVarB = y0VarB.b();
            enclosingClass = mVarB instanceof p40.e ? y3.q((p40.e) mVarB) : q2Var.getContainer().f();
        }
        if (enclosingClass == null) {
            return null;
        }
        try {
            return enclosingClass.getDeclaredField(aVarD.e());
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // j40.c0
    public k40.h<?> W() {
        return n0().W();
    }

    @Override // j40.c0
    /* JADX INFO: renamed from: X, reason: from getter */
    public g1 getContainer() {
        return this.container;
    }

    @Override // j40.c0
    public k40.h<?> Y() {
        return n0().Y();
    }

    @Override // j40.c0
    public boolean d0() {
        return this.rawBoundReceiver != kotlin.jvm.internal.f.NO_RECEIVER;
    }

    public boolean equals(Object other) {
        q2<?> q2VarD = y3.d(other);
        return q2VarD != null && kotlin.jvm.internal.s.e(getContainer(), q2VarD.getContainer()) && kotlin.jvm.internal.s.e(getName(), q2VarD.getName()) && kotlin.jvm.internal.s.e(this.signature, q2VarD.signature) && kotlin.jvm.internal.s.e(this.rawBoundReceiver, q2VarD.rawBoundReceiver);
    }

    @Override // g40.c
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // g40.l
    public boolean isConst() {
        return f0().isConst();
    }

    @Override // g40.l
    public boolean isLateinit() {
        return f0().w0();
    }

    @Override // g40.c
    public boolean isSuspend() {
        return false;
    }

    protected final Member j0() {
        if (!f0().x()) {
            return null;
        }
        p pVarF = u3.f41371a.f(f0());
        if (pVarF instanceof p.c) {
            p.c cVar = (p.c) pVarF;
            if (cVar.getSignature().z()) {
                a.c cVarT = cVar.getSignature().t();
                if (!cVarT.t() || !cVarT.s()) {
                    return null;
                }
                return getContainer().A(cVar.getNameResolver().getString(cVarT.r()), cVar.getNameResolver().getString(cVarT.q()));
            }
        }
        return o0();
    }

    public final Object k0() {
        return k40.o.h(this.rawBoundReceiver, f0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final Object l0(Member fieldOrMethod, Object receiver1, Object receiver2) throws IllegalPropertyDelegateAccessException {
        try {
            Object obj = f41333o;
            if ((receiver1 == obj || receiver2 == obj) && f0().M() == null) {
                throw new RuntimeException('\'' + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objK0 = d0() ? k0() : receiver1;
            if (objK0 == obj) {
                objK0 = null;
            }
            if (!d0()) {
                receiver1 = receiver2;
            }
            if (receiver1 == obj) {
                receiver1 = null;
            }
            AccessibleObject accessibleObject = fieldOrMethod instanceof AccessibleObject ? (AccessibleObject) fieldOrMethod : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(i40.a.a(this));
            }
            if (fieldOrMethod == 0) {
                return null;
            }
            if (fieldOrMethod instanceof Field) {
                return ((Field) fieldOrMethod).get(objK0);
            }
            if (!(fieldOrMethod instanceof Method)) {
                throw new AssertionError("delegate field/method " + fieldOrMethod + " neither field nor method");
            }
            int length = ((Method) fieldOrMethod).getParameterTypes().length;
            if (length == 0) {
                return ((Method) fieldOrMethod).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) fieldOrMethod;
                if (objK0 == null) {
                    Class<?> cls = ((Method) fieldOrMethod).getParameterTypes()[0];
                    kotlin.jvm.internal.s.h(cls, "get(...)");
                    objK0 = y3.g(cls);
                }
                return method.invoke(null, objK0);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + fieldOrMethod + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) fieldOrMethod;
            if (receiver1 == null) {
                Class<?> cls2 = ((Method) fieldOrMethod).getParameterTypes()[1];
                kotlin.jvm.internal.s.h(cls2, "get(...)");
                receiver1 = y3.g(cls2);
            }
            return method2.invoke(null, objK0, receiver1);
        } catch (IllegalAccessException e11) {
            throw new IllegalPropertyDelegateAccessException(e11);
        }
    }

    @Override // j40.c0
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public p40.y0 f0() {
        p40.y0 y0VarInvoke = this._descriptor.invoke();
        kotlin.jvm.internal.s.h(y0VarInvoke, "invoke(...)");
        return y0VarInvoke;
    }

    public abstract c<V> n0();

    public final Field o0() {
        return this._javaField.getValue();
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public String toString() {
        return t3.f41364a.w(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q2(g1 container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q2(g1 container, p40.y0 descriptor) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        String strB = descriptor.getName().b();
        kotlin.jvm.internal.s.h(strB, "asString(...)");
        this(container, strB, u3.f41371a.f(descriptor).getString(), descriptor, kotlin.jvm.internal.f.NO_RECEIVER);
    }
}
