package kotlin;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3886n5;
import kotlin.C3941v4;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import u4.g;

/* JADX INFO: renamed from: h2.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010(\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010*R+\u00102\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R+\u0010<\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010-\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R\u0016\u0010=\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010*R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020?0>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010@R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010@R\u0011\u0010D\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b,\u0010C¨\u0006E"}, d2 = {"Lh2/e1;", "", "Lh2/u0;", "sharedElement", "<init>", "(Lh2/u0;)V", "Ll30/j0;", "l", "()V", "Lh2/p1;", "request", "c", "(Lh2/p1;)V", "k", "", "hasVisibleContent", "a", "(Z)V", "j", "q", "Lu4/g;", "p", "()Lu4/g;", "Lu4/k;", "lookaheadSize", "Lu4/e;", "topLeft", "structuralOffset", "b", "(JJJ)V", "Lh2/u0;", "getSharedElement", "()Lh2/u0;", "Lh2/e1$a;", "<set-?>", "Lz3/i2;", "h", "()Lh2/e1$a;", "n", "(Lh2/e1$a;)V", "state", "", "I", "lastHandledRequestId", "d", "Lz3/g2;", "g", "()I", "m", "(I)V", "requestId", "e", "Lh2/p1;", "requestToBeHandled", "Lh2/r;", "f", "Lh2/r;", "targetBoundsProvider", "i", "o", "targetBoundsProviderUpdateRequestId", "lastHandledTargetProviderUpdateRequestId", "", "Lh2/v0;", "()Ljava/util/List;", "allEntries", "enabledEntries", "()Z", "activeMatchDeferred", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2201e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2247u0 sharedElement;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int lastHandledRequestId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2238r targetBoundsProvider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int lastHandledTargetProviderUpdateRequestId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 state = C3886n5.e(C2227n0.f33925a, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 requestId = C3941v4.a(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private EnumC2234p1 requestToBeHandled = EnumC2234p1.NoRequest;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 targetBoundsProviderUpdateRequestId = C3941v4.a(0);

    /* JADX INFO: renamed from: h2.e1$a */
    /* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0000H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$\u0082\u0001\u0003()*¨\u0006+"}, d2 = {"Lh2/e1$a;", "", "<init>", "()V", "Lu4/g;", "bounds", "Ll30/j0;", "i", "(Lu4/g;)V", "Lh2/r;", "previousTargetBoundsProvider", "g", "(Lh2/r;)Lh2/e1$a;", "h", "()Lh2/e1$a;", "Lh2/u0;", "sharedElement", "f", "(Lh2/u0;)Lu4/g;", "targetBoundsProvider", "Lu4/k;", "lookaheadSize", "Lu4/e;", "topLeft", "structuralOffset", "a", "(Lh2/u0;Lh2/r;JJJ)Lh2/e1$a;", "Lh2/q1;", "e", "()Lh2/q1;", "targetData", "c", "()Lu4/g;", "currentBounds", "", "b", "()Z", "activeMatchFound", "d", "matchIsOrHasBeenConfigured", "Lh2/b;", "Lh2/m0;", "Lh2/n0;", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a a(C2247u0 sharedElement, InterfaceC2238r targetBoundsProvider, long lookaheadSize, long topLeft, long structuralOffset) {
            throw new IllegalStateException(("Active match can only be configured in ActiveMatchFoundConfigPending or ActiveMatchConfigured state. Current state: " + this).toString());
        }

        public boolean b() {
            return false;
        }

        public g c() {
            return null;
        }

        public boolean d() {
            return false;
        }

        public C2237q1 e() {
            return null;
        }

        public g f(C2247u0 sharedElement) {
            return c();
        }

        public abstract a g(InterfaceC2238r previousTargetBoundsProvider);

        public abstract a h();

        private a() {
        }

        public void i(g bounds) {
        }
    }

    /* JADX INFO: renamed from: h2.e1$b */
    /* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33774a;

        static {
            int[] iArr = new int[EnumC2234p1.values().length];
            try {
                iArr[EnumC2234p1.NoMatchFound.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2234p1.NoRequest.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2234p1.MatchFound.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2234p1.VisibleContentAbsentDuringTransition.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f33774a = iArr;
        }
    }

    public C2201e1(C2247u0 c2247u0) {
        this.sharedElement = c2247u0;
    }

    private final List<C2249v0> e() {
        return this.sharedElement.e();
    }

    private final List<C2249v0> f() {
        return this.sharedElement.g();
    }

    private final int g() {
        return this.requestId.g();
    }

    private final int i() {
        return this.targetBoundsProviderUpdateRequestId.g();
    }

    private final void m(int i11) {
        this.requestId.k(i11);
    }

    private final void n(a aVar) {
        this.state.setValue(aVar);
    }

    private final void o(int i11) {
        this.targetBoundsProviderUpdateRequestId.k(i11);
    }

    public final void a(boolean hasVisibleContent) {
        if (f().size() > 1 && hasVisibleContent) {
            c(EnumC2234p1.MatchFound);
        } else if (!this.sharedElement.getScope().e()) {
            l();
        } else if (!hasVisibleContent) {
            c(EnumC2234p1.VisibleContentAbsentDuringTransition);
        }
        j();
    }

    public final void b(long lookaheadSize, long topLeft, long structuralOffset) {
        a aVarH = h();
        C2247u0 c2247u0 = this.sharedElement;
        InterfaceC2238r interfaceC2238r = this.targetBoundsProvider;
        s.f(interfaceC2238r);
        n(aVarH.a(c2247u0, interfaceC2238r, lookaheadSize, topLeft, structuralOffset));
    }

    public final void c(EnumC2234p1 request) {
        this.requestToBeHandled = request;
        m(this.lastHandledRequestId + 1);
    }

    public final boolean d() {
        return this.requestToBeHandled == EnumC2234p1.MatchFound;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a h() {
        return (a) this.state.getValue();
    }

    public final void j() {
        C2249v0 c2249v0;
        List<C2249v0> listF = f();
        int size = listF.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                c2249v0 = null;
                break;
            }
            c2249v0 = listF.get(i11);
            if (c2249v0.t()) {
                break;
            } else {
                i11++;
            }
        }
        C2249v0 c2249v02 = c2249v0;
        if (c2249v02 == null && this.targetBoundsProvider == null) {
            return;
        }
        if (s.e(c2249v02 != null ? c2249v02.getBoundsProvider() : null, this.targetBoundsProvider)) {
            return;
        }
        o(this.lastHandledTargetProviderUpdateRequestId + 1);
    }

    public final void k() {
        a aVarH;
        if (g() != this.lastHandledRequestId) {
            this.lastHandledRequestId = g();
            int i11 = b.f33774a[this.requestToBeHandled.ordinal()];
            if (i11 == 1) {
                aVarH = C2227n0.f33925a;
            } else if (i11 == 2) {
                aVarH = h();
            } else if (i11 == 3) {
                aVarH = h().g(this.targetBoundsProvider);
            } else {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                List<C2249v0> listF = f();
                int size = listF.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        aVarH = h().h();
                        break;
                    } else {
                        if (s.e(listF.get(i12).getBoundsProvider(), this.targetBoundsProvider)) {
                            aVarH = C2227n0.f33925a;
                            break;
                        }
                        i12++;
                    }
                }
            }
            n(aVarH);
            this.requestToBeHandled = EnumC2234p1.NoRequest;
        }
        q();
    }

    public final void l() {
        this.requestToBeHandled = EnumC2234p1.NoRequest;
        this.lastHandledRequestId = g();
        n(C2227n0.f33925a);
    }

    public final g p() {
        k();
        return h().f(this.sharedElement);
    }

    public final void q() {
        C2249v0 c2249v0;
        C2249v0 c2249v02;
        if (i() != this.lastHandledTargetProviderUpdateRequestId) {
            int i11 = 0;
            InterfaceC2238r boundsProvider = null;
            if (this.sharedElement.getScope().e()) {
                List<C2249v0> listF = f();
                int size = listF.size();
                while (true) {
                    if (i11 >= size) {
                        c2249v02 = null;
                        break;
                    }
                    c2249v02 = listF.get(i11);
                    if (c2249v02.t()) {
                        break;
                    } else {
                        i11++;
                    }
                }
                C2249v0 c2249v03 = c2249v02;
                if (c2249v03 != null) {
                    boundsProvider = c2249v03.getBoundsProvider();
                }
            } else {
                List<C2249v0> listE = e();
                int size2 = listE.size();
                while (true) {
                    if (i11 >= size2) {
                        c2249v0 = null;
                        break;
                    }
                    c2249v0 = listE.get(i11);
                    if (c2249v0.t()) {
                        break;
                    } else {
                        i11++;
                    }
                }
                C2249v0 c2249v04 = c2249v0;
                if (c2249v04 != null) {
                    boundsProvider = c2249v04.getBoundsProvider();
                }
            }
            if (!s.e(boundsProvider, this.targetBoundsProvider)) {
                this.targetBoundsProvider = boundsProvider;
            }
            this.lastHandledTargetProviderUpdateRequestId = i();
        }
    }
}
