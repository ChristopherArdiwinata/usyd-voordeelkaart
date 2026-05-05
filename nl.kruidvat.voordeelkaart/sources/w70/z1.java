package w70;

import com.adyen.threeds2.R;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: Platform.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aM\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\t*\u0004\u0018\u00018\u0000*\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aO\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aO\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00162\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aO\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00162\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0018\u001a%\u0010\u001a\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001c\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001e\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001aQ\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u00162\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b \u0010\u0018\u001aM\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b\"\u0010#\u001a!\u0010&\u001a\u0004\u0018\u00010\u0000*\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a)\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b(\u0010)\u001a+\u0010*\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b*\u0010)\u001a\u001d\u0010,\u001a\u00020\u00032\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0000¢\u0006\u0004\b,\u0010\u0005\u001a#\u0010.\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060-H\u0000¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"", "T", "Lg40/d;", "", "l", "(Lg40/d;)Z", "Ls70/b;", "b", "(Lg40/d;)Ls70/b;", "E", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "eClass", "", "q", "(Ljava/util/ArrayList;Lg40/d;)[Ljava/lang/Object;", "", "p", "(Lg40/d;)Ljava/lang/Void;", "args", "c", "(Lg40/d;[Ls70/b;)Ls70/b;", "Ljava/lang/Class;", "d", "(Ljava/lang/Class;[Ls70/b;)Ls70/b;", "f", "g", "(Ljava/lang/Class;)Ljava/lang/Object;", "m", "(Ljava/lang/Class;)Z", "n", "jClass", "k", "companion", "j", "(Ljava/lang/Object;[Ls70/b;)Ls70/b;", "", "companionName", "a", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "e", "(Ljava/lang/Class;)Ls70/b;", "h", "rootClass", "o", "", "i", "()Ljava/util/Map;", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z1 {
    private static final Object a(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T> s70.b<T> b(g40.d<T> dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        return c(dVar, new s70.b[0]);
    }

    public static final <T> s70.b<T> c(g40.d<T> dVar, s70.b<Object>... args) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        kotlin.jvm.internal.s.i(args, "args");
        return d(y30.a.b(dVar), (s70.b[]) Arrays.copyOf(args, args.length));
    }

    public static final <T> s70.b<T> d(Class<T> cls, s70.b<Object>... args) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.s.i(cls, "<this>");
        kotlin.jvm.internal.s.i(args, "args");
        if (cls.isEnum() && m(cls)) {
            return e(cls);
        }
        s70.b<T> bVarK = k(cls, (s70.b[]) Arrays.copyOf(args, args.length));
        if (bVarK != null) {
            return bVarK;
        }
        s70.b<T> bVarH = h(cls);
        if (bVarH != null) {
            return bVarH;
        }
        s70.b<T> bVarF = f(cls, (s70.b[]) Arrays.copyOf(args, args.length));
        if (bVarF != null) {
            return bVarF;
        }
        if (n(cls)) {
            return new s70.f(y30.a.e(cls));
        }
        return null;
    }

    private static final <T> s70.b<T> e(Class<T> cls) {
        T[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        kotlin.jvm.internal.s.h(canonicalName, "getCanonicalName(...)");
        kotlin.jvm.internal.s.g(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new h0(canonicalName, (Enum[]) enumConstants);
    }

    private static final <T> s70.b<T> f(Class<T> cls, s70.b<Object>... bVarArr) {
        Field field;
        s70.b<T> bVarJ;
        Object objG = g(cls);
        if (objG != null && (bVarJ = j(objG, (s70.b[]) Arrays.copyOf(bVarArr, bVarArr.length))) != null) {
            return bVarJ;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            kotlin.jvm.internal.s.h(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i11 = 0;
            Class<?> cls2 = null;
            boolean z11 = false;
            while (true) {
                if (i11 < length) {
                    Class<?> cls3 = declaredClasses[i11];
                    if (kotlin.jvm.internal.s.e(cls3.getSimpleName(), "$serializer")) {
                        if (z11) {
                            break;
                        }
                        z11 = true;
                        cls2 = cls3;
                    }
                    i11++;
                } else if (!z11) {
                }
            }
            cls2 = null;
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof s70.b) {
                return (s70.b) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    private static final <T> Object g(Class<T> cls) {
        Field field;
        Field[] declaredFields = cls.getDeclaredFields();
        kotlin.jvm.internal.s.h(declaredFields, "getDeclaredFields(...)");
        int length = declaredFields.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                field = null;
                break;
            }
            field = declaredFields[i11];
            if (Modifier.isStatic(field.getModifiers()) && field.getType().getAnnotation(m1.class) != null) {
                break;
            }
            i11++;
        }
        if (field == null) {
            return null;
        }
        try {
            field.setAccessible(true);
            return field.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final <T> s70.b<T> h(java.lang.Class<T> r11) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            java.lang.String r0 = r11.getCanonicalName()
            r1 = 0
            if (r0 == 0) goto Lae
            java.lang.String r2 = "java."
            r3 = 0
            r4 = 2
            boolean r2 = x60.r.V(r0, r2, r3, r4, r1)
            if (r2 != 0) goto Lae
            java.lang.String r2 = "kotlin."
            boolean r0 = x60.r.V(r0, r2, r3, r4, r1)
            if (r0 == 0) goto L1b
            goto Lae
        L1b:
            java.lang.reflect.Field[] r0 = r11.getDeclaredFields()
            java.lang.String r2 = "getDeclaredFields(...)"
            kotlin.jvm.internal.s.h(r0, r2)
            int r2 = r0.length
            r6 = r1
            r4 = r3
            r5 = r4
        L28:
            r7 = 1
            if (r4 >= r2) goto L56
            r8 = r0[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "INSTANCE"
            boolean r9 = kotlin.jvm.internal.s.e(r9, r10)
            if (r9 == 0) goto L53
            java.lang.Class r9 = r8.getType()
            boolean r9 = kotlin.jvm.internal.s.e(r9, r11)
            if (r9 == 0) goto L53
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 == 0) goto L53
            if (r5 == 0) goto L51
        L4f:
            r6 = r1
            goto L59
        L51:
            r5 = r7
            r6 = r8
        L53:
            int r4 = r4 + 1
            goto L28
        L56:
            if (r5 != 0) goto L59
            goto L4f
        L59:
            if (r6 != 0) goto L5c
            return r1
        L5c:
            java.lang.Object r0 = r6.get(r1)
            java.lang.reflect.Method[] r11 = r11.getMethods()
            java.lang.String r2 = "getMethods(...)"
            kotlin.jvm.internal.s.h(r11, r2)
            int r2 = r11.length
            r5 = r1
            r4 = r3
        L6c:
            if (r3 >= r2) goto L9d
            r6 = r11[r3]
            java.lang.String r8 = r6.getName()
            java.lang.String r9 = "serializer"
            boolean r8 = kotlin.jvm.internal.s.e(r8, r9)
            if (r8 == 0) goto L9a
            java.lang.Class[] r8 = r6.getParameterTypes()
            java.lang.String r9 = "getParameterTypes(...)"
            kotlin.jvm.internal.s.h(r8, r9)
            int r8 = r8.length
            if (r8 != 0) goto L9a
            java.lang.Class r8 = r6.getReturnType()
            java.lang.Class<s70.b> r9 = s70.b.class
            boolean r8 = kotlin.jvm.internal.s.e(r8, r9)
            if (r8 == 0) goto L9a
            if (r4 == 0) goto L98
        L96:
            r5 = r1
            goto La0
        L98:
            r5 = r6
            r4 = r7
        L9a:
            int r3 = r3 + 1
            goto L6c
        L9d:
            if (r4 != 0) goto La0
            goto L96
        La0:
            if (r5 != 0) goto La3
            return r1
        La3:
            java.lang.Object r11 = r5.invoke(r0, r1)
            boolean r0 = r11 instanceof s70.b
            if (r0 == 0) goto Lae
            s70.b r11 = (s70.b) r11
            return r11
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: w70.z1.h(java.lang.Class):s70.b");
    }

    public static final Map<g40.d<?>, s70.b<?>> i() {
        Map mapC = kotlin.collections.r0.c();
        mapC.put(kotlin.jvm.internal.o0.c(String.class), t70.a.C(kotlin.jvm.internal.t0.f45130a));
        mapC.put(kotlin.jvm.internal.o0.c(Character.TYPE), t70.a.w(kotlin.jvm.internal.g.f45112a));
        mapC.put(kotlin.jvm.internal.o0.c(char[].class), t70.a.d());
        mapC.put(kotlin.jvm.internal.o0.c(Double.TYPE), t70.a.x(kotlin.jvm.internal.k.f45118a));
        mapC.put(kotlin.jvm.internal.o0.c(double[].class), t70.a.e());
        mapC.put(kotlin.jvm.internal.o0.c(Float.TYPE), t70.a.y(kotlin.jvm.internal.l.f45120a));
        mapC.put(kotlin.jvm.internal.o0.c(float[].class), t70.a.f());
        mapC.put(kotlin.jvm.internal.o0.c(Long.TYPE), t70.a.A(kotlin.jvm.internal.v.f45131a));
        mapC.put(kotlin.jvm.internal.o0.c(long[].class), t70.a.i());
        mapC.put(kotlin.jvm.internal.o0.c(l30.e0.class), t70.a.F(l30.e0.INSTANCE));
        mapC.put(kotlin.jvm.internal.o0.c(Integer.TYPE), t70.a.z(kotlin.jvm.internal.r.f45127a));
        mapC.put(kotlin.jvm.internal.o0.c(int[].class), t70.a.g());
        mapC.put(kotlin.jvm.internal.o0.c(l30.c0.class), t70.a.E(l30.c0.INSTANCE));
        mapC.put(kotlin.jvm.internal.o0.c(Short.TYPE), t70.a.B(kotlin.jvm.internal.r0.f45128a));
        mapC.put(kotlin.jvm.internal.o0.c(short[].class), t70.a.n());
        mapC.put(kotlin.jvm.internal.o0.c(l30.h0.class), t70.a.G(l30.h0.INSTANCE));
        mapC.put(kotlin.jvm.internal.o0.c(Byte.TYPE), t70.a.v(kotlin.jvm.internal.e.f45110a));
        mapC.put(kotlin.jvm.internal.o0.c(byte[].class), t70.a.c());
        mapC.put(kotlin.jvm.internal.o0.c(l30.a0.class), t70.a.D(l30.a0.INSTANCE));
        mapC.put(kotlin.jvm.internal.o0.c(Boolean.TYPE), t70.a.u(kotlin.jvm.internal.d.f45109a));
        mapC.put(kotlin.jvm.internal.o0.c(boolean[].class), t70.a.b());
        mapC.put(kotlin.jvm.internal.o0.c(l30.j0.class), t70.a.H(l30.j0.f45804a));
        mapC.put(kotlin.jvm.internal.o0.c(Void.class), t70.a.l());
        try {
            mapC.put(kotlin.jvm.internal.o0.c(y60.b.class), t70.a.I(y60.b.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapC.put(kotlin.jvm.internal.o0.c(l30.f0.class), t70.a.r());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapC.put(kotlin.jvm.internal.o0.c(l30.d0.class), t70.a.q());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapC.put(kotlin.jvm.internal.o0.c(l30.i0.class), t70.a.s());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapC.put(kotlin.jvm.internal.o0.c(l30.b0.class), t70.a.p());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapC.put(kotlin.jvm.internal.o0.c(z60.b.class), t70.a.K(z60.b.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            mapC.put(kotlin.jvm.internal.o0.c(y60.i.class), t70.a.J(y60.i.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        return kotlin.collections.r0.b(mapC);
    }

    private static final <T> s70.b<T> j(Object obj, s70.b<Object>... bVarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (bVarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = bVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i11 = 0; i11 < length; i11++) {
                    clsArr2[i11] = s70.b.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(bVarArr, bVarArr.length));
            if (objInvoke instanceof s70.b) {
                return (s70.b) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                throw e11;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e11.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    private static final <T> s70.b<T> k(Class<?> cls, s70.b<Object>... bVarArr) {
        Object objA = a(cls, "Companion");
        if (objA == null) {
            return null;
        }
        return j(objA, (s70.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    public static final <T> boolean l(g40.d<T> dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        return y30.a.b(dVar).isInterface();
    }

    private static final <T> boolean m(Class<T> cls) {
        return cls.getAnnotation(s70.h.class) == null && cls.getAnnotation(s70.c.class) == null;
    }

    private static final <T> boolean n(Class<T> cls) {
        if (cls.getAnnotation(s70.c.class) != null) {
            return true;
        }
        s70.h hVar = (s70.h) cls.getAnnotation(s70.h.class);
        return hVar != null && kotlin.jvm.internal.s.e(kotlin.jvm.internal.o0.c(hVar.with()), kotlin.jvm.internal.o0.c(s70.f.class));
    }

    public static final boolean o(g40.d<Object> rootClass) {
        kotlin.jvm.internal.s.i(rootClass, "rootClass");
        return y30.a.b(rootClass).isArray();
    }

    public static final Void p(g40.d<?> dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        a2.f(dVar);
        throw new KotlinNothingValueException();
    }

    public static final <T, E extends T> E[] q(ArrayList<E> arrayList, g40.d<T> eClass) {
        kotlin.jvm.internal.s.i(arrayList, "<this>");
        kotlin.jvm.internal.s.i(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) y30.a.b(eClass), arrayList.size());
        kotlin.jvm.internal.s.g(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        E[] eArr = (E[]) arrayList.toArray((Object[]) objNewInstance);
        kotlin.jvm.internal.s.h(eArr, "toArray(...)");
        return eArr;
    }
}
