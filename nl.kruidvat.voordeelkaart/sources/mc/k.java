package mc;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.adyen.threeds2.R;
import f70.n;
import f70.p;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.u;
import mc.a;

/* JADX INFO: compiled from: ViewSizeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ)\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, d2 = {"Lmc/k;", "Landroid/view/View;", "T", "Lmc/i;", "Lmc/g;", "a", "()Lmc/g;", "Lmc/a;", "c", "()Lmc/a;", "b", "", "paramSize", "viewSize", "paddingSize", "m", "(III)Lmc/a;", "Landroid/view/ViewTreeObserver;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "victim", "Ll30/j0;", "p", "(Landroid/view/ViewTreeObserver;Landroid/view/ViewTreeObserver$OnPreDrawListener;)V", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getView", "()Landroid/view/View;", "view", "", "q", "()Z", "subtractPadding", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface k<T extends View> extends i {

    /* JADX INFO: compiled from: ViewSizeResolver.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<Throwable, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k<T> f49709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver f49710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f49711c;

        a(k<T> kVar, ViewTreeObserver viewTreeObserver, b bVar) {
            this.f49709a = kVar;
            this.f49710b = viewTreeObserver;
            this.f49711c = bVar;
        }

        public final void a(Throwable th2) {
            this.f49709a.p(this.f49710b, this.f49711c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ViewSizeResolver.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"mc/k$b", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "a", "Z", "isResumed", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isResumed;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k<T> f49713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver f49714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n<Size> f49715d;

        /* JADX WARN: Multi-variable type inference failed */
        b(k<T> kVar, ViewTreeObserver viewTreeObserver, n<? super Size> nVar) {
            this.f49713b = kVar;
            this.f49714c = viewTreeObserver;
            this.f49715d = nVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            Size sizeA = this.f49713b.a();
            if (sizeA != null) {
                this.f49713b.p(this.f49714c, this);
                if (!this.isResumed) {
                    this.isResumed = true;
                    this.f49715d.resumeWith(u.b(sizeA));
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    default Size a() {
        mc.a aVarB;
        mc.a aVarC = c();
        if (aVarC == null || (aVarB = b()) == null) {
            return null;
        }
        return new Size(aVarC, aVarB);
    }

    private default mc.a b() {
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        return m(layoutParams != null ? layoutParams.height : -1, getView().getHeight(), q() ? getView().getPaddingTop() + getView().getPaddingBottom() : 0);
    }

    private default mc.a c() {
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        return m(layoutParams != null ? layoutParams.width : -1, getView().getWidth(), q() ? getView().getPaddingLeft() + getView().getPaddingRight() : 0);
    }

    private default mc.a m(int paramSize, int viewSize, int paddingSize) {
        if (paramSize == -2) {
            return a.b.f49698a;
        }
        int i11 = paramSize - paddingSize;
        if (i11 > 0) {
            return a.C0743a.a(mc.b.a(i11));
        }
        int i12 = viewSize - paddingSize;
        if (i12 > 0) {
            return a.C0743a.a(mc.b.a(i12));
        }
        return null;
    }

    static /* synthetic */ <T extends View> Object n(k<T> kVar, Continuation<? super Size> continuation) {
        Size sizeA = kVar.a();
        if (sizeA != null) {
            return sizeA;
        }
        p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        ViewTreeObserver viewTreeObserver = kVar.getView().getViewTreeObserver();
        b bVar = new b(kVar, viewTreeObserver, pVar);
        viewTreeObserver.addOnPreDrawListener(bVar);
        pVar.v(new a(kVar, viewTreeObserver, bVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    default void p(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    @Override // mc.i
    default Object g(Continuation<? super Size> continuation) {
        return n(this, continuation);
    }

    T getView();

    default boolean q() {
        return true;
    }
}
