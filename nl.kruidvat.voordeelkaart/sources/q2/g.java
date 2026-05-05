package q2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC3745h1;
import kotlin.C3741g0;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC3724a1;
import kotlin.InterfaceC3738f0;
import kotlin.InterfaceC3761n;
import kotlin.Metadata;
import l30.s;
import l30.z;

/* JADX INFO: compiled from: PagerSnapLayoutInfoProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a?\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0005*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ly2/h1;", "pagerState", "Ly2/a1;", "pagerSnapDistance", "Lkotlin/Function3;", "", "calculateFinalSnappingBound", "Lq2/n;", "a", "(Ly2/h1;Ly2/a1;Lz30/q;)Lq2/n;", "velocity", "", "e", "(Ly2/h1;F)Z", "d", "(Ly2/h1;)F", "Ll6/u;", "layoutDirection", "snapPositionalThreshold", "flingVelocity", "lowerBoundOffset", "upperBoundOffset", "c", "(Ly2/h1;Ll6/u;FFFF)F", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: compiled from: PagerSnapLayoutInfoProvider.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u00020\t*\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"q2/g$a", "Lq2/n;", "Lq2/o;", "snapPosition", "", "velocity", "Ll30/s;", "e", "(Lq2/o;F)Ll30/s;", "", "d", "(F)Z", "a", "(F)F", "decayOffset", "b", "(FF)F", "Ly2/f0;", "c", "()Ly2/f0;", "layoutInfo", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f62336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.q<Float, Float, Float, Float> f62337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3724a1 f62338c;

        /* JADX WARN: Multi-variable type inference failed */
        a(AbstractC3745h1 abstractC3745h1, z30.q<? super Float, ? super Float, ? super Float, Float> qVar, InterfaceC3724a1 interfaceC3724a1) {
            this.f62336a = abstractC3745h1;
            this.f62337b = qVar;
            this.f62338c = interfaceC3724a1;
        }

        private final s<Float, Float> e(o snapPosition, float velocity) {
            float f11;
            List<InterfaceC3761n> listK = c().k();
            AbstractC3745h1 abstractC3745h1 = this.f62336a;
            int size = listK.size();
            int i11 = 0;
            float f12 = Float.NEGATIVE_INFINITY;
            float f13 = Float.POSITIVE_INFINITY;
            while (true) {
                f11 = 0.0f;
                if (i11 >= size) {
                    break;
                }
                InterfaceC3761n interfaceC3761n = listK.get(i11);
                float fA = p.a(C3741g0.a(c()), c().h(), c().getAfterContentPadding(), c().getPageSize(), interfaceC3761n.getOffset(), interfaceC3761n.getIndex(), snapPosition, abstractC3745h1.N());
                if (fA <= 0.0f && fA > f12) {
                    f12 = fA;
                }
                if (fA >= 0.0f && fA < f13) {
                    f13 = fA;
                }
                i11++;
            }
            if (f12 == Float.NEGATIVE_INFINITY) {
                f12 = f13;
            }
            if (f13 == Float.POSITIVE_INFINITY) {
                f13 = f12;
            }
            if (!this.f62336a.e()) {
                if (g.e(this.f62336a, velocity)) {
                    f12 = 0.0f;
                    f13 = 0.0f;
                } else {
                    f13 = 0.0f;
                }
            }
            if (this.f62336a.c()) {
                f11 = f12;
            } else if (!g.e(this.f62336a, velocity)) {
                f13 = 0.0f;
            }
            return z.a(Float.valueOf(f11), Float.valueOf(f13));
        }

        @Override // q2.n
        public float a(float velocity) {
            s<Float, Float> sVarE = e(this.f62336a.I().getSnapPosition(), velocity);
            float fFloatValue = sVarE.a().floatValue();
            float fFloatValue2 = sVarE.b().floatValue();
            float fFloatValue3 = this.f62337b.invoke(Float.valueOf(velocity), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)).floatValue();
            if (!(fFloatValue3 == fFloatValue || fFloatValue3 == fFloatValue2 || fFloatValue3 == 0.0f)) {
                s2.e.c("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
            }
            if (d(fFloatValue3)) {
                return fFloatValue3;
            }
            return 0.0f;
        }

        @Override // q2.n
        public float b(float velocity, float decayOffset) {
            int iO = this.f62336a.O() + this.f62336a.Q();
            if (iO == 0) {
                return 0.0f;
            }
            int firstVisiblePage = velocity < 0.0f ? this.f62336a.getFirstVisiblePage() + 1 : this.f62336a.getFirstVisiblePage();
            int iF = f40.k.f(Math.abs((f40.k.n(this.f62338c.a(firstVisiblePage, f40.k.n(((int) (decayOffset / iO)) + firstVisiblePage, 0, this.f62336a.N()), velocity, this.f62336a.O(), this.f62336a.Q()), 0, this.f62336a.N()) - firstVisiblePage) * iO) - iO, 0);
            return iF == 0 ? iF : iF * Math.signum(velocity);
        }

        public final InterfaceC3738f0 c() {
            return this.f62336a.I();
        }

        public final boolean d(float f11) {
            return (f11 == Float.POSITIVE_INFINITY || f11 == Float.NEGATIVE_INFINITY) ? false : true;
        }
    }

    public static final n a(AbstractC3745h1 abstractC3745h1, InterfaceC3724a1 interfaceC3724a1, z30.q<? super Float, ? super Float, ? super Float, Float> qVar) {
        return new a(abstractC3745h1, qVar, interfaceC3724a1);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0086 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float c(kotlin.AbstractC3745h1 r5, l6.u r6, float r7, float r8, float r9, float r10) {
        /*
            boolean r0 = e(r5, r8)
            y2.f0 r1 = r5.I()
            p2.y1 r1 = r1.getOrientation()
            p2.y1 r2 = kotlin.EnumC2622y1.Vertical
            if (r1 != r2) goto L11
            goto L1b
        L11:
            l6.u r1 = l6.u.Ltr
            if (r6 != r1) goto L16
            goto L1b
        L16:
            if (r0 != 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            y2.f0 r6 = r5.I()
            int r6 = r6.getPageSize()
            r1 = 0
            if (r6 != 0) goto L28
            r2 = r1
            goto L2e
        L28:
            float r2 = d(r5)
            float r6 = (float) r6
            float r2 = r2 / r6
        L2e:
            int r6 = (int) r2
            float r6 = (float) r6
            float r6 = r2 - r6
            l6.e r3 = r5.getDensity()
            int r8 = q2.f.a(r3, r8)
            q2.d$a r3 = q2.d.INSTANCE
            int r4 = r3.a()
            boolean r4 = q2.d.e(r8, r4)
            if (r4 == 0) goto L71
            float r6 = java.lang.Math.abs(r6)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L51
            if (r0 == 0) goto L86
            goto L7b
        L51:
            float r6 = java.lang.Math.abs(r2)
            float r5 = r5.T()
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 < 0) goto L64
            if (r0 == 0) goto L7b
            goto L86
        L64:
            float r5 = java.lang.Math.abs(r9)
            float r6 = java.lang.Math.abs(r10)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L7b
            goto L86
        L71:
            int r5 = r3.b()
            boolean r5 = q2.d.e(r8, r5)
            if (r5 == 0) goto L7c
        L7b:
            return r10
        L7c:
            int r5 = r3.c()
            boolean r5 = q2.d.e(r8, r5)
            if (r5 == 0) goto L87
        L86:
            return r9
        L87:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.g.c(y2.h1, l6.u, float, float, float, float):float");
    }

    private static final float d(AbstractC3745h1 abstractC3745h1) {
        return abstractC3745h1.I().getOrientation() == EnumC2622y1.Horizontal ? Float.intBitsToFloat((int) (abstractC3745h1.Z() >> 32)) : Float.intBitsToFloat((int) (abstractC3745h1.Z() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(AbstractC3745h1 abstractC3745h1, float f11) {
        boolean reverseLayout = abstractC3745h1.I().getReverseLayout();
        boolean z11 = (abstractC3745h1.b0() ? -f11 : d(abstractC3745h1)) > 0.0f;
        return (z11 && reverseLayout) || !(z11 || reverseLayout);
    }
}
