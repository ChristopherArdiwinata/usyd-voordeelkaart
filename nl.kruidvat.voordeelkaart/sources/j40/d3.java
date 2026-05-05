package j40;

import com.adyen.threeds2.R;
import j40.l3;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.m0;

/* JADX INFO: compiled from: KTypeImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010'\u001a\u0004\u0018\u00010\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b%\u0010&R!\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b#\u0010+R\u0016\u0010/\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u00100R\u0016\u00104\u001a\u0004\u0018\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u00103R\u0014\u00106\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00100R\u0014\u00108\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00100R\u0014\u0010:\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u00100¨\u0006<²\u0006\u0012\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050(8\nX\u008a\u0084\u0002"}, d2 = {"Lj40/d3;", "Lj40/a;", "Lk60/t0;", "type", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "", "isAbbreviation", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Lz30/a;Z)V", "(Lorg/jetbrains/kotlin/types/KotlinType;Lz30/a;)V", "Lg40/e;", "B", "(Lk60/t0;)Lg40/e;", "k", "()Lj40/a;", "m", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lk60/t0;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "b", "Z", "Lj40/l3$a;", "c", "Lj40/l3$a;", "d", "()Lg40/e;", "classifier", "", "Lg40/r;", "e", "()Ljava/util/List;", "arguments", "h", "()Ljava/lang/reflect/Type;", "javaType", "()Z", "isMarkedNullable", "Lg40/p;", "()Lg40/p;", "abbreviation", "f", "isDefinitelyNotNullType", "j", "isNothingType", "g", "isMutableCollectionType", "parameterizedTypeArguments", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d3 extends j40.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f41180f = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(d3.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(d3.class, "arguments", "getArguments()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k60.t0 type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isAbbreviation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l3.a<Type> computeJavaType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l3.a classifier;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l3.a arguments;

    /* JADX INFO: compiled from: KTypeImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41186a;

        static {
            int[] iArr = new int[k60.p2.values().length];
            try {
                iArr[k60.p2.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k60.p2.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k60.p2.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41186a = iArr;
        }
    }

    public d3(k60.t0 type, z30.a<? extends Type> aVar, boolean z11) {
        kotlin.jvm.internal.s.i(type, "type");
        this.type = type;
        this.isAbbreviation = z11;
        l3.a<Type> aVarC = null;
        l3.a<Type> aVar2 = aVar instanceof l3.a ? (l3.a) aVar : null;
        if (aVar2 != null) {
            aVarC = aVar2;
        } else if (aVar != null) {
            aVarC = l3.c(aVar);
        }
        this.computeJavaType = aVarC;
        this.classifier = l3.c(new z2(this));
        this.arguments = l3.c(new a3(this, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g40.e A(d3 d3Var) {
        return d3Var.B(d3Var.type);
    }

    private final g40.e B(k60.t0 type) {
        k60.t0 type2;
        if (this.isAbbreviation) {
            p40.h hVarH = type.M0().h();
            m0.b bVar = hVarH instanceof m0.b ? (m0.b) hVarH : null;
            if (bVar != null) {
                return new y2(a60.e.o(bVar));
            }
        }
        p40.h hVarH2 = type.M0().h();
        if (!(hVarH2 instanceof p40.e)) {
            if (hVarH2 instanceof p40.l1) {
                return new g3(null, (p40.l1) hVarH2);
            }
            return null;
        }
        Class<?> clsQ = y3.q((p40.e) hVarH2);
        if (clsQ == null) {
            return null;
        }
        if (!m40.j.d0(type)) {
            if (k60.l2.l(type)) {
                return new f0(clsQ);
            }
            Class<?> clsI = v40.f.i(clsQ);
            if (clsI != null) {
                clsQ = clsI;
            }
            return new f0(clsQ);
        }
        k60.d2 d2Var = (k60.d2) kotlin.collections.u.V0(type.K0());
        if (d2Var == null || (type2 = d2Var.getType()) == null) {
            return new f0(clsQ);
        }
        g40.e eVarB = B(p60.d.B(type2));
        if (eVarB != null) {
            return new f0(y3.f(y30.a.b(i40.c.a(eVarB))));
        }
        throw new i3("Cannot determine classifier for array element type: " + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List v(d3 d3Var, z30.a aVar) {
        g40.r rVarD;
        List<k60.d2> listK0 = d3Var.type.K0();
        if (listK0.isEmpty()) {
            return kotlin.collections.u.n();
        }
        l30.m mVarA = l30.n.a(l30.q.PUBLICATION, new b3(d3Var));
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listK0, 10));
        int i11 = 0;
        for (Object obj : listK0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            k60.d2 d2Var = (k60.d2) obj;
            if (d2Var.a()) {
                rVarD = g40.r.INSTANCE.c();
            } else {
                k60.t0 type = d2Var.getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                d3 d3Var2 = new d3(type, aVar == null ? null : new c3(d3Var, i11, mVarA));
                int i13 = a.f41186a[d2Var.b().ordinal()];
                if (i13 == 1) {
                    rVarD = g40.r.INSTANCE.d(d3Var2);
                } else if (i13 == 2) {
                    rVarD = g40.r.INSTANCE.a(d3Var2);
                } else {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    rVarD = g40.r.INSTANCE.b(d3Var2);
                }
            }
            arrayList.add(rVarD);
            i11 = i12;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(d3 d3Var) {
        Type typeH = d3Var.h();
        kotlin.jvm.internal.s.f(typeH);
        return v40.f.h(typeH);
    }

    private static final List<Type> x(l30.m<? extends List<? extends Type>> mVar) {
        return (List) mVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type y(d3 d3Var, int i11, l30.m<? extends List<? extends Type>> mVar) {
        Type typeH = d3Var.h();
        if (typeH instanceof Class) {
            Class cls = (Class) typeH;
            Class componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            kotlin.jvm.internal.s.f(componentType);
            return componentType;
        }
        if (typeH instanceof GenericArrayType) {
            if (i11 == 0) {
                Type genericComponentType = ((GenericArrayType) typeH).getGenericComponentType();
                kotlin.jvm.internal.s.f(genericComponentType);
                return genericComponentType;
            }
            throw new i3("Array type has been queried for a non-0th argument: " + d3Var);
        }
        if (!(typeH instanceof ParameterizedType)) {
            throw new i3("Non-generic type has been queried for arguments: " + d3Var);
        }
        Type type = x(mVar).get(i11);
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        kotlin.jvm.internal.s.h(lowerBounds, "getLowerBounds(...)");
        Type type2 = (Type) kotlin.collections.n.l0(lowerBounds);
        if (type2 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            kotlin.jvm.internal.s.h(upperBounds, "getUpperBounds(...)");
            type2 = (Type) kotlin.collections.n.j0(upperBounds);
        }
        kotlin.jvm.internal.s.f(type2);
        return type2;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final k60.t0 getType() {
        return this.type;
    }

    @Override // j40.a
    public g40.p a() {
        k60.e1 e1VarB = k60.i1.b(this.type);
        if (e1VarB != null) {
            return new d3(e1VarB, this.computeJavaType, true);
        }
        return null;
    }

    @Override // g40.p
    public List<g40.r> c() {
        T tB = this.arguments.b(this, f41180f[1]);
        kotlin.jvm.internal.s.h(tB, "getValue(...)");
        return (List) tB;
    }

    @Override // g40.p
    public g40.e d() {
        return (g40.e) this.classifier.b(this, f41180f[0]);
    }

    @Override // g40.p
    public boolean e() {
        return this.type.N0();
    }

    public boolean equals(Object other) {
        if (!(other instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) other;
        return kotlin.jvm.internal.s.e(this.type, d3Var.type) && kotlin.jvm.internal.s.e(d(), d3Var.d()) && kotlin.jvm.internal.s.e(c(), d3Var.c());
    }

    @Override // j40.a
    public boolean f() {
        return k60.i1.c(this.type);
    }

    @Override // j40.a
    public boolean g() {
        p40.h hVarH = this.type.M0().h();
        p40.e eVar = hVarH instanceof p40.e ? (p40.e) hVarH : null;
        return eVar != null && o40.d.f56170a.c(eVar);
    }

    @Override // kotlin.jvm.internal.t
    public Type h() {
        l3.a<Type> aVar = this.computeJavaType;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        g40.e eVarD = d();
        return ((iHashCode + (eVarD != null ? eVarD.hashCode() : 0)) * 31) + c().hashCode();
    }

    @Override // j40.a
    public boolean j() {
        return m40.j.p0(this.type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j40.a
    public j40.a k() {
        k60.o2 o2VarP0 = this.type.P0();
        z30.a aVar = null;
        Object[] objArr = 0;
        if (o2VarP0 instanceof k60.k0) {
            return new d3(((k60.k0) o2VarP0).U0(), aVar, 2, objArr == true ? 1 : 0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j40.a
    public j40.a m() {
        k60.o2 o2VarP0 = this.type.P0();
        z30.a aVar = null;
        Object[] objArr = 0;
        if (o2VarP0 instanceof k60.k0) {
            return new d3(((k60.k0) o2VarP0).V0(), aVar, 2, objArr == true ? 1 : 0);
        }
        return null;
    }

    public String toString() {
        return t3.f41364a.y(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d3(k60.t0 type, z30.a<? extends Type> aVar) {
        this(type, aVar, false);
        kotlin.jvm.internal.s.i(type, "type");
    }

    public /* synthetic */ d3(k60.t0 t0Var, z30.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(t0Var, (i11 & 2) != 0 ? null : aVar);
    }
}
