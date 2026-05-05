package w2;

import android.os.Trace;
import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import java.util.ArrayList;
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
import t2.e3;
import t2.h3;
import t2.j;
import v4.a3;
import w2.d1;
import w2.g0;

/* JADX INFO: compiled from: LazyGrid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0085\u0001\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001as\u0010$\u001a\u00020#2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\b$\u0010%\u001a1\u0010.\u001a\u00020\u0016*\u00020&2\u0006\u0010(\u001a\u00020'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"Lo4/m;", "modifier", "Lw2/i1;", "state", "Lw2/a1;", "slots", "Lt2/h3;", "contentPadding", "", "reverseLayout", "isVertical", "Lp2/i1;", "flingBehavior", "userScrollEnabled", "Ln2/h2;", "overscrollEffect", "Lt2/j$m;", "verticalArrangement", "Lt2/j$e;", "horizontalArrangement", "Lkotlin/Function1;", "Lw2/x0;", "Ll30/j0;", "content", "b", "(Lo4/m;Lw2/i1;Lw2/a1;Lt2/h3;ZZLp2/i1;ZLn2/h2;Lt2/j$m;Lt2/j$e;Lz30/l;Lz3/q;III)V", "Lkotlin/Function0;", "Lw2/s;", "itemProviderLambda", "Lf70/o0;", "coroutineScope", "Lv4/a3;", "graphicsContext", "Lx2/d3;", "stickyItemsScrollBehavior", "Lx2/x0;", "f", "(Lz30/a;Lw2/i1;Lw2/a1;Lt2/h3;ZZLt2/j$e;Lt2/j$m;Lf70/o0;Lv4/a3;Lx2/d3;Lz3/q;II)Lx2/x0;", "Lx2/h;", "Lp2/y1;", "orientation", "", "Lw2/p0;", "visibleItemsList", "Lw2/s0;", "measuredLineProvider", "e", "(Lx2/h;Lp2/y1;Ljava/util/List;Lw2/s0;)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {

    /* JADX INFO: compiled from: LazyGrid.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements InterfaceC3711x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i1 f82270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f82271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h3 f82272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f82273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<s> f82274e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a1 f82275f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ j.m f82276g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ j.e f82277h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ f70.o0 f82278i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ a3 f82279j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ InterfaceC3631d3 f82280k;

        /* JADX INFO: renamed from: w2.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyGrid.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"w2/g0$a$a", "Lw2/q0;", "", "index", "", "key", "contentType", "crossAxisSize", "mainAxisSpacing", "", "Ll5/s1;", "placeables", "Ll6/c;", "constraints", "lane", "span", "Lw2/p0;", "c", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Lw2/p0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1228a extends q0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InterfaceC3715y0 f82281e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ i1 f82282f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f82283g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f82284h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f82285i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ int f82286j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ long f82287k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1228a(s sVar, InterfaceC3715y0 interfaceC3715y0, int i11, i1 i1Var, boolean z11, boolean z12, int i12, int i13, long j11) {
                super(sVar, interfaceC3715y0, i11);
                this.f82281e = interfaceC3715y0;
                this.f82282f = i1Var;
                this.f82283g = z11;
                this.f82284h = z12;
                this.f82285i = i12;
                this.f82286j = i13;
                this.f82287k = j11;
            }

            @Override // w2.q0
            public p0 c(int index, Object key, Object contentType, int crossAxisSize, int mainAxisSpacing, List<? extends AbstractC2444s1> placeables, long constraints, int lane, int span) {
                return new p0(index, key, this.f82283g, crossAxisSize, mainAxisSpacing, this.f82284h, this.f82281e.getLayoutDirection(), this.f82285i, this.f82286j, placeables, this.f82287k, contentType, this.f82282f.z(), constraints, lane, span, null);
            }
        }

        /* JADX INFO: compiled from: LazyGrid.kt */
        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"w2/g0$a$b", "Lw2/s0;", "", "index", "", "Lw2/p0;", "items", "", "Lw2/c;", "spans", "mainAxisSpacing", "Lw2/r0;", "b", "(I[Lw2/p0;Ljava/util/List;I)Lw2/r0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b extends s0 {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f82288g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ z0 f82289h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(boolean z11, z0 z0Var, int i11, int i12, C1228a c1228a, d1 d1Var) {
                super(z11, z0Var, i11, i12, c1228a, d1Var);
                this.f82288g = z11;
                this.f82289h = z0Var;
            }

            @Override // w2.s0
            public r0 b(int index, p0[] items, List<c> spans, int mainAxisSpacing) {
                return new r0(index, items, this.f82289h, spans, this.f82288g, mainAxisSpacing);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(i1 i1Var, boolean z11, h3 h3Var, boolean z12, z30.a<? extends s> aVar, a1 a1Var, j.m mVar, j.e eVar, f70.o0 o0Var, a3 a3Var, InterfaceC3631d3 interfaceC3631d3) {
            this.f82270a = i1Var;
            this.f82271b = z11;
            this.f82272c = h3Var;
            this.f82273d = z12;
            this.f82274e = aVar;
            this.f82275f = a1Var;
            this.f82276g = mVar;
            this.f82277h = eVar;
            this.f82278i = o0Var;
            this.f82279j = a3Var;
            this.f82280k = interfaceC3631d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ArrayList e(d1 d1Var, b bVar, int i11) {
            d1.c cVarD = d1Var.d(i11);
            int firstItemIndex = cVarD.getFirstItemIndex();
            ArrayList arrayList = new ArrayList(cVarD.b().size());
            List<c> listB = cVarD.b();
            int size = listB.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                int iD = c.d(listB.get(i13).getPackedValue());
                arrayList.add(l30.z.a(Integer.valueOf(firstItemIndex), l6.c.a(bVar.a(i12, iD))));
                firstItemIndex++;
                i12 += iD;
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int f(d1 d1Var, int i11) {
            return d1Var.e(i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2458w0 g(InterfaceC3715y0 interfaceC3715y0, long j11, int i11, int i12, int i13, int i14, z30.l lVar) {
            return interfaceC3715y0.R0(l6.d.g(j11, i13 + i11), l6.d.f(j11, i14 + i12), kotlin.collections.r0.i(), lVar);
        }

        @Override // kotlin.InterfaceC3711x0
        public final InterfaceC2458w0 a(final InterfaceC3715y0 interfaceC3715y0, final long j11) {
            float spacing;
            long jD;
            z30.l lVar;
            z30.l<Object, l30.j0> lVarG;
            int iE;
            int i11;
            int iW;
            C3689r2.a(this.f82270a.B());
            boolean z11 = this.f82270a.getHasLookaheadOccurred() || interfaceC3715y0.C0();
            n2.b0.a(j11, this.f82271b ? EnumC2622y1.Vertical : EnumC2622y1.Horizontal);
            int iO0 = this.f82271b ? interfaceC3715y0.O0(this.f82272c.b(interfaceC3715y0.getLayoutDirection())) : interfaceC3715y0.O0(e3.k(this.f82272c, interfaceC3715y0.getLayoutDirection()));
            int iO02 = this.f82271b ? interfaceC3715y0.O0(this.f82272c.c(interfaceC3715y0.getLayoutDirection())) : interfaceC3715y0.O0(e3.j(this.f82272c, interfaceC3715y0.getLayoutDirection()));
            int iO03 = interfaceC3715y0.O0(this.f82272c.getTop());
            int iO04 = interfaceC3715y0.O0(this.f82272c.getBottom());
            final int i12 = iO03 + iO04;
            final int i13 = iO0 + iO02;
            boolean z12 = this.f82271b;
            int i14 = z12 ? i12 : i13;
            if (z12 && !this.f82273d) {
                iO02 = iO03;
            } else if (z12 && this.f82273d) {
                iO02 = iO04;
            } else if (!z12 && !this.f82273d) {
                iO02 = iO0;
            }
            int i15 = i14 - iO02;
            long jI = l6.d.i(j11, -i13, -i12);
            s sVarInvoke = this.f82274e.invoke();
            final d1 d1VarI = sVarInvoke.i();
            z0 z0VarA = this.f82275f.a(interfaceC3715y0, jI);
            int length = z0VarA.getSizes().length;
            d1VarI.j(length);
            if (this.f82271b) {
                j.m mVar = this.f82276g;
                if (mVar == null) {
                    s2.e.b("null verticalArrangement when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                spacing = mVar.getSpacing();
            } else {
                j.e eVar = this.f82277h;
                if (eVar == null) {
                    s2.e.b("null horizontalArrangement when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                spacing = eVar.getSpacing();
            }
            int iO05 = interfaceC3715y0.O0(spacing);
            int iA = sVarInvoke.a();
            int iK = this.f82271b ? l6.c.k(j11) - i12 : l6.c.l(j11) - i13;
            int i16 = iO02;
            if (!this.f82273d || iK > 0) {
                jD = l6.o.d((((long) iO0) << 32) | (((long) iO03) & 4294967295L));
            } else {
                boolean z13 = this.f82271b;
                if (!z13) {
                    iO0 += iK;
                }
                if (z13) {
                    iO03 += iK;
                }
                jD = l6.o.d((((long) iO0) << 32) | (((long) iO03) & 4294967295L));
            }
            C1228a c1228a = new C1228a(sVarInvoke, interfaceC3715y0, iO05, this.f82270a, this.f82271b, this.f82273d, i16, i15, jD);
            final b bVar = new b(this.f82271b, z0VarA, iA, iO05, c1228a, d1VarI);
            z30.l lVar2 = new z30.l() { // from class: w2.d0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return g0.a.e(d1VarI, bVar, ((Integer) obj).intValue());
                }
            };
            z30.l lVar3 = new z30.l() { // from class: w2.e0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(g0.a.f(d1VarI, ((Integer) obj).intValue()));
                }
            };
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            i1 i1Var = this.f82270a;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            if (gVarD != null) {
                lVar = lVar3;
                lVarG = gVarD.g();
            } else {
                lVar = lVar3;
                lVarG = null;
            }
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                int iT = i1Var.T(sVarInvoke, i1Var.v());
                if (iT < iA || iA <= 0) {
                    iE = d1VarI.e(iT);
                    i11 = i15;
                    iW = i1Var.w();
                } else {
                    iE = d1VarI.e(iA - 1);
                    i11 = i15;
                    iW = 0;
                }
                l30.j0 j0Var = l30.j0.f45804a;
                companion.l(gVarD, gVarE, lVarG);
                o0 o0VarI = n0.i(iA, bVar, c1228a, iK, i16, i11, iO05, iE, iW, (interfaceC3715y0.C0() || !z11) ? this.f82270a.getScrollToBeConsumed() : this.f82270a.I(), jI, this.f82271b, this.f82276g, this.f82277h, this.f82273d, interfaceC3715y0, this.f82270a.z(), length, C3706w.a(sVarInvoke, this.f82270a.getPinnedItems(), this.f82270a.getBeyondBoundsInfo()), z11, interfaceC3715y0.C0(), this.f82270a.getApproachLayoutInfo(), this.f82278i, this.f82270a.E(), this.f82279j, lVar2, lVar, this.f82280k, new z30.q() { // from class: w2.f0
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return g0.a.g(interfaceC3715y0, j11, i13, i12, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (z30.l) obj3);
                    }
                });
                i1.r(this.f82270a, o0VarI, interfaceC3715y0.C0(), false, 4, null);
                Object prefetchStrategy = this.f82270a.getPrefetchStrategy();
                AbstractC3646h abstractC3646h = prefetchStrategy instanceof AbstractC3646h ? (AbstractC3646h) prefetchStrategy : null;
                if (abstractC3646h != null) {
                    g0.e(abstractC3646h, o0VarI.getOrientation(), o0VarI.k(), bVar);
                }
                return o0VarI;
            } catch (Throwable th2) {
                companion.l(gVarD, gVarE, lVarG);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(o4.m r23, final w2.i1 r24, final w2.a1 r25, t2.h3 r26, boolean r27, final boolean r28, kotlin.InterfaceC2555i1 r29, final boolean r30, final n2.h2 r31, final t2.j.m r32, final t2.j.e r33, final z30.l<? super w2.x0, l30.j0> r34, kotlin.InterfaceC3901q r35, final int r36, final int r37, final int r38) {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.g0.b(o4.m, w2.i1, w2.a1, t2.h3, boolean, boolean, p2.i1, boolean, n2.h2, t2.j$m, t2.j$e, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(o4.m mVar, i1 i1Var, a1 a1Var, h3 h3Var, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, boolean z13, h2 h2Var, j.m mVar2, j.e eVar, z30.l lVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        b(mVar, i1Var, a1Var, h3Var, z11, z12, interfaceC2555i1, z13, h2Var, mVar2, eVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AbstractC3646h abstractC3646h, EnumC2622y1 enumC2622y1, List<p0> list, s0 s0Var) {
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
        try {
            if (abstractC3646h.k() && !list.isEmpty()) {
                int iA = r.a((q) kotlin.collections.u.s0(list), enumC2622y1);
                int iA2 = r.a((q) kotlin.collections.u.E0(list), enumC2622y1);
                for (int iJ = abstractC3646h.getPrefetchWindowStartLine(); iJ < iA; iJ++) {
                    s0Var.d(iJ);
                }
                int i11 = iA2 + 1;
                int i12 = abstractC3646h.getPrefetchWindowEndLine();
                if (i11 <= i12) {
                    while (true) {
                        s0Var.d(i11);
                        if (i11 == i12) {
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x008f A[PHI: r3
      0x008f: PHI (r3v23 boolean) = (r3v21 boolean), (r3v24 boolean) binds: [B:44:0x008d, B:40:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final kotlin.InterfaceC3711x0 f(z30.a<? extends w2.s> r18, w2.i1 r19, w2.a1 r20, t2.h3 r21, boolean r22, boolean r23, t2.j.e r24, t2.j.m r25, f70.o0 r26, v4.a3 r27, kotlin.InterfaceC3631d3 r28, kotlin.InterfaceC3901q r29, int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.g0.f(z30.a, w2.i1, w2.a1, t2.h3, boolean, boolean, t2.j$e, t2.j$m, f70.o0, v4.a3, x2.d3, z3.q, int, int):x2.x0");
    }
}
