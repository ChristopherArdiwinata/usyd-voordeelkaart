package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import k5.a;
import kotlin.Metadata;
import l6.o;
import l6.p;
import l6.s;
import n5.f1;
import n5.t0;
import u4.e;
import u4.g;

/* JADX INFO: renamed from: l5.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LookaheadLayoutCoordinates.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010,\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b#\u0010+R\u0014\u0010/\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010(R\u0016\u00102\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u00104\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00101R\u0014\u00107\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Ll5/p0;", "Ll5/a0;", "Ln5/t0;", "lookaheadDelegate", "<init>", "(Ln5/t0;)V", "Lu4/e;", "relativeToScreen", "h", "(J)J", "relativeToLocal", "o", "relativeToWindow", "G", "Y", "u0", "sourceCoordinates", "relativeToSource", "Z", "(Ll5/a0;J)J", "", "includeMotionFrameOfReference", "v", "(Ll5/a0;JZ)J", "clipBounds", "Lu4/g;", "T", "(Ll5/a0;Z)Lu4/g;", "Lv4/k3;", "matrix", "Ll30/j0;", i.f21753n, "(Ll5/a0;[F)V", "h0", "([F)V", "a", "Ln5/t0;", "getLookaheadDelegate", "()Ln5/t0;", "c", "()J", "lookaheadOffset", "Ln5/f1;", "()Ln5/f1;", "coordinator", "Ll6/s;", "b", "size", "s0", "()Ll5/a0;", "parentLayoutCoordinates", "C", "parentCoordinates", "d", "()Z", "isAttached", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2431p0 implements InterfaceC2371a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t0 lookaheadDelegate;

    public C2431p0(t0 t0Var) {
        this.lookaheadDelegate = t0Var;
    }

    private final long c() {
        t0 t0VarA = C2435q0.a(this.lookaheadDelegate);
        InterfaceC2371a0 interfaceC2371a0D = t0VarA.D();
        e.Companion companion = e.INSTANCE;
        return e.p(Z(interfaceC2371a0D, companion.c()), a().Z(t0VarA.getCoordinator(), companion.c()));
    }

    @Override // kotlin.InterfaceC2371a0
    public InterfaceC2371a0 C() {
        t0 t0VarT2;
        if (!d()) {
            a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        f1 wrappedBy = a().getWrappedBy();
        if (wrappedBy == null || (t0VarT2 = wrappedBy.getLookaheadDelegate()) == null) {
            return null;
        }
        return t0VarT2.D();
    }

    @Override // kotlin.InterfaceC2371a0
    public long G(long relativeToWindow) {
        return e.q(a().G(relativeToWindow), c());
    }

    @Override // kotlin.InterfaceC2371a0
    public void H(InterfaceC2371a0 sourceCoordinates, float[] matrix) {
        a().H(sourceCoordinates, matrix);
    }

    @Override // kotlin.InterfaceC2371a0
    public g T(InterfaceC2371a0 sourceCoordinates, boolean clipBounds) {
        return a().T(sourceCoordinates, clipBounds);
    }

    @Override // kotlin.InterfaceC2371a0
    public long Y(long relativeToLocal) {
        return a().Y(e.q(relativeToLocal, c()));
    }

    @Override // kotlin.InterfaceC2371a0
    public long Z(InterfaceC2371a0 sourceCoordinates, long relativeToSource) {
        return v(sourceCoordinates, relativeToSource, true);
    }

    public final f1 a() {
        return this.lookaheadDelegate.getCoordinator();
    }

    @Override // kotlin.InterfaceC2371a0
    public long b() {
        t0 t0Var = this.lookaheadDelegate;
        return s.c((((long) t0Var.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) t0Var.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
    }

    @Override // kotlin.InterfaceC2371a0
    public boolean d() {
        return a().d();
    }

    @Override // kotlin.InterfaceC2371a0
    public long h(long relativeToScreen) {
        return e.q(a().h(relativeToScreen), c());
    }

    @Override // kotlin.InterfaceC2371a0
    public void h0(float[] matrix) {
        a().h0(matrix);
    }

    @Override // kotlin.InterfaceC2371a0
    public long o(long relativeToLocal) {
        return a().o(e.q(relativeToLocal, c()));
    }

    @Override // kotlin.InterfaceC2371a0
    public InterfaceC2371a0 s0() {
        t0 t0VarT2;
        if (!d()) {
            a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        f1 wrappedBy = a().getLayoutNode().y0().getWrappedBy();
        if (wrappedBy == null || (t0VarT2 = wrappedBy.getLookaheadDelegate()) == null) {
            return null;
        }
        return t0VarT2.D();
    }

    @Override // kotlin.InterfaceC2371a0
    public long u0(long relativeToLocal) {
        return a().u0(e.q(relativeToLocal, c()));
    }

    @Override // kotlin.InterfaceC2371a0
    public long v(InterfaceC2371a0 sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        if (!(sourceCoordinates instanceof C2431p0)) {
            t0 t0VarA = C2435q0.a(this.lookaheadDelegate);
            long jV = v(t0VarA.getLookaheadLayoutCoordinates(), relativeToSource, includeMotionFrameOfReference);
            long position = t0VarA.getPosition();
            float fI = o.i(position);
            long jP = e.p(jV, e.e((4294967295L & ((long) Float.floatToRawIntBits(o.j(position)))) | (Float.floatToRawIntBits(fI) << 32)));
            InterfaceC2371a0 interfaceC2371a0C = t0VarA.getCoordinator().C();
            if (interfaceC2371a0C == null) {
                interfaceC2371a0C = t0VarA.getCoordinator().D();
            }
            return e.q(jP, interfaceC2371a0C.v(sourceCoordinates, e.INSTANCE.c(), includeMotionFrameOfReference));
        }
        t0 t0Var = ((C2431p0) sourceCoordinates).lookaheadDelegate;
        t0Var.getCoordinator().o3();
        t0 t0VarT2 = a().H2(t0Var.getCoordinator()).getLookaheadDelegate();
        if (t0VarT2 != null) {
            long jL = o.l(o.m(t0Var.x2(t0VarT2, !includeMotionFrameOfReference), p.d(relativeToSource)), this.lookaheadDelegate.x2(t0VarT2, !includeMotionFrameOfReference));
            return e.e((((long) Float.floatToRawIntBits(o.i(jL))) << 32) | (((long) Float.floatToRawIntBits(o.j(jL))) & 4294967295L));
        }
        t0 t0VarA2 = C2435q0.a(t0Var);
        long jM = o.m(o.m(t0Var.x2(t0VarA2, !includeMotionFrameOfReference), t0VarA2.getPosition()), p.d(relativeToSource));
        t0 t0VarA3 = C2435q0.a(this.lookaheadDelegate);
        long jL2 = o.l(jM, o.m(this.lookaheadDelegate.x2(t0VarA3, !includeMotionFrameOfReference), t0VarA3.getPosition()));
        float fI2 = o.i(jL2);
        long jE = e.e((((long) Float.floatToRawIntBits(o.j(jL2))) & 4294967295L) | (Float.floatToRawIntBits(fI2) << 32));
        f1 wrappedBy = t0VarA3.getCoordinator().getWrappedBy();
        kotlin.jvm.internal.s.f(wrappedBy);
        f1 wrappedBy2 = t0VarA2.getCoordinator().getWrappedBy();
        kotlin.jvm.internal.s.f(wrappedBy2);
        return wrappedBy.v(wrappedBy2, jE, includeMotionFrameOfReference);
    }
}
