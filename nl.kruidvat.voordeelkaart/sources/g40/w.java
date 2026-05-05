package g40;

import com.adyen.threeds2.R;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TypesJVM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\t8BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lg40/p;", "", "forceWrapper", "Ljava/lang/reflect/Type;", "c", "(Lg40/p;Z)Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "jClass", "", "Lg40/r;", "arguments", "e", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;", "type", "", "h", "(Ljava/lang/reflect/Type;)Ljava/lang/String;", "f", "(Lg40/p;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(Lg40/p;)V", "javaType", "g", "(Lg40/r;)Ljava/lang/reflect/Type;", "(Lg40/r;)V", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {

    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31217a;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f31217a = iArr;
        }
    }

    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<Class<?>, Class<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f31218b = new b();

        b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke(Class<?> p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return p02.getComponentType();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type c(p pVar, boolean z11) {
        e eVarD = pVar.d();
        if (eVarD instanceof q) {
            return new v((q) eVarD);
        }
        if (!(eVarD instanceof d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + pVar);
        }
        d dVar = (d) eVarD;
        Class clsC = z11 ? y30.a.c(dVar) : y30.a.b(dVar);
        List<r> listC = pVar.c();
        if (listC.isEmpty()) {
            return clsC;
        }
        if (!clsC.isArray()) {
            return e(clsC, listC);
        }
        if (clsC.getComponentType().isPrimitive()) {
            return clsC;
        }
        r rVar = (r) kotlin.collections.u.V0(listC);
        if (rVar == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + pVar);
        }
        s variance = rVar.getVariance();
        p type = rVar.getType();
        int i11 = variance == null ? -1 : a.f31217a[variance.ordinal()];
        if (i11 == -1 || i11 == 1) {
            return clsC;
        }
        if (i11 != 2 && i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        kotlin.jvm.internal.s.f(type);
        Type typeD = d(type, false, 1, null);
        return typeD instanceof Class ? clsC : new g40.a(typeD);
    }

    static /* synthetic */ Type d(p pVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return c(pVar, z11);
    }

    private static final Type e(Class<?> cls, List<r> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(g((r) it.next()));
            }
            return new u(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(g((r) it2.next()));
            }
            return new u(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeE = e(declaringClass, list.subList(length, list.size()));
        List<r> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(listSubList, 10));
        Iterator<T> it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(g((r) it3.next()));
        }
        return new u(cls, typeE, arrayList3);
    }

    public static final Type f(p pVar) {
        Type typeH;
        kotlin.jvm.internal.s.i(pVar, "<this>");
        return (!(pVar instanceof kotlin.jvm.internal.t) || (typeH = ((kotlin.jvm.internal.t) pVar).h()) == null) ? d(pVar, false, 1, null) : typeH;
    }

    private static final Type g(r rVar) {
        s sVarD = rVar.d();
        if (sVarD == null) {
            return x.f31219c.a();
        }
        p pVarC = rVar.c();
        kotlin.jvm.internal.s.f(pVarC);
        int i11 = a.f31217a[sVarD.ordinal()];
        if (i11 == 1) {
            return new x(null, c(pVarC, true));
        }
        if (i11 == 2) {
            return c(pVarC, true);
        }
        if (i11 == 3) {
            return new x(c(pVarC, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            String name = cls.getName();
            kotlin.jvm.internal.s.h(name, "getName(...)");
            return name;
        }
        w60.h hVarN = w60.k.n(type, b.f31218b);
        return ((Class) w60.k.Q(hVarN)).getName() + x60.r.L("[]", w60.k.B(hVarN));
    }
}
