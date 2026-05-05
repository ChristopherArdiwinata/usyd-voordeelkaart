package j1;

import androidx.view.AbstractC1396f0;
import androidx.view.i0;
import androidx.view.l0;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: LiveDataUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lj1/p;", "I", "O", "Landroidx/lifecycle/i0;", "initialValue", "Lp0/a;", "mapFunction", "<init>", "(Ljava/lang/Object;Lp0/a;)V", "Landroidx/lifecycle/f0;", "liveDataSource", "Ll30/j0;", "t", "(Landroidx/lifecycle/f0;)V", "e", "()Ljava/lang/Object;", "m", "Ljava/lang/Object;", "n", "Lp0/a;", "o", "Landroidx/lifecycle/f0;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class p<I, O> extends i0<O> {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final O initialValue;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final p0.a<I, O> mapFunction;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private AbstractC1396f0<I> liveDataSource;

    public p(O o11, p0.a<I, O> mapFunction) {
        kotlin.jvm.internal.s.i(mapFunction, "mapFunction");
        this.initialValue = o11;
        this.mapFunction = mapFunction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(final p pVar, AbstractC1396f0 abstractC1396f0) {
        final z30.l lVar = new z30.l() { // from class: j1.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.v(this.f40932a, obj);
            }
        };
        super.o(abstractC1396f0, new l0() { // from class: j1.o
            @Override // androidx.view.l0
            public final void a(Object obj) {
                p.w(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(p pVar, Object obj) {
        pVar.n(pVar.mapFunction.apply(obj));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(z30.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    @Override // androidx.view.AbstractC1396f0
    public O e() {
        AbstractC1396f0<I> abstractC1396f0 = this.liveDataSource;
        return abstractC1396f0 == null ? this.initialValue : this.mapFunction.apply(abstractC1396f0.e());
    }

    public final void t(final AbstractC1396f0<I> liveDataSource) {
        kotlin.jvm.internal.s.i(liveDataSource, "liveDataSource");
        AbstractC1396f0<I> abstractC1396f0 = this.liveDataSource;
        if (abstractC1396f0 != null) {
            kotlin.jvm.internal.s.f(abstractC1396f0);
            super.p(abstractC1396f0);
        }
        this.liveDataSource = liveDataSource;
        v.e(new Runnable() { // from class: j1.m
            @Override // java.lang.Runnable
            public final void run() {
                p.u(this.f40930a, liveDataSource);
            }
        });
    }
}
