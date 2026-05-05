package com.google.android.gms.internal.measurement;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 extends w {
    protected l0() {
        this.f15736a.add(m0.ASSIGN);
        this.f15736a.add(m0.CONST);
        this.f15736a.add(m0.CREATE_ARRAY);
        this.f15736a.add(m0.CREATE_OBJECT);
        this.f15736a.add(m0.EXPRESSION_LIST);
        this.f15736a.add(m0.GET);
        this.f15736a.add(m0.GET_INDEX);
        this.f15736a.add(m0.GET_PROPERTY);
        this.f15736a.add(m0.NULL);
        this.f15736a.add(m0.SET_PROPERTY);
        this.f15736a.add(m0.TYPEOF);
        this.f15736a.add(m0.UNDEFINED);
        this.f15736a.add(m0.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.w
    public final p a(String str, t4 t4Var, List list) {
        String str2;
        m0 m0Var = m0.ADD;
        int iOrdinal = u5.e(str).ordinal();
        int i11 = 0;
        if (iOrdinal == 3) {
            u5.a(m0.ASSIGN.name(), 2, list);
            p pVarA = t4Var.a((p) list.get(0));
            if (!(pVarA instanceof t)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", pVarA.getClass().getCanonicalName()));
            }
            if (!t4Var.d(pVarA.e())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", pVarA.e()));
            }
            p pVarA2 = t4Var.a((p) list.get(1));
            t4Var.e(pVarA.e(), pVarA2);
            return pVarA2;
        }
        if (iOrdinal == 14) {
            u5.b(m0.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            while (i11 < list.size() - 1) {
                p pVarA3 = t4Var.a((p) list.get(i11));
                if (!(pVarA3 instanceof t)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", pVarA3.getClass().getCanonicalName()));
                }
                t4Var.g(pVarA3.e(), t4Var.a((p) list.get(i11 + 1)));
                i11 += 2;
            }
            return p.f15590w;
        }
        if (iOrdinal == 24) {
            u5.b(m0.EXPRESSION_LIST.name(), 1, list);
            p pVarA4 = p.f15590w;
            while (i11 < list.size()) {
                pVarA4 = t4Var.a((p) list.get(i11));
                if (pVarA4 instanceof h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i11++;
            }
            return pVarA4;
        }
        if (iOrdinal == 33) {
            u5.a(m0.GET.name(), 1, list);
            p pVarA5 = t4Var.a((p) list.get(0));
            if (pVarA5 instanceof t) {
                return t4Var.h(pVarA5.e());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", pVarA5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            u5.a(m0.NULL.name(), 0, list);
            return p.f15591z;
        }
        if (iOrdinal == 58) {
            u5.a(m0.SET_PROPERTY.name(), 3, list);
            p pVarA6 = t4Var.a((p) list.get(0));
            p pVarA7 = t4Var.a((p) list.get(1));
            p pVarA8 = t4Var.a((p) list.get(2));
            if (pVarA6 == p.f15590w || pVarA6 == p.f15591z) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", pVarA7.e(), pVarA6.e()));
            }
            if ((pVarA6 instanceof f) && (pVarA7 instanceof i)) {
                ((f) pVarA6).r(pVarA7.g().intValue(), pVarA8);
                return pVarA8;
            }
            if (!(pVarA6 instanceof l)) {
                return pVarA8;
            }
            ((l) pVarA6).c(pVarA7.e(), pVarA8);
            return pVarA8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new f();
            }
            f fVar = new f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p pVarA9 = t4Var.a((p) it.next());
                if (pVarA9 instanceof h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                fVar.r(i11, pVarA9);
                i11++;
            }
            return fVar;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new m();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            m mVar = new m();
            while (i11 < list.size() - 1) {
                p pVarA10 = t4Var.a((p) list.get(i11));
                p pVarA11 = t4Var.a((p) list.get(i11 + 1));
                if ((pVarA10 instanceof h) || (pVarA11 instanceof h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                mVar.c(pVarA10.e(), pVarA11);
                i11 += 2;
            }
            return mVar;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            u5.a(m0.GET_PROPERTY.name(), 2, list);
            p pVarA12 = t4Var.a((p) list.get(0));
            p pVarA13 = t4Var.a((p) list.get(1));
            if ((pVarA12 instanceof f) && u5.d(pVarA13)) {
                return ((f) pVarA12).q(pVarA13.g().intValue());
            }
            if (pVarA12 instanceof l) {
                return ((l) pVarA12).b(pVarA13.e());
            }
            if (pVarA12 instanceof t) {
                if ("length".equals(pVarA13.e())) {
                    return new i(Double.valueOf(pVarA12.e().length()));
                }
                if (u5.d(pVarA13) && pVarA13.g().doubleValue() < pVarA12.e().length()) {
                    return new t(String.valueOf(pVarA12.e().charAt(pVarA13.g().intValue())));
                }
            }
            return p.f15590w;
        }
        switch (iOrdinal) {
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                u5.a(m0.TYPEOF.name(), 1, list);
                p pVarA14 = t4Var.a((p) list.get(0));
                if (pVarA14 instanceof u) {
                    str2 = "undefined";
                } else if (pVarA14 instanceof g) {
                    str2 = "boolean";
                } else if (pVarA14 instanceof i) {
                    str2 = "number";
                } else if (pVarA14 instanceof t) {
                    str2 = "string";
                } else if (pVarA14 instanceof o) {
                    str2 = "function";
                } else {
                    if ((pVarA14 instanceof q) || (pVarA14 instanceof h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", pVarA14));
                    }
                    str2 = "object";
                }
                return new t(str2);
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                u5.a(m0.UNDEFINED.name(), 0, list);
                return p.f15590w;
            case 64:
                u5.b(m0.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    p pVarA15 = t4Var.a((p) it2.next());
                    if (!(pVarA15 instanceof t)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", pVarA15.getClass().getCanonicalName()));
                    }
                    t4Var.f(pVarA15.e(), p.f15590w);
                }
                return p.f15590w;
            default:
                return super.b(str);
        }
    }
}
