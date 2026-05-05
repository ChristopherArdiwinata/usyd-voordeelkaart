package kotlin;

import com.adyen.threeds2.R;
import cx.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2949n;
import kotlin.C2940i0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import pv.r;
import pv.w;
import z30.l;

/* JADX INFO: renamed from: sv.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Array.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\u001a%\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\t\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00000\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\"P\u0010\u001c\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"P\u0010\u001f\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"P\u0010\"\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001b\"P\u0010%\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001b\"P\u0010(\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001b\"P\u0010+\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u001b\"P\u0010.\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u001b\"P\u00101\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010\u001b\"P\u00103\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b2\u0010\u001b\"P\u00105\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b4\u0010\u001b\"P\u00108\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014j\u0002`\u00160\u0014j\u0002`\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010\u0019\u001a\u0004\b7\u0010\u001b¨\u00069"}, d2 = {"", "Lcx/x;", "array", "", "delimiter", "Lsv/n;", "z", "(Ljava/util/List;Ljava/lang/String;)Lsv/n;", "Lcom/google/protobuf/i;", "y", "(Ljava/util/List;Lcom/google/protobuf/i;)Lsv/n;", "arrays", "Lsv/q;", "i", "(Ljava/util/List;)Lsv/q;", "value", "list", "j", "(Lcx/x;Ljava/util/List;)Lsv/n;", "A", "Lkotlin/Function1;", "Lpv/r;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateDocument;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateFunction;", "a", "Lz30/l;", "q", "()Lz30/l;", "evaluateArray", "b", "w", "evaluateEqAny", "c", "x", "evaluateNotEqAny", "d", "r", "evaluateArrayContains", "e", "t", "evaluateArrayContainsAny", "f", "s", "evaluateArrayContainsAll", "g", "v", "evaluateArrayLength", "h", "getEvaluateArrayReverse", "evaluateArrayReverse", "getEvaluateJoin", "evaluateJoin", "u", "evaluateArrayGet", "k", "getEvaluateArrayConcat", "evaluateArrayConcat", "com.google.firebase-firebase-firestore"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2937h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69862a = new i(AbstractC2949n.INSTANCE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69863b = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69864c = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69865d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69866e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69867f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69868g = new g();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69869h = new C1068h();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69870i = new l() { // from class: sv.b
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C2937h.o((List) obj);
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69871j = new l() { // from class: sv.c
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C2937h.m((List) obj);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69872k = new l() { // from class: sv.d
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C2937h.k((List) obj);
        }
    };

    /* JADX INFO: renamed from: sv.h$a */
    /* JADX INFO: compiled from: Array.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f69873a;

        static {
            int[] iArr = new int[x.c.values().length];
            try {
                iArr[x.c.STRING_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x.c.BYTES_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x.c.NULL_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f69873a = iArr;
        }
    }

    /* JADX INFO: renamed from: sv.h$b */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.h$b$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f69874a;

            public a(List list) {
                this.f69874a = list;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                List<x> valuesList;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) ((l) this.f69874a.get(0)).invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) ((l) this.f69874a.get(1)).invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                x value2 = abstractC2949n2.getValue();
                List<x> valuesList2 = null;
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2942j0.f69913a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    valuesList = null;
                } else {
                    if (i11 != 2) {
                        return C2951o.f69932g;
                    }
                    valuesList = value.n0().getValuesList();
                }
                x.c cVarA02 = value2 != null ? value2.A0() : null;
                int i12 = cVarA02 == null ? -1 : C2942j0.f69913a[cVarA02.ordinal()];
                if (i12 != -1 && i12 != 1) {
                    if (i12 != 2) {
                        return C2951o.f69932g;
                    }
                    valuesList2 = value2.n0().getValuesList();
                }
                if (valuesList == null || valuesList2 == null) {
                    return AbstractC2949n.INSTANCE.g();
                }
                for (x xVar : valuesList) {
                    Iterator<x> it = valuesList2.iterator();
                    while (it.hasNext()) {
                        boolean zA = w.a.f62001a.a(xVar, it.next());
                        if (zA) {
                            return AbstractC2949n.INSTANCE.h();
                        }
                        if (zA) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                return AbstractC2949n.INSTANCE.e();
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params);
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.h$c */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.h$c$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f69875a;

            public a(List list) {
                this.f69875a = list;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                List<x> valuesList;
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) ((l) this.f69875a.get(0)).invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                x value = abstractC2949n.getValue();
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) ((l) this.f69875a.get(1)).invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                x value2 = abstractC2949n2.getValue();
                List<x> valuesList2 = null;
                x.c cVarA0 = value != null ? value.A0() : null;
                int i11 = cVarA0 == null ? -1 : C2942j0.f69913a[cVarA0.ordinal()];
                if (i11 == -1 || i11 == 1) {
                    valuesList = null;
                } else {
                    if (i11 != 2) {
                        return C2951o.f69932g;
                    }
                    valuesList = value.n0().getValuesList();
                }
                x.c cVarA02 = value2 != null ? value2.A0() : null;
                int i12 = cVarA02 == null ? -1 : C2942j0.f69913a[cVarA02.ordinal()];
                if (i12 != -1 && i12 != 1) {
                    if (i12 != 2) {
                        return C2951o.f69932g;
                    }
                    valuesList2 = value2.n0().getValuesList();
                }
                if (valuesList == null || valuesList2 == null) {
                    return AbstractC2949n.INSTANCE.g();
                }
                for (x xVar : valuesList2) {
                    Iterator<x> it = valuesList.iterator();
                    while (it.hasNext()) {
                        boolean zA = w.a.f62001a.a(it.next(), xVar);
                        if (zA) {
                            break;
                        }
                        if (zA) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    return AbstractC2949n.INSTANCE.e();
                }
                return AbstractC2949n.INSTANCE.h();
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params);
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.h$d */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.h$d$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69876a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f69877b;

            public a(l lVar, l lVar2) {
                this.f69876a = lVar;
                this.f69877b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69876a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69877b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        return AbstractC2949n.INSTANCE.g();
                    }
                    if (i11 != 2) {
                        return C2951o.f69932g;
                    }
                    List<x> valuesList = value.n0().getValuesList();
                    s.h(valuesList, "getValuesList(...)");
                    return value2 == null ? AbstractC2949n.INSTANCE.e() : C2937h.j(value2, valuesList);
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.h$e */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.h$e$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69878a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f69879b;

            public a(l lVar, l lVar2) {
                this.f69878a = lVar;
                this.f69879b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69878a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69879b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    x.c cVarA0 = value2 != null ? value2.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        return AbstractC2949n.INSTANCE.g();
                    }
                    if (i11 != 2) {
                        return C2951o.f69932g;
                    }
                    List<x> valuesList = value2.n0().getValuesList();
                    s.h(valuesList, "getValuesList(...)");
                    return value == null ? AbstractC2949n.INSTANCE.e() : C2937h.j(value, valuesList);
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.h$f */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.h$f$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69880a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f69881b;

            public a(l lVar, l lVar2) {
                this.f69880a = lVar;
                this.f69881b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69880a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69881b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    x.c cVarA0 = value2 != null ? value2.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == -1 || i11 == 1) {
                        return AbstractC2949n.INSTANCE.g();
                    }
                    if (i11 != 2) {
                        return C2951o.f69932g;
                    }
                    List<x> valuesList = value2.n0().getValuesList();
                    s.h(valuesList, "getValuesList(...)");
                    return value == null ? AbstractC2949n.INSTANCE.e() : C2937h.A(value, valuesList);
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 2) {
                return new a(params.get(0), params.get(1));
            }
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.h$g */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.h$g$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69882a;

            public a(l lVar) {
                this.f69882a = lVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                try {
                    x value = ((AbstractC2949n) this.f69882a.invoke(input)).getValue();
                    if (value == null) {
                        return AbstractC2949n.INSTANCE.g();
                    }
                    x.c cVarA0 = value.A0();
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == 1) {
                        return AbstractC2949n.INSTANCE.g();
                    }
                    if (i11 != 2) {
                        return C2951o.f69932g;
                    }
                    List<x> valuesList = value.n0().getValuesList();
                    s.h(valuesList, "getValuesList(...)");
                    return AbstractC2949n.INSTANCE.j(valuesList.size());
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0));
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1068h implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.h$h$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69883a;

            public a(l lVar) {
                this.f69883a = lVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                try {
                    x value = ((AbstractC2949n) this.f69883a.invoke(input)).getValue();
                    if (value == null) {
                        return AbstractC2949n.INSTANCE.g();
                    }
                    x.c cVarA0 = value.A0();
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 == 1) {
                        return AbstractC2949n.INSTANCE.g();
                    }
                    if (i11 != 2) {
                        return C2951o.f69932g;
                    }
                    List<x> valuesList = value.n0().getValuesList();
                    s.h(valuesList, "getValuesList(...)");
                    return AbstractC2949n.INSTANCE.o(w.E(u.R0(valuesList)));
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0));
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.h$i */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2949n.Companion f69884a;

        /* JADX INFO: renamed from: sv.h$i$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f69885a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC2949n.Companion f69886b;

            public a(List list, AbstractC2949n.Companion companion) {
                this.f69885a = list;
                this.f69886b = companion;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                List list = this.f69885a;
                ArrayList arrayList = new ArrayList(u.y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((AbstractC2949n) ((l) it.next()).invoke(input));
                }
                try {
                    ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        x value = ((AbstractC2949n) it2.next()).getValue();
                        if (value == null) {
                            return C2951o.f69932g;
                        }
                        arrayList2.add(value);
                    }
                    return this.f69886b.i(arrayList2);
                } catch (Exception unused) {
                    return C2951o.f69932g;
                }
            }
        }

        public i(AbstractC2949n.Companion companion) {
            this.f69884a = companion;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            return new a(params, this.f69884a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n A(x xVar, List<x> list) {
        Iterator<x> it = list.iterator();
        while (it.hasNext()) {
            boolean zA = w.a.f62001a.a(xVar, it.next());
            if (zA) {
                return AbstractC2949n.INSTANCE.e();
            }
            if (zA) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return AbstractC2949n.INSTANCE.h();
    }

    public static final EvaluateResultValue i(List<? extends List<x>> arrays) {
        s.i(arrays, "arrays");
        return AbstractC2949n.INSTANCE.o(w.E(u.A(arrays)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n j(x xVar, List<x> list) {
        Iterator<x> it = list.iterator();
        while (it.hasNext()) {
            boolean zA = w.a.f62001a.a(xVar, it.next());
            if (zA) {
                return AbstractC2949n.INSTANCE.h();
            }
            if (zA) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return AbstractC2949n.INSTANCE.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l k(final List params) {
        s.i(params, "params");
        return new l() { // from class: sv.f
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2937h.l(params, (r) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n l(List list, r input) {
        s.i(input, "input");
        if (list.size() < 2) {
            throw vv.b.a("Function should have at least 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            AbstractC2949n abstractC2949n = (AbstractC2949n) ((l) it.next()).invoke(input);
            if (abstractC2949n instanceof EvaluateResultValue) {
                EvaluateResultValue evaluateResultValue = (EvaluateResultValue) abstractC2949n;
                x value = evaluateResultValue.getValue();
                if (value == null || !value.B0()) {
                    x value2 = evaluateResultValue.getValue();
                    if (value2 == null || !value2.F0()) {
                        return C2951o.f69932g;
                    }
                } else {
                    List<x> valuesList = evaluateResultValue.getValue().n0().getValuesList();
                    s.h(valuesList, "getValuesList(...)");
                    arrayList.add(valuesList);
                }
            } else if (!s.e(abstractC2949n, C2953p.f69938g)) {
                C2951o c2951o = C2951o.f69932g;
                if (s.e(abstractC2949n, c2951o)) {
                    return c2951o;
                }
                throw new NoWhenBranchMatchedException();
            }
            z11 = true;
        }
        return z11 ? AbstractC2949n.INSTANCE.g() : i(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l m(final List params) {
        s.i(params, "params");
        return new l() { // from class: sv.e
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2937h.n(params, (r) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n n(List list, r input) {
        x value;
        cx.a aVarN0;
        s.i(input, "input");
        if (list.size() != 2) {
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        AbstractC2949n abstractC2949n = (AbstractC2949n) ((l) list.get(0)).invoke(input);
        x value2 = abstractC2949n.getValue();
        List<x> valuesList = (value2 == null || !value2.B0() || (value = abstractC2949n.getValue()) == null || (aVarN0 = value.n0()) == null) ? null : aVarN0.getValuesList();
        AbstractC2949n abstractC2949n2 = (AbstractC2949n) ((l) list.get(1)).invoke(input);
        x value3 = abstractC2949n2.getValue();
        if (value3 == null || !value3.D0()) {
            return C2951o.f69932g;
        }
        x value4 = abstractC2949n2.getValue();
        Long lValueOf = value4 != null ? Long.valueOf(value4.v0()) : null;
        if (valuesList == null) {
            return C2953p.f69938g;
        }
        s.f(lValueOf);
        long jLongValue = lValueOf.longValue();
        if (jLongValue >= valuesList.size() || jLongValue < (-valuesList.size())) {
            return C2953p.f69938g;
        }
        if (jLongValue < 0) {
            jLongValue += (long) valuesList.size();
        }
        AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
        x xVar = valuesList.get((int) jLongValue);
        s.h(xVar, "get(...)");
        return companion.o(xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l o(final List params) {
        s.i(params, "params");
        return new l() { // from class: sv.g
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2937h.p(params, (r) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n p(List list, r input) {
        s.i(input, "input");
        if (list.size() != 2) {
            throw vv.b.a("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        boolean z11 = false;
        AbstractC2949n abstractC2949n = (AbstractC2949n) ((l) list.get(0)).invoke(input);
        if (abstractC2949n instanceof C2951o) {
            return C2951o.f69932g;
        }
        if (abstractC2949n instanceof C2953p) {
            return C2951o.f69932g;
        }
        AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
        if (s.e(abstractC2949n, companion.g())) {
            z11 = true;
        } else {
            x value = abstractC2949n.getValue();
            if ((value != null ? value.A0() : null) != x.c.ARRAY_VALUE) {
                return C2951o.f69932g;
            }
        }
        AbstractC2949n abstractC2949n2 = (AbstractC2949n) ((l) list.get(1)).invoke(input);
        if (abstractC2949n2 instanceof C2951o) {
            return C2951o.f69932g;
        }
        if (abstractC2949n2 instanceof C2953p) {
            return C2951o.f69932g;
        }
        if (s.e(abstractC2949n2, companion.g())) {
            return companion.g();
        }
        x value2 = abstractC2949n2.getValue();
        x.c cVarA0 = value2 != null ? value2.A0() : null;
        int i11 = cVarA0 == null ? -1 : a.f69873a[cVarA0.ordinal()];
        if (i11 == 1) {
            if (z11) {
                return companion.g();
            }
            x value3 = abstractC2949n.getValue();
            cx.a aVarN0 = value3 != null ? value3.n0() : null;
            s.f(aVarN0);
            List<x> valuesList = aVarN0.getValuesList();
            s.h(valuesList, "getValuesList(...)");
            x value4 = abstractC2949n2.getValue();
            String strY0 = value4 != null ? value4.y0() : null;
            s.f(strY0);
            return z(valuesList, strY0);
        }
        if (i11 != 2) {
            return C2951o.f69932g;
        }
        if (z11) {
            return companion.g();
        }
        x value5 = abstractC2949n.getValue();
        cx.a aVarN02 = value5 != null ? value5.n0() : null;
        s.f(aVarN02);
        List<x> valuesList2 = aVarN02.getValuesList();
        s.h(valuesList2, "getValuesList(...)");
        x value6 = abstractC2949n2.getValue();
        com.google.protobuf.i iVarP0 = value6 != null ? value6.p0() : null;
        s.f(iVarP0);
        return y(valuesList2, iVarP0);
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> q() {
        return f69862a;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> r() {
        return f69865d;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> s() {
        return f69867f;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> t() {
        return f69866e;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> u() {
        return f69871j;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> v() {
        return f69868g;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> w() {
        return f69863b;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> x() {
        return f69864c;
    }

    private static final AbstractC2949n y(List<x> list, com.google.protobuf.i iVar) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        boolean z11 = true;
        for (int i11 = 0; i11 < size; i11++) {
            x.c cVarA0 = list.get(i11).A0();
            int i12 = cVarA0 == null ? -1 : a.f69873a[cVarA0.ordinal()];
            if (i12 == 2) {
                if (!z11) {
                    for (Byte b11 : iVar) {
                        s.f(b11);
                        arrayList.add(b11);
                    }
                }
                com.google.protobuf.i iVarP0 = list.get(i11).p0();
                s.h(iVarP0, "getBytesValue(...)");
                for (Byte b12 : iVarP0) {
                    s.f(b12);
                    arrayList.add(b12);
                }
                z11 = false;
            } else if (i12 != 3) {
                return C2951o.f69932g;
            }
        }
        return AbstractC2949n.INSTANCE.o(w.L(u.e1(arrayList)));
    }

    private static final AbstractC2949n z(List<x> list, String str) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        boolean z11 = true;
        for (int i11 = 0; i11 < size; i11++) {
            x xVar = list.get(i11);
            x.c cVarA0 = xVar.A0();
            int i12 = cVarA0 == null ? -1 : a.f69873a[cVarA0.ordinal()];
            if (i12 == 1) {
                if (!z11) {
                    sb2.append(str);
                }
                sb2.append(xVar.y0());
                z11 = false;
            } else if (i12 != 3) {
                return C2951o.f69932g;
            }
        }
        AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return companion.l(string);
    }
}
