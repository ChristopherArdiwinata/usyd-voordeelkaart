package kotlin;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C2201e1;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import u4.g;

/* JADX INFO: renamed from: h2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0004\b,\u0010\u001cR\u0014\u0010/\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010.¨\u00060"}, d2 = {"Lh2/b;", "Lh2/e1$a;", "Lh2/r;", "targetBoundsProviderBeforeConfig", "Lh2/q1;", "targetData", "Lu4/g;", "currentBounds", "<init>", "(Lh2/r;Lh2/q1;Lu4/g;)V", "Lh2/u0;", "sharedElement", "f", "(Lh2/u0;)Lu4/g;", "targetBoundsProvider", "Lu4/k;", "lookaheadSize", "Lu4/e;", "topLeft", "structuralOffset", "a", "(Lh2/u0;Lh2/r;JJJ)Lh2/e1$a;", "previousTargetBoundsProvider", "g", "(Lh2/r;)Lh2/e1$a;", "bounds", "Ll30/j0;", "i", "(Lu4/g;)V", "h", "()Lh2/e1$a;", "Lh2/r;", "getTargetBoundsProviderBeforeConfig", "()Lh2/r;", "setTargetBoundsProviderBeforeConfig", "(Lh2/r;)V", "b", "Lh2/q1;", "e", "()Lh2/q1;", "<set-?>", "c", "Lz3/i2;", "()Lu4/g;", "j", "", "()Z", "activeMatchFound", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2190b extends C2201e1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2238r targetBoundsProviderBeforeConfig;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C2237q1 targetData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentBounds;

    public C2190b(InterfaceC2238r interfaceC2238r, C2237q1 c2237q1, g gVar) {
        super(null);
        this.targetBoundsProviderBeforeConfig = interfaceC2238r;
        this.targetData = c2237q1;
        this.currentBounds = C3886n5.e(gVar, null, 2, null);
    }

    private void j(g gVar) {
        this.currentBounds.setValue(gVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[PHI: r1
      0x0056: PHI (r1v1 u4.g) = (r1v0 u4.g), (r1v5 u4.g) binds: [B:6:0x0018, B:22:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.C2201e1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.C2201e1.a a(kotlin.C2247u0 r11, kotlin.InterfaceC2238r r12, long r13, long r15, long r17) {
        /*
            r10 = this;
            h2.q1 r0 = r10.getTargetData()
            if (r0 != 0) goto L14
            h2.q1 r1 = new h2.q1
            long r4 = u4.e.p(r15, r17)
            r8 = 0
            r2 = r13
            r6 = r17
            r1.<init>(r2, r4, r6, r8)
            r0 = r1
        L14:
            u4.g r1 = r10.c()
            if (r1 != 0) goto L56
            h2.r r1 = r10.targetBoundsProviderBeforeConfig
            if (r1 != 0) goto L4a
            java.util.List r1 = r11.e()
            int r4 = r1.size()
            r5 = 0
        L27:
            r6 = 0
            if (r5 >= r4) goto L3f
            java.lang.Object r7 = r1.get(r5)
            r8 = r7
            h2.v0 r8 = (kotlin.C2249v0) r8
            java.util.List r9 = r11.g()
            boolean r8 = r9.contains(r8)
            if (r8 == 0) goto L3c
            goto L40
        L3c:
            int r5 = r5 + 1
            goto L27
        L3f:
            r7 = r6
        L40:
            h2.v0 r7 = (kotlin.C2249v0) r7
            if (r7 == 0) goto L49
            h2.r r1 = r7.getBoundsProvider()
            goto L4a
        L49:
            r1 = r6
        L4a:
            u4.g r1 = kotlin.C2204f1.a(r11, r1)
            if (r1 != 0) goto L56
            r5 = r15
            u4.g r1 = u4.h.c(r5, r13)
            goto L57
        L56:
            r5 = r15
        L57:
            r9 = 1
            r3 = r13
            r7 = r17
            r2 = r0
            kotlin.C2204f1.b(r2, r3, r5, r7, r9)
            h2.a r11 = new h2.a
            r11.<init>(r2, r12, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2190b.a(h2.u0, h2.r, long, long, long):h2.e1$a");
    }

    @Override // kotlin.C2201e1.a
    public boolean b() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.C2201e1.a
    public g c() {
        return (g) this.currentBounds.getValue();
    }

    @Override // kotlin.C2201e1.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public C2237q1 getTargetData() {
        return this.targetData;
    }

    @Override // kotlin.C2201e1.a
    public g f(C2247u0 sharedElement) {
        C2249v0 c2249v0;
        g gVarC = c();
        if (gVarC != null) {
            return gVarC;
        }
        if (c() == null) {
            InterfaceC2238r boundsProvider = this.targetBoundsProviderBeforeConfig;
            if (boundsProvider == null) {
                List<C2249v0> listE = sharedElement.e();
                int size = listE.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        c2249v0 = null;
                        break;
                    }
                    c2249v0 = listE.get(i11);
                    if (sharedElement.g().contains(c2249v0)) {
                        break;
                    }
                    i11++;
                }
                C2249v0 c2249v02 = c2249v0;
                boundsProvider = c2249v02 != null ? c2249v02.getBoundsProvider() : null;
            }
            g gVarE = C2204f1.e(sharedElement, boundsProvider);
            if (gVarE != null) {
                j(gVarE);
            }
        }
        return c();
    }

    @Override // kotlin.C2201e1.a
    public C2201e1.a g(InterfaceC2238r previousTargetBoundsProvider) {
        if (this.targetBoundsProviderBeforeConfig == null) {
            this.targetBoundsProviderBeforeConfig = previousTargetBoundsProvider;
        }
        return this;
    }

    @Override // kotlin.C2201e1.a
    public C2201e1.a h() {
        return C2227n0.f33925a;
    }

    @Override // kotlin.C2201e1.a
    public void i(g bounds) {
        j(bounds);
    }

    public /* synthetic */ C2190b(InterfaceC2238r interfaceC2238r, C2237q1 c2237q1, g gVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2238r, (i11 & 2) != 0 ? null : c2237q1, (i11 & 4) != 0 ? null : gVar);
    }
}
