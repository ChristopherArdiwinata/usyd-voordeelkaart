package a5;

import com.adyen.threeds2.R;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import v4.s1;

/* JADX INFO: compiled from: VectorPainter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R+\u0010-\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00101R(\u00108\u001a\u0004\u0018\u00010\u000f2\b\u00103\u001a\u0004\u0018\u00010\u000f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010;\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00138@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b9\u0010\u0018\"\u0004\b:\u0010\u001aR$\u0010A\u001a\u00020<2\u0006\u00103\u001a\u00020<8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0018¨\u0006C"}, d2 = {"La5/q;", "Lz4/c;", "La5/c;", "root", "<init>", "(La5/c;)V", "Lx4/f;", "Ll30/j0;", "m", "(Lx4/f;)V", "", "alpha", "", "a", "(F)Z", "Lv4/s1;", "colorFilter", "b", "(Lv4/s1;)Z", "Lu4/k;", "<set-?>", "h", "Lz3/i2;", "q", "()J", "v", "(J)V", "size", "i", "o", "()Z", "r", "(Z)V", "autoMirror", "La5/m;", "j", "La5/m;", "getVector$ui", "()La5/m;", "vector", "k", "p", "()Ll30/j0;", "s", "(Ll30/j0;)V", "drawInvalidation", "l", "F", "currentAlpha", "Lv4/s1;", "currentColorFilter", "value", "getIntrinsicColorFilter$ui", "()Lv4/s1;", "t", "(Lv4/s1;)V", "intrinsicColorFilter", "getViewportSize-NH-jbRc$ui", "w", "viewportSize", "", "getName$ui", "()Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "name", "intrinsicSize", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q extends z4.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f832n = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 size;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 autoMirror;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final m vector;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 drawInvalidation;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float currentAlpha;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private s1 currentColorFilter;

    /* JADX INFO: compiled from: VectorPainter.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.a<j0> {
        a() {
            super(0);
        }

        public final void a() {
            q.this.s(j0.f45804a);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final j0 p() {
        this.drawInvalidation.getValue();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(j0 j0Var) {
        this.drawInvalidation.setValue(j0Var);
    }

    @Override // z4.c
    protected boolean a(float alpha) {
        this.currentAlpha = alpha;
        return true;
    }

    @Override // z4.c
    protected boolean b(s1 colorFilter) {
        this.currentColorFilter = colorFilter;
        return true;
    }

    @Override // z4.c
    /* JADX INFO: renamed from: k */
    public long getIntrinsicSize() {
        return q();
    }

    @Override // z4.c
    protected void m(x4.f fVar) {
        m mVar = this.vector;
        s1 s1VarK = this.currentColorFilter;
        if (s1VarK == null) {
            s1VarK = mVar.k();
        }
        if (o() && fVar.getLayoutDirection() == l6.u.Rtl) {
            long jC2 = fVar.c2();
            x4.d drawContext = fVar.getDrawContext();
            long jA = drawContext.a();
            drawContext.e().q();
            try {
                drawContext.getTransform().g(-1.0f, 1.0f, jC2);
                mVar.i(fVar, this.currentAlpha, s1VarK);
            } finally {
                drawContext.e().n();
                drawContext.g(jA);
            }
        } else {
            mVar.i(fVar, this.currentAlpha, s1VarK);
        }
        p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o() {
        return ((Boolean) this.autoMirror.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long q() {
        return ((u4.k) this.size.getValue()).getPackedValue();
    }

    public final void r(boolean z11) {
        this.autoMirror.setValue(Boolean.valueOf(z11));
    }

    public final void t(s1 s1Var) {
        this.vector.n(s1Var);
    }

    public final void u(String str) {
        this.vector.p(str);
    }

    public final void v(long j11) {
        this.size.setValue(u4.k.c(j11));
    }

    public final void w(long j11) {
        this.vector.q(j11);
    }

    public q(c cVar) {
        this.size = C3886n5.e(u4.k.c(u4.k.INSTANCE.b()), null, 2, null);
        this.autoMirror = C3886n5.e(Boolean.FALSE, null, 2, null);
        m mVar = new m(cVar);
        mVar.o(new a());
        this.vector = mVar;
        this.drawInvalidation = C3837g5.i(j0.f45804a, C3837g5.k());
        this.currentAlpha = 1.0f;
    }

    public /* synthetic */ q(c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new c() : cVar);
    }
}
