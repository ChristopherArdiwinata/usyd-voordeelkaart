package n4;

import com.adyen.threeds2.R;
import h4.b0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SourceInformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\r\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "data", "Ln4/y;", "e", "(Ljava/lang/String;)Ln4/y;", "f", "Ln4/x;", "", "a", "(Ln4/x;)Z", "", "Ln4/u;", "c", "(Ln4/x;)Ljava/util/List;", "d", "Ln4/r;", "b", "g", "(Ljava/lang/String;)Ljava/lang/String;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {
    private static final boolean a(x xVar) {
        return xVar.getI() < xVar.getData().length() - 1 && Character.isLetter(xVar.getData().charAt(xVar.getI())) && xVar.getData().charAt(xVar.getI() + 1) == '(';
    }

    private static final List<r> b(x xVar) throws v {
        boolean z11;
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        while (!xVar.c() && !xVar.h(':')) {
            if (xVar.h('*')) {
                x.b(xVar, 0, 1, null);
                z11 = true;
            } else {
                z11 = false;
            }
            Integer numValueOf2 = !xVar.h('@') ? Integer.valueOf(xVar.j("@") + 1) : null;
            x.b(xVar, 0, 1, null);
            int iJ = xVar.j("L,:");
            if (xVar.h('L')) {
                x.b(xVar, 0, 1, null);
                numValueOf = Integer.valueOf(xVar.j(",:"));
            } else {
                numValueOf = null;
            }
            arrayList.add(new r(numValueOf2 != null ? numValueOf2.intValue() : -1, iJ, numValueOf != null ? numValueOf.intValue() : -1, z11));
            if (xVar.h(',')) {
                x.b(xVar, 0, 1, null);
            }
        }
        x.b(xVar, 0, 1, null);
        return arrayList;
    }

    private static final List<u> c(x xVar) throws v {
        String strG;
        xVar.a(2);
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        while (!xVar.c() && !xVar.h(')')) {
            if (xVar.h('!')) {
                x.b(xVar, 0, 1, null);
                String strK = xVar.k("!,)");
                if (strK.length() != 0) {
                    int i11 = Integer.parseInt(strK);
                    int i12 = 0;
                    while (i11 > 0) {
                        int size = arrayList.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size) {
                                arrayList.add(new u(i12, null, null, 6, null));
                                i11--;
                                break;
                            }
                            if (((u) arrayList.get(i13)).getSortedIndex() == i12) {
                                i12++;
                                break;
                            }
                            i13++;
                        }
                    }
                } else {
                    z11 = true;
                }
            } else {
                int iJ = xVar.j("!:,)");
                if (xVar.h(':')) {
                    x.b(xVar, 0, 1, null);
                    strG = g(xVar.k("!,)"));
                } else {
                    strG = null;
                }
                if (z11) {
                    int i14 = 0;
                    while (i14 < iJ) {
                        int size2 = arrayList.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size2) {
                                arrayList.add(new u(i14, null, null, 6, null));
                                break;
                            }
                            if (((u) arrayList.get(i15)).getSortedIndex() == i14) {
                                i14++;
                                break;
                            }
                            i15++;
                        }
                    }
                    z11 = false;
                }
                arrayList.add(new u(iJ, null, strG, 2, null));
            }
            if (xVar.h(',')) {
                x.b(xVar, 0, 1, null);
            }
        }
        xVar.e(')');
        x.b(xVar, 0, 1, null);
        return arrayList;
    }

    private static final List<u> d(x xVar) throws v {
        String strG;
        xVar.a(2);
        ArrayList arrayList = new ArrayList();
        while (!xVar.c() && !xVar.h(')')) {
            String strK = xVar.k(":,)");
            if (xVar.h(':')) {
                x.b(xVar, 0, 1, null);
                strG = g(xVar.k(",)"));
            } else {
                strG = null;
            }
            arrayList.add(new u(arrayList.size(), strK, strG));
            if (xVar.h(',')) {
                x.b(xVar, 0, 1, null);
            }
        }
        xVar.e(')');
        x.b(xVar, 0, 1, null);
        return arrayList;
    }

    public static final y e(String str) {
        if (str.length() == 0) {
            return null;
        }
        try {
            return f(str);
        } catch (v e11) {
            b0.a(e11.getMessage(), e11);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final n4.y f(java.lang.String r13) throws n4.v {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.z.f(java.lang.String):n4.y");
    }

    private static final String g(String str) {
        return x60.r.R(str, "c#", "androidx.compose.", false, 4, null);
    }
}
