package j40;

import com.adyen.threeds2.R;
import g40.k;
import j40.l3;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: KCallableImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00028\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00028\u00002\u0016\u0010\u0015\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u000b\"\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00028\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0014H\u0016¢\u0006\u0004\b!\u0010\u0017J3\u0010\u0001\u001a\u00028\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00142\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"H\u0000¢\u0006\u0004\b\u0001\u0010$R.\u0010*\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020& '*\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00070\u00070%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)RD\u0010.\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\u000f '*\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010+j\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`,0+j\b\u0012\u0004\u0012\u00020\u000f`,0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010)RD\u00100\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\u000f '*\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010+j\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`,0+j\b\u0012\u0004\u0012\u00020\u000f`,0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010)R\"\u00103\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u000101010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010)R.\u00106\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u000204 '*\n\u0012\u0004\u0012\u000204\u0018\u00010\u00070\u00070%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010)R2\u00108\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\f '*\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b0\u000b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010)R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0006\u0012\u0002\b\u00030>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0002\b\u0003\u0018\u00010>8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010@R\u0014\u0010G\u001a\u00020D8&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020&0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00078F¢\u0006\u0006\u001a\u0004\bN\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010LR\u0014\u0010T\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020U0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010LR\u0016\u0010[\u001a\u0004\u0018\u00010X8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0014\u0010\\\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010IR\u0014\u0010]\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010IR\u0014\u0010^\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010IR\u0014\u0010`\u001a\u00020:8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b_\u0010IR\u0014\u0010c\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lj40/c0;", "R", "Lg40/c;", "Lj40/h3;", "<init>", "()V", "Lp40/b;", "", "Lp40/s1;", m20.a.f49005b, "(Lp40/b;)Ljava/util/List;", "", "", "V", "()[Ljava/lang/Object;", "Lg40/k;", "parameter", "", "a0", "(Lg40/k;)I", "", "args", "Q", "(Ljava/util/Map;)Ljava/lang/Object;", "Lg40/p;", "type", "T", "(Lg40/p;)Ljava/lang/Object;", "Ljava/lang/reflect/Type;", "U", "()Ljava/lang/reflect/Type;", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", "callBy", "Lkotlin/coroutines/Continuation;", "continuationArgument", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lj40/l3$a;", "", "kotlin.jvm.PlatformType", "a", "Lj40/l3$a;", "_annotations", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "_receiverParameters", "c", "_parameters", "Lj40/d3;", "d", "_returnType", "Lj40/g3;", "e", "_typeParameters", "f", "_absentArguments", "Ll30/m;", "", "g", "Ll30/m;", "parametersNeedMFVCFlattening", "Lk40/h;", "W", "()Lk40/h;", "caller", "Y", "defaultCaller", "Lj40/g1;", "X", "()Lj40/g1;", "container", "d0", "()Z", "isBound", "getAnnotations", "()Ljava/util/List;", "annotations", "b0", "receiverParameters", "getParameters", "parameters", "getReturnType", "()Lg40/p;", "returnType", "Lg40/q;", "getTypeParameters", "typeParameters", "Lg40/t;", "getVisibility", "()Lg40/t;", "visibility", "isFinal", "isOpen", "isAbstract", "c0", "isAnnotationConstructor", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class c0<R> implements g40.c<R>, h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l3.a<List<Annotation>> _annotations;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l3.a<ArrayList<g40.k>> _receiverParameters;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l3.a<ArrayList<g40.k>> _parameters;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l3.a<d3> _returnType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l3.a<List<g3>> _typeParameters;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l3.a<Object[]> _absentArguments;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m<Boolean> parametersNeedMFVCFlattening;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((g40.k) t11).getName(), ((g40.k) t12).getName());
        }
    }

    public c0() {
        l3.a<List<Annotation>> aVarC = l3.c(new q(this));
        kotlin.jvm.internal.s.h(aVarC, "lazySoft(...)");
        this._annotations = aVarC;
        l3.a<ArrayList<g40.k>> aVarC2 = l3.c(new t(this));
        kotlin.jvm.internal.s.h(aVarC2, "lazySoft(...)");
        this._receiverParameters = aVarC2;
        l3.a<ArrayList<g40.k>> aVarC3 = l3.c(new u(this));
        kotlin.jvm.internal.s.h(aVarC3, "lazySoft(...)");
        this._parameters = aVarC3;
        l3.a<d3> aVarC4 = l3.c(new v(this));
        kotlin.jvm.internal.s.h(aVarC4, "lazySoft(...)");
        this._returnType = aVarC4;
        l3.a<List<g3>> aVarC5 = l3.c(new w(this));
        kotlin.jvm.internal.s.h(aVarC5, "lazySoft(...)");
        this._typeParameters = aVarC5;
        l3.a<Object[]> aVarC6 = l3.c(new x(this));
        kotlin.jvm.internal.s.h(aVarC6, "lazySoft(...)");
        this._absentArguments = aVarC6;
        this.parametersNeedMFVCFlattening = l30.n.a(l30.q.PUBLICATION, new y(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d3 B(c0 c0Var) {
        k60.t0 returnType = c0Var.f0().getReturnType();
        kotlin.jvm.internal.s.f(returnType);
        return new d3(returnType, new s(c0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type C(c0 c0Var) {
        Type typeU = c0Var.U();
        return typeU == null ? c0Var.W().getReturnType() : typeU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List D(c0 c0Var) {
        List<p40.l1> typeParameters = c0Var.f0().getTypeParameters();
        kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(typeParameters, 10));
        for (p40.l1 l1Var : typeParameters) {
            kotlin.jvm.internal.s.f(l1Var);
            arrayList.add(new g3(c0Var, l1Var));
        }
        return arrayList;
    }

    private final R Q(Map<g40.k, ? extends Object> args) throws IllegalCallableAccessException {
        Object objT;
        List<g40.k> parameters = getParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(parameters, 10));
        for (g40.k kVar : parameters) {
            if (args.containsKey(kVar)) {
                objT = args.get(kVar);
                if (objT == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kVar + ')');
                }
            } else if (kVar.l()) {
                objT = null;
            } else {
                if (!kVar.b()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + kVar);
                }
                objT = T(kVar.getType());
            }
            arrayList.add(objT);
        }
        k40.h<?> hVarY = Y();
        if (hVarY != null) {
            try {
                return (R) hVarY.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e11) {
                throw new IllegalCallableAccessException(e11);
            }
        }
        throw new i3("This callable does not support a default call: " + f0());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<p40.s1> S(p40.b r18) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j40.c0.S(p40.b):java.util.List");
    }

    private final Object T(g40.p type) {
        Class clsB = y30.a.b(i40.c.b(type));
        if (clsB.isArray()) {
            Object objNewInstance = Array.newInstance(clsB.getComponentType(), 0);
            kotlin.jvm.internal.s.h(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new i3("Cannot instantiate the default empty array of type " + clsB.getSimpleName() + ", because it is not an array type");
    }

    private final Type U() {
        Type[] lowerBounds;
        if (isSuspend()) {
            Object objG0 = kotlin.collections.u.G0(W().b());
            ParameterizedType parameterizedType = objG0 instanceof ParameterizedType ? (ParameterizedType) objG0 : null;
            if (kotlin.jvm.internal.s.e(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                kotlin.jvm.internal.s.h(actualTypeArguments, "getActualTypeArguments(...)");
                Object objT0 = kotlin.collections.n.T0(actualTypeArguments);
                WildcardType wildcardType = objT0 instanceof WildcardType ? (WildcardType) objT0 : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    return (Type) kotlin.collections.n.j0(lowerBounds);
                }
            }
        }
        return null;
    }

    private final Object[] V() {
        return (Object[]) this._absentArguments.invoke().clone();
    }

    private final int a0(g40.k parameter) {
        if (!this.parametersNeedMFVCFlattening.getValue().booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!y3.k(parameter.getType())) {
            return 1;
        }
        g40.p type = parameter.getType();
        kotlin.jvm.internal.s.g(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List<Method> listN = k40.o.n(k60.h2.a(((d3) type).getType()));
        kotlin.jvm.internal.s.f(listN);
        return listN.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e0(c0 c0Var) {
        List<g40.k> parameters = c0Var.getParameters();
        if (parameters != null && parameters.isEmpty()) {
            return false;
        }
        Iterator<T> it = parameters.iterator();
        while (it.hasNext()) {
            if (y3.k(((g40.k) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] m(c0 c0Var) {
        int iA0;
        List<g40.k> parameters = c0Var.getParameters();
        int size = parameters.size() + (c0Var.isSuspend() ? 1 : 0);
        if (c0Var.parametersNeedMFVCFlattening.getValue().booleanValue()) {
            iA0 = 0;
            for (g40.k kVar : parameters) {
                iA0 += kVar.getKind() == k.a.VALUE ? c0Var.a0(kVar) : 0;
            }
        } else if (parameters.isEmpty()) {
            iA0 = 0;
        } else {
            Iterator<T> it = parameters.iterator();
            iA0 = 0;
            while (it.hasNext()) {
                if (((g40.k) it.next()).getKind() == k.a.VALUE && (iA0 = iA0 + 1) < 0) {
                    kotlin.collections.u.w();
                }
            }
        }
        int i11 = (iA0 + 31) / 32;
        Object[] objArr = new Object[size + i11 + 1];
        for (g40.k kVar2 : parameters) {
            if (kVar2.l() && !y3.l(kVar2.getType())) {
                objArr[kVar2.getIndex()] = y3.g(i40.d.f(kVar2.getType()));
            } else if (kVar2.b()) {
                objArr[kVar2.getIndex()] = c0Var.T(kVar2.getType());
            }
        }
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[size + i12] = 0;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(c0 c0Var) {
        return y3.e(c0Var.f0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList o(c0 c0Var) {
        p40.b bVarF0 = c0Var.f0();
        ArrayList arrayList = new ArrayList();
        if (!c0Var.d0()) {
            arrayList.addAll(c0Var.b0());
        }
        int size = bVarF0.i().size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new e2(c0Var, arrayList.size(), k.a.VALUE, new r(bVarF0, i11)));
        }
        if (c0Var.c0() && (bVarF0 instanceof f50.a) && arrayList.size() > 1) {
            kotlin.collections.u.C(arrayList, new a());
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.v0 p(p40.b bVar, int i11) {
        p40.s1 s1Var = bVar.i().get(i11);
        kotlin.jvm.internal.s.h(s1Var, "get(...)");
        return s1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList q(c0 c0Var) {
        ArrayList arrayList = new ArrayList();
        p40.b1 b1VarI = y3.i(c0Var.f0());
        if (b1VarI != null) {
            arrayList.add(new e2(c0Var, arrayList.size(), k.a.INSTANCE, new z(b1VarI)));
        }
        List<p40.s1> listS = c0Var.S(c0Var.f0());
        int size = listS.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new e2(c0Var, arrayList.size(), k.a.CONTEXT, new a0(listS, i11)));
        }
        p40.b1 b1VarM = c0Var.f0().M();
        if (b1VarM != null) {
            arrayList.add(new e2(c0Var, arrayList.size(), k.a.EXTENSION_RECEIVER, new b0(b1VarM)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.v0 w(List list, int i11) {
        return (p40.v0) list.get(i11);
    }

    public final R R(Map<g40.k, ? extends Object> args, Continuation<?> continuationArgument) throws IllegalCallableAccessException {
        kotlin.jvm.internal.s.i(args, "args");
        List<g40.k> parameters = getParameters();
        boolean z11 = false;
        if (parameters.isEmpty()) {
            try {
                return (R) W().call(isSuspend() ? new Continuation[]{continuationArgument} : new Continuation[0]);
            } catch (IllegalAccessException e11) {
                throw new IllegalCallableAccessException(e11);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrV = V();
        if (isSuspend()) {
            objArrV[parameters.size()] = continuationArgument;
        }
        boolean zBooleanValue = this.parametersNeedMFVCFlattening.getValue().booleanValue();
        int i11 = 0;
        for (g40.k kVar : parameters) {
            int iA0 = zBooleanValue ? a0(kVar) : 1;
            if (args.containsKey(kVar)) {
                objArrV[kVar.getIndex()] = args.get(kVar);
            } else if (kVar.l()) {
                if (zBooleanValue) {
                    int i12 = i11 + iA0;
                    for (int i13 = i11; i13 < i12; i13++) {
                        int i14 = (i13 / 32) + size;
                        Object obj = objArrV[i14];
                        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArrV[i14] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i13 % 32)));
                    }
                } else {
                    int i15 = (i11 / 32) + size;
                    Object obj2 = objArrV[i15];
                    kotlin.jvm.internal.s.g(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArrV[i15] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i11 % 32)));
                }
                z11 = true;
            } else if (!kVar.b()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kVar);
            }
            if (kVar.getKind() == k.a.VALUE) {
                i11 += iA0;
            }
        }
        if (!z11) {
            try {
                k40.h<?> hVarW = W();
                Object[] objArrCopyOf = Arrays.copyOf(objArrV, size);
                kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
                return (R) hVarW.call(objArrCopyOf);
            } catch (IllegalAccessException e12) {
                throw new IllegalCallableAccessException(e12);
            }
        }
        k40.h<?> hVarY = Y();
        if (hVarY != null) {
            try {
                return (R) hVarY.call(objArrV);
            } catch (IllegalAccessException e13) {
                throw new IllegalCallableAccessException(e13);
            }
        }
        throw new i3("This callable does not support a default call: " + f0());
    }

    public abstract k40.h<?> W();

    /* JADX INFO: renamed from: X */
    public abstract g1 getContainer();

    public abstract k40.h<?> Y();

    /* JADX INFO: renamed from: Z */
    public abstract p40.b f0();

    public final List<g40.k> b0() {
        ArrayList<g40.k> arrayListInvoke = this._receiverParameters.invoke();
        kotlin.jvm.internal.s.h(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    protected final boolean c0() {
        return kotlin.jvm.internal.s.e(getName(), "<init>") && getContainer().f().isAnnotation();
    }

    @Override // g40.c
    public R call(Object... args) throws IllegalCallableAccessException {
        kotlin.jvm.internal.s.i(args, "args");
        try {
            return (R) W().call(args);
        } catch (IllegalAccessException e11) {
            throw new IllegalCallableAccessException(e11);
        }
    }

    @Override // g40.c
    public R callBy(Map<g40.k, ? extends Object> args) {
        kotlin.jvm.internal.s.i(args, "args");
        return c0() ? Q(args) : R(args, null);
    }

    public abstract boolean d0();

    @Override // g40.b
    public List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this._annotations.invoke();
        kotlin.jvm.internal.s.h(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // g40.c
    public List<g40.k> getParameters() {
        ArrayList<g40.k> arrayListInvoke = this._parameters.invoke();
        kotlin.jvm.internal.s.h(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // g40.c
    public g40.p getReturnType() {
        d3 d3VarInvoke = this._returnType.invoke();
        kotlin.jvm.internal.s.h(d3VarInvoke, "invoke(...)");
        return d3VarInvoke;
    }

    @Override // g40.c
    public List<g40.q> getTypeParameters() {
        List<g3> listInvoke = this._typeParameters.invoke();
        kotlin.jvm.internal.s.h(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // g40.c
    public g40.t getVisibility() {
        p40.u visibility = f0().getVisibility();
        kotlin.jvm.internal.s.h(visibility, "getVisibility(...)");
        return y3.r(visibility);
    }

    @Override // g40.c
    public boolean isAbstract() {
        return f0().q() == p40.e0.ABSTRACT;
    }

    @Override // g40.c
    public boolean isFinal() {
        return f0().q() == p40.e0.FINAL;
    }

    @Override // g40.c
    public boolean isOpen() {
        return f0().q() == p40.e0.OPEN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.v0 A(p40.b1 b1Var) {
        return b1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.v0 v(p40.b1 b1Var) {
        return b1Var;
    }
}
