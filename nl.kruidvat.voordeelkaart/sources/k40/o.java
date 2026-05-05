package k40;

import com.adyen.threeds2.R;
import j40.i3;
import j40.y3;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k60.e1;
import k60.h2;
import k60.l2;
import k60.t0;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.b1;
import p40.i0;
import p40.s1;
import p40.t1;
import p40.y0;

/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0014\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00110\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0011*\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010 *\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0011*\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010&\u001a\u00020\t*\u0006\u0012\u0002\b\u00030%2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\t*\u0006\u0012\u0002\b\u00030%2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010'\u001a\u0019\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010%*\u00020\u001bH\u0002¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010%*\u0004\u0018\u00010+H\u0000¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010/\u001a\u0004\u0018\u00010.*\u0004\u0018\u00010.2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b/\u00100\"\u001a\u00103\u001a\u0004\u0018\u00010\u001b*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lp40/h;", "", "u", "(Lp40/h;)Ljava/lang/String;", "Lk60/e1;", "type", "Lp40/b;", "descriptor", "", "Ljava/lang/reflect/Method;", "p", "(Lk60/e1;Lp40/b;)Ljava/util/List;", "n", "(Lk60/e1;)Ljava/util/List;", "Lk40/h;", "", "expectedArgsSize", "", "isDefault", "Ll30/j0;", "g", "(Lk40/h;ILp40/b;Z)V", "Ljava/lang/reflect/Member;", "member", "Lkotlin/Function1;", "Lp40/e;", "isSpecificClass", "Lk60/t0;", "r", "(Lp40/b;Ljava/lang/reflect/Member;Lz30/l;)Ljava/util/List;", "a", "(Ljava/lang/reflect/Member;)Z", "M", "i", "(Lk40/h;Lp40/b;Z)Lk40/h;", "q", "(Lp40/b;)Z", "Ljava/lang/Class;", "m", "(Ljava/lang/Class;Lp40/b;)Ljava/lang/reflect/Method;", "k", "s", "(Lk60/t0;)Ljava/lang/Class;", "Lp40/m;", "t", "(Lp40/m;)Ljava/lang/Class;", "", "h", "(Ljava/lang/Object;Lp40/b;)Ljava/lang/Object;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "expectedReceiverType", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    private static final boolean a(Member member) {
        if (member.getDeclaringClass() == null) {
            return false;
        }
        return !y30.a.e(r0).r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(h<?> hVar, int i11, p40.b bVar, boolean z11) {
        if (j.a(hVar) == i11) {
            return;
        }
        throw new i3("Inconsistent number of parameters in the descriptor and Java reflection object: " + j.a(hVar) + " != " + i11 + "\nCalling: " + bVar + "\nParameter types: " + hVar.b() + ")\nDefault: " + z11);
    }

    public static final Object h(Object obj, p40.b descriptor) {
        t0 t0VarL;
        Class<?> clsS;
        Method methodM;
        s.i(descriptor, "descriptor");
        return (((descriptor instanceof y0) && w50.k.e((t1) descriptor)) || (t0VarL = l(descriptor)) == null || (clsS = s(t0VarL)) == null || (methodM = m(clsS, descriptor)) == null) ? obj : methodM.invoke(obj, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <M extends java.lang.reflect.Member> k40.h<M> i(k40.h<? extends M> r3, p40.b r4, boolean r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.s.i(r3, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.s.i(r4, r0)
            boolean r0 = w50.k.a(r4)
            if (r0 != 0) goto L88
            java.util.List r0 = r4.u0()
            java.lang.String r1 = "getContextReceiverParameters(...)"
            kotlin.jvm.internal.s.h(r0, r1)
            java.lang.String r1 = "getType(...)"
            if (r0 == 0) goto L24
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L24
            goto L42
        L24:
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L42
            java.lang.Object r2 = r0.next()
            p40.b1 r2 = (p40.b1) r2
            k60.t0 r2 = r2.getType()
            kotlin.jvm.internal.s.h(r2, r1)
            boolean r2 = w50.k.h(r2)
            if (r2 == 0) goto L28
            goto L88
        L42:
            java.util.List r0 = r4.i()
            java.lang.String r2 = "getValueParameters(...)"
            kotlin.jvm.internal.s.h(r0, r2)
            if (r0 == 0) goto L54
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L54
            goto L72
        L54:
            java.util.Iterator r0 = r0.iterator()
        L58:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L72
            java.lang.Object r2 = r0.next()
            p40.s1 r2 = (p40.s1) r2
            k60.t0 r2 = r2.getType()
            kotlin.jvm.internal.s.h(r2, r1)
            boolean r2 = w50.k.h(r2)
            if (r2 == 0) goto L58
            goto L88
        L72:
            k60.t0 r0 = r4.getReturnType()
            if (r0 == 0) goto L80
            boolean r0 = w50.k.c(r0)
            r1 = 1
            if (r0 != r1) goto L80
            goto L88
        L80:
            boolean r0 = q(r4)
            if (r0 == 0) goto L87
            goto L88
        L87:
            return r3
        L88:
            k40.n r0 = new k40.n
            r0.<init>(r4, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k40.o.i(k40.h, p40.b, boolean):k40.h");
    }

    public static /* synthetic */ h j(h hVar, p40.b bVar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return i(hVar, bVar, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method k(Class<?> cls, p40.b bVar) {
        try {
            Method declaredMethod = cls.getDeclaredMethod("box-impl", m(cls, bVar).getReturnType());
            s.f(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new i3("No box method found in inline class: " + cls + " (calling " + bVar + ')');
        }
    }

    private static final t0 l(p40.b bVar) {
        b1 b1VarM = bVar.M();
        b1 b1VarI = bVar.I();
        if (b1VarM != null) {
            return b1VarM.getType();
        }
        if (b1VarI == null) {
            return null;
        }
        if (bVar instanceof p40.l) {
            return b1VarI.getType();
        }
        p40.m mVarB = bVar.b();
        p40.e eVar = mVarB instanceof p40.e ? (p40.e) mVarB : null;
        if (eVar != null) {
            return eVar.o();
        }
        return null;
    }

    public static final Method m(Class<?> cls, p40.b descriptor) {
        s.i(cls, "<this>");
        s.i(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            s.f(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new i3("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static final List<Method> n(e1 type) {
        s.i(type, "type");
        List<String> listO = o(h2.a(type));
        if (listO == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(u.y(listO, 10));
        Iterator<T> it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        p40.h hVarH = type.M0().h();
        s.g(hVarH, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsQ = y3.q((p40.e) hVarH);
        s.f(clsQ);
        ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsQ.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    private static final List<String> o(e1 e1Var) {
        Collection collectionE;
        if (!w50.k.i(e1Var)) {
            return null;
        }
        p40.h hVarH = e1Var.M0().h();
        s.g(hVarH, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        i0<e1> i0VarT = a60.e.t((p40.e) hVarH);
        s.f(i0VarT);
        Collection<l30.s> collectionC = i0VarT.c();
        ArrayList arrayList = new ArrayList();
        for (l30.s sVar : collectionC) {
            t50.f fVar = (t50.f) sVar.a();
            List<String> listO = o((e1) sVar.b());
            if (listO != null) {
                collectionE = new ArrayList(u.y(listO, 10));
                Iterator<T> it = listO.iterator();
                while (it.hasNext()) {
                    collectionE.add(fVar.d() + '-' + ((String) it.next()));
                }
            } else {
                collectionE = u.e(fVar.d());
            }
            u.D(arrayList, collectionE);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Method> p(e1 e1Var, p40.b bVar) {
        Method methodM;
        List<Method> listN = n(e1Var);
        if (listN != null) {
            return listN;
        }
        Class<?> clsS = s(e1Var);
        if (clsS == null || (methodM = m(clsS, bVar)) == null) {
            return null;
        }
        return u.e(methodM);
    }

    private static final boolean q(p40.b bVar) {
        t0 t0VarL = l(bVar);
        return t0VarL != null && w50.k.h(t0VarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<t0> r(p40.b bVar, Member member, z30.l<? super p40.e, Boolean> lVar) {
        ArrayList arrayList = new ArrayList();
        b1 b1VarM = bVar.M();
        t0 type = b1VarM != null ? b1VarM.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (bVar instanceof p40.l) {
            p40.e eVarA0 = ((p40.l) bVar).a0();
            s.h(eVarA0, "getConstructedClass(...)");
            if (eVarA0.w()) {
                p40.m mVarB = eVarA0.b();
                s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((p40.e) mVarB).o());
            }
        } else {
            p40.m mVarB2 = bVar.b();
            s.h(mVarB2, "getContainingDeclaration(...)");
            if ((mVarB2 instanceof p40.e) && lVar.invoke(mVarB2).booleanValue()) {
                if (member == null || !a(member)) {
                    arrayList.add(((p40.e) mVarB2).o());
                } else {
                    e1 e1VarO = ((p40.e) mVarB2).o();
                    s.h(e1VarO, "getDefaultType(...)");
                    arrayList.add(p60.d.B(e1VarO));
                }
            }
        }
        List<s1> listI = bVar.i();
        s.h(listI, "getValueParameters(...)");
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(((s1) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class<?> s(t0 t0Var) {
        t0 t0VarJ;
        Class<?> clsT = t(t0Var.M0().h());
        if (clsT == null) {
            return null;
        }
        if (l2.l(t0Var) && ((t0VarJ = w50.k.j(t0Var)) == null || l2.l(t0VarJ) || m40.j.t0(t0VarJ))) {
            return null;
        }
        return clsT;
    }

    public static final Class<?> t(p40.m mVar) {
        if (!(mVar instanceof p40.e) || !w50.k.b(mVar)) {
            return null;
        }
        p40.e eVar = (p40.e) mVar;
        Class<?> clsQ = y3.q(eVar);
        if (clsQ != null) {
            return clsQ;
        }
        throw new i3("Class object for the class " + eVar.getName() + " cannot be found (classId=" + a60.e.n((p40.h) mVar) + ')');
    }

    public static final String u(p40.h hVar) {
        s.i(hVar, "<this>");
        t50.b bVarN = a60.e.n(hVar);
        s.f(bVarN);
        return s50.b.b(bVarN.b());
    }
}
