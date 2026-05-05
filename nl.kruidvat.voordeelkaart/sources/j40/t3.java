package j40;

import com.adyen.threeds2.R;
import g40.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import m40.p;

/* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00060\u0004j\u0002`\u0005*\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f*\u00060\u0004j\u0002`\u00052\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\f*\u00060\u0004j\u0002`\u00052\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f*\u00060\u0004j\u0002`\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00102\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\f*\u00060\u0004j\u0002`\u00052\u0006\u0010\u0017\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJA\u0010&\u001a\u00020\f*\u00060\u0004j\u0002`\u00052\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010 \u001a\u00020\u001a2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J-\u0010)\u001a\u00020\f*\u00060\u0004j\u0002`\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\u00102\n\u00100\u001a\u0006\u0012\u0002\b\u00030/¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\u00102\n\u00104\u001a\u0006\u0012\u0002\b\u000303¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u00020\u00102\n\u00107\u001a\u0006\u0012\u0002\b\u000303¢\u0006\u0004\b8\u00106J\u0015\u0010:\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u001d¢\u0006\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lj40/t3;", "", "<init>", "()V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Lg40/k;", "receiver", "j", "(Ljava/lang/StringBuilder;Lg40/k;)Ljava/lang/StringBuilder;", "Lg40/c;", "callable", "Ll30/j0;", "k", "(Ljava/lang/StringBuilder;Lg40/c;)V", "g", "", "name", "i", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "m", "(Lg40/c;)Ljava/lang/String;", "Lj40/a;", "type", "Lg40/d;", "klass", "Lt50/d;", "l", "(Lj40/a;Lg40/d;)Lt50/d;", "Lg40/p;", "s", "(Ljava/lang/StringBuilder;Lg40/p;)V", "classFqName", "", "Lg40/r;", "allArguments", "", "isMarkedNullable", "x", "(Ljava/lang/StringBuilder;Lg40/d;Lt50/d;Ljava/util/List;Z)V", "typeArguments", "A", "(Ljava/lang/StringBuilder;Ljava/util/List;Z)V", "lowerRendered", "upperRendered", "n", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lg40/l;", "property", "w", "(Lg40/l;)Ljava/lang/String;", "Lg40/g;", "function", "q", "(Lg40/g;)Ljava/lang/String;", "lambda", "t", "parameter", "v", "(Lg40/k;)Ljava/lang/String;", "y", "(Lg40/p;)Ljava/lang/String;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t3 f41364a = new t3();

    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41365a;

        static {
            int[] iArr = new int[k.a.values().length];
            try {
                iArr[k.a.INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.a.CONTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.a.EXTENSION_RECEIVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[k.a.VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f41365a = iArr;
        }
    }

    private t3() {
    }

    private final void A(StringBuilder sb2, List<g40.r> list, boolean z11) throws IOException {
        StringBuilder sb3;
        if (list.isEmpty()) {
            sb3 = sb2;
        } else {
            sb3 = sb2;
            kotlin.collections.g0.z0(list, sb3, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : "<", (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? ">" : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : null);
        }
        if (z11) {
            sb3.append("?");
        }
    }

    private final void g(StringBuilder sb2, g40.c<?> cVar) throws IOException {
        List<g40.k> listA = h40.a.a(cVar);
        if (listA.isEmpty()) {
            return;
        }
        kotlin.collections.g0.z0(listA, sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : "context(", (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? ") " : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : n3.f41305a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence h(g40.k parameter) {
        kotlin.jvm.internal.s.i(parameter, "parameter");
        StringBuilder sb2 = new StringBuilder();
        String name = parameter.getName();
        if (name == null) {
            name = "_";
        }
        sb2.append(name);
        sb2.append(": ");
        sb2.append(parameter.getType());
        return sb2.toString();
    }

    private final void i(StringBuilder sb2, String str) {
        t50.f fVarI = t50.f.i(str);
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        sb2.append(v50.j0.c(fVarI));
    }

    private final StringBuilder j(StringBuilder sb2, g40.k kVar) {
        sb2.append(y(kVar.getType()));
        sb2.append(".");
        kotlin.jvm.internal.s.h(sb2, "append(...)");
        return sb2;
    }

    private final void k(StringBuilder sb2, g40.c<?> cVar) {
        kotlin.jvm.internal.s.g(cVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KCallableImpl<*>");
        List<g40.k> listB0 = ((c0) cVar).b0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            g40.k kVar = (g40.k) obj;
            if (kVar.getKind() == k.a.INSTANCE || kVar.getKind() == k.a.EXTENSION_RECEIVER) {
                arrayList.add(obj);
            }
        }
        g40.k kVar2 = (g40.k) kotlin.collections.u.v0(arrayList, 0);
        if (kVar2 != null) {
            f41364a.j(sb2, kVar2);
        }
        g40.k kVar3 = (g40.k) kotlin.collections.u.v0(arrayList, 1);
        if (kVar3 != null) {
            t3 t3Var = f41364a;
            sb2.append("(");
            kotlin.jvm.internal.s.h(sb2, "append(...)");
            t3Var.j(sb2, kVar3).append(")");
        }
    }

    private final t50.d l(j40.a type, g40.d<?> klass) {
        if (type.j()) {
            return p.a.f49263c;
        }
        String strT = klass.t();
        if (strT == null) {
            return null;
        }
        t50.d dVar = new t50.d(strT);
        if (!type.g()) {
            return dVar;
        }
        t50.c cVarP = o40.c.f56150a.p(dVar);
        if (cVarP != null) {
            return cVarP.i();
        }
        return null;
    }

    private final String m(g40.c<?> callable) {
        if (callable instanceof g40.l) {
            return w((g40.l) callable);
        }
        if (callable instanceof g40.g) {
            return q((g40.g) callable);
        }
        throw new IllegalStateException(("Illegal callable: " + callable).toString());
    }

    private final String n(String lowerRendered, String upperRendered) {
        if (kotlin.jvm.internal.s.e(lowerRendered, x60.r.P(upperRendered, "?", "", false, 4, null))) {
            return x60.r.P(upperRendered, "?", "!", false, 4, null);
        }
        if (x60.r.G(upperRendered, "?", false, 2, null)) {
            if (kotlin.jvm.internal.s.e(lowerRendered + '?', upperRendered)) {
                return lowerRendered + '!';
            }
        }
        if (kotlin.jvm.internal.s.e('(' + lowerRendered + ")?", upperRendered)) {
            return '(' + lowerRendered + ")!";
        }
        String strE = v50.j0.e(lowerRendered, upperRendered, new r3(lowerRendered), new s3(lowerRendered), null, 16, null);
        if (strE != null) {
            return strE;
        }
        return '(' + lowerRendered + ".." + upperRendered + ')';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(String str) {
        String str2 = m40.p.D.a() + com.modiface.mfecommon.utils.h.f20778d;
        if (!x60.r.V(str, str2, false, 2, null)) {
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(String str) {
        String str2 = m40.p.B.a() + com.modiface.mfecommon.utils.h.f20778d;
        if (!x60.r.V(str, str2, false, 2, null)) {
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence r(g40.k it) {
        kotlin.jvm.internal.s.i(it, "it");
        return f41364a.y(it.getType());
    }

    private final void s(StringBuilder sb2, g40.p pVar) throws IOException {
        if (pVar.e()) {
            sb2.append("(");
        }
        kotlin.collections.g0.z0(kotlin.collections.u.k0(pVar.c(), 1), sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : "(", (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? ") -> " : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : null);
        sb2.append(kotlin.collections.u.E0(pVar.c()));
        if (pVar.e()) {
            sb2.append(")?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence u(g40.k it) {
        kotlin.jvm.internal.s.i(it, "it");
        return f41364a.y(it.getType());
    }

    private final void x(StringBuilder sb2, g40.d<?> dVar, t50.d dVar2, List<g40.r> list, boolean z11) throws IOException {
        StringBuilder sb3;
        if (dVar.getTypeParameters().size() >= list.size() || y30.a.b(dVar).getDeclaringClass() == null) {
            sb3 = sb2;
            sb3.append(v50.j0.b(dVar2));
        } else {
            Class<?> declaringClass = y30.a.b(dVar).getDeclaringClass();
            kotlin.jvm.internal.s.h(declaringClass, "getDeclaringClass(...)");
            sb3 = sb2;
            x(sb3, y30.a.e(declaringClass), dVar2.g(), kotlin.collections.u.j0(list, dVar.getTypeParameters().size()), false);
            sb3.append(".");
            sb3.append(v50.j0.c(dVar2.j()));
        }
        A(sb3, kotlin.collections.u.b1(list, dVar.getTypeParameters().size()), z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence z(t50.f it) {
        kotlin.jvm.internal.s.i(it, "it");
        return v50.j0.c(it);
    }

    public final String q(g40.g<?> function) throws IOException {
        kotlin.jvm.internal.s.i(function, "function");
        StringBuilder sb2 = new StringBuilder();
        t3 t3Var = f41364a;
        t3Var.g(sb2, function);
        sb2.append("fun ");
        t3Var.k(sb2, function);
        t3Var.i(sb2, function.getName());
        kotlin.collections.g0.z0(h40.a.c(function), sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : ", ", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : "(", (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? ")" : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : o3.f41310a);
        sb2.append(": ");
        sb2.append(t3Var.y(function.getReturnType()));
        return sb2.toString();
    }

    public final String t(g40.g<?> lambda) throws IOException {
        kotlin.jvm.internal.s.i(lambda, "lambda");
        StringBuilder sb2 = new StringBuilder();
        g40.k kVarB = h40.a.b(lambda);
        if (kVarB != null) {
            sb2.append(f41364a.y(kVarB.getType()));
            sb2.append(".");
        }
        kotlin.collections.g0.z0(h40.a.c(lambda), sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : ", ", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : "(", (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? ")" : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : p3.f41326a);
        sb2.append(" -> ");
        sb2.append(f41364a.y(lambda.getReturnType()));
        return sb2.toString();
    }

    public final String v(g40.k parameter) {
        kotlin.jvm.internal.s.i(parameter, "parameter");
        StringBuilder sb2 = new StringBuilder();
        int i11 = a.f41365a[parameter.getKind().ordinal()];
        if (i11 == 1) {
            sb2.append("instance parameter");
        } else if (i11 == 2) {
            sb2.append("context parameter " + parameter.getName());
        } else if (i11 == 3) {
            sb2.append("extension receiver parameter");
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            sb2.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
        }
        sb2.append(" of ");
        sb2.append(f41364a.m(((e2) parameter).m()));
        return sb2.toString();
    }

    public final String w(g40.l<?> property) throws IOException {
        kotlin.jvm.internal.s.i(property, "property");
        StringBuilder sb2 = new StringBuilder();
        t3 t3Var = f41364a;
        t3Var.g(sb2, property);
        sb2.append(property instanceof g40.h ? "var " : "val ");
        t3Var.k(sb2, property);
        t3Var.i(sb2, property.getName());
        sb2.append(": ");
        sb2.append(t3Var.y(property.getReturnType()));
        return sb2.toString();
    }

    public final String y(g40.p type) throws IOException {
        kotlin.jvm.internal.s.i(type, "type");
        j40.a aVar = (j40.a) type;
        j40.a aVarK = aVar.k();
        j40.a aVarM = aVar.m();
        if (aVarK != null && aVarM != null) {
            return n(y(aVarK), y(aVarM));
        }
        StringBuilder sb2 = new StringBuilder();
        g40.p pVarA = aVar.a();
        if (pVarA != null) {
            sb2.append(pVarA);
            sb2.append(" /* = ");
        }
        g40.e eVarD = type.d();
        if (eVarD instanceof g40.q) {
            f41364a.i(sb2, ((g40.q) eVarD).getName());
            if (type.e()) {
                sb2.append("?");
            } else if (((j40.a) type).f()) {
                sb2.append(" & Any");
            }
        } else if (eVarD instanceof g40.d) {
            t3 t3Var = f41364a;
            g40.d<?> dVar = (g40.d) eVarD;
            t50.d dVarL = t3Var.l((j40.a) type, dVar);
            if (dVarL == null) {
                dVarL = new t50.d(i40.b.a(dVar));
            }
            if (!m40.i.r(dVarL) || type.c().contains(g40.r.INSTANCE.c())) {
                t3Var.x(sb2, dVar, dVarL, type.c(), type.e());
            } else {
                t3Var.s(sb2, type);
            }
        } else if (eVarD instanceof y2) {
            kotlin.collections.g0.z0(((y2) eVarD).getFqName().e(), sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : ".", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? null : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : q3.f41346a);
            f41364a.A(sb2, type.c(), type.e());
        } else {
            sb2.append("???");
        }
        if (((j40.a) type).a() != null) {
            sb2.append(" */");
        }
        return sb2.toString();
    }
}
