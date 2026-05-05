package kotlin;

import com.adyen.threeds2.R;
import cx.x;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.AbstractC2949n;
import kotlin.C2940i0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import pv.r;

/* JADX INFO: renamed from: sv.a, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: Arithmetic.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b)\"P\u0010\t\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"P\u0010\u000b\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\n\u0010\b\"P\u0010\r\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\f\u0010\b\"P\u0010\u000f\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000e\u0010\b\"P\u0010\u0011\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0010\u0010\b\"P\u0010\u0013\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0012\u0010\b\"P\u0010\u0015\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0014\u0010\b\"P\u0010\u0017\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0016\u0010\b\"P\u0010\u001a\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\b\"P\u0010\u001d\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001c\u0010\b\"P\u0010 \u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001f\u0010\b\"P\u0010#\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010\b\"P\u0010&\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u0007\u001a\u0004\b%\u0010\b\"P\u0010)\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010\b\"P\u0010+\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010\u0007\u001a\u0004\b\u0018\u0010\b\"P\u0010-\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010\u0007\u001a\u0004\b\u001b\u0010\b¨\u0006."}, d2 = {"Lkotlin/Function1;", "", "Lpv/r;", "Lsv/n;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateDocument;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateFunction;", "a", "Lz30/l;", "()Lz30/l;", "evaluateAdd", "b", "evaluateCeil", "c", "evaluateDivide", "d", "evaluateFloor", "e", "evaluateMod", "f", "evaluateMultiply", "g", "evaluatePow", "h", "evaluateRound", "i", "getEvaluateRoundToPrecision", "evaluateRoundToPrecision", "j", "getEvaluateAbs", "evaluateAbs", "k", "getEvaluateExp", "evaluateExp", "l", "getEvaluateLn", "evaluateLn", "m", "getEvaluateLog", "evaluateLog", "n", "getEvaluateLog10", "evaluateLog10", "o", "evaluateSqrt", "p", "evaluateSubtract", "com.google.firebase-firebase-firestore"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2923a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69615a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69625k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69627m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69628n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f69630p;

    /* JADX INFO: renamed from: sv.a$a */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1061a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69631a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l f69632b;

            public C1061a(z30.l lVar, z30.l lVar2) {
                this.f69631a = lVar;
                this.f69632b = lVar2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:81:0x0112, code lost:
            
                if (r3 < 0.0d) goto L82;
             */
            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.AbstractC2949n invoke(pv.r r18) {
                /*
                    Method dump skipped, instruction units count: 598
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2923a.a.C1061a.invoke(pv.r):sv.n");
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new C1061a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$b */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69634b;

        /* JADX INFO: renamed from: sv.a$b$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69635a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69636b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69637c;

            public a(z30.l lVar, x.c cVar, x.c cVar2) {
                this.f69635a = lVar;
                this.f69636b = cVar;
                this.f69637c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69635a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69636b) {
                    try {
                        double dV0 = value.v0();
                        if (Math.exp(dV0) == Double.POSITIVE_INFINITY && dV0 != Double.POSITIVE_INFINITY) {
                            throw new Exception("exp(...) exponent overflow");
                        }
                        return AbstractC2949n.INSTANCE.c(Math.exp(dV0));
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69637c) {
                    return C2951o.f69932g;
                }
                try {
                    double dR0 = value.r0();
                    if (Math.exp(dR0) == Double.POSITIVE_INFINITY && dR0 != Double.POSITIVE_INFINITY) {
                        throw new Exception("exp(...) exponent overflow");
                    }
                    return AbstractC2949n.INSTANCE.c(Math.exp(dR0));
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public b(x.c cVar, x.c cVar2) {
            this.f69633a = cVar;
            this.f69634b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69633a, this.f69634b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$c */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69639b;

        /* JADX INFO: renamed from: sv.a$c$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69640a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69641b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69642c;

            public a(z30.l lVar, x.c cVar, x.c cVar2) {
                this.f69640a = lVar;
                this.f69641b = cVar;
                this.f69642c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69640a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69641b) {
                    try {
                        double dV0 = value.v0();
                        return dV0 <= 0.0d ? C2951o.f69932g : AbstractC2949n.INSTANCE.c(Math.log(dV0));
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69642c) {
                    return C2951o.f69932g;
                }
                try {
                    double dR0 = value.r0();
                    return dR0 <= 0.0d ? C2951o.f69932g : AbstractC2949n.INSTANCE.c(Math.log(dR0));
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public c(x.c cVar, x.c cVar2) {
            this.f69638a = cVar;
            this.f69639b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69638a, this.f69639b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$d */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a$d$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69643a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l f69644b;

            public a(z30.l lVar, z30.l lVar2) {
                this.f69643a = lVar;
                this.f69644b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                Object longValue;
                double value;
                double value2;
                AbstractC2949n.Companion companion;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69643a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69644b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value3 = abstractC2949n.getValue();
                    x value4 = abstractC2949n2.getValue();
                    Object longValue2 = null;
                    x.c cVarA0 = value3 != null ? value3.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        longValue = null;
                    } else if (i11 == 5) {
                        longValue = new LongValue(value3.v0());
                    } else {
                        if (i11 != 6) {
                            return C2951o.f69932g;
                        }
                        longValue = new DoubleValue(value3.r0());
                    }
                    x.c cVarA02 = value4 != null ? value4.A0() : null;
                    int i12 = cVarA02 == null ? -1 : C2940i0.a.f69911a[cVarA02.ordinal()];
                    if (i12 != -1 && i12 != 1) {
                        if (i12 == 5) {
                            longValue2 = new LongValue(value4.v0());
                        } else {
                            if (i12 != 6) {
                                return C2951o.f69932g;
                            }
                            longValue2 = new DoubleValue(value4.r0());
                        }
                    }
                    if (longValue != null && longValue2 != null) {
                        if (longValue instanceof LongValue) {
                            if (longValue2 instanceof LongValue) {
                                value = ((LongValue) longValue).getValue();
                                value2 = ((LongValue) longValue2).getValue();
                                if (value != Double.NEGATIVE_INFINITY) {
                                    if (value2 != Double.POSITIVE_INFINITY) {
                                        if (value2 > 0.0d && value > 0.0d && value2 != 1.0d) {
                                            companion = AbstractC2949n.INSTANCE;
                                            return companion.c(b40.a.c(value, value2));
                                        }
                                        return C2951o.f69932g;
                                    }
                                    return AbstractC2949n.INSTANCE.c(Double.NaN);
                                }
                                return AbstractC2949n.INSTANCE.c(Double.NaN);
                            }
                            if (!(longValue2 instanceof DoubleValue)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            value = ((LongValue) longValue).getValue();
                            value2 = ((DoubleValue) longValue2).getValue();
                            if (value == Double.NEGATIVE_INFINITY) {
                                return AbstractC2949n.INSTANCE.c(Double.NaN);
                            }
                            if (value2 == Double.POSITIVE_INFINITY) {
                                return AbstractC2949n.INSTANCE.c(Double.NaN);
                            }
                            if (value2 > 0.0d && value > 0.0d && value2 != 1.0d) {
                                companion = AbstractC2949n.INSTANCE;
                                return companion.c(b40.a.c(value, value2));
                            }
                            return C2951o.f69932g;
                        }
                        if (!(longValue instanceof DoubleValue)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (longValue2 instanceof DoubleValue) {
                            value = ((DoubleValue) longValue).getValue();
                            value2 = ((DoubleValue) longValue2).getValue();
                            if (value == Double.NEGATIVE_INFINITY) {
                                return AbstractC2949n.INSTANCE.c(Double.NaN);
                            }
                            if (value2 == Double.POSITIVE_INFINITY) {
                                return AbstractC2949n.INSTANCE.c(Double.NaN);
                            }
                            if (value2 > 0.0d && value > 0.0d && value2 != 1.0d) {
                                companion = AbstractC2949n.INSTANCE;
                                return companion.c(b40.a.c(value, value2));
                            }
                            return C2951o.f69932g;
                        }
                        if (!(longValue2 instanceof LongValue)) {
                            return C2951o.f69932g;
                        }
                        value = ((DoubleValue) longValue).getValue();
                        value2 = ((LongValue) longValue2).getValue();
                        if (value == Double.NEGATIVE_INFINITY) {
                            return AbstractC2949n.INSTANCE.c(Double.NaN);
                        }
                        if (value2 == Double.POSITIVE_INFINITY) {
                            return AbstractC2949n.INSTANCE.c(Double.NaN);
                        }
                        if (value2 > 0.0d && value > 0.0d && value2 != 1.0d) {
                            companion = AbstractC2949n.INSTANCE;
                            return companion.c(b40.a.c(value, value2));
                        }
                        return C2951o.f69932g;
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$e */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69646b;

        /* JADX INFO: renamed from: sv.a$e$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69647a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69648b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69649c;

            public a(z30.l lVar, x.c cVar, x.c cVar2) {
                this.f69647a = lVar;
                this.f69648b = cVar;
                this.f69649c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69647a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69648b) {
                    try {
                        double dV0 = value.v0();
                        return dV0 <= 0.0d ? C2951o.f69932g : AbstractC2949n.INSTANCE.c(Math.log10(dV0));
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69649c) {
                    return C2951o.f69932g;
                }
                try {
                    double dR0 = value.r0();
                    return dR0 <= 0.0d ? C2951o.f69932g : AbstractC2949n.INSTANCE.c(Math.log10(dR0));
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public e(x.c cVar, x.c cVar2) {
            this.f69645a = cVar;
            this.f69646b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69645a, this.f69646b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$f */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69651b;

        /* JADX INFO: renamed from: sv.a$f$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69652a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69653b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69654c;

            public a(z30.l lVar, x.c cVar, x.c cVar2) {
                this.f69652a = lVar;
                this.f69653b = cVar;
                this.f69654c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69652a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69653b) {
                    try {
                        double dV0 = value.v0();
                        return dV0 < 0.0d ? C2951o.f69932g : AbstractC2949n.INSTANCE.c(Math.sqrt(dV0));
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69654c) {
                    return C2951o.f69932g;
                }
                try {
                    double dR0 = value.r0();
                    return dR0 < 0.0d ? C2951o.f69932g : AbstractC2949n.INSTANCE.c(Math.sqrt(dR0));
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public f(x.c cVar, x.c cVar2) {
            this.f69650a = cVar;
            this.f69651b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69650a, this.f69651b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$g */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a$g$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69655a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l f69656b;

            public a(z30.l lVar, z30.l lVar2) {
                this.f69655a = lVar;
                this.f69656b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                Object longValue;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69655a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69656b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    Long lValueOf = null;
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        longValue = null;
                    } else if (i11 == 5) {
                        longValue = new LongValue(value.v0());
                    } else {
                        if (i11 != 6) {
                            return C2951o.f69932g;
                        }
                        longValue = new DoubleValue(value.r0());
                    }
                    x.c cVarA02 = value2 != null ? value2.A0() : null;
                    int i12 = cVarA02 == null ? -1 : C2940i0.a.f69911a[cVarA02.ordinal()];
                    if (i12 != -1 && i12 != 1) {
                        if (i12 == 5) {
                            lValueOf = Long.valueOf(value2.v0());
                        } else {
                            if (i12 != 6) {
                                return C2951o.f69932g;
                            }
                            lValueOf = Long.valueOf((long) value2.r0());
                        }
                    }
                    if (longValue != null && lValueOf != null) {
                        if (longValue instanceof LongValue) {
                            long value3 = ((LongValue) longValue).getValue();
                            long jLongValue = lValueOf.longValue();
                            if (jLongValue >= 0) {
                                return AbstractC2949n.INSTANCE.k(value3);
                            }
                            if ((-jLongValue) >= ((long) Math.floor(Math.log10(Math.abs(value3)))) + 1) {
                                return AbstractC2949n.INSTANCE.f();
                            }
                            long jPow = (long) Math.pow(10.0d, -jLongValue);
                            long j11 = value3 - (value3 % jPow);
                            return Math.abs(j11) < Math.abs(jPow / ((long) 2)) ? AbstractC2949n.INSTANCE.k(j11) : value3 < 0 ? value3 < (-9223372036854775807L) + jPow ? C2951o.f69932g : AbstractC2949n.INSTANCE.k(j11 - jPow) : value3 > Long.MAX_VALUE - jPow ? C2951o.f69932g : AbstractC2949n.INSTANCE.k(j11 + jPow);
                        }
                        if (!(longValue instanceof DoubleValue)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        double value4 = ((DoubleValue) longValue).getValue();
                        long jLongValue2 = lValueOf.longValue();
                        if (jLongValue2 >= 16 || Double.isInfinite(value4) || Double.isNaN(value4)) {
                            return AbstractC2949n.INSTANCE.c(value4);
                        }
                        if ((-jLongValue2) >= ((long) Math.floor(Math.log10(Math.abs(value4)))) + 1) {
                            return AbstractC2949n.INSTANCE.d();
                        }
                        BigDecimal scale = BigDecimal.valueOf(value4).setScale((int) jLongValue2, RoundingMode.HALF_UP);
                        s.h(scale, "setScale(...)");
                        double dDoubleValue = scale.doubleValue();
                        return (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) ? C2951o.f69932g : AbstractC2949n.INSTANCE.c(dDoubleValue);
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$h */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a$h$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69657a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l f69658b;

            public a(z30.l lVar, z30.l lVar2) {
                this.f69657a = lVar;
                this.f69658b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                Object longValue;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69657a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69658b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    Object longValue2 = null;
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        longValue = null;
                    } else if (i11 == 5) {
                        longValue = new LongValue(value.v0());
                    } else {
                        if (i11 != 6) {
                            return C2951o.f69932g;
                        }
                        longValue = new DoubleValue(value.r0());
                    }
                    x.c cVarA02 = value2 != null ? value2.A0() : null;
                    int i12 = cVarA02 == null ? -1 : C2940i0.a.f69911a[cVarA02.ordinal()];
                    if (i12 != -1 && i12 != 1) {
                        if (i12 == 5) {
                            longValue2 = new LongValue(value2.v0());
                        } else {
                            if (i12 != 6) {
                                return C2951o.f69932g;
                            }
                            longValue2 = new DoubleValue(value2.r0());
                        }
                    }
                    if (longValue != null && longValue2 != null) {
                        if (longValue instanceof LongValue) {
                            if (longValue2 instanceof LongValue) {
                                return AbstractC2949n.INSTANCE.k(ft.d.a(((LongValue) longValue).getValue(), ((LongValue) longValue2).getValue()));
                            }
                            if (longValue2 instanceof DoubleValue) {
                                return AbstractC2949n.INSTANCE.c(((LongValue) longValue).getValue() + ((DoubleValue) longValue2).getValue());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(longValue instanceof DoubleValue)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (longValue2 instanceof DoubleValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() + ((DoubleValue) longValue2).getValue());
                        }
                        if (longValue2 instanceof LongValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() + ((LongValue) longValue2).getValue());
                        }
                        return C2951o.f69932g;
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$i */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69660b;

        /* JADX INFO: renamed from: sv.a$i$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69662b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69663c;

            public a(z30.l lVar, x.c cVar, x.c cVar2) {
                this.f69661a = lVar;
                this.f69662b = cVar;
                this.f69663c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69661a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69662b) {
                    try {
                        return AbstractC2949n.INSTANCE.k(value.v0());
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69663c) {
                    return C2951o.f69932g;
                }
                try {
                    return AbstractC2949n.INSTANCE.c(Math.ceil(value.r0()));
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public i(x.c cVar, x.c cVar2) {
            this.f69659a = cVar;
            this.f69660b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69659a, this.f69660b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$j */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a$j$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69664a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l f69665b;

            public a(z30.l lVar, z30.l lVar2) {
                this.f69664a = lVar;
                this.f69665b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                Object longValue;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69664a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69665b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    Object longValue2 = null;
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        longValue = null;
                    } else if (i11 == 5) {
                        longValue = new LongValue(value.v0());
                    } else {
                        if (i11 != 6) {
                            return C2951o.f69932g;
                        }
                        longValue = new DoubleValue(value.r0());
                    }
                    x.c cVarA02 = value2 != null ? value2.A0() : null;
                    int i12 = cVarA02 == null ? -1 : C2940i0.a.f69911a[cVarA02.ordinal()];
                    if (i12 != -1 && i12 != 1) {
                        if (i12 == 5) {
                            longValue2 = new LongValue(value2.v0());
                        } else {
                            if (i12 != 6) {
                                return C2951o.f69932g;
                            }
                            longValue2 = new DoubleValue(value2.r0());
                        }
                    }
                    if (longValue != null && longValue2 != null) {
                        if (longValue instanceof LongValue) {
                            if (longValue2 instanceof LongValue) {
                                return AbstractC2949n.INSTANCE.k(((LongValue) longValue).getValue() / ((LongValue) longValue2).getValue());
                            }
                            if (longValue2 instanceof DoubleValue) {
                                return AbstractC2949n.INSTANCE.c(((LongValue) longValue).getValue() / ((DoubleValue) longValue2).getValue());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(longValue instanceof DoubleValue)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (longValue2 instanceof DoubleValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() / ((DoubleValue) longValue2).getValue());
                        }
                        if (longValue2 instanceof LongValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() / ((LongValue) longValue2).getValue());
                        }
                        return C2951o.f69932g;
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$k */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69667b;

        /* JADX INFO: renamed from: sv.a$k$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69668a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69669b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69670c;

            public a(z30.l lVar, x.c cVar, x.c cVar2) {
                this.f69668a = lVar;
                this.f69669b = cVar;
                this.f69670c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69668a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69669b) {
                    try {
                        return AbstractC2949n.INSTANCE.k(value.v0());
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69670c) {
                    return C2951o.f69932g;
                }
                try {
                    return AbstractC2949n.INSTANCE.c(Math.floor(value.r0()));
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public k(x.c cVar, x.c cVar2) {
            this.f69666a = cVar;
            this.f69667b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69666a, this.f69667b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$l */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a$l$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69671a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l f69672b;

            public a(z30.l lVar, z30.l lVar2) {
                this.f69671a = lVar;
                this.f69672b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                Object longValue;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69671a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69672b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    Object longValue2 = null;
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        longValue = null;
                    } else if (i11 == 5) {
                        longValue = new LongValue(value.v0());
                    } else {
                        if (i11 != 6) {
                            return C2951o.f69932g;
                        }
                        longValue = new DoubleValue(value.r0());
                    }
                    x.c cVarA02 = value2 != null ? value2.A0() : null;
                    int i12 = cVarA02 == null ? -1 : C2940i0.a.f69911a[cVarA02.ordinal()];
                    if (i12 != -1 && i12 != 1) {
                        if (i12 == 5) {
                            longValue2 = new LongValue(value2.v0());
                        } else {
                            if (i12 != 6) {
                                return C2951o.f69932g;
                            }
                            longValue2 = new DoubleValue(value2.r0());
                        }
                    }
                    if (longValue != null && longValue2 != null) {
                        if (longValue instanceof LongValue) {
                            if (longValue2 instanceof LongValue) {
                                return AbstractC2949n.INSTANCE.k(((LongValue) longValue).getValue() % ((LongValue) longValue2).getValue());
                            }
                            if (longValue2 instanceof DoubleValue) {
                                return AbstractC2949n.INSTANCE.c(((LongValue) longValue).getValue() % ((DoubleValue) longValue2).getValue());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(longValue instanceof DoubleValue)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (longValue2 instanceof DoubleValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() % ((DoubleValue) longValue2).getValue());
                        }
                        if (longValue2 instanceof LongValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() % ((LongValue) longValue2).getValue());
                        }
                        return C2951o.f69932g;
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$m */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a$m$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69673a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l f69674b;

            public a(z30.l lVar, z30.l lVar2) {
                this.f69673a = lVar;
                this.f69674b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                Object longValue;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69673a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69674b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    Object longValue2 = null;
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        longValue = null;
                    } else if (i11 == 5) {
                        longValue = new LongValue(value.v0());
                    } else {
                        if (i11 != 6) {
                            return C2951o.f69932g;
                        }
                        longValue = new DoubleValue(value.r0());
                    }
                    x.c cVarA02 = value2 != null ? value2.A0() : null;
                    int i12 = cVarA02 == null ? -1 : C2940i0.a.f69911a[cVarA02.ordinal()];
                    if (i12 != -1 && i12 != 1) {
                        if (i12 == 5) {
                            longValue2 = new LongValue(value2.v0());
                        } else {
                            if (i12 != 6) {
                                return C2951o.f69932g;
                            }
                            longValue2 = new DoubleValue(value2.r0());
                        }
                    }
                    if (longValue != null && longValue2 != null) {
                        if (longValue instanceof LongValue) {
                            if (longValue2 instanceof LongValue) {
                                return AbstractC2949n.INSTANCE.k(ft.d.b(((LongValue) longValue).getValue(), ((LongValue) longValue2).getValue()));
                            }
                            if (longValue2 instanceof DoubleValue) {
                                return AbstractC2949n.INSTANCE.c(((LongValue) longValue).getValue() * ((DoubleValue) longValue2).getValue());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(longValue instanceof DoubleValue)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (longValue2 instanceof DoubleValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() * ((DoubleValue) longValue2).getValue());
                        }
                        if (longValue2 instanceof LongValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() * ((LongValue) longValue2).getValue());
                        }
                        return C2951o.f69932g;
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$n */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69676b;

        /* JADX INFO: renamed from: sv.a$n$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69677a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69678b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69679c;

            public a(z30.l lVar, x.c cVar, x.c cVar2) {
                this.f69677a = lVar;
                this.f69678b = cVar;
                this.f69679c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69677a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = -1;
                int i12 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i12 == -1 || i12 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69678b) {
                    try {
                        return AbstractC2949n.INSTANCE.k(value.v0());
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69679c) {
                    return C2951o.f69932g;
                }
                try {
                    double dR0 = value.r0();
                    AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
                    if (!Double.isInfinite(dR0) && !Double.isNaN(dR0)) {
                        double d11 = dR0 % ((double) 1);
                        double d12 = dR0 - d11;
                        if (Math.abs(d11) >= 0.5d) {
                            if (dR0 >= 0.0d) {
                                i11 = 1;
                            }
                            dR0 = d12 + ((double) i11);
                        } else {
                            dR0 = d12;
                        }
                    }
                    return companion.c(dR0);
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public n(x.c cVar, x.c cVar2) {
            this.f69675a = cVar;
            this.f69676b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69675a, this.f69676b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$o */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69681b;

        /* JADX INFO: renamed from: sv.a$o$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69682a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69683b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69684c;

            public a(z30.l lVar, x.c cVar, x.c cVar2) {
                this.f69682a = lVar;
                this.f69683b = cVar;
                this.f69684c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69682a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 != this.f69683b) {
                    if (cVarA0 != this.f69684c) {
                        return C2951o.f69932g;
                    }
                    try {
                        return AbstractC2949n.INSTANCE.c(Math.abs(value.r0()));
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                try {
                    long jV0 = value.v0();
                    AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
                    if (jV0 != Long.MIN_VALUE) {
                        return companion.k(Math.abs(jV0));
                    }
                    throw new ArithmeticException("long overflow");
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public o(x.c cVar, x.c cVar2) {
            this.f69680a = cVar;
            this.f69681b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69680a, this.f69681b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a$p */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p implements z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a$p$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements z30.l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l f69685a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l f69686b;

            public a(z30.l lVar, z30.l lVar2) {
                this.f69685a = lVar;
                this.f69686b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                Object longValue;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69685a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69686b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    Object longValue2 = null;
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        longValue = null;
                    } else if (i11 == 5) {
                        longValue = new LongValue(value.v0());
                    } else {
                        if (i11 != 6) {
                            return C2951o.f69932g;
                        }
                        longValue = new DoubleValue(value.r0());
                    }
                    x.c cVarA02 = value2 != null ? value2.A0() : null;
                    int i12 = cVarA02 == null ? -1 : C2940i0.a.f69911a[cVarA02.ordinal()];
                    if (i12 != -1 && i12 != 1) {
                        if (i12 == 5) {
                            longValue2 = new LongValue(value2.v0());
                        } else {
                            if (i12 != 6) {
                                return C2951o.f69932g;
                            }
                            longValue2 = new DoubleValue(value2.r0());
                        }
                    }
                    if (longValue != null && longValue2 != null) {
                        if (longValue instanceof LongValue) {
                            if (longValue2 instanceof LongValue) {
                                return AbstractC2949n.INSTANCE.k(ft.d.c(((LongValue) longValue).getValue(), ((LongValue) longValue2).getValue()));
                            }
                            if (longValue2 instanceof DoubleValue) {
                                return AbstractC2949n.INSTANCE.c(((LongValue) longValue).getValue() - ((DoubleValue) longValue2).getValue());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(longValue instanceof DoubleValue)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (longValue2 instanceof DoubleValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() - ((DoubleValue) longValue2).getValue());
                        }
                        if (longValue2 instanceof LongValue) {
                            return AbstractC2949n.INSTANCE.c(((DoubleValue) longValue).getValue() - ((LongValue) longValue2).getValue());
                        }
                        return C2951o.f69932g;
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z30.l<r, AbstractC2949n> invoke(List<? extends z30.l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    static {
        x.c cVar = x.c.INTEGER_VALUE;
        x.c cVar2 = x.c.DOUBLE_VALUE;
        f69616b = new i(cVar, cVar2);
        f69617c = new j();
        f69618d = new k(cVar, cVar2);
        f69619e = new l();
        f69620f = new m();
        f69621g = new a();
        f69622h = new n(cVar, cVar2);
        f69623i = new g();
        f69624j = new o(cVar, cVar2);
        f69625k = new b(cVar, cVar2);
        f69626l = new c(cVar, cVar2);
        f69627m = new d();
        f69628n = new e(cVar, cVar2);
        f69629o = new f(cVar, cVar2);
        f69630p = new p();
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> a() {
        return f69615a;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> b() {
        return f69616b;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> c() {
        return f69617c;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> d() {
        return f69618d;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> e() {
        return f69619e;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> f() {
        return f69620f;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> g() {
        return f69621g;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> h() {
        return f69622h;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> i() {
        return f69629o;
    }

    public static final z30.l<List<? extends z30.l<? super r, ? extends AbstractC2949n>>, z30.l<r, AbstractC2949n>> j() {
        return f69630p;
    }
}
