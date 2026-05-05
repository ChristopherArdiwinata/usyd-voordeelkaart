package b4;

import com.adyen.threeds2.R;
import f2.a1;
import f2.q0;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.u;
import z30.l;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aK\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007H\u0000¢\u0006\u0004\b\f\u0010\r\u001aE\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Lf2/a1;", "Lf2/q0;", "e", "(Lf2/a1;)Lf2/q0;", "", "K", "Lkotlin/Function1;", "selector", "d", "(Lf2/a1;Lz30/l;)Lf2/a1;", "", "a", "(Lf2/a1;Lz30/l;)Z", "Ll30/j0;", "c", "(Lf2/q0;Lz30/l;)V", "b", "(Lf2/q0;)Ljava/lang/Object;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: b4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class C0152a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f9618a;

        public C0152a(l lVar) {
            this.f9618a = lVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            l lVar = this.f9618a;
            return o30.a.e((Comparable) lVar.invoke(t11), (Comparable) lVar.invoke(t12));
        }
    }

    public static final <T, K extends Comparable<? super K>> boolean a(a1<T> a1Var, l<? super T, ? extends K> lVar) {
        if (a1Var.get_size() <= 1) {
            return true;
        }
        K kInvoke = lVar.invoke(a1Var.d(0));
        if (kInvoke == null) {
            return false;
        }
        int i11 = a1Var.get_size();
        int i12 = 1;
        while (i12 < i11) {
            K kInvoke2 = lVar.invoke(a1Var.d(i12));
            if (kInvoke2 == null || kInvoke.compareTo(kInvoke2) > 0) {
                return false;
            }
            i12++;
            kInvoke = kInvoke2;
        }
        return true;
    }

    public static final <T> T b(q0<T> q0Var) {
        if (q0Var.g()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i11 = q0Var.get_size() - 1;
        T tD = q0Var.d(i11);
        q0Var.B(i11);
        return tD;
    }

    public static final <T, K extends Comparable<? super K>> void c(q0<T> q0Var, l<? super T, ? extends K> lVar) {
        List<T> listT = q0Var.t();
        if (listT.size() > 1) {
            u.C(listT, new C0152a(lVar));
        }
    }

    public static final <T, K extends Comparable<? super K>> a1<T> d(a1<T> a1Var, l<? super T, ? extends K> lVar) {
        if (a(a1Var, lVar)) {
            return a1Var;
        }
        q0 q0VarE = e(a1Var);
        c(q0VarE, lVar);
        return q0VarE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> q0<T> e(a1<T> a1Var) {
        q0<T> q0Var = (q0<T>) new q0(a1Var.get_size());
        Object[] objArr = a1Var.content;
        int i11 = a1Var._size;
        for (int i12 = 0; i12 < i11; i12++) {
            q0Var.n(objArr[i12]);
        }
        return q0Var;
    }
}
