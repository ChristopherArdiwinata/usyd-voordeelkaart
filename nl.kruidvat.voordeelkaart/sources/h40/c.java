package h40;

import com.adyen.threeds2.R;
import g40.e;
import g40.p;
import g40.r;
import g40.s;
import j40.b1;
import j40.d3;
import j40.i3;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import k60.e1;
import k60.e2;
import k60.f2;
import k60.p2;
import k60.t0;
import k60.t1;
import k60.w0;
import k60.x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import p40.h;
import p40.l1;

/* JADX INFO: compiled from: KClassifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\b*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lg40/e;", "", "Lg40/r;", "arguments", "", "nullable", "", "annotations", "Lg40/p;", "b", "(Lg40/e;Ljava/util/List;ZLjava/util/List;)Lg40/p;", "Lk60/t1;", "attributes", "Lk60/x1;", "typeConstructor", "Lk60/e1;", "a", "(Lk60/t1;Lk60/x1;Ljava/util/List;Z)Lk60/e1;", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: KClassifiers.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34325a;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34325a = iArr;
        }
    }

    private static final e1 a(t1 t1Var, x1 x1Var, List<r> list, boolean z11) {
        e2 l1Var;
        List<l1> parameters = x1Var.getParameters();
        kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(u.y(list, 10));
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            r rVar = (r) obj;
            d3 d3Var = (d3) rVar.c();
            t0 t0VarC = d3Var != null ? d3Var.getType() : null;
            s sVarD = rVar.d();
            int i13 = sVarD == null ? -1 : a.f34325a[sVarD.ordinal()];
            if (i13 == -1) {
                l1 l1Var2 = parameters.get(i11);
                kotlin.jvm.internal.s.h(l1Var2, "get(...)");
                l1Var = new k60.l1(l1Var2);
            } else if (i13 == 1) {
                p2 p2Var = p2.INVARIANT;
                kotlin.jvm.internal.s.f(t0VarC);
                l1Var = new f2(p2Var, t0VarC);
            } else if (i13 == 2) {
                p2 p2Var2 = p2.IN_VARIANCE;
                kotlin.jvm.internal.s.f(t0VarC);
                l1Var = new f2(p2Var2, t0VarC);
            } else {
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                p2 p2Var3 = p2.OUT_VARIANCE;
                kotlin.jvm.internal.s.f(t0VarC);
                l1Var = new f2(p2Var3, t0VarC);
            }
            arrayList.add(l1Var);
            i11 = i12;
        }
        return w0.k(t1Var, x1Var, arrayList, z11, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final p b(e eVar, List<r> arguments, boolean z11, List<? extends Annotation> annotations) {
        h hVarA;
        kotlin.jvm.internal.s.i(eVar, "<this>");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        z30.a aVar = null;
        Object[] objArr = 0;
        b1 b1Var = eVar instanceof b1 ? (b1) eVar : null;
        if (b1Var == null || (hVarA = b1Var.getDescriptor()) == null) {
            throw new i3("Cannot create type for an unsupported classifier: " + eVar + " (" + eVar.getClass() + ')');
        }
        x1 x1VarJ = hVarA.j();
        kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
        List<l1> parameters = x1VarJ.getParameters();
        kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
        if (parameters.size() == arguments.size()) {
            return new d3(a(annotations.isEmpty() ? t1.f43260b.k() : t1.f43260b.k(), x1VarJ, arguments, z11), aVar, 2, objArr == true ? 1 : 0);
        }
        throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
    }
}
