package kotlin;

import com.adyen.threeds2.R;
import cx.x;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pv.r;
import pv.w;
import s30.c;
import z30.l;

/* JADX INFO: renamed from: sv.e0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: Maps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\"P\u0010\n\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"P\u0010\r\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00040\u0000j\u0002`\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lkotlin/Function1;", "", "Lpv/r;", "Lsv/n;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateDocument;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateFunction;", "a", "Lz30/l;", "f", "()Lz30/l;", "evaluateMapGet", "b", "e", "evaluateMap", "com.google.firebase-firebase-firestore"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2932e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69725a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69726b = new l() { // from class: sv.c0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C2932e0.c((List) obj);
        }
    };

    /* JADX INFO: renamed from: sv.e0$a */
    /* JADX INFO: compiled from: Maps.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f69727a;

        static {
            int[] iArr = new int[x.c.values().length];
            try {
                iArr[x.c.STRING_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f69727a = iArr;
        }
    }

    /* JADX INFO: renamed from: sv.e0$b */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.e0$b$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69728a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f69729b;

            public a(l lVar, l lVar2) {
                this.f69728a = lVar;
                this.f69729b = lVar2;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69728a.invoke(input);
                if (abstractC2949n.getIsError()) {
                    return C2951o.f69932g;
                }
                AbstractC2949n abstractC2949n2 = (AbstractC2949n) this.f69729b.invoke(input);
                if (abstractC2949n2.getIsError()) {
                    return C2951o.f69932g;
                }
                try {
                    x value = abstractC2949n.getValue();
                    x value2 = abstractC2949n2.getValue();
                    Map<String, x> mapD0 = (value == null || !w.R(value) || w.X(value)) ? null : value.w0().d0();
                    x.c cVarA0 = value2 != null ? value2.A0() : null;
                    if ((cVarA0 == null ? -1 : a.f69727a[cVarA0.ordinal()]) != 1) {
                        return C2951o.f69932g;
                    }
                    x xVar = mapD0 != null ? mapD0.get(value2.y0()) : null;
                    return xVar == null ? C2953p.f69938g : new EvaluateResultValue(xVar);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final l c(final List params) {
        s.i(params, "params");
        if (params.size() % 2 == 0) {
            return new l() { // from class: sv.d0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2932e0.d(params, (r) obj);
                }
            };
        }
        throw vv.b.a("Function should have even number of params, but %d were given.", Integer.valueOf(params.size()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n d(List list, r input) {
        s.i(input, "input");
        HashMap map = new HashMap(list.size() / 2);
        int i11 = 0;
        int iC = c.c(0, list.size() - 1, 2);
        if (iC >= 0) {
            while (true) {
                x value = ((AbstractC2949n) ((l) list.get(i11)).invoke(input)).getValue();
                if (value != null) {
                    if (!value.H0()) {
                        return C2951o.f69932g;
                    }
                    x value2 = ((AbstractC2949n) ((l) list.get(i11 + 1)).invoke(input)).getValue();
                    if (value2 != null) {
                        String strY0 = value.y0();
                        s.h(strY0, "getStringValue(...)");
                        if (map.put(strY0, value2) == null) {
                            if (i11 == iC) {
                                break;
                            }
                            i11 += 2;
                        } else {
                            return C2951o.f69932g;
                        }
                    } else {
                        return C2951o.f69932g;
                    }
                } else {
                    return C2951o.f69932g;
                }
            }
        }
        return new EvaluateResultValue(w.I(map));
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> e() {
        return f69726b;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f() {
        return f69725a;
    }
}
