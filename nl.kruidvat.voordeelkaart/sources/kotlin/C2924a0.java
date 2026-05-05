package kotlin;

import com.adyen.threeds2.R;
import cx.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2949n;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import pv.r;
import pv.w;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: sv.a0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: Logical.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\"P\u0010\n\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"P\u0010\r\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t\"P\u0010\u0010\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\t\"P\u0010\u0013\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"P\u0010\u0016\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\t\"P\u0010\u0019\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\t\"P\u0010\u001c\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u001b\u0010\t\"P\u0010\u001f\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u001e\u0010\t\"P\u0010\"\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u0007\u001a\u0004\b!\u0010\t\"P\u0010%\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010\t¨\u0006&"}, d2 = {"Lkotlin/Function1;", "", "Lpv/r;", "Lsv/n;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateDocument;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateFunction;", "a", "Lz30/l;", "q", "()Lz30/l;", "evaluateAnd", "b", "y", "evaluateOr", "c", "z", "evaluateXor", "d", "r", "evaluateCond", "e", "w", "evaluateLogicalMaximum", "f", "x", "evaluateLogicalMinimum", "g", "s", "evaluateIsNaN", "h", "t", "evaluateIsNotNaN", "i", "v", "evaluateIsNull", "j", "u", "evaluateIsNotNull", "com.google.firebase-firebase-firestore"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2924a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69687a = new l() { // from class: sv.s
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C2924a0.i((List) obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69688b = new l() { // from class: sv.t
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C2924a0.o((List) obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69689c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69690d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69691e = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69692f = new i();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69696j;

    /* JADX INFO: renamed from: sv.a0$a */
    /* JADX INFO: compiled from: Logical.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f69697a;

        static {
            int[] iArr = new int[x.c.values().length];
            try {
                iArr[x.c.NULL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x.c.BOOLEAN_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f69697a = iArr;
        }
    }

    /* JADX INFO: renamed from: sv.a0$b */
    /* JADX INFO: compiled from: Logical.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<x, x, x> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f69698a = new b();

        b() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x invoke(x xVar, x b11) {
            int iIntValue;
            s.i(b11, "b");
            return (xVar != null && ((iIntValue = ((Number) ((p) w.a.f62001a.b()).invoke(xVar, b11)).intValue()) == 0 || iIntValue > 0)) ? xVar : b11;
        }
    }

    /* JADX INFO: renamed from: sv.a0$c */
    /* JADX INFO: compiled from: Logical.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements p<x, x, x> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f69699a = new c();

        c() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x invoke(x xVar, x b11) {
            int iIntValue;
            s.i(b11, "b");
            return (xVar != null && ((iIntValue = ((Number) ((p) w.a.f62001a.b()).invoke(xVar, b11)).intValue()) == 0 || iIntValue <= 0)) ? xVar : b11;
        }
    }

    /* JADX INFO: renamed from: sv.a0$d */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69701b;

        /* JADX INFO: renamed from: sv.a0$d$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69702a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69703b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69704c;

            public a(l lVar, x.c cVar, x.c cVar2) {
                this.f69702a = lVar;
                this.f69703b = cVar;
                this.f69704c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69702a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69703b) {
                    try {
                        value.v0();
                        return AbstractC2949n.INSTANCE.e();
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69704c) {
                    return C2951o.f69932g;
                }
                try {
                    return AbstractC2949n.INSTANCE.b(Double.isNaN(value.r0()));
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public d(x.c cVar, x.c cVar2) {
            this.f69700a = cVar;
            this.f69701b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69700a, this.f69701b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a0$e */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x.c f69706b;

        /* JADX INFO: renamed from: sv.a0$e$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69707a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69708b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.c f69709c;

            public a(l lVar, x.c cVar, x.c cVar2) {
                this.f69707a = lVar;
                this.f69708b = cVar;
                this.f69709c = cVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69707a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2948m0.f69924a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    return AbstractC2949n.INSTANCE.g();
                }
                if (cVarA0 == this.f69708b) {
                    try {
                        value.v0();
                        return AbstractC2949n.INSTANCE.h();
                    } catch (Exception unused) {
                        return C2951o.f69932g;
                    }
                }
                if (cVarA0 != this.f69709c) {
                    return C2951o.f69932g;
                }
                try {
                    return AbstractC2949n.INSTANCE.b(!Double.isNaN(value.r0()));
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public e(x.c cVar, x.c cVar2) {
            this.f69705a = cVar;
            this.f69706b = cVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69705a, this.f69706b);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a0$f */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a0$f$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69710a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f69711b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f69712c;

            /* JADX INFO: renamed from: sv.a0$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1062a implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69713a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69714b;

                public C1062a(l lVar, r rVar) {
                    this.f69713a = lVar;
                    this.f69714b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69713a.invoke(this.f69714b);
                }
            }

            /* JADX INFO: renamed from: sv.a0$f$a$b */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class b implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69715a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69716b;

                public b(l lVar, r rVar) {
                    this.f69715a = lVar;
                    this.f69716b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69715a.invoke(this.f69716b);
                }
            }

            /* JADX INFO: renamed from: sv.a0$f$a$c */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class c implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69717a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69718b;

                public c(l lVar, r rVar) {
                    this.f69717a = lVar;
                    this.f69718b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69717a.invoke(this.f69718b);
                }
            }

            public a(l lVar, l lVar2, l lVar3) {
                this.f69710a = lVar;
                this.f69711b = lVar2;
                this.f69712c = lVar3;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                l lVar = this.f69710a;
                l lVar2 = this.f69711b;
                l lVar3 = this.f69712c;
                try {
                    C1062a c1062a = new C1062a(lVar, input);
                    b bVar = new b(lVar2, input);
                    c cVar = new c(lVar3, input);
                    AbstractC2949n abstractC2949nInvoke = c1062a.invoke();
                    if (abstractC2949nInvoke.getIsError()) {
                        return C2951o.f69932g;
                    }
                    x value = abstractC2949nInvoke.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : a.f69697a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        return cVar.invoke();
                    }
                    if (i11 != 2) {
                        return C2951o.f69932g;
                    }
                    return value.o0() ? bVar.invoke() : cVar.invoke();
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 3) {
                return new a(params.get(0), params.get(1), params.get(2));
            }
            throw vv.b.a("Function should have exactly 3 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.a0$g */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a0$g$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f69719a;

            public a(List list) {
                this.f69719a = list;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                int size = this.f69719a.size();
                boolean[] zArr = new boolean[size];
                boolean z11 = false;
                int i11 = 0;
                for (Object obj : this.f69719a) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        u.x();
                    }
                    AbstractC2949n abstractC2949n = (AbstractC2949n) ((l) obj).invoke(input);
                    if (abstractC2949n.getIsError()) {
                        return C2951o.f69932g;
                    }
                    x value = abstractC2949n.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i13 = cVarA0 == null ? -1 : C2950n0.f69931a[cVarA0.ordinal()];
                    if (i13 == -1 || i13 == 1) {
                        z11 = true;
                    } else {
                        if (i13 != 2) {
                            return C2951o.f69932g;
                        }
                        zArr[i11] = value.o0();
                    }
                    i11 = i12;
                }
                if (z11) {
                    return AbstractC2949n.INSTANCE.g();
                }
                try {
                    AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
                    Boolean boolValueOf = Boolean.FALSE;
                    for (int i14 = 0; i14 < size; i14++) {
                        boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() ^ zArr[i14]);
                    }
                    return companion.b(boolValueOf.booleanValue());
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            return new a(params);
        }
    }

    /* JADX INFO: renamed from: sv.a0$h */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a0$h$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f69720a;

            public a(List list) {
                this.f69720a = list;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                List list = this.f69720a;
                ArrayList<AbstractC2949n> arrayList = new ArrayList(u.y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((AbstractC2949n) ((l) it.next()).invoke(input));
                }
                try {
                    if (arrayList.size() < 2) {
                        return C2951o.f69932g;
                    }
                    b bVar = b.f69698a;
                    x xVarInvoke = null;
                    for (AbstractC2949n abstractC2949n : arrayList) {
                        if (abstractC2949n.getIsError()) {
                            return C2951o.f69932g;
                        }
                        x value = abstractC2949n.getValue();
                        x.c cVarA0 = value != null ? value.A0() : null;
                        int i11 = cVarA0 == null ? -1 : a.f69697a[cVarA0.ordinal()];
                        if (i11 != -1 && i11 != 1) {
                            xVarInvoke = bVar.invoke(xVarInvoke, value);
                        }
                    }
                    return xVarInvoke == null ? AbstractC2949n.INSTANCE.g() : AbstractC2949n.INSTANCE.o(xVarInvoke);
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            return new a(params);
        }
    }

    /* JADX INFO: renamed from: sv.a0$i */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.a0$i$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f69721a;

            public a(List list) {
                this.f69721a = list;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                List list = this.f69721a;
                ArrayList<AbstractC2949n> arrayList = new ArrayList(u.y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((AbstractC2949n) ((l) it.next()).invoke(input));
                }
                try {
                    if (arrayList.size() < 2) {
                        return C2951o.f69932g;
                    }
                    c cVar = c.f69699a;
                    x xVarInvoke = null;
                    for (AbstractC2949n abstractC2949n : arrayList) {
                        if (abstractC2949n.getIsError()) {
                            return C2951o.f69932g;
                        }
                        x value = abstractC2949n.getValue();
                        x.c cVarA0 = value != null ? value.A0() : null;
                        int i11 = cVarA0 == null ? -1 : a.f69697a[cVarA0.ordinal()];
                        if (i11 != -1 && i11 != 1) {
                            xVarInvoke = cVar.invoke(xVarInvoke, value);
                        }
                    }
                    return xVarInvoke == null ? AbstractC2949n.INSTANCE.g() : AbstractC2949n.INSTANCE.o(xVarInvoke);
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            return new a(params);
        }
    }

    static {
        x.c cVar = x.c.INTEGER_VALUE;
        x.c cVar2 = x.c.DOUBLE_VALUE;
        f69693g = new d(cVar, cVar2);
        f69694h = new e(cVar, cVar2);
        f69695i = new l() { // from class: sv.u
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2924a0.m((List) obj);
            }
        };
        f69696j = new l() { // from class: sv.v
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2924a0.k((List) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l i(final List params) {
        s.i(params, "params");
        return new l() { // from class: sv.x
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2924a0.j(params, (r) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n j(List<? extends l<? super r, ? extends AbstractC2949n>> list, r rVar) {
        Iterator<? extends l<? super r, ? extends AbstractC2949n>> it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            AbstractC2949n abstractC2949nInvoke = it.next().invoke(rVar);
            if (abstractC2949nInvoke.getIsError()) {
                return C2951o.f69932g;
            }
            x value = abstractC2949nInvoke.getValue();
            x.c cVarA0 = value != null ? value.A0() : null;
            int i11 = cVarA0 == null ? -1 : a.f69697a[cVarA0.ordinal()];
            if (i11 == -1 || i11 == 1) {
                z11 = true;
            } else {
                if (i11 != 2) {
                    return C2951o.f69932g;
                }
                if (!value.o0()) {
                    return AbstractC2949n.INSTANCE.e();
                }
            }
        }
        AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
        return z11 ? companion.g() : companion.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l k(List params) {
        s.i(params, "params");
        if (params.size() != 1) {
            throw vv.b.a("IsNotNull function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
        final l lVar = (l) params.get(0);
        return new l() { // from class: sv.y
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2924a0.l(lVar, (r) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n l(l<? super r, ? extends AbstractC2949n> lVar, r rVar) {
        return lVar.invoke(rVar).getValue() == null ? C2951o.f69932g : AbstractC2949n.INSTANCE.b(!r0.F0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l m(List params) {
        s.i(params, "params");
        if (params.size() != 1) {
            throw vv.b.a("IsNull function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
        final l lVar = (l) params.get(0);
        return new l() { // from class: sv.z
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2924a0.n(lVar, (r) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n n(l<? super r, ? extends AbstractC2949n> lVar, r rVar) {
        x value = lVar.invoke(rVar).getValue();
        return value == null ? C2951o.f69932g : AbstractC2949n.INSTANCE.b(value.F0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l o(final List params) {
        s.i(params, "params");
        return new l() { // from class: sv.w
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2924a0.p(params, (r) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n p(List<? extends l<? super r, ? extends AbstractC2949n>> list, r rVar) {
        Iterator<? extends l<? super r, ? extends AbstractC2949n>> it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            AbstractC2949n abstractC2949nInvoke = it.next().invoke(rVar);
            if (abstractC2949nInvoke.getIsError()) {
                return C2951o.f69932g;
            }
            x value = abstractC2949nInvoke.getValue();
            x.c cVarA0 = value != null ? value.A0() : null;
            int i11 = cVarA0 == null ? -1 : a.f69697a[cVarA0.ordinal()];
            if (i11 == -1 || i11 == 1) {
                z11 = true;
            } else {
                if (i11 != 2) {
                    return C2951o.f69932g;
                }
                if (value.o0()) {
                    return AbstractC2949n.INSTANCE.h();
                }
            }
        }
        AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
        return z11 ? companion.g() : companion.e();
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> q() {
        return f69687a;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> r() {
        return f69690d;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> s() {
        return f69693g;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> t() {
        return f69694h;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> u() {
        return f69696j;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> v() {
        return f69695i;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> w() {
        return f69691e;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> x() {
        return f69692f;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> y() {
        return f69688b;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> z() {
        return f69689c;
    }
}
