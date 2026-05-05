package j40;

import com.adyen.threeds2.R;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import u40.l;
import y50.t;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a+\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0019*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\u0004\u0018\u00010\"*\u0006\u0012\u0002\b\u00030!2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u0004\u0018\u00010\"*\u00020%2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010.*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00103\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b3\u00104\u001a'\u00108\u001a\u00028\u0000\"\u0004\b\u0000\u001052\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0080\bø\u0001\u0000¢\u0006\u0004\b8\u00109\u001ai\u0010I\u001a\u00028\u0001\"\b\b\u0000\u0010;*\u00020:\"\b\b\u0001\u0010=*\u00020<2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010?\u001a\u00028\u00002\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0018\u0010H\u001a\u0014\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010FH\u0000¢\u0006\u0004\bI\u0010J\"\u001a\u0010O\u001a\u00020K8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010L\u001a\u0004\bM\u0010N\"\u0018\u0010T\u001a\u00020Q*\u00020P8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S\"\u0018\u0010V\u001a\u00020Q*\u00020P8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010S\"\u001a\u0010Z\u001a\u0004\u0018\u00010W*\u00020<8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Y\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006["}, d2 = {"Lp40/e;", "Ljava/lang/Class;", "q", "(Lp40/e;)Ljava/lang/Class;", "Ljava/lang/ClassLoader;", "Lt50/b;", "kotlinClassId", "", "arrayDimensions", "n", "(Ljava/lang/ClassLoader;Lt50/b;I)Ljava/lang/Class;", "classLoader", "", "packageName", "className", "m", "(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class;", "f", "(Ljava/lang/Class;)Ljava/lang/Class;", "Lp40/u;", "Lg40/t;", "r", "(Lp40/u;)Lg40/t;", "Lq40/a;", "", "", "e", "(Lq40/a;)Ljava/util/List;", "t", "(Ljava/util/List;)Ljava/util/List;", "Lq40/c;", "p", "(Lq40/c;)Ljava/lang/annotation/Annotation;", "Ly50/g;", "", "s", "(Ly50/g;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "Ly50/b;", "a", "(Ly50/b;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "Lj40/l1;", "c", "(Ljava/lang/Object;)Lj40/l1;", "Lj40/q2;", "d", "(Ljava/lang/Object;)Lj40/q2;", "Lj40/c0;", "b", "(Ljava/lang/Object;)Lj40/c0;", "Ljava/lang/reflect/Type;", "type", "g", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", "R", "Lkotlin/Function0;", "block", "reflectionCall", "(Lz30/a;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/impl/protobuf/o;", "M", "Lp40/a;", m20.a.f49006c, "moduleAnchor", "proto", "Lq50/d;", "nameResolver", "Lq50/h;", "typeTable", "Lq50/a;", "metadataVersion", "Lkotlin/Function2;", "Lg60/l0;", "createDescriptor", "deserializeToDescriptor", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;Lz30/p;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "Lt50/c;", "Lt50/c;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "JVM_STATIC", "Lg40/p;", "", "l", "(Lg40/p;)Z", "isInlineClassType", "k", "needsMultiFieldValueClassFlattening", "Lp40/b1;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "instanceReceiverParameter", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t50.c f41393a = new t50.c("kotlin.jvm.JvmStatic");

    /* JADX INFO: compiled from: util.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41394a;

        static {
            int[] iArr = new int[m40.m.values().length];
            try {
                iArr[m40.m.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m40.m.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m40.m.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m40.m.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m40.m.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[m40.m.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[m40.m.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[m40.m.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f41394a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Object a(y50.b bVar, ClassLoader classLoader) {
        k60.t0 t0VarE;
        Class clsO;
        y50.a0 a0Var = bVar instanceof y50.a0 ? (y50.a0) bVar : null;
        if (a0Var == null || (t0VarE = a0Var.e()) == null) {
            return null;
        }
        List<? extends y50.g<?>> listB = bVar.b();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(s((y50.g) it.next(), classLoader));
        }
        m40.m mVarO = m40.j.O(t0VarE);
        int i11 = 0;
        switch (mVarO == null ? -1 : a.f41394a[mVarO.ordinal()]) {
            case -1:
                if (!m40.j.d0(t0VarE)) {
                    throw new IllegalStateException(("Not an array type: " + t0VarE).toString());
                }
                k60.t0 type = ((k60.d2) kotlin.collections.u.T0(t0VarE.K0())).getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                p40.h hVarH = type.M0().h();
                p40.e eVar = hVarH instanceof p40.e ? (p40.e) hVarH : null;
                if (eVar == null) {
                    throw new IllegalStateException(("Not a class type: " + type).toString());
                }
                if (m40.j.w0(type)) {
                    int size = bVar.b().size();
                    String[] strArr = new String[size];
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.String");
                        strArr[i11] = obj;
                        i11++;
                    }
                    return strArr;
                }
                if (m40.j.m0(eVar)) {
                    int size2 = bVar.b().size();
                    Class[] clsArr = new Class[size2];
                    while (i11 < size2) {
                        Object obj2 = arrayList.get(i11);
                        kotlin.jvm.internal.s.g(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                        clsArr[i11] = obj2;
                        i11++;
                    }
                    return clsArr;
                }
                t50.b bVarN = a60.e.n(eVar);
                if (bVarN == null || (clsO = o(classLoader, bVarN, 0, 2, null)) == null) {
                    return null;
                }
                Object objNewInstance = Array.newInstance((Class<?>) clsO, bVar.b().size());
                kotlin.jvm.internal.s.g(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                Object[] objArr = (Object[]) objNewInstance;
                int size3 = arrayList.size();
                while (i11 < size3) {
                    objArr[i11] = arrayList.get(i11);
                    i11++;
                }
                return objArr;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                int size4 = bVar.b().size();
                boolean[] zArr = new boolean[size4];
                while (i11 < size4) {
                    Object obj3 = arrayList.get(i11);
                    kotlin.jvm.internal.s.g(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    zArr[i11] = ((Boolean) obj3).booleanValue();
                    i11++;
                }
                return zArr;
            case 2:
                int size5 = bVar.b().size();
                char[] cArr = new char[size5];
                while (i11 < size5) {
                    Object obj4 = arrayList.get(i11);
                    kotlin.jvm.internal.s.g(obj4, "null cannot be cast to non-null type kotlin.Char");
                    cArr[i11] = ((Character) obj4).charValue();
                    i11++;
                }
                return cArr;
            case 3:
                int size6 = bVar.b().size();
                byte[] bArr = new byte[size6];
                while (i11 < size6) {
                    Object obj5 = arrayList.get(i11);
                    kotlin.jvm.internal.s.g(obj5, "null cannot be cast to non-null type kotlin.Byte");
                    bArr[i11] = ((Byte) obj5).byteValue();
                    i11++;
                }
                return bArr;
            case 4:
                int size7 = bVar.b().size();
                short[] sArr = new short[size7];
                while (i11 < size7) {
                    Object obj6 = arrayList.get(i11);
                    kotlin.jvm.internal.s.g(obj6, "null cannot be cast to non-null type kotlin.Short");
                    sArr[i11] = ((Short) obj6).shortValue();
                    i11++;
                }
                return sArr;
            case 5:
                int size8 = bVar.b().size();
                int[] iArr = new int[size8];
                while (i11 < size8) {
                    Object obj7 = arrayList.get(i11);
                    kotlin.jvm.internal.s.g(obj7, "null cannot be cast to non-null type kotlin.Int");
                    iArr[i11] = ((Integer) obj7).intValue();
                    i11++;
                }
                return iArr;
            case 6:
                int size9 = bVar.b().size();
                float[] fArr = new float[size9];
                while (i11 < size9) {
                    Object obj8 = arrayList.get(i11);
                    kotlin.jvm.internal.s.g(obj8, "null cannot be cast to non-null type kotlin.Float");
                    fArr[i11] = ((Float) obj8).floatValue();
                    i11++;
                }
                return fArr;
            case 7:
                int size10 = bVar.b().size();
                long[] jArr = new long[size10];
                while (i11 < size10) {
                    Object obj9 = arrayList.get(i11);
                    kotlin.jvm.internal.s.g(obj9, "null cannot be cast to non-null type kotlin.Long");
                    jArr[i11] = ((Long) obj9).longValue();
                    i11++;
                }
                return jArr;
            case 8:
                int size11 = bVar.b().size();
                double[] dArr = new double[size11];
                while (i11 < size11) {
                    Object obj10 = arrayList.get(i11);
                    kotlin.jvm.internal.s.g(obj10, "null cannot be cast to non-null type kotlin.Double");
                    dArr[i11] = ((Double) obj10).doubleValue();
                    i11++;
                }
                return dArr;
        }
    }

    public static final c0<?> b(Object obj) {
        c0<?> c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var != null) {
            return c0Var;
        }
        l1 l1VarC = c(obj);
        return l1VarC != null ? l1VarC : d(obj);
    }

    public static final l1 c(Object obj) {
        l1 l1Var = obj instanceof l1 ? (l1) obj : null;
        if (l1Var != null) {
            return l1Var;
        }
        kotlin.jvm.internal.o oVar = obj instanceof kotlin.jvm.internal.o ? (kotlin.jvm.internal.o) obj : null;
        g40.c cVarCompute = oVar != null ? oVar.compute() : null;
        if (cVarCompute instanceof l1) {
            return (l1) cVarCompute;
        }
        return null;
    }

    public static final q2<?> d(Object obj) {
        q2<?> q2Var = obj instanceof q2 ? (q2) obj : null;
        if (q2Var != null) {
            return q2Var;
        }
        kotlin.jvm.internal.i0 i0Var = obj instanceof kotlin.jvm.internal.i0 ? (kotlin.jvm.internal.i0) obj : null;
        g40.c cVarCompute = i0Var != null ? i0Var.compute() : null;
        if (cVarCompute instanceof q2) {
            return (q2) cVarCompute;
        }
        return null;
    }

    public static final List<Annotation> e(q40.a aVar) {
        Annotation annotationP;
        kotlin.jvm.internal.s.i(aVar, "<this>");
        q40.h annotations = aVar.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (q40.c cVar : annotations) {
            p40.g1 g1VarG = cVar.g();
            if (g1VarG instanceof u40.b) {
                annotationP = ((u40.b) g1VarG).d();
            } else if (g1VarG instanceof l.a) {
                v40.u uVarC = ((l.a) g1VarG).c();
                v40.g gVar = uVarC instanceof v40.g ? (v40.g) uVarC : null;
                annotationP = gVar != null ? gVar.O() : null;
            } else {
                annotationP = p(cVar);
            }
            if (annotationP != null) {
                arrayList.add(annotationP);
            }
        }
        return t(arrayList);
    }

    public static final Class<?> f(Class<?> cls) {
        kotlin.jvm.internal.s.i(cls, "<this>");
        return Array.newInstance(cls, 0).getClass();
    }

    public static final Object g(Type type) {
        kotlin.jvm.internal.s.i(type, "type");
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (kotlin.jvm.internal.s.e(cls, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (kotlin.jvm.internal.s.e(cls, Character.TYPE)) {
            return (char) 0;
        }
        if (kotlin.jvm.internal.s.e(cls, Byte.TYPE)) {
            return (byte) 0;
        }
        if (kotlin.jvm.internal.s.e(cls, Short.TYPE)) {
            return (short) 0;
        }
        if (kotlin.jvm.internal.s.e(cls, Integer.TYPE)) {
            return 0;
        }
        if (kotlin.jvm.internal.s.e(cls, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (kotlin.jvm.internal.s.e(cls, Long.TYPE)) {
            return 0L;
        }
        if (kotlin.jvm.internal.s.e(cls, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (kotlin.jvm.internal.s.e(cls, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    public static final <M extends kotlin.reflect.jvm.internal.impl.protobuf.o, D extends p40.a> D h(Class<?> moduleAnchor, M proto, q50.d nameResolver, q50.h typeTable, q50.a metadataVersion, z30.p<? super g60.l0, ? super M, ? extends D> createDescriptor) {
        List<o50.t> listV0;
        kotlin.jvm.internal.s.i(moduleAnchor, "moduleAnchor");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.s.i(createDescriptor, "createDescriptor");
        u40.k kVarA = k3.a(moduleAnchor);
        if (proto instanceof o50.j) {
            listV0 = ((o50.j) proto).A0();
        } else {
            if (!(proto instanceof o50.o)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            listV0 = ((o50.o) proto).V0();
        }
        List<o50.t> list = listV0;
        g60.n nVarA = kVarA.a();
        p40.h0 h0VarB = kVarA.b();
        q50.j jVarB = q50.j.f62522b.b();
        kotlin.jvm.internal.s.f(list);
        return createDescriptor.invoke(new g60.l0(new g60.p(nVarA, nameResolver, h0VarB, typeTable, jVarB, metadataVersion, null, null, list)), proto);
    }

    public static final p40.b1 i(p40.a aVar) {
        kotlin.jvm.internal.s.i(aVar, "<this>");
        if (aVar.I() == null) {
            return null;
        }
        p40.m mVarB = aVar.b();
        kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((p40.e) mVarB).I0();
    }

    public static final t50.c j() {
        return f41393a;
    }

    public static final boolean k(g40.p pVar) {
        kotlin.jvm.internal.s.i(pVar, "<this>");
        g40.e eVarD = pVar.getClassifier();
        f0 f0Var = eVarD instanceof f0 ? (f0) eVarD : null;
        return (f0Var == null || !f0Var.r() || f0Var.g0()) ? false : true;
    }

    public static final boolean l(g40.p pVar) {
        kotlin.jvm.internal.s.i(pVar, "<this>");
        g40.e eVarD = pVar.getClassifier();
        f0 f0Var = eVarD instanceof f0 ? (f0) eVarD : null;
        return f0Var != null && f0Var.g0();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Class<?> m(ClassLoader classLoader, String str, String str2, int i11) {
        if (kotlin.jvm.internal.s.e(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i11 > 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append("[");
            }
            sb2.append(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u);
        }
        if (str.length() > 0) {
            sb2.append(str + com.modiface.mfecommon.utils.h.f20778d);
        }
        sb2.append(x60.r.O(str2, com.modiface.mfecommon.utils.h.f20778d, '$', false, 4, null));
        if (i11 > 0) {
            sb2.append(";");
        }
        return u40.e.a(classLoader, sb2.toString());
    }

    public static final Class<?> n(ClassLoader classLoader, t50.b kotlinClassId, int i11) {
        kotlin.jvm.internal.s.i(classLoader, "<this>");
        kotlin.jvm.internal.s.i(kotlinClassId, "kotlinClassId");
        t50.b bVarN = o40.c.f56150a.n(kotlinClassId.a().i());
        if (bVarN == null) {
            bVarN = kotlinClassId;
        }
        if (!kotlin.jvm.internal.s.e(bVarN, kotlinClassId)) {
            classLoader = v40.f.j(l30.j0.class);
        }
        return m(classLoader, bVarN.f().a(), bVarN.g().a(), i11);
    }

    public static /* synthetic */ Class o(ClassLoader classLoader, t50.b bVar, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return n(classLoader, bVar, i11);
    }

    private static final Annotation p(q40.c cVar) {
        p40.e eVarL = a60.e.l(cVar);
        Class<?> clsQ = eVarL != null ? q(eVarL) : null;
        if (clsQ == null) {
            clsQ = null;
        }
        if (clsQ == null) {
            return null;
        }
        Set<Map.Entry<t50.f, y50.g<?>>> setEntrySet = cVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            t50.f fVar = (t50.f) entry.getKey();
            y50.g gVar = (y50.g) entry.getValue();
            ClassLoader classLoader = clsQ.getClassLoader();
            kotlin.jvm.internal.s.h(classLoader, "getClassLoader(...)");
            Object objS = s(gVar, classLoader);
            l30.s sVarA = objS != null ? l30.z.a(fVar.b(), objS) : null;
            if (sVarA != null) {
                arrayList.add(sVarA);
            }
        }
        return (Annotation) k40.f.h(clsQ, kotlin.collections.r0.s(arrayList), null, 4, null);
    }

    public static final Class<?> q(p40.e eVar) {
        kotlin.jvm.internal.s.i(eVar, "<this>");
        p40.g1 g1VarG = eVar.g();
        kotlin.jvm.internal.s.h(g1VarG, "getSource(...)");
        if (g1VarG instanceof m50.z) {
            m50.x xVarD = ((m50.z) g1VarG).d();
            kotlin.jvm.internal.s.g(xVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((u40.f) xVarD).f();
        }
        if (g1VarG instanceof l.a) {
            v40.u uVarC = ((l.a) g1VarG).c();
            kotlin.jvm.internal.s.g(uVarC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((v40.q) uVarC).s();
        }
        t50.b bVarN = a60.e.n(eVar);
        if (bVarN == null) {
            return null;
        }
        return o(v40.f.j(eVar.getClass()), bVarN, 0, 2, null);
    }

    public static final g40.t r(p40.u uVar) {
        kotlin.jvm.internal.s.i(uVar, "<this>");
        if (kotlin.jvm.internal.s.e(uVar, p40.t.f60943e)) {
            return g40.t.PUBLIC;
        }
        if (kotlin.jvm.internal.s.e(uVar, p40.t.f60941c)) {
            return g40.t.PROTECTED;
        }
        if (kotlin.jvm.internal.s.e(uVar, p40.t.f60942d)) {
            return g40.t.INTERNAL;
        }
        if (kotlin.jvm.internal.s.e(uVar, p40.t.f60939a) || kotlin.jvm.internal.s.e(uVar, p40.t.f60940b)) {
            return g40.t.PRIVATE;
        }
        return null;
    }

    private static final Object s(y50.g<?> gVar, ClassLoader classLoader) {
        if (gVar instanceof y50.a) {
            return p(((y50.a) gVar).b());
        }
        if (gVar instanceof y50.b) {
            return a((y50.b) gVar, classLoader);
        }
        if (gVar instanceof y50.k) {
            l30.s<? extends t50.b, ? extends t50.f> sVarB = ((y50.k) gVar).b();
            t50.b bVarA = sVarB.a();
            t50.f fVarB = sVarB.b();
            Class clsO = o(classLoader, bVarA, 0, 2, null);
            if (clsO != null) {
                return x3.a(clsO, fVarB.b());
            }
            return null;
        }
        if (!(gVar instanceof y50.t)) {
            if ((gVar instanceof y50.l) || (gVar instanceof y50.v)) {
                return null;
            }
            return gVar.b();
        }
        t.b bVarB = ((y50.t) gVar).b();
        if (bVarB instanceof t.b.C1315b) {
            t.b.C1315b c1315b = (t.b.C1315b) bVarB;
            return n(classLoader, c1315b.b(), c1315b.a());
        }
        if (!(bVarB instanceof t.b.a)) {
            throw new NoWhenBranchMatchedException();
        }
        p40.h hVarH = ((t.b.a) bVarB).a().M0().h();
        p40.e eVar = hVarH instanceof p40.e ? (p40.e) hVarH : null;
        if (eVar != null) {
            return q(eVar);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List<Annotation> t(List<? extends Annotation> list) throws IllegalAccessException, InvocationTargetException {
        List listE;
        kotlin.jvm.internal.s.i(list, "<this>");
        if (list != 0 && list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.s.e(y30.a.b(y30.a.a((Annotation) it.next())).getSimpleName(), "Container")) {
                ArrayList arrayList = new ArrayList();
                for (Annotation annotation : list) {
                    Class clsB = y30.a.b(y30.a.a(annotation));
                    if (!kotlin.jvm.internal.s.e(clsB.getSimpleName(), "Container") || clsB.getAnnotation(kotlin.jvm.internal.q0.class) == null) {
                        listE = kotlin.collections.u.e(annotation);
                    } else {
                        Object objInvoke = clsB.getDeclaredMethod("value", null).invoke(annotation, null);
                        kotlin.jvm.internal.s.g(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listE = kotlin.collections.n.f((Annotation[]) objInvoke);
                    }
                    kotlin.collections.u.D(arrayList, listE);
                }
                return arrayList;
            }
        }
        return list;
    }
}
