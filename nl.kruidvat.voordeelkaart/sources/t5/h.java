package t5;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import com.adyen.threeds2.R;
import f70.p0;
import java.util.function.Consumer;
import kotlin.C2375b0;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.o;
import l6.r;
import t5.b;
import u5.b0;
import v4.w3;
import z30.l;

/* JADX INFO: compiled from: ScrollCapture.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R+\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lt5/h;", "Lt5/b$a;", "<init>", "()V", "Landroid/view/View;", "view", "Lu5/b0;", "semanticsOwner", "Lp30/h;", "coroutineContext", "Ljava/util/function/Consumer;", "Landroid/view/ScrollCaptureTarget;", "targets", "Ll30/j0;", "d", "(Landroid/view/View;Lu5/b0;Lp30/h;Ljava/util/function/Consumer;)V", "a", "b", "", "<set-?>", "Lz3/i2;", "c", "()Z", "e", "(Z)V", "scrollCaptureInProgress", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 scrollCaptureInProgress = C3886n5.e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: compiled from: ScrollCapture.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.a implements l<ScrollCaptureCandidate, j0> {
        a(Object obj) {
            super(1, obj, b4.c.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        public final void a(ScrollCaptureCandidate scrollCaptureCandidate) {
            ((b4.c) this.f45098a).b(scrollCaptureCandidate);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ScrollCaptureCandidate scrollCaptureCandidate) {
            a(scrollCaptureCandidate);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ScrollCapture.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt5/i;", "it", "", "a", "(Lt5/i;)Ljava/lang/Comparable;"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements l<ScrollCaptureCandidate, Comparable<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f71074b = new b();

        b() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(ScrollCaptureCandidate scrollCaptureCandidate) {
            return Integer.valueOf(scrollCaptureCandidate.getDepth());
        }
    }

    /* JADX INFO: compiled from: ScrollCapture.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt5/i;", "it", "", "a", "(Lt5/i;)Ljava/lang/Comparable;"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements l<ScrollCaptureCandidate, Comparable<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f71075b = new c();

        c() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(ScrollCaptureCandidate scrollCaptureCandidate) {
            return Integer.valueOf(scrollCaptureCandidate.getViewportBoundsInWindow().f());
        }
    }

    private final void e(boolean z11) {
        this.scrollCaptureInProgress.setValue(Boolean.valueOf(z11));
    }

    @Override // t5.b.a
    public void a() {
        e(true);
    }

    @Override // t5.b.a
    public void b() {
        e(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c() {
        return ((Boolean) this.scrollCaptureInProgress.getValue()).booleanValue();
    }

    public final void d(View view, b0 semanticsOwner, p30.h coroutineContext, Consumer<ScrollCaptureTarget> targets) {
        b4.c cVar = new b4.c(new ScrollCaptureCandidate[16], 0);
        j.e(semanticsOwner.d(), 0, new a(cVar), 2, null);
        cVar.z(o30.a.c(b.f71074b, c.f71075b));
        ScrollCaptureCandidate scrollCaptureCandidate = (ScrollCaptureCandidate) (cVar.getSize() != 0 ? cVar.content[cVar.getSize() - 1] : null);
        if (scrollCaptureCandidate == null) {
            return;
        }
        t5.b bVar = new t5.b(scrollCaptureCandidate.getNode(), scrollCaptureCandidate.getViewportBoundsInWindow(), p0.a(coroutineContext), this, view);
        u4.g gVarB = C2375b0.b(scrollCaptureCandidate.getCoordinates());
        long jK = scrollCaptureCandidate.getViewportBoundsInWindow().k();
        ScrollCaptureTarget scrollCaptureTargetA = g.a(view, w3.a(r.b(gVarB)), new Point(o.i(jK), o.j(jK)), bVar);
        scrollCaptureTargetA.setScrollBounds(w3.a(scrollCaptureCandidate.getViewportBoundsInWindow()));
        targets.accept(scrollCaptureTargetA);
    }
}
