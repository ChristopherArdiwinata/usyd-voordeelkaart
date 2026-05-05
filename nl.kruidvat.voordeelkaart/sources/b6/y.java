package b6;

import b6.FontWeight;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: FontMatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lb6/y;", "", "<init>", "()V", "", "Lb6/l;", "fontList", "Lb6/e0;", "fontWeight", "Lb6/z;", "fontStyle", "a", "(Ljava/util/List;Lb6/e0;I)Ljava/util/List;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {
    public final List<l> a(List<? extends l> fontList, FontWeight fontWeight, int fontStyle) {
        ArrayList arrayList = new ArrayList(fontList.size());
        int size = fontList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            l lVar = fontList.get(i12);
            l lVar2 = lVar;
            if (kotlin.jvm.internal.s.e(lVar2.b(), fontWeight) && z.f(lVar2.c(), fontStyle)) {
                arrayList.add(lVar);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(fontList.size());
        int size2 = fontList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            l lVar3 = fontList.get(i13);
            if (z.f(lVar3.c(), fontStyle)) {
                arrayList2.add(lVar3);
            }
        }
        if (!arrayList2.isEmpty()) {
            fontList = arrayList2;
        }
        FontWeight.Companion companion = FontWeight.INSTANCE;
        FontWeight fontWeight2 = null;
        if (fontWeight.compareTo(companion.h()) < 0) {
            int size3 = fontList.size();
            FontWeight fontWeight3 = null;
            int i14 = 0;
            while (true) {
                if (i14 >= size3) {
                    break;
                }
                FontWeight fontWeightB = fontList.get(i14).b();
                if (fontWeightB.compareTo(fontWeight) >= 0) {
                    if (fontWeightB.compareTo(fontWeight) <= 0) {
                        fontWeight3 = fontWeightB;
                        fontWeight2 = fontWeight3;
                        break;
                    }
                    if (fontWeight3 == null || fontWeightB.compareTo(fontWeight3) < 0) {
                        fontWeight3 = fontWeightB;
                    }
                } else if (fontWeight2 == null || fontWeightB.compareTo(fontWeight2) > 0) {
                    fontWeight2 = fontWeightB;
                }
                i14++;
            }
            if (fontWeight2 != null) {
                fontWeight3 = fontWeight2;
            }
            ArrayList arrayList3 = new ArrayList(fontList.size());
            int size4 = fontList.size();
            while (i11 < size4) {
                l lVar4 = fontList.get(i11);
                if (kotlin.jvm.internal.s.e(lVar4.b(), fontWeight3)) {
                    arrayList3.add(lVar4);
                }
                i11++;
            }
            return arrayList3;
        }
        if (fontWeight.compareTo(companion.i()) > 0) {
            int size5 = fontList.size();
            FontWeight fontWeight4 = null;
            int i15 = 0;
            while (true) {
                if (i15 >= size5) {
                    break;
                }
                FontWeight fontWeightB2 = fontList.get(i15).b();
                if (fontWeightB2.compareTo(fontWeight) >= 0) {
                    if (fontWeightB2.compareTo(fontWeight) <= 0) {
                        fontWeight4 = fontWeightB2;
                        fontWeight2 = fontWeight4;
                        break;
                    }
                    if (fontWeight4 == null || fontWeightB2.compareTo(fontWeight4) < 0) {
                        fontWeight4 = fontWeightB2;
                    }
                } else if (fontWeight2 == null || fontWeightB2.compareTo(fontWeight2) > 0) {
                    fontWeight2 = fontWeightB2;
                }
                i15++;
            }
            if (fontWeight4 == null) {
                fontWeight4 = fontWeight2;
            }
            ArrayList arrayList4 = new ArrayList(fontList.size());
            int size6 = fontList.size();
            while (i11 < size6) {
                l lVar5 = fontList.get(i11);
                if (kotlin.jvm.internal.s.e(lVar5.b(), fontWeight4)) {
                    arrayList4.add(lVar5);
                }
                i11++;
            }
            return arrayList4;
        }
        FontWeight fontWeightI = companion.i();
        int size7 = fontList.size();
        FontWeight fontWeight5 = null;
        FontWeight fontWeight6 = null;
        int i16 = 0;
        while (true) {
            if (i16 >= size7) {
                break;
            }
            FontWeight fontWeightB3 = fontList.get(i16).b();
            if (fontWeightI == null || fontWeightB3.compareTo(fontWeightI) <= 0) {
                if (fontWeightB3.compareTo(fontWeight) >= 0) {
                    if (fontWeightB3.compareTo(fontWeight) <= 0) {
                        fontWeight5 = fontWeightB3;
                        fontWeight6 = fontWeight5;
                        break;
                    }
                    if (fontWeight6 == null || fontWeightB3.compareTo(fontWeight6) < 0) {
                        fontWeight6 = fontWeightB3;
                    }
                } else if (fontWeight5 == null || fontWeightB3.compareTo(fontWeight5) > 0) {
                    fontWeight5 = fontWeightB3;
                }
            }
            i16++;
        }
        if (fontWeight6 != null) {
            fontWeight5 = fontWeight6;
        }
        ArrayList arrayList5 = new ArrayList(fontList.size());
        int size8 = fontList.size();
        for (int i17 = 0; i17 < size8; i17++) {
            l lVar6 = fontList.get(i17);
            if (kotlin.jvm.internal.s.e(lVar6.b(), fontWeight5)) {
                arrayList5.add(lVar6);
            }
        }
        if (!arrayList5.isEmpty()) {
            return arrayList5;
        }
        FontWeight fontWeightI2 = FontWeight.INSTANCE.i();
        int size9 = fontList.size();
        FontWeight fontWeight7 = null;
        int i18 = 0;
        while (true) {
            if (i18 >= size9) {
                break;
            }
            FontWeight fontWeightB4 = fontList.get(i18).b();
            if (fontWeightI2 == null || fontWeightB4.compareTo(fontWeightI2) >= 0) {
                if (fontWeightB4.compareTo(fontWeight) >= 0) {
                    if (fontWeightB4.compareTo(fontWeight) <= 0) {
                        fontWeight2 = fontWeightB4;
                        fontWeight7 = fontWeight2;
                        break;
                    }
                    if (fontWeight7 == null || fontWeightB4.compareTo(fontWeight7) < 0) {
                        fontWeight7 = fontWeightB4;
                    }
                } else if (fontWeight2 == null || fontWeightB4.compareTo(fontWeight2) > 0) {
                    fontWeight2 = fontWeightB4;
                }
            }
            i18++;
        }
        if (fontWeight7 != null) {
            fontWeight2 = fontWeight7;
        }
        ArrayList arrayList6 = new ArrayList(fontList.size());
        int size10 = fontList.size();
        while (i11 < size10) {
            l lVar7 = fontList.get(i11);
            if (kotlin.jvm.internal.s.e(lVar7.b(), fontWeight2)) {
                arrayList6.add(lVar7);
            }
            i11++;
        }
        return arrayList6;
    }
}
