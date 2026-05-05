package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import n5.e0;
import n5.k1;
import n5.l1;
import n5.t;
import o4.m;
import x4.c;
import z30.l;

/* JADX INFO: renamed from: h2.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u0013\u0010\u0017\u001a\u00020\t*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\b¨\u0006\u001f"}, d2 = {"Lh2/d1;", "Lo4/m$c;", "Ln5/e0;", "Ln5/k1;", "Ln5/t;", "Lh2/a1;", "sharedScope", "<init>", "(Lh2/a1;)V", "Ll30/j0;", "I2", "()V", "J2", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "M0", "Lx4/c;", "l", "(Lx4/c;)V", "newScope", "p", "Lh2/a1;", "Z2", "()Lh2/a1;", "a3", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2198d1 extends m.c implements e0, k1, t {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private C2189a1 sharedScope;

    /* JADX INFO: renamed from: h2.d1$a */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC2461x0 f33715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2198d1 f33716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f33717d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2461x0 interfaceC2461x0, C2198d1 c2198d1, AbstractC2444s1 abstractC2444s1) {
            super(1);
            this.f33715b = interfaceC2461x0;
            this.f33716c = c2198d1;
            this.f33717d = abstractC2444s1;
        }

        public final void a(AbstractC2444s1.a aVar) {
            InterfaceC2371a0 interfaceC2371a0D = aVar.D();
            if (interfaceC2371a0D != null) {
                if (this.f33715b.C0()) {
                    this.f33716c.getSharedScope().w(interfaceC2371a0D);
                } else {
                    this.f33716c.getSharedScope().x(interfaceC2371a0D);
                }
            }
            AbstractC2444s1.a.C(aVar, this.f33717d, 0, 0, 0.0f, 4, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.d1$b */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements z30.a<j0> {
        b() {
            super(0);
        }

        public final void a() {
            n5.u.a(C2198d1.this);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    public C2198d1(C2189a1 c2189a1) {
        this.sharedScope = c2189a1;
    }

    @Override // o4.m.c
    public void I2() {
        super.I2();
        l1.a(this, this.sharedScope.k());
        this.sharedScope.t(new b());
    }

    @Override // o4.m.c
    public void J2() {
        this.sharedScope.t(null);
    }

    @Override // n5.k1
    public void M0() {
        this.sharedScope.B();
        l1.a(this, this.sharedScope.k());
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public final C2189a1 getSharedScope() {
        return this.sharedScope;
    }

    public final void a3(C2189a1 c2189a1) {
        if (!s.e(c2189a1, this.sharedScope)) {
            l1.a(this, c2189a1.k());
        }
        this.sharedScope = c2189a1;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(interfaceC2461x0, this, abstractC2444s1N0), 4, null);
    }

    @Override // n5.t
    public void l(c cVar) {
        cVar.q2();
        this.sharedScope.f(cVar);
    }
}
