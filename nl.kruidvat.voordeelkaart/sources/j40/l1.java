package j40;

import com.adyen.threeds2.R;
import j40.l3;
import j40.n;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k40.a;
import k40.i;
import k40.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KFunctionImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\"\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0002B7\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010 J5\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"0$2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\"2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010\u000f\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001f\u0010?\u001a\u0006\u0012\u0002\b\u00030\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R!\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b@\u0010<\u001a\u0004\bA\u0010>R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010\b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010.R\u0014\u0010J\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010,R\u0014\u0010K\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010F¨\u0006L"}, d2 = {"Lj40/l1;", "Lj40/c0;", "", "Lg40/g;", "Lkotlin/jvm/internal/n;", "Lj40/g1;", "container", "", "name", "signature", "Lp40/z;", "descriptorInitialValue", "rawBoundReceiver", "<init>", "(Lj40/g1;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "descriptor", "(Lj40/g1;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "boundReceiver", "(Lj40/g1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "z0", "(Lp40/z;)Lp40/z;", "Ljava/lang/reflect/Method;", "member", "", "A0", "(Ljava/lang/reflect/Method;)Z", "isCallByToValueClassMangledMethod", "Lk40/h;", "m0", "(Ljava/lang/reflect/Method;Z)Lk40/h;", "Lk40/i$h;", "l0", "(Ljava/lang/reflect/Method;)Lk40/i$h;", "k0", "Ljava/lang/reflect/Constructor;", "isDefault", "Lk40/i;", "j0", "(Ljava/lang/reflect/Constructor;Lp40/z;Z)Lk40/i;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "h", "Lj40/g1;", "X", "()Lj40/g1;", "i", "Ljava/lang/String;", "j", "Ljava/lang/Object;", "k", "Lj40/l3$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "l", "Ll30/m;", "W", "()Lk40/h;", "caller", "m", "Y", "defaultCaller", "x0", "()Ljava/lang/Object;", "d0", "()Z", "isBound", "getName", "getArity", "arity", "isSuspend", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l1 extends c0<Object> implements kotlin.jvm.internal.n<Object>, g40.g<Object>, z30.a, z30.l, z30.b, z30.c, z30.d, z30.e, z30.f, z30.g, z30.h, z30.i, z30.j, z30.k, z30.p, z30.m, z30.n, z30.o, z30.q, z30.r, z30.s, z30.t, z30.u, z30.v, z30.w, g40.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f41276n = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(l1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g1 container;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String signature;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Object rawBoundReceiver;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l3.a descriptor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l30.m caller;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final l30.m defaultCaller;

    private l1(g1 g1Var, String str, String str2, p40.z zVar, Object obj) {
        this.container = g1Var;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this.descriptor = l3.b(zVar, new i1(this, str));
        l30.q qVar = l30.q.PUBLICATION;
        this.caller = l30.n.a(qVar, new j1(this));
        this.defaultCaller = l30.n.a(qVar, new k1(this));
    }

    private final boolean A0(Method member) {
        k60.t0 type;
        p40.b1 b1VarI = f0().I();
        if (b1VarI == null || (type = b1VarI.getType()) == null || !w50.k.c(type)) {
            return false;
        }
        Class<?>[] parameterTypes = member.getParameterTypes();
        kotlin.jvm.internal.s.h(parameterTypes, "getParameterTypes(...)");
        Class cls = (Class) kotlin.collections.n.l0(parameterTypes);
        return cls != null && cls.isInterface();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k40.h i0(l1 l1Var) {
        Object objD;
        k40.h<?> hVarK0;
        n nVarG = u3.f41371a.g(l1Var.f0());
        if (nVarG instanceof n.d) {
            if (l1Var.c0()) {
                Class<?> clsF = l1Var.getContainer().f();
                List<g40.k> parameters = l1Var.getParameters();
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((g40.k) it.next()).getName();
                    kotlin.jvm.internal.s.f(name);
                    arrayList.add(name);
                }
                return new k40.a(clsF, arrayList, a.EnumC0615a.POSITIONAL_CALL, a.b.KOTLIN, null, 16, null);
            }
            objD = l1Var.getContainer().q(((n.d) nVarG).b());
        } else if (nVarG instanceof n.e) {
            p40.z zVarF0 = l1Var.f0();
            p40.m mVarB = zVarF0.b();
            kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
            if (w50.k.d(mVarB) && (zVarF0 instanceof p40.l) && ((p40.l) zVarF0).Z()) {
                p40.z zVarF02 = l1Var.f0();
                g1 container = l1Var.getContainer();
                String strB = ((n.e) nVarG).b();
                List<p40.s1> listI = l1Var.f0().i();
                kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
                return new n.b(zVarF02, container, strB, listI);
            }
            n.e eVar = (n.e) nVarG;
            objD = l1Var.getContainer().A(eVar.c(), eVar.b());
        } else if (nVarG instanceof n.c) {
            objD = ((n.c) nVarG).getMethod();
            kotlin.jvm.internal.s.g(objD, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(nVarG instanceof n.b)) {
                if (!(nVarG instanceof n.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                List<Method> listD = ((n.a) nVarG).d();
                Class<?> clsF2 = l1Var.getContainer().f();
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(listD, 10));
                Iterator<T> it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new k40.a(clsF2, arrayList2, a.EnumC0615a.POSITIONAL_CALL, a.b.JAVA, listD);
            }
            objD = ((n.b) nVarG).d();
            kotlin.jvm.internal.s.g(objD, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objD instanceof Constructor) {
            hVarK0 = l1Var.j0((Constructor) objD, l1Var.f0(), false);
        } else {
            if (!(objD instanceof Method)) {
                throw new i3("Could not compute caller for function: " + l1Var.f0() + " (member = " + objD + ')');
            }
            Method method = (Method) objD;
            hVarK0 = !Modifier.isStatic(method.getModifiers()) ? l1Var.k0(method) : l1Var.f0().getAnnotations().k(y3.j()) != null ? l1Var.l0(method) : l1Var.m0(method, false);
        }
        return k40.o.j(hVarK0, l1Var.f0(), false, 2, null);
    }

    private final k40.i<Constructor<?>> j0(Constructor<?> member, p40.z descriptor, boolean isDefault) {
        return (isDefault || !b60.b.f(descriptor)) ? d0() ? new i.c(member, x0()) : new i.e(member) : d0() ? new i.a(member, x0()) : new i.b(member);
    }

    private final i.h k0(Method member) {
        return d0() ? new i.h.a(member, x0()) : new i.h.e(member);
    }

    private final i.h l0(Method member) {
        return d0() ? new i.h.b(member) : new i.h.f(member);
    }

    private final k40.h<?> m0(Method member, boolean isCallByToValueClassMangledMethod) {
        if (d0()) {
            return new i.h.c(member, isCallByToValueClassMangledMethod, A0(member) ? this.rawBoundReceiver : x0());
        }
        return new i.h.g(member);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final k40.h v0(j40.l1 r11) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j40.l1.v0(j40.l1):k40.h");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.z w0(l1 l1Var, String str) {
        return l1Var.getContainer().x(str, l1Var.signature);
    }

    private final Object x0() {
        return k40.o.h(this.rawBoundReceiver, f0());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final p40.z z0(p40.z r6) {
        /*
            r5 = this;
            java.util.List r0 = r6.i()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.s.h(r0, r1)
            r2 = 0
            if (r0 == 0) goto L13
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L13
            goto L2a
        L13:
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r0.next()
            p40.s1 r3 = (p40.s1) r3
            boolean r3 = r3.y0()
            if (r3 == 0) goto L17
            goto L93
        L2a:
            p40.m r0 = r6.b()
            java.lang.String r3 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.s.h(r0, r3)
            boolean r0 = w50.k.g(r0)
            if (r0 == 0) goto L93
            k40.h r0 = r5.W()
            java.lang.reflect.Member r0 = r0.a()
            kotlin.jvm.internal.s.f(r0)
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            if (r0 == 0) goto L93
            r0 = 0
            w60.h r6 = a60.e.z(r6, r0)
            java.util.Iterator r6 = r6.iterator()
        L57:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r6.next()
            r3 = r0
            p40.b r3 = (p40.b) r3
            java.util.List r3 = r3.i()
            kotlin.jvm.internal.s.h(r3, r1)
            if (r3 == 0) goto L74
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L74
            goto L57
        L74:
            java.util.Iterator r3 = r3.iterator()
        L78:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L57
            java.lang.Object r4 = r3.next()
            p40.s1 r4 = (p40.s1) r4
            boolean r4 = r4.y0()
            if (r4 == 0) goto L78
            goto L8c
        L8b:
            r0 = r2
        L8c:
            boolean r6 = r0 instanceof p40.z
            if (r6 == 0) goto L93
            p40.z r0 = (p40.z) r0
            return r0
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j40.l1.z0(p40.z):p40.z");
    }

    @Override // j40.c0
    public k40.h<?> W() {
        return (k40.h) this.caller.getValue();
    }

    @Override // j40.c0
    /* JADX INFO: renamed from: X, reason: from getter */
    public g1 getContainer() {
        return this.container;
    }

    @Override // j40.c0
    public k40.h<?> Y() {
        return (k40.h) this.defaultCaller.getValue();
    }

    @Override // j40.c0
    public boolean d0() {
        return this.rawBoundReceiver != kotlin.jvm.internal.f.NO_RECEIVER;
    }

    public boolean equals(Object other) {
        l1 l1VarC = y3.c(other);
        return l1VarC != null && kotlin.jvm.internal.s.e(getContainer(), l1VarC.getContainer()) && kotlin.jvm.internal.s.e(getName(), l1VarC.getName()) && kotlin.jvm.internal.s.e(this.signature, l1VarC.signature) && kotlin.jvm.internal.s.e(this.rawBoundReceiver, l1VarC.rawBoundReceiver);
    }

    @Override // z30.r
    public /* bridge */ Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        return r0(obj, obj2, obj3, obj4);
    }

    @Override // z30.v
    public /* bridge */ Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return u0(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    @Override // kotlin.jvm.internal.n
    public int getArity() {
        return k40.j.a(W());
    }

    @Override // g40.c
    public String getName() {
        String strB = f0().getName().b();
        kotlin.jvm.internal.s.h(strB, "asString(...)");
        return strB;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // z30.a
    public /* bridge */ Object invoke() {
        return n0();
    }

    @Override // g40.c
    public boolean isSuspend() {
        return f0().isSuspend();
    }

    @Override // z30.t
    public /* bridge */ Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return t0(obj, obj2, obj3, obj4, obj5, obj6);
    }

    public Object n0() {
        return call(new Object[0]);
    }

    public Object o0(Object obj) {
        return call(obj);
    }

    public Object p0(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    public Object q0(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    public Object r0(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    public Object s0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return call(obj, obj2, obj3, obj4, obj5);
    }

    public Object t0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return call(obj, obj2, obj3, obj4, obj5, obj6);
    }

    public String toString() {
        return t3.f41364a.q(this);
    }

    public Object u0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    @Override // z30.s
    public /* bridge */ Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return s0(obj, obj2, obj3, obj4, obj5);
    }

    @Override // j40.c0
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public p40.z f0() {
        T tB = this.descriptor.b(this, f41276n[0]);
        kotlin.jvm.internal.s.h(tB, "getValue(...)");
        return (p40.z) tB;
    }

    @Override // z30.l
    public /* bridge */ Object invoke(Object obj) {
        return o0(obj);
    }

    @Override // z30.p
    public /* bridge */ Object invoke(Object obj, Object obj2) {
        return p0(obj, obj2);
    }

    @Override // z30.q
    public /* bridge */ Object invoke(Object obj, Object obj2, Object obj3) {
        return q0(obj, obj2, obj3);
    }

    /* synthetic */ l1(g1 g1Var, String str, String str2, p40.z zVar, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(g1Var, str, str2, zVar, (i11 & 16) != 0 ? kotlin.jvm.internal.f.NO_RECEIVER : obj);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l1(g1 container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l1(g1 container, p40.z descriptor) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        String strB = descriptor.getName().b();
        kotlin.jvm.internal.s.h(strB, "asString(...)");
        this(container, strB, u3.f41371a.g(descriptor).get_signature(), descriptor, null, 16, null);
    }
}
