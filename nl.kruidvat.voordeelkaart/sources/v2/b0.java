package v2;

import android.os.Trace;
import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3646h;
import kotlin.C3689r2;
import kotlin.C3706w;
import kotlin.C3905q3;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2555i1;
import kotlin.InterfaceC3631d3;
import kotlin.InterfaceC3711x0;
import kotlin.InterfaceC3715y0;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import n2.h2;
import o4.e;
import t2.e3;
import t2.h3;
import t2.j;
import v2.b0;
import v4.a3;

/* JADX INFO: compiled from: LazyList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009f\u0001\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0087\u0001\u0010(\u001a\u00020'2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0004\b(\u0010)\u001a)\u00100\u001a\u00020\u001a*\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Lo4/m;", "modifier", "Lv2/z0;", "state", "Lt2/h3;", "contentPadding", "", "reverseLayout", "isVertical", "Lp2/i1;", "flingBehavior", "userScrollEnabled", "Ln2/h2;", "overscrollEffect", "", "beyondBoundsItemCount", "Lo4/e$b;", "horizontalAlignment", "Lt2/j$m;", "verticalArrangement", "Lo4/e$c;", "verticalAlignment", "Lt2/j$e;", "horizontalArrangement", "Lkotlin/Function1;", "Lv2/r0;", "Ll30/j0;", "content", "b", "(Lo4/m;Lv2/z0;Lt2/h3;ZZLp2/i1;ZLn2/h2;ILo4/e$b;Lt2/j$m;Lo4/e$c;Lt2/j$e;Lz30/l;Lz3/q;III)V", "Lkotlin/Function0;", "Lv2/s;", "itemProviderLambda", "Lf70/o0;", "coroutineScope", "Lv4/a3;", "graphicsContext", "Lx2/d3;", "stickyItemsPlacement", "Lx2/x0;", "f", "(Lz30/a;Lv2/z0;Lt2/h3;ZZILo4/e$b;Lo4/e$c;Lt2/j$e;Lt2/j$m;Lf70/o0;Lv4/a3;Lx2/d3;Lz3/q;II)Lx2/x0;", "Lx2/h;", "", "Lv2/k0;", "visibleItemsList", "Lv2/l0;", "measuredItemProvider", "e", "(Lx2/h;Ljava/util/List;Lv2/l0;)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {

    /* JADX INFO: compiled from: LazyList.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements InterfaceC3711x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z0 f77170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f77171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h3 f77172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f77173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<s> f77174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j.m f77175f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ j.e f77176g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f77177h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ f70.o0 f77178i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ a3 f77179j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ InterfaceC3631d3 f77180k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e.b f77181l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ e.c f77182m;

        /* JADX INFO: renamed from: v2.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyList.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"v2/b0$a$a", "Lv2/l0;", "", "index", "", "key", "contentType", "", "Ll5/s1;", "placeables", "Ll6/c;", "constraints", "Lv2/k0;", "c", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Lv2/k0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1156a extends l0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f77183e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ InterfaceC3715y0 f77184f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f77185g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ int f77186h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ e.b f77187i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ e.c f77188j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ boolean f77189k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ int f77190l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ int f77191m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ long f77192n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ z0 f77193o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1156a(long j11, boolean z11, s sVar, InterfaceC3715y0 interfaceC3715y0, int i11, int i12, e.b bVar, e.c cVar, boolean z12, int i13, int i14, long j12, z0 z0Var) {
                super(j11, z11, sVar, interfaceC3715y0, null);
                this.f77183e = z11;
                this.f77184f = interfaceC3715y0;
                this.f77185g = i11;
                this.f77186h = i12;
                this.f77187i = bVar;
                this.f77188j = cVar;
                this.f77189k = z12;
                this.f77190l = i13;
                this.f77191m = i14;
                this.f77192n = j12;
                this.f77193o = z0Var;
            }

            @Override // v2.l0
            public k0 c(int index, Object key, Object contentType, List<? extends AbstractC2444s1> placeables, long constraints) {
                return new k0(index, placeables, this.f77183e, this.f77187i, this.f77188j, this.f77184f.getLayoutDirection(), this.f77189k, this.f77190l, this.f77191m, index == this.f77185g + (-1) ? 0 : this.f77186h, this.f77192n, key, contentType, this.f77193o.B(), constraints, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(z0 z0Var, boolean z11, h3 h3Var, boolean z12, z30.a<? extends s> aVar, j.m mVar, j.e eVar, int i11, f70.o0 o0Var, a3 a3Var, InterfaceC3631d3 interfaceC3631d3, e.b bVar, e.c cVar) {
            this.f77170a = z0Var;
            this.f77171b = z11;
            this.f77172c = h3Var;
            this.f77173d = z12;
            this.f77174e = aVar;
            this.f77175f = mVar;
            this.f77176g = eVar;
            this.f77177h = i11;
            this.f77178i = o0Var;
            this.f77179j = a3Var;
            this.f77180k = interfaceC3631d3;
            this.f77181l = bVar;
            this.f77182m = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2458w0 c(InterfaceC3715y0 interfaceC3715y0, long j11, int i11, int i12, int i13, int i14, z30.l lVar) {
            return interfaceC3715y0.R0(l6.d.g(j11, i13 + i11), l6.d.f(j11, i14 + i12), kotlin.collections.r0.i(), lVar);
        }

        @Override // kotlin.InterfaceC3711x0
        public final InterfaceC2458w0 a(final InterfaceC3715y0 interfaceC3715y0, final long j11) {
            float spacing;
            s sVar;
            long jD;
            C3689r2.a(this.f77170a.D());
            boolean z11 = this.f77170a.getHasLookaheadOccurred() || interfaceC3715y0.C0();
            n2.b0.a(j11, this.f77171b ? EnumC2622y1.Vertical : EnumC2622y1.Horizontal);
            int iO0 = this.f77171b ? interfaceC3715y0.O0(this.f77172c.b(interfaceC3715y0.getLayoutDirection())) : interfaceC3715y0.O0(e3.k(this.f77172c, interfaceC3715y0.getLayoutDirection()));
            int iO02 = this.f77171b ? interfaceC3715y0.O0(this.f77172c.c(interfaceC3715y0.getLayoutDirection())) : interfaceC3715y0.O0(e3.j(this.f77172c, interfaceC3715y0.getLayoutDirection()));
            int iO03 = interfaceC3715y0.O0(this.f77172c.getTop());
            int iO04 = interfaceC3715y0.O0(this.f77172c.getBottom());
            final int i11 = iO03 + iO04;
            final int i12 = iO0 + iO02;
            boolean z12 = this.f77171b;
            int i13 = z12 ? i11 : i12;
            int i14 = (!z12 || this.f77173d) ? (z12 && this.f77173d) ? iO04 : (z12 || this.f77173d) ? iO02 : iO0 : iO03;
            int i15 = i13 - i14;
            long jI = l6.d.i(j11, -i12, -i11);
            s sVarInvoke = this.f77174e.invoke();
            sVarInvoke.getItemScope().e(l6.c.l(jI), l6.c.k(jI));
            if (this.f77171b) {
                j.m mVar = this.f77175f;
                if (mVar == null) {
                    s2.e.b("null verticalArrangement when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                spacing = mVar.getSpacing();
            } else {
                j.e eVar = this.f77176g;
                if (eVar == null) {
                    s2.e.b("null horizontalAlignment when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                spacing = eVar.getSpacing();
            }
            int iO05 = interfaceC3715y0.O0(spacing);
            int iA = sVarInvoke.a();
            int iK = this.f77171b ? l6.c.k(j11) - i11 : l6.c.l(j11) - i12;
            if (!this.f77173d || iK > 0) {
                sVar = sVarInvoke;
                jD = l6.o.d((((long) iO0) << 32) | (((long) iO03) & 4294967295L));
            } else {
                boolean z13 = this.f77171b;
                if (!z13) {
                    iO0 += iK;
                }
                if (z13) {
                    iO03 += iK;
                }
                sVar = sVarInvoke;
                jD = l6.o.d((((long) iO0) << 32) | (((long) iO03) & 4294967295L));
            }
            long j12 = jD;
            s sVar2 = sVar;
            C1156a c1156a = new C1156a(jI, this.f77171b, sVar2, interfaceC3715y0, iA, iO05, this.f77181l, this.f77182m, this.f77173d, i14, i15, j12, this.f77170a);
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            z0 z0Var = this.f77170a;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                int iW = z0Var.W(sVar2, z0Var.x());
                int iY = z0Var.y();
                l30.j0 j0Var = l30.j0.f45804a;
                companion.l(gVarD, gVarE, lVarG);
                j0 j0VarI = i0.i(iA, c1156a, iK, i14, i15, iO05, iW, iY, (interfaceC3715y0.C0() || !z11) ? this.f77170a.getScrollToBeConsumed() : this.f77170a.K(), jI, this.f77171b, this.f77175f, this.f77176g, this.f77173d, interfaceC3715y0, this.f77170a.B(), this.f77177h, C3706w.a(sVar2, this.f77170a.getPinnedItems(), this.f77170a.getBeyondBoundsInfo()), z11, interfaceC3715y0.C0(), this.f77178i, this.f77170a.G(), this.f77179j, this.f77180k, new z30.q() { // from class: v2.a0
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return b0.a.c(interfaceC3715y0, j11, i12, i11, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (z30.l) obj3);
                    }
                });
                z0.t(this.f77170a, j0VarI, interfaceC3715y0.C0(), false, 4, null);
                Object prefetchStrategy = this.f77170a.getPrefetchStrategy();
                AbstractC3646h abstractC3646h = prefetchStrategy instanceof AbstractC3646h ? (AbstractC3646h) prefetchStrategy : null;
                if (abstractC3646h != null) {
                    b0.e(abstractC3646h, j0VarI.k(), c1156a);
                }
                return j0VarI;
            } catch (Throwable th2) {
                companion.l(gVarD, gVarE, lVarG);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final o4.m r28, final v2.z0 r29, final t2.h3 r30, final boolean r31, final boolean r32, final kotlin.InterfaceC2555i1 r33, final boolean r34, final n2.h2 r35, int r36, o4.e.b r37, t2.j.m r38, o4.e.c r39, t2.j.e r40, final z30.l<? super v2.r0, l30.j0> r41, kotlin.InterfaceC3901q r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instruction units count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.b0.b(o4.m, v2.z0, t2.h3, boolean, boolean, p2.i1, boolean, n2.h2, int, o4.e$b, t2.j$m, o4.e$c, t2.j$e, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(o4.m mVar, z0 z0Var, h3 h3Var, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, boolean z13, h2 h2Var, int i11, e.b bVar, j.m mVar2, e.c cVar, j.e eVar, z30.l lVar, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        b(mVar, z0Var, h3Var, z11, z12, interfaceC2555i1, z13, h2Var, i11, bVar, mVar2, cVar, eVar, lVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AbstractC3646h abstractC3646h, List<k0> list, l0 l0Var) {
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
        try {
            if (abstractC3646h.k() && !list.isEmpty()) {
                int index = ((k0) kotlin.collections.u.s0(list)).getIndex();
                int index2 = ((k0) kotlin.collections.u.E0(list)).getIndex();
                for (int prefetchWindowStartLine = abstractC3646h.getPrefetchWindowStartLine(); prefetchWindowStartLine < index; prefetchWindowStartLine++) {
                    l0Var.j(prefetchWindowStartLine);
                }
                int i11 = index2 + 1;
                int prefetchWindowEndLine = abstractC3646h.getPrefetchWindowEndLine();
                if (i11 <= prefetchWindowEndLine) {
                    while (true) {
                        l0Var.j(i11);
                        if (i11 == prefetchWindowEndLine) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
            l30.j0 j0Var = l30.j0.f45804a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074 A[PHI: r4
      0x0074: PHI (r4v17 boolean) = (r4v15 boolean), (r4v18 boolean) binds: [B:36:0x0072, B:32:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa A[PHI: r9
      0x00aa: PHI (r9v17 o4.e$b) = (r9v14 o4.e$b), (r9v18 o4.e$b) binds: [B:54:0x00a8, B:50:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c6 A[PHI: r12
      0x00c6: PHI (r12v13 o4.e$c) = (r12v10 o4.e$c), (r12v14 o4.e$c) binds: [B:64:0x00c4, B:60:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2 A[PHI: r13
      0x00e2: PHI (r13v13 t2.j$e) = (r13v10 t2.j$e), (r13v14 t2.j$e) binds: [B:74:0x00e0, B:70:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe A[PHI: r5
      0x00fe: PHI (r5v9 t2.j$m) = (r5v7 t2.j$m), (r5v10 t2.j$m) binds: [B:84:0x00fc, B:80:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e A[PHI: r6
      0x011e: PHI (r6v7 x2.d3) = (r6v5 x2.d3), (r6v8 x2.d3) binds: [B:94:0x011c, B:90:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final kotlin.InterfaceC3711x0 f(z30.a<? extends v2.s> r21, v2.z0 r22, t2.h3 r23, boolean r24, boolean r25, int r26, o4.e.b r27, o4.e.c r28, t2.j.e r29, t2.j.m r30, f70.o0 r31, v4.a3 r32, kotlin.InterfaceC3631d3 r33, kotlin.InterfaceC3901q r34, int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.b0.f(z30.a, v2.z0, t2.h3, boolean, boolean, int, o4.e$b, o4.e$c, t2.j$e, t2.j$m, f70.o0, v4.a3, x2.d3, z3.q, int, int):x2.x0");
    }
}
