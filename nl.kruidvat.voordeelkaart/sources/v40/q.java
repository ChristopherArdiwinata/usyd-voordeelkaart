package v40;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.s0;
import p40.v1;
import p40.w1;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends u implements j, a0, k50.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f80089a;

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<Member, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f80090b = new a();

        a() {
            super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return Boolean.valueOf(p02.isSynthetic());
        }
    }

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<Constructor<?>, t> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f80091b = new b();

        b() {
            super(1, t.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final t invoke(Constructor<?> p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return new t(p02);
        }
    }

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.l<Member, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f80092b = new c();

        c() {
            super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return Boolean.valueOf(p02.isSynthetic());
        }
    }

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.l<Field, w> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f80093b = new d();

        d() {
            super(1, w.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final w invoke(Field p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return new w(p02);
        }
    }

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.l<Method, z> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f80094b = new e();

        e() {
            super(1, z.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final z invoke(Method p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return new z(p02);
        }
    }

    public q(Class<?> klass) {
        kotlin.jvm.internal.s.i(klass, "klass");
        this.f80089a = klass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(Class cls) {
        String simpleName = cls.getSimpleName();
        kotlin.jvm.internal.s.h(simpleName, "getSimpleName(...)");
        return simpleName.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t50.f P(Class cls) {
        String simpleName = cls.getSimpleName();
        if (!t50.f.k(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return t50.f.i(simpleName);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(q qVar, Method method) {
        if (method.isSynthetic()) {
            return false;
        }
        if (!qVar.w()) {
            return true;
        }
        kotlin.jvm.internal.s.f(method);
        return !qVar.a0(method);
    }

    private final boolean a0(Method method) {
        String name = method.getName();
        if (kotlin.jvm.internal.s.e(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            kotlin.jvm.internal.s.h(parameterTypes, "getParameterTypes(...)");
            return parameterTypes.length == 0;
        }
        if (kotlin.jvm.internal.s.e(name, "valueOf")) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // k50.d
    public boolean C() {
        return false;
    }

    @Override // k50.g
    public boolean I() {
        return this.f80089a.isInterface();
    }

    @Override // k50.g
    public k50.d0 J() {
        return null;
    }

    @Override // k50.g
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public List<t> l() {
        Constructor<?>[] declaredConstructors = this.f80089a.getDeclaredConstructors();
        kotlin.jvm.internal.s.h(declaredConstructors, "getDeclaredConstructors(...)");
        return w60.k.Z(w60.k.R(w60.k.H(kotlin.collections.n.Y(declaredConstructors), a.f80090b), b.f80091b));
    }

    @Override // v40.j
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Class<?> s() {
        return this.f80089a;
    }

    @Override // k50.g
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public List<w> getFields() {
        Field[] declaredFields = this.f80089a.getDeclaredFields();
        kotlin.jvm.internal.s.h(declaredFields, "getDeclaredFields(...)");
        return w60.k.Z(w60.k.R(w60.k.H(kotlin.collections.n.Y(declaredFields), c.f80092b), d.f80093b));
    }

    @Override // k50.g
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public List<t50.f> A() {
        Class<?>[] declaredClasses = this.f80089a.getDeclaredClasses();
        kotlin.jvm.internal.s.h(declaredClasses, "getDeclaredClasses(...)");
        return w60.k.Z(w60.k.T(w60.k.H(kotlin.collections.n.Y(declaredClasses), n.f80086a), o.f80087a));
    }

    @Override // k50.g
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public List<z> B() {
        Method[] declaredMethods = this.f80089a.getDeclaredMethods();
        kotlin.jvm.internal.s.h(declaredMethods, "getDeclaredMethods(...)");
        return w60.k.Z(w60.k.R(w60.k.G(kotlin.collections.n.Y(declaredMethods), new p(this)), e.f80094b));
    }

    @Override // k50.g
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public q n() {
        Class<?> declaringClass = this.f80089a.getDeclaringClass();
        if (declaringClass != null) {
            return new q(declaringClass);
        }
        return null;
    }

    @Override // k50.g
    public t50.c e() {
        return f.e(this.f80089a).a();
    }

    public boolean equals(Object obj) {
        return (obj instanceof q) && kotlin.jvm.internal.s.e(this.f80089a, ((q) obj).f80089a);
    }

    @Override // k50.s
    public boolean g() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // k50.d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // v40.a0
    public int getModifiers() {
        return this.f80089a.getModifiers();
    }

    @Override // k50.t
    public t50.f getName() {
        if (!this.f80089a.isAnonymousClass()) {
            t50.f fVarI = t50.f.i(this.f80089a.getSimpleName());
            kotlin.jvm.internal.s.f(fVarI);
            return fVarI;
        }
        String name = this.f80089a.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        t50.f fVarI2 = t50.f.i(x60.r.d1(name, ".", null, 2, null));
        kotlin.jvm.internal.s.f(fVarI2);
        return fVarI2;
    }

    @Override // k50.z
    public List<f0> getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f80089a.getTypeParameters();
        kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new f0(typeVariable));
        }
        return arrayList;
    }

    @Override // k50.s
    public w1 getVisibility() {
        int modifiers = getModifiers();
        return Modifier.isPublic(modifiers) ? v1.h.f60967c : Modifier.isPrivate(modifiers) ? v1.e.f60964c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? t40.c.f71036c : t40.b.f71035c : t40.a.f71034c;
    }

    public int hashCode() {
        return this.f80089a.hashCode();
    }

    @Override // k50.s
    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // k50.s
    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // k50.d
    public /* bridge */ /* synthetic */ k50.a k(t50.c cVar) {
        return k(cVar);
    }

    @Override // k50.g
    public Collection<k50.j> m() {
        Class cls;
        cls = Object.class;
        if (kotlin.jvm.internal.s.e(this.f80089a, cls)) {
            return kotlin.collections.u.n();
        }
        s0 s0Var = new s0(2);
        Type genericSuperclass = this.f80089a.getGenericSuperclass();
        s0Var.a(genericSuperclass != null ? genericSuperclass : Object.class);
        s0Var.b(this.f80089a.getGenericInterfaces());
        List listQ = kotlin.collections.u.q(s0Var.d(new Type[s0Var.c()]));
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(new s((Type) it.next()));
        }
        return arrayList;
    }

    @Override // k50.g
    public Collection<k50.w> o() {
        Object[] objArrD = v40.b.f80047a.d(this.f80089a);
        if (objArrD == null) {
            objArrD = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrD.length);
        for (Object obj : objArrD) {
            arrayList.add(new d0(obj));
        }
        return arrayList;
    }

    @Override // k50.g
    public boolean p() {
        return this.f80089a.isAnnotation();
    }

    @Override // k50.g
    public boolean q() throws IllegalAccessException, InvocationTargetException {
        Boolean boolE = v40.b.f80047a.e(this.f80089a);
        if (boolE != null) {
            return boolE.booleanValue();
        }
        return false;
    }

    @Override // k50.g
    public boolean r() {
        return false;
    }

    public String toString() {
        return q.class.getName() + ": " + this.f80089a;
    }

    @Override // k50.g
    public boolean w() {
        return this.f80089a.isEnum();
    }

    @Override // k50.g
    public boolean y() throws IllegalAccessException, InvocationTargetException {
        Boolean boolF = v40.b.f80047a.f(this.f80089a);
        if (boolF != null) {
            return boolF.booleanValue();
        }
        return false;
    }

    @Override // v40.j, k50.d
    public List<g> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<g> listB;
        AnnotatedElement annotatedElementS = s();
        return (annotatedElementS == null || (declaredAnnotations = annotatedElementS.getDeclaredAnnotations()) == null || (listB = k.b(declaredAnnotations)) == null) ? kotlin.collections.u.n() : listB;
    }

    @Override // v40.j, k50.d
    public g k(t50.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.s.i(fqName, "fqName");
        AnnotatedElement annotatedElementS = s();
        if (annotatedElementS == null || (declaredAnnotations = annotatedElementS.getDeclaredAnnotations()) == null) {
            return null;
        }
        return k.a(declaredAnnotations, fqName);
    }
}
