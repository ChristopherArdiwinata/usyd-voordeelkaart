package kotlin;

import android.os.Trace;
import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import f2.r;
import f40.k;
import f70.o0;
import java.util.List;
import kotlin.AbstractC3646h;
import kotlin.C3689r2;
import kotlin.C3706w;
import kotlin.C3773s0;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC3711x0;
import kotlin.InterfaceC3715y0;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import l30.j0;
import l6.c;
import l6.d;
import n2.b0;
import o4.e;
import q2.o;
import t2.e3;
import t2.h3;
import z30.l;
import z30.q;

/* JADX INFO: renamed from: y2.s0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: PagerMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0000H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010$\u001a\u00020#*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lkotlin/Function0;", "Ly2/k0;", "itemProviderLambda", "Ly2/h1;", "state", "Lt2/h3;", "contentPadding", "", "reverseLayout", "Lp2/y1;", "orientation", "", "beyondViewportPageCount", "Ll6/i;", "pageSpacing", "Ly2/o;", "pageSize", "Lo4/e$b;", "horizontalAlignment", "Lo4/e$c;", "verticalAlignment", "Lq2/o;", "snapPosition", "Lf70/o0;", "coroutineScope", "pageCount", "Lx2/x0;", "c", "(Lz30/a;Ly2/h1;Lt2/h3;ZLp2/y1;IFLy2/o;Lo4/e$b;Lo4/e$c;Lq2/o;Lf70/o0;Lz30/a;Lz3/q;II)Lx2/x0;", "Lx2/y0;", "Lx2/h;", "cacheWindowLogic", "", "Ly2/n;", "visiblePagesList", "Ll30/j0;", "b", "(Lx2/y0;Lx2/h;Ljava/util/List;)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3773s0 {

    /* JADX INFO: renamed from: y2.s0$a */
    /* JADX INFO: compiled from: PagerMeasurePolicy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements InterfaceC3711x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f88801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EnumC2622y1 f88802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h3 f88803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f88804d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f88805e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3764o f88806f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.a<C3753k0> f88807g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a<Integer> f88808h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ e.c f88809i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ e.b f88810j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f88811k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o f88812l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ o0 f88813m;

        a(AbstractC3745h1 abstractC3745h1, EnumC2622y1 enumC2622y1, h3 h3Var, boolean z11, float f11, InterfaceC3764o interfaceC3764o, z30.a<C3753k0> aVar, z30.a<Integer> aVar2, e.c cVar, e.b bVar, int i11, o oVar, o0 o0Var) {
            this.f88801a = abstractC3745h1;
            this.f88802b = enumC2622y1;
            this.f88803c = h3Var;
            this.f88804d = z11;
            this.f88805e = f11;
            this.f88806f = interfaceC3764o;
            this.f88807g = aVar;
            this.f88808h = aVar2;
            this.f88809i = cVar;
            this.f88810j = bVar;
            this.f88811k = i11;
            this.f88812l = oVar;
            this.f88813m = o0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2458w0 c(InterfaceC3715y0 interfaceC3715y0, long j11, int i11, int i12, int i13, int i14, l lVar) {
            return interfaceC3715y0.R0(d.g(j11, i13 + i11), d.f(j11, i14 + i12), r0.i(), lVar);
        }

        @Override // kotlin.InterfaceC3711x0
        public final InterfaceC2458w0 a(final InterfaceC3715y0 interfaceC3715y0, final long j11) {
            long jD;
            C3689r2.a(this.f88801a.K());
            EnumC2622y1 enumC2622y1 = this.f88802b;
            EnumC2622y1 enumC2622y12 = EnumC2622y1.Vertical;
            boolean z11 = enumC2622y1 == enumC2622y12;
            b0.a(j11, z11 ? enumC2622y12 : EnumC2622y1.Horizontal);
            int iO0 = z11 ? interfaceC3715y0.O0(this.f88803c.b(interfaceC3715y0.getLayoutDirection())) : interfaceC3715y0.O0(e3.k(this.f88803c, interfaceC3715y0.getLayoutDirection()));
            int iO02 = z11 ? interfaceC3715y0.O0(this.f88803c.c(interfaceC3715y0.getLayoutDirection())) : interfaceC3715y0.O0(e3.j(this.f88803c, interfaceC3715y0.getLayoutDirection()));
            int iO03 = interfaceC3715y0.O0(this.f88803c.getTop());
            int iO04 = interfaceC3715y0.O0(this.f88803c.getBottom());
            final int i11 = iO03 + iO04;
            final int i12 = iO0 + iO02;
            int i13 = z11 ? i11 : i12;
            int i14 = (!z11 || this.f88804d) ? (z11 && this.f88804d) ? iO04 : (z11 || this.f88804d) ? iO02 : iO0 : iO03;
            int i15 = i13 - i14;
            long jI = d.i(j11, -i12, -i11);
            this.f88801a.o0(interfaceC3715y0);
            int iO05 = interfaceC3715y0.O0(this.f88805e);
            int iK = z11 ? c.k(j11) - i11 : c.l(j11) - i12;
            if (!this.f88804d || iK > 0) {
                jD = l6.o.d((((long) iO0) << 32) | (((long) iO03) & 4294967295L));
            } else {
                if (!z11) {
                    iO0 += iK;
                }
                if (z11) {
                    iO03 += iK;
                }
                jD = l6.o.d((((long) iO03) & 4294967295L) | (((long) iO0) << 32));
            }
            long j12 = jD;
            int iF = k.f(this.f88806f.a(interfaceC3715y0, iK, iO05), 0);
            this.f88801a.p0(d.b(0, this.f88802b == enumC2622y12 ? c.l(jI) : iF, 0, this.f88802b != enumC2622y12 ? c.k(jI) : iF, 5, null));
            C3753k0 c3753k0Invoke = this.f88807g.invoke();
            int i16 = iK + i14 + i15;
            g.Companion companion = g.INSTANCE;
            AbstractC3745h1 abstractC3745h1 = this.f88801a;
            o oVar = this.f88812l;
            g gVarD = companion.d();
            l<Object, j0> lVarG = gVarD != null ? gVarD.g() : null;
            g gVarE = companion.e(gVarD);
            try {
                int iC0 = abstractC3745h1.c0(c3753k0Invoke, abstractC3745h1.A());
                int i17 = C3735e0.i(oVar, i16, iF, iO05, i14, i15, abstractC3745h1.A(), abstractC3745h1.B(), abstractC3745h1.N());
                j0 j0Var = j0.f45804a;
                companion.l(gVarD, gVarE, lVarG);
                C3775t0 c3775t0L = C3769q0.l(interfaceC3715y0, this.f88808h.invoke().intValue(), c3753k0Invoke, iK, i14, i15, iO05, iC0, i17, jI, this.f88802b, this.f88809i, this.f88810j, this.f88804d, j12, iF, this.f88811k, C3706w.a(c3753k0Invoke, this.f88801a.getPinnedPages(), this.f88801a.getBeyondBoundsInfo()), this.f88812l, this.f88801a.S(), this.f88813m, interfaceC3715y0, new q() { // from class: y2.r0
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C3773s0.a.c(interfaceC3715y0, j11, i12, i11, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (l) obj3);
                    }
                }, r.c());
                AbstractC3745h1.r(this.f88801a, c3775t0L, interfaceC3715y0.C0(), false, 4, null);
                C3773s0.b(interfaceC3715y0, this.f88801a.getCacheWindowLogic(), c3775t0L.k());
                return c3775t0L;
            } catch (Throwable th2) {
                companion.l(gVarD, gVarE, lVarG);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(InterfaceC3715y0 interfaceC3715y0, AbstractC3646h abstractC3646h, List<? extends InterfaceC3761n> list) {
        Trace.beginSection("compose:pager:cache_window:keepAroundItems");
        try {
            if (abstractC3646h.k() && !list.isEmpty()) {
                int index = ((InterfaceC3761n) u.s0(list)).getIndex();
                int index2 = ((InterfaceC3761n) u.E0(list)).getIndex();
                for (int prefetchWindowStartLine = abstractC3646h.getPrefetchWindowStartLine(); prefetchWindowStartLine < index; prefetchWindowStartLine++) {
                    interfaceC3715y0.a2(prefetchWindowStartLine);
                }
                int i11 = index2 + 1;
                int prefetchWindowEndLine = abstractC3646h.getPrefetchWindowEndLine();
                if (i11 <= prefetchWindowEndLine) {
                    while (true) {
                        interfaceC3715y0.a2(i11);
                        if (i11 == prefetchWindowEndLine) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
            j0 j0Var = j0.f45804a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0132 A[PHI: r3
      0x0132: PHI (r3v20 int) = (r3v18 int), (r3v21 int) binds: [B:102:0x0130, B:98:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090 A[PHI: r4
      0x0090: PHI (r4v23 o4.e$b) = (r4v21 o4.e$b), (r4v24 o4.e$b) binds: [B:44:0x008e, B:40:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac A[PHI: r9
      0x00ac: PHI (r9v13 o4.e$c) = (r9v10 o4.e$c), (r9v14 o4.e$c) binds: [B:54:0x00aa, B:50:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8 A[PHI: r12
      0x00c8: PHI (r12v11 float) = (r12v9 float), (r12v12 float) binds: [B:64:0x00c6, B:60:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e4 A[PHI: r13
      0x00e4: PHI (r13v11 y2.o) = (r13v9 y2.o), (r13v12 y2.o) binds: [B:74:0x00e2, B:70:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe A[PHI: r14
      0x00fe: PHI (r14v11 q2.o) = (r14v8 q2.o), (r14v12 q2.o) binds: [B:84:0x00fc, B:80:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.InterfaceC3711x0 c(z30.a<kotlin.C3753k0> r21, kotlin.AbstractC3745h1 r22, t2.h3 r23, boolean r24, kotlin.EnumC2622y1 r25, int r26, float r27, kotlin.InterfaceC3764o r28, o4.e.b r29, o4.e.c r30, q2.o r31, f70.o0 r32, z30.a<java.lang.Integer> r33, kotlin.InterfaceC3901q r34, int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3773s0.c(z30.a, y2.h1, t2.h3, boolean, p2.y1, int, float, y2.o, o4.e$b, o4.e$c, q2.o, f70.o0, z30.a, z3.q, int, int):x2.x0");
    }
}
