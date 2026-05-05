package h4;

import com.adyen.threeds2.R;
import f2.g1;
import f2.h1;
import f2.i1;
import f2.t0;
import f2.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.C3843h4;
import kotlin.C3898p3;
import kotlin.C3921s5;
import kotlin.InterfaceC3829f4;
import kotlin.InterfaceC3836g4;
import kotlin.InterfaceC3880n;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: RememberEventDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0013\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u0003J\u0015\u0010(\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001d¢\u0006\u0004\b(\u0010\u001fJ\u001b\u0010+\u001a\u00020\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050)¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010)¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0007¢\u0006\u0004\b/\u0010\u0003J\r\u00100\u001a\u00020\u0007¢\u0006\u0004\b0\u0010\u0003R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00103R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u0005058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00106R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00103R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00103R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00190\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00103R\u001e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00106R$\u0010?\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020=\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010>R$\u0010B\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010AR\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010C¨\u0006E"}, d2 = {"Lh4/t;", "Lz3/f4;", "<init>", "()V", "Lb4/c;", "Lz3/h4;", "list", "Ll30/j0;", "l", "(Lb4/c;)V", "", "instance", "s", "(Ljava/lang/Object;)V", "", "Lz3/g4;", "abandoning", "Ln4/h;", "traceContext", "r", "(Ljava/util/Set;Ln4/h;)V", "i", "e", "(Lz3/h4;)V", "c", "Lkotlin/Function0;", "effect", "b", "(Lz30/a;)V", "Lz3/n;", "a", "(Lz3/n;)V", "g", "Lz3/p3;", "scope", "d", "(Lz3/p3;)V", "f", "h", "m", "k", "Lf2/h1;", "ignoreSet", "q", "(Lf2/h1;)V", "o", "()Lf2/h1;", "n", "j", "Ljava/util/Set;", "Ln4/h;", "Lb4/c;", "remembering", "Lf2/u0;", "Lf2/u0;", "rememberSet", "currentRememberingList", "leaving", "sideEffects", "releasing", "Lf2/t0;", "Lh4/p;", "Lf2/t0;", "pausedPlaceholders", "Lz3/s5;", "Ljava/util/ArrayList;", "nestedRemembersLists", "Lf2/h1;", "ignoreLeavingSet", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t implements InterfaceC3829f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Set<InterfaceC3836g4> abandoning;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private n4.h traceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b4.c<C3843h4> remembering;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private u0<C3843h4> rememberSet;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b4.c<C3843h4> currentRememberingList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b4.c<Object> leaving;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b4.c<z30.a<j0>> sideEffects;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private u0<InterfaceC3880n> releasing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private t0<C3898p3, p> pausedPlaceholders;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private ArrayList<b4.c<C3843h4>> nestedRemembersLists;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private h1<C3843h4> ignoreLeavingSet;

    public t() {
        b4.c<C3843h4> cVar = new b4.c<>(new C3843h4[16], 0);
        this.remembering = cVar;
        this.rememberSet = i1.b();
        this.currentRememberingList = cVar;
        this.leaving = new b4.c<>(new Object[16], 0);
        this.sideEffects = new b4.c<>(new z30.a[16], 0);
    }

    private final void l(b4.c<C3843h4> list) {
        Set<InterfaceC3836g4> set = this.abandoning;
        if (set == null) {
            return;
        }
        C3843h4[] c3843h4Arr = list.content;
        int size = list.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            C3843h4 c3843h4 = c3843h4Arr[i11];
            InterfaceC3836g4 wrapped = c3843h4.getWrapped();
            set.remove(wrapped);
            try {
                wrapped.c();
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                n4.h hVar = this.traceContext;
                if (hVar != null) {
                    hVar.a(th2, c3843h4);
                }
                throw th2;
            }
        }
    }

    private static final boolean p(C3843h4 c3843h4, b4.c<C3843h4> cVar) {
        C3843h4[] c3843h4Arr = cVar.content;
        int size = cVar.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC3836g4 wrapped = c3843h4Arr[i11].getWrapped();
            if (wrapped instanceof p) {
                b4.c<C3843h4> cVarA = ((p) wrapped).a();
                if (cVarA.p(c3843h4) || p(c3843h4, cVarA)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void s(Object instance) {
        this.leaving.b(instance);
    }

    @Override // kotlin.InterfaceC3829f4
    public void a(InterfaceC3880n instance) {
        s(instance);
    }

    @Override // kotlin.InterfaceC3829f4
    public void b(z30.a<j0> effect) {
        this.sideEffects.b(effect);
    }

    @Override // kotlin.InterfaceC3829f4
    public void c(C3843h4 instance) {
        if (!this.rememberSet.a(instance)) {
            h1<C3843h4> h1Var = this.ignoreLeavingSet;
            if (h1Var == null || !h1Var.a(instance)) {
                s(instance);
                return;
            }
            return;
        }
        this.rememberSet.y(instance);
        if (!this.currentRememberingList.p(instance) && !this.remembering.p(instance)) {
            p(instance, this.remembering);
        }
        Set<InterfaceC3836g4> set = this.abandoning;
        if (set == null) {
            return;
        }
        set.add(instance.getWrapped());
    }

    @Override // kotlin.InterfaceC3829f4
    public void d(C3898p3 scope) {
        Set<InterfaceC3836g4> set = this.abandoning;
        if (set == null) {
            return;
        }
        p pVar = new p(set);
        t0<C3898p3, p> t0VarC = this.pausedPlaceholders;
        if (t0VarC == null) {
            t0VarC = g1.c();
            this.pausedPlaceholders = t0VarC;
        }
        t0VarC.x(scope, pVar);
        this.currentRememberingList.b(new C3843h4(pVar, -1));
    }

    @Override // kotlin.InterfaceC3829f4
    public void e(C3843h4 instance) {
        this.currentRememberingList.b(instance);
        this.rememberSet.h(instance);
    }

    @Override // kotlin.InterfaceC3829f4
    public void f(C3898p3 scope) {
        t0<C3898p3, p> t0Var = this.pausedPlaceholders;
        p pVarE = t0Var != null ? t0Var.e(scope) : null;
        if (pVarE != null) {
            ArrayList<b4.c<C3843h4>> arrayListC = this.nestedRemembersLists;
            if (arrayListC == null) {
                arrayListC = C3921s5.c(null, 1, null);
                this.nestedRemembersLists = arrayListC;
            }
            C3921s5.j(arrayListC, this.currentRememberingList);
            this.currentRememberingList = pVarE.a();
        }
    }

    @Override // kotlin.InterfaceC3829f4
    public void g(InterfaceC3880n instance) {
        u0<InterfaceC3880n> u0VarB = this.releasing;
        if (u0VarB == null) {
            u0VarB = i1.b();
            this.releasing = u0VarB;
        }
        u0VarB.x(instance);
        s(instance);
    }

    @Override // kotlin.InterfaceC3829f4
    public void h(C3898p3 scope) {
        b4.c<C3843h4> cVar;
        t0<C3898p3, p> t0Var = this.pausedPlaceholders;
        if (t0Var == null || t0Var.e(scope) == null) {
            return;
        }
        ArrayList<b4.c<C3843h4>> arrayList = this.nestedRemembersLists;
        if (arrayList != null && (cVar = (b4.c) C3921s5.i(arrayList)) != null) {
            this.currentRememberingList = cVar;
        }
        t0Var.u(scope);
    }

    public final void i() {
        this.abandoning = null;
        this.traceContext = null;
        this.remembering.h();
        this.rememberSet.m();
        this.currentRememberingList = this.remembering;
        this.leaving.h();
        this.sideEffects.h();
        this.releasing = null;
        this.pausedPlaceholders = null;
        this.nestedRemembersLists = null;
    }

    public final void j() {
        Set<InterfaceC3836g4> set = this.abandoning;
        if (set == null || set.isEmpty()) {
            return;
        }
        Object objA = a0.f34257a.a("Compose:abandons");
        try {
            Iterator<InterfaceC3836g4> it = set.iterator();
            while (it.hasNext()) {
                InterfaceC3836g4 next = it.next();
                it.remove();
                next.d();
            }
            j0 j0Var = j0.f45804a;
            a0.f34257a.b(objA);
        } catch (Throwable th2) {
            a0.f34257a.b(objA);
            throw th2;
        }
    }

    public final void k(InterfaceC3880n instance) {
        if (this.leaving.p(instance)) {
            instance.g();
        }
    }

    public final void m() {
        Set<InterfaceC3836g4> set = this.abandoning;
        if (set == null) {
            return;
        }
        this.ignoreLeavingSet = null;
        if (this.leaving.getSize() != 0) {
            Object objA = a0.f34257a.a("Compose:onForgotten");
            try {
                u0<InterfaceC3880n> u0Var = this.releasing;
                int size = this.leaving.getSize();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = this.leaving.content[size];
                    try {
                        if (obj instanceof C3843h4) {
                            InterfaceC3836g4 wrapped = ((C3843h4) obj).getWrapped();
                            set.remove(wrapped);
                            wrapped.h();
                        }
                        if (obj instanceof InterfaceC3880n) {
                            if (u0Var == null || !u0Var.a((InterfaceC3880n) obj)) {
                                ((InterfaceC3880n) obj).g();
                            } else {
                                ((InterfaceC3880n) obj).a();
                            }
                        }
                        j0 j0Var = j0.f45804a;
                    } catch (Throwable th2) {
                        n4.h hVar = this.traceContext;
                        if (hVar != null) {
                            hVar.a(th2, obj);
                        }
                        throw th2;
                    }
                }
                j0 j0Var2 = j0.f45804a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (this.remembering.getSize() != 0) {
            a0 a0Var = a0.f34257a;
            Object objA2 = a0Var.a("Compose:onRemembered");
            try {
                l(this.remembering);
                j0 j0Var3 = j0.f45804a;
                a0Var.b(objA2);
            } finally {
                a0.f34257a.b(objA2);
            }
        }
    }

    public final void n() {
        if (this.sideEffects.getSize() != 0) {
            Object objA = a0.f34257a.a("Compose:sideeffects");
            try {
                b4.c<z30.a<j0>> cVar = this.sideEffects;
                z30.a<j0>[] aVarArr = cVar.content;
                int size = cVar.getSize();
                for (int i11 = 0; i11 < size; i11++) {
                    aVarArr[i11].invoke();
                }
                this.sideEffects.h();
                j0 j0Var = j0.f45804a;
                a0.f34257a.b(objA);
            } catch (Throwable th2) {
                a0.f34257a.b(objA);
                throw th2;
            }
        }
    }

    public final h1<C3843h4> o() {
        if (!this.rememberSet.e()) {
            return null;
        }
        u0<C3843h4> u0Var = this.rememberSet;
        this.rememberSet = i1.b();
        this.remembering.h();
        return u0Var;
    }

    public final void q(h1<C3843h4> ignoreSet) {
        this.ignoreLeavingSet = ignoreSet;
    }

    public final void r(Set<InterfaceC3836g4> abandoning, n4.h traceContext) {
        i();
        this.abandoning = abandoning;
        this.traceContext = traceContext;
    }
}
